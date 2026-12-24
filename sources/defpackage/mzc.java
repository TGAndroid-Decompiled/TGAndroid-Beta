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
public final class mzc extends ku2 {
    public static final PorterDuff.Mode w = PorterDuff.Mode.SRC_IN;
    public kzc c;
    public PorterDuffColorFilter d;
    public ColorFilter e;
    public boolean f;
    public boolean h;
    public final float[] n;
    public final Matrix r;
    public final Rect s;

    public mzc() {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        ?? constantState = new Drawable.ConstantState();
        constantState.c = null;
        constantState.d = w;
        constantState.b = new jzc();
        this.c = constantState;
    }

    public static mzc c(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            mzc mzcVar = new mzc();
            ThreadLocal threadLocal = kv9.a;
            mzcVar.b = resources.getDrawable(i, theme);
            new lzc(((Drawable) mzcVar.b).getConstantState());
            return mzcVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    mzc mzcVar2 = new mzc();
                    mzcVar2.inflate(resources, xml, asAttributeSet, theme);
                    return mzcVar2;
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
                kzc kzcVar = this.c;
                Bitmap bitmap = kzcVar.f;
                if (bitmap == null || min != bitmap.getWidth() || min2 != kzcVar.f.getHeight()) {
                    kzcVar.f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
                    kzcVar.k = true;
                }
                boolean z = this.h;
                kzc kzcVar2 = this.c;
                if (!z) {
                    kzcVar2.f.eraseColor(0);
                    Canvas canvas2 = new Canvas(kzcVar2.f);
                    jzc jzcVar = kzcVar2.b;
                    jzcVar.a(jzcVar.g, jzc.p, canvas2, min, min2);
                } else if (kzcVar2.k || kzcVar2.g != kzcVar2.c || kzcVar2.h != kzcVar2.d || kzcVar2.j != kzcVar2.e || kzcVar2.i != kzcVar2.b.getRootAlpha()) {
                    kzc kzcVar3 = this.c;
                    kzcVar3.f.eraseColor(0);
                    Canvas canvas3 = new Canvas(kzcVar3.f);
                    jzc jzcVar2 = kzcVar3.b;
                    jzcVar2.a(jzcVar2.g, jzc.p, canvas3, min, min2);
                    kzc kzcVar4 = this.c;
                    kzcVar4.g = kzcVar4.c;
                    kzcVar4.h = kzcVar4.d;
                    kzcVar4.i = kzcVar4.b.getRootAlpha();
                    kzcVar4.j = kzcVar4.e;
                    kzcVar4.k = false;
                }
                kzc kzcVar5 = this.c;
                if (kzcVar5.b.getRootAlpha() >= 255 && colorFilter == null) {
                    paint = null;
                } else {
                    if (kzcVar5.l == null) {
                        Paint paint2 = new Paint();
                        kzcVar5.l = paint2;
                        paint2.setFilterBitmap(true);
                    }
                    kzcVar5.l.setAlpha(kzcVar5.b.getRootAlpha());
                    kzcVar5.l.setColorFilter(colorFilter);
                    paint = kzcVar5.l;
                }
                canvas.drawBitmap(kzcVar5.f, (Rect) null, rect, paint);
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
            return new lzc(((Drawable) this.b).getConstantState());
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
        kzc kzcVar = this.c;
        kzcVar.b = new jzc();
        TypedArray d = pqf.d(resources, theme, attributeSet, lg0.b);
        kzc kzcVar2 = this.c;
        jzc jzcVar = kzcVar2.b;
        if (!pqf.c(xmlPullParser, "tintMode")) {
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
        kzcVar2.d = mode;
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
                    ThreadLocal threadLocal = nr2.a;
                    try {
                        colorStateList = nr2.a(resources2, resources2.getXml(resourceId), theme);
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
            kzcVar2.c = colorStateList2;
        }
        boolean z = kzcVar2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = d.getBoolean(5, z);
        }
        kzcVar2.e = z;
        float f = jzcVar.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = d.getFloat(7, f);
        }
        jzcVar.j = f;
        float f2 = jzcVar.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = d.getFloat(8, f2);
        }
        jzcVar.k = f2;
        if (jzcVar.j > 0.0f) {
            if (f2 > 0.0f) {
                jzcVar.h = d.getDimension(3, jzcVar.h);
                float dimension = d.getDimension(2, jzcVar.i);
                jzcVar.i = dimension;
                if (jzcVar.h > 0.0f) {
                    if (dimension > 0.0f) {
                        float alpha = jzcVar.getAlpha();
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
                            alpha = d.getFloat(4, alpha);
                        }
                        jzcVar.setAlpha(alpha);
                        String string = d.getString(0);
                        if (string != null) {
                            jzcVar.m = string;
                            jzcVar.o.put(string, jzcVar);
                        }
                        d.recycle();
                        kzcVar.a = getChangingConfigurations();
                        kzcVar.k = true;
                        kzc kzcVar3 = this.c;
                        jzc jzcVar2 = kzcVar3.b;
                        ArrayDeque arrayDeque = new ArrayDeque();
                        gzc gzcVar = jzcVar2.g;
                        ru ruVar = jzcVar2.o;
                        arrayDeque.push(gzcVar);
                        int eventType = xmlPullParser.getEventType();
                        int depth = xmlPullParser.getDepth() + 1;
                        boolean z2 = true;
                        while (eventType != i7 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
                            if (eventType == 2) {
                                String name = xmlPullParser.getName();
                                gzc gzcVar2 = (gzc) arrayDeque.peek();
                                i2 = depth;
                                if ("path".equals(name)) {
                                    ?? izcVar = new izc();
                                    izcVar.e = 0.0f;
                                    izcVar.g = 1.0f;
                                    izcVar.h = 1.0f;
                                    izcVar.i = 0.0f;
                                    izcVar.j = 1.0f;
                                    izcVar.k = 0.0f;
                                    Paint.Cap cap2 = Paint.Cap.BUTT;
                                    izcVar.l = cap2;
                                    Paint.Join join2 = Paint.Join.MITER;
                                    izcVar.m = join2;
                                    izcVar.n = 4.0f;
                                    TypedArray d2 = pqf.d(resources, theme, attributeSet, lg0.d);
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                        String string2 = d2.getString(0);
                                        if (string2 != null) {
                                            izcVar.b = string2;
                                        }
                                        String string3 = d2.getString(2);
                                        if (string3 != null) {
                                            izcVar.a = dkf.c(string3);
                                        }
                                        izcVar.f = pqf.a(d2, xmlPullParser, theme, "fillColor", 1);
                                        float f3 = izcVar.h;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                                            f3 = d2.getFloat(12, f3);
                                        }
                                        izcVar.h = f3;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null) {
                                            i5 = d2.getInt(8, -1);
                                        } else {
                                            i5 = -1;
                                        }
                                        Paint.Cap cap3 = izcVar.l;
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
                                        izcVar.l = cap;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null) {
                                            i6 = d2.getInt(9, -1);
                                        } else {
                                            i6 = -1;
                                        }
                                        Paint.Join join3 = izcVar.m;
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
                                        izcVar.m = join;
                                        float f4 = izcVar.n;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                                            f4 = d2.getFloat(10, f4);
                                        }
                                        izcVar.n = f4;
                                        izcVar.d = pqf.a(d2, xmlPullParser, theme, "strokeColor", 3);
                                        float f5 = izcVar.g;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                                            f5 = d2.getFloat(11, f5);
                                        }
                                        izcVar.g = f5;
                                        float f6 = izcVar.e;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                                            f6 = d2.getFloat(4, f6);
                                        }
                                        izcVar.e = f6;
                                        float f7 = izcVar.j;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                                            f7 = d2.getFloat(6, f7);
                                        }
                                        izcVar.j = f7;
                                        float f8 = izcVar.k;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                                            f8 = d2.getFloat(7, f8);
                                        }
                                        izcVar.k = f8;
                                        float f9 = izcVar.i;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                                            f9 = d2.getFloat(5, f9);
                                        }
                                        izcVar.i = f9;
                                        int i9 = izcVar.c;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                                            i9 = d2.getInt(13, i9);
                                        }
                                        izcVar.c = i9;
                                    }
                                    d2.recycle();
                                    gzcVar2.b.add(izcVar);
                                    if (izcVar.getPathName() != null) {
                                        ruVar.put(izcVar.getPathName(), izcVar);
                                    }
                                    kzcVar3.a = kzcVar3.a;
                                    z2 = false;
                                } else if ("clip-path".equals(name)) {
                                    izc izcVar2 = new izc();
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                        TypedArray d3 = pqf.d(resources, theme, attributeSet, lg0.e);
                                        String string4 = d3.getString(0);
                                        if (string4 != null) {
                                            izcVar2.b = string4;
                                        }
                                        String string5 = d3.getString(1);
                                        if (string5 != null) {
                                            izcVar2.a = dkf.c(string5);
                                        }
                                        if (!pqf.c(xmlPullParser, "fillType")) {
                                            i4 = 0;
                                        } else {
                                            i4 = d3.getInt(2, 0);
                                        }
                                        izcVar2.c = i4;
                                        d3.recycle();
                                    }
                                    gzcVar2.b.add(izcVar2);
                                    if (izcVar2.getPathName() != null) {
                                        ruVar.put(izcVar2.getPathName(), izcVar2);
                                    }
                                    kzcVar3.a = kzcVar3.a;
                                } else if ("group".equals(name)) {
                                    gzc gzcVar3 = new gzc();
                                    TypedArray d4 = pqf.d(resources, theme, attributeSet, lg0.c);
                                    float f10 = gzcVar3.c;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "rotation") != null) {
                                        f10 = d4.getFloat(5, f10);
                                    }
                                    gzcVar3.c = f10;
                                    gzcVar3.d = d4.getFloat(1, gzcVar3.d);
                                    gzcVar3.e = d4.getFloat(2, gzcVar3.e);
                                    float f11 = gzcVar3.f;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                                        f11 = d4.getFloat(3, f11);
                                    }
                                    gzcVar3.f = f11;
                                    float f12 = gzcVar3.g;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                                        f12 = d4.getFloat(4, f12);
                                    }
                                    gzcVar3.g = f12;
                                    float f13 = gzcVar3.h;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                                        f13 = d4.getFloat(6, f13);
                                    }
                                    gzcVar3.h = f13;
                                    float f14 = gzcVar3.i;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                                        f14 = d4.getFloat(7, f14);
                                    }
                                    gzcVar3.i = f14;
                                    String string6 = d4.getString(0);
                                    if (string6 != null) {
                                        gzcVar3.k = string6;
                                    }
                                    gzcVar3.c();
                                    d4.recycle();
                                    gzcVar2.b.add(gzcVar3);
                                    arrayDeque.push(gzcVar3);
                                    if (gzcVar3.getGroupName() != null) {
                                        ruVar.put(gzcVar3.getGroupName(), gzcVar3);
                                    }
                                    kzcVar3.a = kzcVar3.a;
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
                            this.d = d(kzcVar.c, kzcVar.d);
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
            kzc kzcVar = this.c;
            if (kzcVar != null) {
                jzc jzcVar = kzcVar.b;
                Boolean bool = jzcVar.n;
                if (bool == null) {
                    bool = Boolean.valueOf(jzcVar.g.a());
                    jzcVar.n = bool;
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
            kzc kzcVar = this.c;
            ?? constantState = new Drawable.ConstantState();
            constantState.c = null;
            constantState.d = w;
            if (kzcVar != null) {
                constantState.a = kzcVar.a;
                jzc jzcVar = new jzc(kzcVar.b);
                constantState.b = jzcVar;
                if (kzcVar.b.e != null) {
                    jzcVar.e = new Paint(kzcVar.b.e);
                }
                if (kzcVar.b.d != null) {
                    constantState.b.d = new Paint(kzcVar.b.d);
                }
                constantState.c = kzcVar.c;
                constantState.d = kzcVar.d;
                constantState.e = kzcVar.e;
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
        kzc kzcVar = this.c;
        ColorStateList colorStateList = kzcVar.c;
        if (colorStateList != null && (mode = kzcVar.d) != null) {
            this.d = d(colorStateList, mode);
            invalidateSelf();
            z = true;
        } else {
            z = false;
        }
        jzc jzcVar = kzcVar.b;
        Boolean bool = jzcVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(jzcVar.g.a());
            jzcVar.n = bool;
        }
        if (bool.booleanValue()) {
            boolean b = kzcVar.b.g.b(iArr);
            kzcVar.k |= b;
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
        kzc kzcVar = this.c;
        if (kzcVar.c != colorStateList) {
            kzcVar.c = colorStateList;
            this.d = d(colorStateList, kzcVar.d);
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
        kzc kzcVar = this.c;
        if (kzcVar.d != mode) {
            kzcVar.d = mode;
            this.d = d(kzcVar.c, mode);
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

    public mzc(kzc kzcVar) {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        this.c = kzcVar;
        this.d = d(kzcVar.c, kzcVar.d);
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
