package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayDeque;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
public final class sic extends uq2 {
    public static final PorterDuff.Mode w = PorterDuff.Mode.SRC_IN;
    public qic c;
    public PorterDuffColorFilter d;
    public ColorFilter e;
    public boolean f;
    public boolean h;
    public final float[] n;
    public final Matrix r;
    public final Rect s;

    public sic() {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        ?? constantState = new Drawable.ConstantState();
        constantState.c = null;
        constantState.d = w;
        constantState.b = new pic();
        this.c = constantState;
    }

    public static sic c(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            sic sicVar = new sic();
            ThreadLocal threadLocal = qi9.a;
            sicVar.b = resources.getDrawable(i, theme);
            new ric(((Drawable) sicVar.b).getConstantState());
            return sicVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    sic sicVar2 = new sic();
                    sicVar2.inflate(resources, xml, asAttributeSet, theme);
                    return sicVar2;
                }
            } while (next != 1);
            throw new XmlPullParserException("No start tag found");
        } catch (IOException e) {
            Log.e("VectorDrawableCompat", "parser error", e);
            return null;
        } catch (XmlPullParserException e2) {
            Log.e("VectorDrawableCompat", "parser error", e2);
            return null;
        }
    }

    @Override
    public final boolean canApplyTheme() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.canApplyTheme();
            return false;
        }
        return false;
    }

    public final PorterDuffColorFilter d(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList != null && mode != null) {
            return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
        }
        return null;
    }

    @Override
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.s;
        copyBounds(rect);
        if (rect.width() > 0 && rect.height() > 0) {
            ColorFilter colorFilter = this.e;
            if (colorFilter == null) {
                colorFilter = this.d;
            }
            Matrix matrix = this.r;
            canvas.getMatrix(matrix);
            float[] fArr = this.n;
            matrix.getValues(fArr);
            float abs = Math.abs(fArr[0]);
            float abs2 = Math.abs(fArr[4]);
            float abs3 = Math.abs(fArr[1]);
            float abs4 = Math.abs(fArr[3]);
            if (abs3 != 0.0f || abs4 != 0.0f) {
                abs = 1.0f;
                abs2 = 1.0f;
            }
            int min = Math.min(2048, (int) (rect.width() * abs));
            int min2 = Math.min(2048, (int) (rect.height() * abs2));
            if (min > 0 && min2 > 0) {
                int save = canvas.save();
                canvas.translate(rect.left, rect.top);
                if (isAutoMirrored() && getLayoutDirection() == 1) {
                    canvas.translate(rect.width(), 0.0f);
                    canvas.scale(-1.0f, 1.0f);
                }
                rect.offsetTo(0, 0);
                qic qicVar = this.c;
                Bitmap bitmap = qicVar.f;
                if (bitmap == null || min != bitmap.getWidth() || min2 != qicVar.f.getHeight()) {
                    qicVar.f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
                    qicVar.k = true;
                }
                boolean z = this.h;
                qic qicVar2 = this.c;
                if (!z) {
                    qicVar2.f.eraseColor(0);
                    Canvas canvas2 = new Canvas(qicVar2.f);
                    pic picVar = qicVar2.b;
                    picVar.a(picVar.g, pic.p, canvas2, min, min2);
                } else if (qicVar2.k || qicVar2.g != qicVar2.c || qicVar2.h != qicVar2.d || qicVar2.j != qicVar2.e || qicVar2.i != qicVar2.b.getRootAlpha()) {
                    qic qicVar3 = this.c;
                    qicVar3.f.eraseColor(0);
                    Canvas canvas3 = new Canvas(qicVar3.f);
                    pic picVar2 = qicVar3.b;
                    picVar2.a(picVar2.g, pic.p, canvas3, min, min2);
                    qic qicVar4 = this.c;
                    qicVar4.g = qicVar4.c;
                    qicVar4.h = qicVar4.d;
                    qicVar4.i = qicVar4.b.getRootAlpha();
                    qicVar4.j = qicVar4.e;
                    qicVar4.k = false;
                }
                qic qicVar5 = this.c;
                if (qicVar5.b.getRootAlpha() >= 255 && colorFilter == null) {
                    paint = null;
                } else {
                    if (qicVar5.l == null) {
                        Paint paint2 = new Paint();
                        qicVar5.l = paint2;
                        paint2.setFilterBitmap(true);
                    }
                    qicVar5.l.setAlpha(qicVar5.b.getRootAlpha());
                    qicVar5.l.setColorFilter(colorFilter);
                    paint = qicVar5.l;
                }
                canvas.drawBitmap(qicVar5.f, (Rect) null, rect, paint);
                canvas.restoreToCount(save);
            }
        }
    }

    @Override
    public final int getAlpha() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            return drawable.getAlpha();
        }
        return this.c.b.getRootAlpha();
    }

    @Override
    public final int getChangingConfigurations() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return super.getChangingConfigurations() | this.c.getChangingConfigurations();
    }

    @Override
    public final ColorFilter getColorFilter() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            return drawable.getColorFilter();
        }
        return this.e;
    }

    @Override
    public final Drawable.ConstantState getConstantState() {
        if (((Drawable) this.b) != null && Build.VERSION.SDK_INT >= 24) {
            return new ric(((Drawable) this.b).getConstantState());
        }
        this.c.a = getChangingConfigurations();
        return this.c;
    }

    @Override
    public final int getIntrinsicHeight() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return (int) this.c.b.i;
    }

    @Override
    public final int getIntrinsicWidth() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return (int) this.c.b.h;
    }

    @Override
    public final int getOpacity() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        Paint.Cap cap;
        int i6;
        Paint.Join join;
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        qic qicVar = this.c;
        qicVar.b = new pic();
        TypedArray d = i7f.d(resources, theme, attributeSet, be0.b);
        qic qicVar2 = this.c;
        pic picVar = qicVar2.b;
        if (!i7f.c(xmlPullParser, "tintMode")) {
            i = -1;
        } else {
            i = d.getInt(6, -1);
        }
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        if (i != 3) {
            if (i != 5) {
                if (i != 9) {
                    switch (i) {
                        case 14:
                            mode = PorterDuff.Mode.MULTIPLY;
                            break;
                        case 15:
                            mode = PorterDuff.Mode.SCREEN;
                            break;
                        case 16:
                            mode = PorterDuff.Mode.ADD;
                            break;
                    }
                } else {
                    mode = PorterDuff.Mode.SRC_ATOP;
                }
            }
        } else {
            mode = PorterDuff.Mode.SRC_OVER;
        }
        qicVar2.d = mode;
        ColorStateList colorStateList = null;
        int i7 = 1;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "tint") != null) {
            TypedValue typedValue = new TypedValue();
            d.getValue(1, typedValue);
            int i8 = typedValue.type;
            if (i8 != 2) {
                if (i8 >= 28 && i8 <= 31) {
                    colorStateList = ColorStateList.valueOf(typedValue.data);
                } else {
                    Resources resources2 = d.getResources();
                    int resourceId = d.getResourceId(1, 0);
                    ThreadLocal threadLocal = xn2.a;
                    try {
                        colorStateList = xn2.a(resources2, resources2.getXml(resourceId), theme);
                    } catch (Exception e) {
                        Log.e("CSLCompat", "Failed to inflate ColorStateList.", e);
                    }
                }
            } else {
                throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
            }
        }
        ColorStateList colorStateList2 = colorStateList;
        if (colorStateList2 != null) {
            qicVar2.c = colorStateList2;
        }
        boolean z = qicVar2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = d.getBoolean(5, z);
        }
        qicVar2.e = z;
        float f = picVar.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = d.getFloat(7, f);
        }
        picVar.j = f;
        float f2 = picVar.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = d.getFloat(8, f2);
        }
        picVar.k = f2;
        if (picVar.j > 0.0f) {
            if (f2 > 0.0f) {
                picVar.h = d.getDimension(3, picVar.h);
                float dimension = d.getDimension(2, picVar.i);
                picVar.i = dimension;
                if (picVar.h > 0.0f) {
                    if (dimension > 0.0f) {
                        float alpha = picVar.getAlpha();
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
                            alpha = d.getFloat(4, alpha);
                        }
                        picVar.setAlpha(alpha);
                        String string = d.getString(0);
                        if (string != null) {
                            picVar.m = string;
                            picVar.o.put(string, picVar);
                        }
                        d.recycle();
                        qicVar.a = getChangingConfigurations();
                        qicVar.k = true;
                        qic qicVar3 = this.c;
                        pic picVar2 = qicVar3.b;
                        ArrayDeque arrayDeque = new ArrayDeque();
                        mic micVar = picVar2.g;
                        os osVar = picVar2.o;
                        arrayDeque.push(micVar);
                        int eventType = xmlPullParser.getEventType();
                        int depth = xmlPullParser.getDepth() + 1;
                        boolean z2 = true;
                        while (eventType != i7 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
                            if (eventType == 2) {
                                String name = xmlPullParser.getName();
                                mic micVar2 = (mic) arrayDeque.peek();
                                i2 = depth;
                                if ("path".equals(name)) {
                                    ?? oicVar = new oic();
                                    oicVar.e = 0.0f;
                                    oicVar.g = 1.0f;
                                    oicVar.h = 1.0f;
                                    oicVar.i = 0.0f;
                                    oicVar.j = 1.0f;
                                    oicVar.k = 0.0f;
                                    Paint.Cap cap2 = Paint.Cap.BUTT;
                                    oicVar.l = cap2;
                                    Paint.Join join2 = Paint.Join.MITER;
                                    oicVar.m = join2;
                                    oicVar.n = 4.0f;
                                    TypedArray d2 = i7f.d(resources, theme, attributeSet, be0.d);
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                        String string2 = d2.getString(0);
                                        if (string2 != null) {
                                            oicVar.b = string2;
                                        }
                                        String string3 = d2.getString(2);
                                        if (string3 != null) {
                                            oicVar.a = c1f.c(string3);
                                        }
                                        oicVar.f = i7f.a(d2, xmlPullParser, theme, "fillColor", 1);
                                        float f3 = oicVar.h;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                                            f3 = d2.getFloat(12, f3);
                                        }
                                        oicVar.h = f3;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null) {
                                            i5 = d2.getInt(8, -1);
                                        } else {
                                            i5 = -1;
                                        }
                                        Paint.Cap cap3 = oicVar.l;
                                        if (i5 != 0) {
                                            if (i5 != 1) {
                                                if (i5 != 2) {
                                                    cap = cap3;
                                                } else {
                                                    cap = Paint.Cap.SQUARE;
                                                }
                                            } else {
                                                cap = Paint.Cap.ROUND;
                                            }
                                        } else {
                                            cap = cap2;
                                        }
                                        oicVar.l = cap;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null) {
                                            i6 = d2.getInt(9, -1);
                                        } else {
                                            i6 = -1;
                                        }
                                        Paint.Join join3 = oicVar.m;
                                        if (i6 != 0) {
                                            if (i6 != 1) {
                                                if (i6 != 2) {
                                                    join = join3;
                                                } else {
                                                    join = Paint.Join.BEVEL;
                                                }
                                            } else {
                                                join = Paint.Join.ROUND;
                                            }
                                        } else {
                                            join = join2;
                                        }
                                        oicVar.m = join;
                                        float f4 = oicVar.n;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                                            f4 = d2.getFloat(10, f4);
                                        }
                                        oicVar.n = f4;
                                        oicVar.d = i7f.a(d2, xmlPullParser, theme, "strokeColor", 3);
                                        float f5 = oicVar.g;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                                            f5 = d2.getFloat(11, f5);
                                        }
                                        oicVar.g = f5;
                                        float f6 = oicVar.e;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                                            f6 = d2.getFloat(4, f6);
                                        }
                                        oicVar.e = f6;
                                        float f7 = oicVar.j;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                                            f7 = d2.getFloat(6, f7);
                                        }
                                        oicVar.j = f7;
                                        float f8 = oicVar.k;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                                            f8 = d2.getFloat(7, f8);
                                        }
                                        oicVar.k = f8;
                                        float f9 = oicVar.i;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                                            f9 = d2.getFloat(5, f9);
                                        }
                                        oicVar.i = f9;
                                        int i9 = oicVar.c;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                                            i9 = d2.getInt(13, i9);
                                        }
                                        oicVar.c = i9;
                                    }
                                    d2.recycle();
                                    micVar2.b.add(oicVar);
                                    if (oicVar.getPathName() != null) {
                                        osVar.put(oicVar.getPathName(), oicVar);
                                    }
                                    qicVar3.a = qicVar3.a;
                                    z2 = false;
                                } else if ("clip-path".equals(name)) {
                                    oic oicVar2 = new oic();
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                        TypedArray d3 = i7f.d(resources, theme, attributeSet, be0.e);
                                        String string4 = d3.getString(0);
                                        if (string4 != null) {
                                            oicVar2.b = string4;
                                        }
                                        String string5 = d3.getString(1);
                                        if (string5 != null) {
                                            oicVar2.a = c1f.c(string5);
                                        }
                                        if (!i7f.c(xmlPullParser, "fillType")) {
                                            i4 = 0;
                                        } else {
                                            i4 = d3.getInt(2, 0);
                                        }
                                        oicVar2.c = i4;
                                        d3.recycle();
                                    }
                                    micVar2.b.add(oicVar2);
                                    if (oicVar2.getPathName() != null) {
                                        osVar.put(oicVar2.getPathName(), oicVar2);
                                    }
                                    qicVar3.a = qicVar3.a;
                                } else if ("group".equals(name)) {
                                    mic micVar3 = new mic();
                                    TypedArray d4 = i7f.d(resources, theme, attributeSet, be0.c);
                                    float f10 = micVar3.c;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "rotation") != null) {
                                        f10 = d4.getFloat(5, f10);
                                    }
                                    micVar3.c = f10;
                                    micVar3.d = d4.getFloat(1, micVar3.d);
                                    micVar3.e = d4.getFloat(2, micVar3.e);
                                    float f11 = micVar3.f;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                                        f11 = d4.getFloat(3, f11);
                                    }
                                    micVar3.f = f11;
                                    float f12 = micVar3.g;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                                        f12 = d4.getFloat(4, f12);
                                    }
                                    micVar3.g = f12;
                                    float f13 = micVar3.h;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                                        f13 = d4.getFloat(6, f13);
                                    }
                                    micVar3.h = f13;
                                    float f14 = micVar3.i;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                                        f14 = d4.getFloat(7, f14);
                                    }
                                    micVar3.i = f14;
                                    String string6 = d4.getString(0);
                                    if (string6 != null) {
                                        micVar3.k = string6;
                                    }
                                    micVar3.c();
                                    d4.recycle();
                                    micVar2.b.add(micVar3);
                                    arrayDeque.push(micVar3);
                                    if (micVar3.getGroupName() != null) {
                                        osVar.put(micVar3.getGroupName(), micVar3);
                                    }
                                    qicVar3.a = qicVar3.a;
                                }
                                i3 = 1;
                            } else {
                                i2 = depth;
                                i3 = 1;
                                if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                                    arrayDeque.pop();
                                }
                            }
                            eventType = xmlPullParser.next();
                            i7 = i3;
                            depth = i2;
                        }
                        if (!z2) {
                            this.d = d(qicVar.c, qicVar.d);
                            return;
                        }
                        throw new XmlPullParserException("no path defined");
                    }
                    throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires height > 0");
                }
                throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires width > 0");
            }
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
    }

    @Override
    public final void invalidateSelf() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override
    public final boolean isAutoMirrored() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            return drawable.isAutoMirrored();
        }
        return this.c.e;
    }

    @Override
    public final boolean isStateful() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (!super.isStateful()) {
            qic qicVar = this.c;
            if (qicVar != null) {
                pic picVar = qicVar.b;
                Boolean bool = picVar.n;
                if (bool == null) {
                    bool = Boolean.valueOf(picVar.g.a());
                    picVar.n = bool;
                }
                if (!bool.booleanValue()) {
                    ColorStateList colorStateList = this.c.c;
                    if (colorStateList == null || !colorStateList.isStateful()) {
                        return false;
                    }
                    return true;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final Drawable mutate() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f && super.mutate() == this) {
            qic qicVar = this.c;
            ?? constantState = new Drawable.ConstantState();
            constantState.c = null;
            constantState.d = w;
            if (qicVar != null) {
                constantState.a = qicVar.a;
                pic picVar = new pic(qicVar.b);
                constantState.b = picVar;
                if (qicVar.b.e != null) {
                    picVar.e = new Paint(qicVar.b.e);
                }
                if (qicVar.b.d != null) {
                    constantState.b.d = new Paint(qicVar.b.d);
                }
                constantState.c = qicVar.c;
                constantState.d = qicVar.d;
                constantState.e = qicVar.e;
            }
            this.c = constantState;
            this.f = true;
        }
        return this;
    }

    @Override
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override
    public final boolean onStateChange(int[] iArr) {
        boolean z;
        PorterDuff.Mode mode;
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        qic qicVar = this.c;
        ColorStateList colorStateList = qicVar.c;
        if (colorStateList != null && (mode = qicVar.d) != null) {
            this.d = d(colorStateList, mode);
            invalidateSelf();
            z = true;
        } else {
            z = false;
        }
        pic picVar = qicVar.b;
        Boolean bool = picVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(picVar.g.a());
            picVar.n = bool;
        }
        if (bool.booleanValue()) {
            boolean b = qicVar.b.g.b(iArr);
            qicVar.k |= b;
            if (b) {
                invalidateSelf();
                return true;
            }
        }
        return z;
    }

    @Override
    public final void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override
    public final void setAlpha(int i) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else if (this.c.b.getRootAlpha() != i) {
            this.c.b.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override
    public final void setAutoMirrored(boolean z) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.setAutoMirrored(z);
        } else {
            this.c.e = z;
        }
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
            return;
        }
        this.e = colorFilter;
        invalidateSelf();
    }

    @Override
    public final void setTint(int i) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.setTint(i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
            return;
        }
        qic qicVar = this.c;
        if (qicVar.c != colorStateList) {
            qicVar.c = colorStateList;
            this.d = d(colorStateList, qicVar.d);
            invalidateSelf();
        }
    }

    @Override
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.setTintMode(mode);
            return;
        }
        qic qicVar = this.c;
        if (qicVar.d != mode) {
            qicVar.d = mode;
            this.d = d(qicVar.c, mode);
            invalidateSelf();
        }
    }

    @Override
    public final boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            return drawable.setVisible(z, z2);
        }
        return super.setVisible(z, z2);
    }

    @Override
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    public sic(qic qicVar) {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        this.c = qicVar;
        this.d = d(qicVar.c, qicVar.d);
    }

    @Override
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }
}
