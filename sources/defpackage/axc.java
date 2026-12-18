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
public final class axc extends ht2 {
    public static final PorterDuff.Mode w = PorterDuff.Mode.SRC_IN;
    public ywc c;
    public PorterDuffColorFilter d;
    public ColorFilter e;
    public boolean f;
    public boolean h;
    public final float[] n;
    public final Matrix r;
    public final Rect s;

    public axc() {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        ?? constantState = new Drawable.ConstantState();
        constantState.c = null;
        constantState.d = w;
        constantState.b = new xwc();
        this.c = constantState;
    }

    public static axc c(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            axc axcVar = new axc();
            ThreadLocal threadLocal = tt9.a;
            axcVar.b = resources.getDrawable(i, theme);
            new zwc(((Drawable) axcVar.b).getConstantState());
            return axcVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    axc axcVar2 = new axc();
                    axcVar2.inflate(resources, xml, asAttributeSet, theme);
                    return axcVar2;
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
                ywc ywcVar = this.c;
                Bitmap bitmap = ywcVar.f;
                if (bitmap == null || min != bitmap.getWidth() || min2 != ywcVar.f.getHeight()) {
                    ywcVar.f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
                    ywcVar.k = true;
                }
                boolean z = this.h;
                ywc ywcVar2 = this.c;
                if (!z) {
                    ywcVar2.f.eraseColor(0);
                    Canvas canvas2 = new Canvas(ywcVar2.f);
                    xwc xwcVar = ywcVar2.b;
                    xwcVar.a(xwcVar.g, xwc.p, canvas2, min, min2);
                } else if (ywcVar2.k || ywcVar2.g != ywcVar2.c || ywcVar2.h != ywcVar2.d || ywcVar2.j != ywcVar2.e || ywcVar2.i != ywcVar2.b.getRootAlpha()) {
                    ywc ywcVar3 = this.c;
                    ywcVar3.f.eraseColor(0);
                    Canvas canvas3 = new Canvas(ywcVar3.f);
                    xwc xwcVar2 = ywcVar3.b;
                    xwcVar2.a(xwcVar2.g, xwc.p, canvas3, min, min2);
                    ywc ywcVar4 = this.c;
                    ywcVar4.g = ywcVar4.c;
                    ywcVar4.h = ywcVar4.d;
                    ywcVar4.i = ywcVar4.b.getRootAlpha();
                    ywcVar4.j = ywcVar4.e;
                    ywcVar4.k = false;
                }
                ywc ywcVar5 = this.c;
                if (ywcVar5.b.getRootAlpha() >= 255 && colorFilter == null) {
                    paint = null;
                } else {
                    if (ywcVar5.l == null) {
                        Paint paint2 = new Paint();
                        ywcVar5.l = paint2;
                        paint2.setFilterBitmap(true);
                    }
                    ywcVar5.l.setAlpha(ywcVar5.b.getRootAlpha());
                    ywcVar5.l.setColorFilter(colorFilter);
                    paint = ywcVar5.l;
                }
                canvas.drawBitmap(ywcVar5.f, (Rect) null, rect, paint);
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
            return new zwc(((Drawable) this.b).getConstantState());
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
        ywc ywcVar = this.c;
        ywcVar.b = new xwc();
        TypedArray d = cof.d(resources, theme, attributeSet, lf0.b);
        ywc ywcVar2 = this.c;
        xwc xwcVar = ywcVar2.b;
        if (!cof.c(xmlPullParser, "tintMode")) {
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
        ywcVar2.d = mode;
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
                    ThreadLocal threadLocal = kq2.a;
                    try {
                        colorStateList = kq2.a(resources2, resources2.getXml(resourceId), theme);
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
            ywcVar2.c = colorStateList2;
        }
        boolean z = ywcVar2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = d.getBoolean(5, z);
        }
        ywcVar2.e = z;
        float f = xwcVar.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = d.getFloat(7, f);
        }
        xwcVar.j = f;
        float f2 = xwcVar.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = d.getFloat(8, f2);
        }
        xwcVar.k = f2;
        if (xwcVar.j > 0.0f) {
            if (f2 > 0.0f) {
                xwcVar.h = d.getDimension(3, xwcVar.h);
                float dimension = d.getDimension(2, xwcVar.i);
                xwcVar.i = dimension;
                if (xwcVar.h > 0.0f) {
                    if (dimension > 0.0f) {
                        float alpha = xwcVar.getAlpha();
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
                            alpha = d.getFloat(4, alpha);
                        }
                        xwcVar.setAlpha(alpha);
                        String string = d.getString(0);
                        if (string != null) {
                            xwcVar.m = string;
                            xwcVar.o.put(string, xwcVar);
                        }
                        d.recycle();
                        ywcVar.a = getChangingConfigurations();
                        ywcVar.k = true;
                        ywc ywcVar3 = this.c;
                        xwc xwcVar2 = ywcVar3.b;
                        ArrayDeque arrayDeque = new ArrayDeque();
                        uwc uwcVar = xwcVar2.g;
                        rt rtVar = xwcVar2.o;
                        arrayDeque.push(uwcVar);
                        int eventType = xmlPullParser.getEventType();
                        int depth = xmlPullParser.getDepth() + 1;
                        boolean z2 = true;
                        while (eventType != i7 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
                            if (eventType == 2) {
                                String name = xmlPullParser.getName();
                                uwc uwcVar2 = (uwc) arrayDeque.peek();
                                i2 = depth;
                                if ("path".equals(name)) {
                                    ?? wwcVar = new wwc();
                                    wwcVar.e = 0.0f;
                                    wwcVar.g = 1.0f;
                                    wwcVar.h = 1.0f;
                                    wwcVar.i = 0.0f;
                                    wwcVar.j = 1.0f;
                                    wwcVar.k = 0.0f;
                                    Paint.Cap cap2 = Paint.Cap.BUTT;
                                    wwcVar.l = cap2;
                                    Paint.Join join2 = Paint.Join.MITER;
                                    wwcVar.m = join2;
                                    wwcVar.n = 4.0f;
                                    TypedArray d2 = cof.d(resources, theme, attributeSet, lf0.d);
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                        String string2 = d2.getString(0);
                                        if (string2 != null) {
                                            wwcVar.b = string2;
                                        }
                                        String string3 = d2.getString(2);
                                        if (string3 != null) {
                                            wwcVar.a = qhf.c(string3);
                                        }
                                        wwcVar.f = cof.a(d2, xmlPullParser, theme, "fillColor", 1);
                                        float f3 = wwcVar.h;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                                            f3 = d2.getFloat(12, f3);
                                        }
                                        wwcVar.h = f3;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null) {
                                            i5 = d2.getInt(8, -1);
                                        } else {
                                            i5 = -1;
                                        }
                                        Paint.Cap cap3 = wwcVar.l;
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
                                        wwcVar.l = cap;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null) {
                                            i6 = d2.getInt(9, -1);
                                        } else {
                                            i6 = -1;
                                        }
                                        Paint.Join join3 = wwcVar.m;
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
                                        wwcVar.m = join;
                                        float f4 = wwcVar.n;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                                            f4 = d2.getFloat(10, f4);
                                        }
                                        wwcVar.n = f4;
                                        wwcVar.d = cof.a(d2, xmlPullParser, theme, "strokeColor", 3);
                                        float f5 = wwcVar.g;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                                            f5 = d2.getFloat(11, f5);
                                        }
                                        wwcVar.g = f5;
                                        float f6 = wwcVar.e;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                                            f6 = d2.getFloat(4, f6);
                                        }
                                        wwcVar.e = f6;
                                        float f7 = wwcVar.j;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                                            f7 = d2.getFloat(6, f7);
                                        }
                                        wwcVar.j = f7;
                                        float f8 = wwcVar.k;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                                            f8 = d2.getFloat(7, f8);
                                        }
                                        wwcVar.k = f8;
                                        float f9 = wwcVar.i;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                                            f9 = d2.getFloat(5, f9);
                                        }
                                        wwcVar.i = f9;
                                        int i9 = wwcVar.c;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                                            i9 = d2.getInt(13, i9);
                                        }
                                        wwcVar.c = i9;
                                    }
                                    d2.recycle();
                                    uwcVar2.b.add(wwcVar);
                                    if (wwcVar.getPathName() != null) {
                                        rtVar.put(wwcVar.getPathName(), wwcVar);
                                    }
                                    ywcVar3.a = ywcVar3.a;
                                    z2 = false;
                                } else if ("clip-path".equals(name)) {
                                    wwc wwcVar2 = new wwc();
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                        TypedArray d3 = cof.d(resources, theme, attributeSet, lf0.e);
                                        String string4 = d3.getString(0);
                                        if (string4 != null) {
                                            wwcVar2.b = string4;
                                        }
                                        String string5 = d3.getString(1);
                                        if (string5 != null) {
                                            wwcVar2.a = qhf.c(string5);
                                        }
                                        if (!cof.c(xmlPullParser, "fillType")) {
                                            i4 = 0;
                                        } else {
                                            i4 = d3.getInt(2, 0);
                                        }
                                        wwcVar2.c = i4;
                                        d3.recycle();
                                    }
                                    uwcVar2.b.add(wwcVar2);
                                    if (wwcVar2.getPathName() != null) {
                                        rtVar.put(wwcVar2.getPathName(), wwcVar2);
                                    }
                                    ywcVar3.a = ywcVar3.a;
                                } else if ("group".equals(name)) {
                                    uwc uwcVar3 = new uwc();
                                    TypedArray d4 = cof.d(resources, theme, attributeSet, lf0.c);
                                    float f10 = uwcVar3.c;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "rotation") != null) {
                                        f10 = d4.getFloat(5, f10);
                                    }
                                    uwcVar3.c = f10;
                                    uwcVar3.d = d4.getFloat(1, uwcVar3.d);
                                    uwcVar3.e = d4.getFloat(2, uwcVar3.e);
                                    float f11 = uwcVar3.f;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                                        f11 = d4.getFloat(3, f11);
                                    }
                                    uwcVar3.f = f11;
                                    float f12 = uwcVar3.g;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                                        f12 = d4.getFloat(4, f12);
                                    }
                                    uwcVar3.g = f12;
                                    float f13 = uwcVar3.h;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                                        f13 = d4.getFloat(6, f13);
                                    }
                                    uwcVar3.h = f13;
                                    float f14 = uwcVar3.i;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                                        f14 = d4.getFloat(7, f14);
                                    }
                                    uwcVar3.i = f14;
                                    String string6 = d4.getString(0);
                                    if (string6 != null) {
                                        uwcVar3.k = string6;
                                    }
                                    uwcVar3.c();
                                    d4.recycle();
                                    uwcVar2.b.add(uwcVar3);
                                    arrayDeque.push(uwcVar3);
                                    if (uwcVar3.getGroupName() != null) {
                                        rtVar.put(uwcVar3.getGroupName(), uwcVar3);
                                    }
                                    ywcVar3.a = ywcVar3.a;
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
                            this.d = d(ywcVar.c, ywcVar.d);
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
            ywc ywcVar = this.c;
            if (ywcVar != null) {
                xwc xwcVar = ywcVar.b;
                Boolean bool = xwcVar.n;
                if (bool == null) {
                    bool = Boolean.valueOf(xwcVar.g.a());
                    xwcVar.n = bool;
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
            ywc ywcVar = this.c;
            ?? constantState = new Drawable.ConstantState();
            constantState.c = null;
            constantState.d = w;
            if (ywcVar != null) {
                constantState.a = ywcVar.a;
                xwc xwcVar = new xwc(ywcVar.b);
                constantState.b = xwcVar;
                if (ywcVar.b.e != null) {
                    xwcVar.e = new Paint(ywcVar.b.e);
                }
                if (ywcVar.b.d != null) {
                    constantState.b.d = new Paint(ywcVar.b.d);
                }
                constantState.c = ywcVar.c;
                constantState.d = ywcVar.d;
                constantState.e = ywcVar.e;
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
        ywc ywcVar = this.c;
        ColorStateList colorStateList = ywcVar.c;
        if (colorStateList != null && (mode = ywcVar.d) != null) {
            this.d = d(colorStateList, mode);
            invalidateSelf();
            z = true;
        } else {
            z = false;
        }
        xwc xwcVar = ywcVar.b;
        Boolean bool = xwcVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(xwcVar.g.a());
            xwcVar.n = bool;
        }
        if (bool.booleanValue()) {
            boolean b = ywcVar.b.g.b(iArr);
            ywcVar.k |= b;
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
        ywc ywcVar = this.c;
        if (ywcVar.c != colorStateList) {
            ywcVar.c = colorStateList;
            this.d = d(colorStateList, ywcVar.d);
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
        ywc ywcVar = this.c;
        if (ywcVar.d != mode) {
            ywcVar.d = mode;
            this.d = d(ywcVar.c, mode);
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

    public axc(ywc ywcVar) {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        this.c = ywcVar;
        this.d = d(ywcVar.c, ywcVar.d);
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
