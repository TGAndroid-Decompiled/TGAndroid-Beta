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
public final class sie extends cu2 {
    public static final PorterDuff.Mode w = PorterDuff.Mode.SRC_IN;
    public qie c;
    public PorterDuffColorFilter d;
    public ColorFilter e;
    public boolean f;
    public boolean h;
    public final float[] n;
    public final Matrix r;
    public final Rect s;

    public sie() {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        ?? constantState = new Drawable.ConstantState();
        constantState.c = null;
        constantState.d = w;
        constantState.b = new pie();
        this.c = constantState;
    }

    public static sie c(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            sie sieVar = new sie();
            ThreadLocal threadLocal = fv9.a;
            sieVar.b = resources.getDrawable(i, theme);
            new rie(((Drawable) sieVar.b).getConstantState());
            return sieVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    sie sieVar2 = new sie();
                    sieVar2.inflate(resources, xml, asAttributeSet, theme);
                    return sieVar2;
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
                qie qieVar = this.c;
                Bitmap bitmap = qieVar.f;
                if (bitmap == null || min != bitmap.getWidth() || min2 != qieVar.f.getHeight()) {
                    qieVar.f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
                    qieVar.k = true;
                }
                boolean z = this.h;
                qie qieVar2 = this.c;
                if (!z) {
                    qieVar2.f.eraseColor(0);
                    Canvas canvas2 = new Canvas(qieVar2.f);
                    pie pieVar = qieVar2.b;
                    pieVar.a(pieVar.g, pie.p, canvas2, min, min2);
                } else if (qieVar2.k || qieVar2.g != qieVar2.c || qieVar2.h != qieVar2.d || qieVar2.j != qieVar2.e || qieVar2.i != qieVar2.b.getRootAlpha()) {
                    qie qieVar3 = this.c;
                    qieVar3.f.eraseColor(0);
                    Canvas canvas3 = new Canvas(qieVar3.f);
                    pie pieVar2 = qieVar3.b;
                    pieVar2.a(pieVar2.g, pie.p, canvas3, min, min2);
                    qie qieVar4 = this.c;
                    qieVar4.g = qieVar4.c;
                    qieVar4.h = qieVar4.d;
                    qieVar4.i = qieVar4.b.getRootAlpha();
                    qieVar4.j = qieVar4.e;
                    qieVar4.k = false;
                }
                qie qieVar5 = this.c;
                if (qieVar5.b.getRootAlpha() >= 255 && colorFilter == null) {
                    paint = null;
                } else {
                    if (qieVar5.l == null) {
                        Paint paint2 = new Paint();
                        qieVar5.l = paint2;
                        paint2.setFilterBitmap(true);
                    }
                    qieVar5.l.setAlpha(qieVar5.b.getRootAlpha());
                    qieVar5.l.setColorFilter(colorFilter);
                    paint = qieVar5.l;
                }
                canvas.drawBitmap(qieVar5.f, (Rect) null, rect, paint);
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
            return new rie(((Drawable) this.b).getConstantState());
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
        qie qieVar = this.c;
        qieVar.b = new pie();
        TypedArray d = bah.d(resources, theme, attributeSet, ig0.b);
        qie qieVar2 = this.c;
        pie pieVar = qieVar2.b;
        if (!bah.c(xmlPullParser, "tintMode")) {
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
        qieVar2.d = mode;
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
                    ThreadLocal threadLocal = fr2.a;
                    try {
                        colorStateList = fr2.a(resources2, resources2.getXml(resourceId), theme);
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
            qieVar2.c = colorStateList2;
        }
        boolean z = qieVar2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = d.getBoolean(5, z);
        }
        qieVar2.e = z;
        float f = pieVar.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = d.getFloat(7, f);
        }
        pieVar.j = f;
        float f2 = pieVar.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = d.getFloat(8, f2);
        }
        pieVar.k = f2;
        if (pieVar.j > 0.0f) {
            if (f2 > 0.0f) {
                pieVar.h = d.getDimension(3, pieVar.h);
                float dimension = d.getDimension(2, pieVar.i);
                pieVar.i = dimension;
                if (pieVar.h > 0.0f) {
                    if (dimension > 0.0f) {
                        float alpha = pieVar.getAlpha();
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
                            alpha = d.getFloat(4, alpha);
                        }
                        pieVar.setAlpha(alpha);
                        String string = d.getString(0);
                        if (string != null) {
                            pieVar.m = string;
                            pieVar.o.put(string, pieVar);
                        }
                        d.recycle();
                        qieVar.a = getChangingConfigurations();
                        qieVar.k = true;
                        qie qieVar3 = this.c;
                        pie pieVar2 = qieVar3.b;
                        ArrayDeque arrayDeque = new ArrayDeque();
                        mie mieVar = pieVar2.g;
                        pu puVar = pieVar2.o;
                        arrayDeque.push(mieVar);
                        int eventType = xmlPullParser.getEventType();
                        int depth = xmlPullParser.getDepth() + 1;
                        boolean z2 = true;
                        while (eventType != i7 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
                            if (eventType == 2) {
                                String name = xmlPullParser.getName();
                                mie mieVar2 = (mie) arrayDeque.peek();
                                i2 = depth;
                                if ("path".equals(name)) {
                                    ?? oieVar = new oie();
                                    oieVar.e = 0.0f;
                                    oieVar.g = 1.0f;
                                    oieVar.h = 1.0f;
                                    oieVar.i = 0.0f;
                                    oieVar.j = 1.0f;
                                    oieVar.k = 0.0f;
                                    Paint.Cap cap2 = Paint.Cap.BUTT;
                                    oieVar.l = cap2;
                                    Paint.Join join2 = Paint.Join.MITER;
                                    oieVar.m = join2;
                                    oieVar.n = 4.0f;
                                    TypedArray d2 = bah.d(resources, theme, attributeSet, ig0.d);
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                        String string2 = d2.getString(0);
                                        if (string2 != null) {
                                            oieVar.b = string2;
                                        }
                                        String string3 = d2.getString(2);
                                        if (string3 != null) {
                                            oieVar.a = m3h.c(string3);
                                        }
                                        oieVar.f = bah.a(d2, xmlPullParser, theme, "fillColor", 1);
                                        float f3 = oieVar.h;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                                            f3 = d2.getFloat(12, f3);
                                        }
                                        oieVar.h = f3;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null) {
                                            i5 = d2.getInt(8, -1);
                                        } else {
                                            i5 = -1;
                                        }
                                        Paint.Cap cap3 = oieVar.l;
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
                                        oieVar.l = cap;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null) {
                                            i6 = d2.getInt(9, -1);
                                        } else {
                                            i6 = -1;
                                        }
                                        Paint.Join join3 = oieVar.m;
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
                                        oieVar.m = join;
                                        float f4 = oieVar.n;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                                            f4 = d2.getFloat(10, f4);
                                        }
                                        oieVar.n = f4;
                                        oieVar.d = bah.a(d2, xmlPullParser, theme, "strokeColor", 3);
                                        float f5 = oieVar.g;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                                            f5 = d2.getFloat(11, f5);
                                        }
                                        oieVar.g = f5;
                                        float f6 = oieVar.e;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                                            f6 = d2.getFloat(4, f6);
                                        }
                                        oieVar.e = f6;
                                        float f7 = oieVar.j;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                                            f7 = d2.getFloat(6, f7);
                                        }
                                        oieVar.j = f7;
                                        float f8 = oieVar.k;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                                            f8 = d2.getFloat(7, f8);
                                        }
                                        oieVar.k = f8;
                                        float f9 = oieVar.i;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                                            f9 = d2.getFloat(5, f9);
                                        }
                                        oieVar.i = f9;
                                        int i9 = oieVar.c;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                                            i9 = d2.getInt(13, i9);
                                        }
                                        oieVar.c = i9;
                                    }
                                    d2.recycle();
                                    mieVar2.b.add(oieVar);
                                    if (oieVar.getPathName() != null) {
                                        puVar.put(oieVar.getPathName(), oieVar);
                                    }
                                    qieVar3.a = qieVar3.a;
                                    z2 = false;
                                } else if ("clip-path".equals(name)) {
                                    oie oieVar2 = new oie();
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                        TypedArray d3 = bah.d(resources, theme, attributeSet, ig0.e);
                                        String string4 = d3.getString(0);
                                        if (string4 != null) {
                                            oieVar2.b = string4;
                                        }
                                        String string5 = d3.getString(1);
                                        if (string5 != null) {
                                            oieVar2.a = m3h.c(string5);
                                        }
                                        if (!bah.c(xmlPullParser, "fillType")) {
                                            i4 = 0;
                                        } else {
                                            i4 = d3.getInt(2, 0);
                                        }
                                        oieVar2.c = i4;
                                        d3.recycle();
                                    }
                                    mieVar2.b.add(oieVar2);
                                    if (oieVar2.getPathName() != null) {
                                        puVar.put(oieVar2.getPathName(), oieVar2);
                                    }
                                    qieVar3.a = qieVar3.a;
                                } else if ("group".equals(name)) {
                                    mie mieVar3 = new mie();
                                    TypedArray d4 = bah.d(resources, theme, attributeSet, ig0.c);
                                    float f10 = mieVar3.c;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "rotation") != null) {
                                        f10 = d4.getFloat(5, f10);
                                    }
                                    mieVar3.c = f10;
                                    mieVar3.d = d4.getFloat(1, mieVar3.d);
                                    mieVar3.e = d4.getFloat(2, mieVar3.e);
                                    float f11 = mieVar3.f;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                                        f11 = d4.getFloat(3, f11);
                                    }
                                    mieVar3.f = f11;
                                    float f12 = mieVar3.g;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                                        f12 = d4.getFloat(4, f12);
                                    }
                                    mieVar3.g = f12;
                                    float f13 = mieVar3.h;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                                        f13 = d4.getFloat(6, f13);
                                    }
                                    mieVar3.h = f13;
                                    float f14 = mieVar3.i;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                                        f14 = d4.getFloat(7, f14);
                                    }
                                    mieVar3.i = f14;
                                    String string6 = d4.getString(0);
                                    if (string6 != null) {
                                        mieVar3.k = string6;
                                    }
                                    mieVar3.c();
                                    d4.recycle();
                                    mieVar2.b.add(mieVar3);
                                    arrayDeque.push(mieVar3);
                                    if (mieVar3.getGroupName() != null) {
                                        puVar.put(mieVar3.getGroupName(), mieVar3);
                                    }
                                    qieVar3.a = qieVar3.a;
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
                            this.d = d(qieVar.c, qieVar.d);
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
            qie qieVar = this.c;
            if (qieVar != null) {
                pie pieVar = qieVar.b;
                Boolean bool = pieVar.n;
                if (bool == null) {
                    bool = Boolean.valueOf(pieVar.g.a());
                    pieVar.n = bool;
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
            qie qieVar = this.c;
            ?? constantState = new Drawable.ConstantState();
            constantState.c = null;
            constantState.d = w;
            if (qieVar != null) {
                constantState.a = qieVar.a;
                pie pieVar = new pie(qieVar.b);
                constantState.b = pieVar;
                if (qieVar.b.e != null) {
                    pieVar.e = new Paint(qieVar.b.e);
                }
                if (qieVar.b.d != null) {
                    constantState.b.d = new Paint(qieVar.b.d);
                }
                constantState.c = qieVar.c;
                constantState.d = qieVar.d;
                constantState.e = qieVar.e;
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
        qie qieVar = this.c;
        ColorStateList colorStateList = qieVar.c;
        if (colorStateList != null && (mode = qieVar.d) != null) {
            this.d = d(colorStateList, mode);
            invalidateSelf();
            z = true;
        } else {
            z = false;
        }
        pie pieVar = qieVar.b;
        Boolean bool = pieVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(pieVar.g.a());
            pieVar.n = bool;
        }
        if (bool.booleanValue()) {
            boolean b = qieVar.b.g.b(iArr);
            qieVar.k |= b;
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
        qie qieVar = this.c;
        if (qieVar.c != colorStateList) {
            qieVar.c = colorStateList;
            this.d = d(colorStateList, qieVar.d);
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
        qie qieVar = this.c;
        if (qieVar.d != mode) {
            qieVar.d = mode;
            this.d = d(qieVar.c, mode);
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

    public sie(qie qieVar) {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        this.c = qieVar;
        this.d = d(qieVar.c, qieVar.d);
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
