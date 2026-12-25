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
public final class eyc extends iu2 {
    public static final PorterDuff.Mode w = PorterDuff.Mode.SRC_IN;
    public cyc c;
    public PorterDuffColorFilter d;
    public ColorFilter e;
    public boolean f;
    public boolean h;
    public final float[] n;
    public final Matrix r;
    public final Rect s;

    public eyc() {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        ?? constantState = new Drawable.ConstantState();
        constantState.c = null;
        constantState.d = w;
        constantState.b = new byc();
        this.c = constantState;
    }

    public static eyc c(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            eyc eycVar = new eyc();
            ThreadLocal threadLocal = ku9.a;
            eycVar.b = resources.getDrawable(i, theme);
            new dyc(((Drawable) eycVar.b).getConstantState());
            return eycVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    eyc eycVar2 = new eyc();
                    eycVar2.inflate(resources, xml, asAttributeSet, theme);
                    return eycVar2;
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
                cyc cycVar = this.c;
                Bitmap bitmap = cycVar.f;
                if (bitmap == null || min != bitmap.getWidth() || min2 != cycVar.f.getHeight()) {
                    cycVar.f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
                    cycVar.k = true;
                }
                boolean z = this.h;
                cyc cycVar2 = this.c;
                if (!z) {
                    cycVar2.f.eraseColor(0);
                    Canvas canvas2 = new Canvas(cycVar2.f);
                    byc bycVar = cycVar2.b;
                    bycVar.a(bycVar.g, byc.p, canvas2, min, min2);
                } else if (cycVar2.k || cycVar2.g != cycVar2.c || cycVar2.h != cycVar2.d || cycVar2.j != cycVar2.e || cycVar2.i != cycVar2.b.getRootAlpha()) {
                    cyc cycVar3 = this.c;
                    cycVar3.f.eraseColor(0);
                    Canvas canvas3 = new Canvas(cycVar3.f);
                    byc bycVar2 = cycVar3.b;
                    bycVar2.a(bycVar2.g, byc.p, canvas3, min, min2);
                    cyc cycVar4 = this.c;
                    cycVar4.g = cycVar4.c;
                    cycVar4.h = cycVar4.d;
                    cycVar4.i = cycVar4.b.getRootAlpha();
                    cycVar4.j = cycVar4.e;
                    cycVar4.k = false;
                }
                cyc cycVar5 = this.c;
                if (cycVar5.b.getRootAlpha() >= 255 && colorFilter == null) {
                    paint = null;
                } else {
                    if (cycVar5.l == null) {
                        Paint paint2 = new Paint();
                        cycVar5.l = paint2;
                        paint2.setFilterBitmap(true);
                    }
                    cycVar5.l.setAlpha(cycVar5.b.getRootAlpha());
                    cycVar5.l.setColorFilter(colorFilter);
                    paint = cycVar5.l;
                }
                canvas.drawBitmap(cycVar5.f, (Rect) null, rect, paint);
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
            return new dyc(((Drawable) this.b).getConstantState());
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
        cyc cycVar = this.c;
        cycVar.b = new byc();
        TypedArray d = ipf.d(resources, theme, attributeSet, lg0.b);
        cyc cycVar2 = this.c;
        byc bycVar = cycVar2.b;
        if (!ipf.c(xmlPullParser, "tintMode")) {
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
        cycVar2.d = mode;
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
                    ThreadLocal threadLocal = lr2.a;
                    try {
                        colorStateList = lr2.a(resources2, resources2.getXml(resourceId), theme);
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
            cycVar2.c = colorStateList2;
        }
        boolean z = cycVar2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = d.getBoolean(5, z);
        }
        cycVar2.e = z;
        float f = bycVar.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = d.getFloat(7, f);
        }
        bycVar.j = f;
        float f2 = bycVar.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = d.getFloat(8, f2);
        }
        bycVar.k = f2;
        if (bycVar.j > 0.0f) {
            if (f2 > 0.0f) {
                bycVar.h = d.getDimension(3, bycVar.h);
                float dimension = d.getDimension(2, bycVar.i);
                bycVar.i = dimension;
                if (bycVar.h > 0.0f) {
                    if (dimension > 0.0f) {
                        float alpha = bycVar.getAlpha();
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
                            alpha = d.getFloat(4, alpha);
                        }
                        bycVar.setAlpha(alpha);
                        String string = d.getString(0);
                        if (string != null) {
                            bycVar.m = string;
                            bycVar.o.put(string, bycVar);
                        }
                        d.recycle();
                        cycVar.a = getChangingConfigurations();
                        cycVar.k = true;
                        cyc cycVar3 = this.c;
                        byc bycVar2 = cycVar3.b;
                        ArrayDeque arrayDeque = new ArrayDeque();
                        yxc yxcVar = bycVar2.g;
                        ru ruVar = bycVar2.o;
                        arrayDeque.push(yxcVar);
                        int eventType = xmlPullParser.getEventType();
                        int depth = xmlPullParser.getDepth() + 1;
                        boolean z2 = true;
                        while (eventType != i7 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
                            if (eventType == 2) {
                                String name = xmlPullParser.getName();
                                yxc yxcVar2 = (yxc) arrayDeque.peek();
                                i2 = depth;
                                if ("path".equals(name)) {
                                    ?? aycVar = new ayc();
                                    aycVar.e = 0.0f;
                                    aycVar.g = 1.0f;
                                    aycVar.h = 1.0f;
                                    aycVar.i = 0.0f;
                                    aycVar.j = 1.0f;
                                    aycVar.k = 0.0f;
                                    Paint.Cap cap2 = Paint.Cap.BUTT;
                                    aycVar.l = cap2;
                                    Paint.Join join2 = Paint.Join.MITER;
                                    aycVar.m = join2;
                                    aycVar.n = 4.0f;
                                    TypedArray d2 = ipf.d(resources, theme, attributeSet, lg0.d);
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                        String string2 = d2.getString(0);
                                        if (string2 != null) {
                                            aycVar.b = string2;
                                        }
                                        String string3 = d2.getString(2);
                                        if (string3 != null) {
                                            aycVar.a = xif.c(string3);
                                        }
                                        aycVar.f = ipf.a(d2, xmlPullParser, theme, "fillColor", 1);
                                        float f3 = aycVar.h;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                                            f3 = d2.getFloat(12, f3);
                                        }
                                        aycVar.h = f3;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null) {
                                            i5 = d2.getInt(8, -1);
                                        } else {
                                            i5 = -1;
                                        }
                                        Paint.Cap cap3 = aycVar.l;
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
                                        aycVar.l = cap;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null) {
                                            i6 = d2.getInt(9, -1);
                                        } else {
                                            i6 = -1;
                                        }
                                        Paint.Join join3 = aycVar.m;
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
                                        aycVar.m = join;
                                        float f4 = aycVar.n;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                                            f4 = d2.getFloat(10, f4);
                                        }
                                        aycVar.n = f4;
                                        aycVar.d = ipf.a(d2, xmlPullParser, theme, "strokeColor", 3);
                                        float f5 = aycVar.g;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                                            f5 = d2.getFloat(11, f5);
                                        }
                                        aycVar.g = f5;
                                        float f6 = aycVar.e;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                                            f6 = d2.getFloat(4, f6);
                                        }
                                        aycVar.e = f6;
                                        float f7 = aycVar.j;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                                            f7 = d2.getFloat(6, f7);
                                        }
                                        aycVar.j = f7;
                                        float f8 = aycVar.k;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                                            f8 = d2.getFloat(7, f8);
                                        }
                                        aycVar.k = f8;
                                        float f9 = aycVar.i;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                                            f9 = d2.getFloat(5, f9);
                                        }
                                        aycVar.i = f9;
                                        int i9 = aycVar.c;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                                            i9 = d2.getInt(13, i9);
                                        }
                                        aycVar.c = i9;
                                    }
                                    d2.recycle();
                                    yxcVar2.b.add(aycVar);
                                    if (aycVar.getPathName() != null) {
                                        ruVar.put(aycVar.getPathName(), aycVar);
                                    }
                                    cycVar3.a = cycVar3.a;
                                    z2 = false;
                                } else if ("clip-path".equals(name)) {
                                    ayc aycVar2 = new ayc();
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                        TypedArray d3 = ipf.d(resources, theme, attributeSet, lg0.e);
                                        String string4 = d3.getString(0);
                                        if (string4 != null) {
                                            aycVar2.b = string4;
                                        }
                                        String string5 = d3.getString(1);
                                        if (string5 != null) {
                                            aycVar2.a = xif.c(string5);
                                        }
                                        if (!ipf.c(xmlPullParser, "fillType")) {
                                            i4 = 0;
                                        } else {
                                            i4 = d3.getInt(2, 0);
                                        }
                                        aycVar2.c = i4;
                                        d3.recycle();
                                    }
                                    yxcVar2.b.add(aycVar2);
                                    if (aycVar2.getPathName() != null) {
                                        ruVar.put(aycVar2.getPathName(), aycVar2);
                                    }
                                    cycVar3.a = cycVar3.a;
                                } else if ("group".equals(name)) {
                                    yxc yxcVar3 = new yxc();
                                    TypedArray d4 = ipf.d(resources, theme, attributeSet, lg0.c);
                                    float f10 = yxcVar3.c;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "rotation") != null) {
                                        f10 = d4.getFloat(5, f10);
                                    }
                                    yxcVar3.c = f10;
                                    yxcVar3.d = d4.getFloat(1, yxcVar3.d);
                                    yxcVar3.e = d4.getFloat(2, yxcVar3.e);
                                    float f11 = yxcVar3.f;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                                        f11 = d4.getFloat(3, f11);
                                    }
                                    yxcVar3.f = f11;
                                    float f12 = yxcVar3.g;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                                        f12 = d4.getFloat(4, f12);
                                    }
                                    yxcVar3.g = f12;
                                    float f13 = yxcVar3.h;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                                        f13 = d4.getFloat(6, f13);
                                    }
                                    yxcVar3.h = f13;
                                    float f14 = yxcVar3.i;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                                        f14 = d4.getFloat(7, f14);
                                    }
                                    yxcVar3.i = f14;
                                    String string6 = d4.getString(0);
                                    if (string6 != null) {
                                        yxcVar3.k = string6;
                                    }
                                    yxcVar3.c();
                                    d4.recycle();
                                    yxcVar2.b.add(yxcVar3);
                                    arrayDeque.push(yxcVar3);
                                    if (yxcVar3.getGroupName() != null) {
                                        ruVar.put(yxcVar3.getGroupName(), yxcVar3);
                                    }
                                    cycVar3.a = cycVar3.a;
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
                            this.d = d(cycVar.c, cycVar.d);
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
            cyc cycVar = this.c;
            if (cycVar != null) {
                byc bycVar = cycVar.b;
                Boolean bool = bycVar.n;
                if (bool == null) {
                    bool = Boolean.valueOf(bycVar.g.a());
                    bycVar.n = bool;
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
            cyc cycVar = this.c;
            ?? constantState = new Drawable.ConstantState();
            constantState.c = null;
            constantState.d = w;
            if (cycVar != null) {
                constantState.a = cycVar.a;
                byc bycVar = new byc(cycVar.b);
                constantState.b = bycVar;
                if (cycVar.b.e != null) {
                    bycVar.e = new Paint(cycVar.b.e);
                }
                if (cycVar.b.d != null) {
                    constantState.b.d = new Paint(cycVar.b.d);
                }
                constantState.c = cycVar.c;
                constantState.d = cycVar.d;
                constantState.e = cycVar.e;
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
        cyc cycVar = this.c;
        ColorStateList colorStateList = cycVar.c;
        if (colorStateList != null && (mode = cycVar.d) != null) {
            this.d = d(colorStateList, mode);
            invalidateSelf();
            z = true;
        } else {
            z = false;
        }
        byc bycVar = cycVar.b;
        Boolean bool = bycVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(bycVar.g.a());
            bycVar.n = bool;
        }
        if (bool.booleanValue()) {
            boolean b = cycVar.b.g.b(iArr);
            cycVar.k |= b;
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
        cyc cycVar = this.c;
        if (cycVar.c != colorStateList) {
            cycVar.c = colorStateList;
            this.d = d(colorStateList, cycVar.d);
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
        cyc cycVar = this.c;
        if (cycVar.d != mode) {
            cycVar.d = mode;
            this.d = d(cycVar.c, mode);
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

    public eyc(cyc cycVar) {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        this.c = cycVar;
        this.d = d(cycVar.c, cycVar.d);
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
