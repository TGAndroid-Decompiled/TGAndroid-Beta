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
public final class f9f extends nr2 {
    public static final PorterDuff.Mode w = PorterDuff.Mode.SRC_IN;
    public d9f c;
    public PorterDuffColorFilter d;
    public ColorFilter e;
    public boolean f;
    public boolean h;
    public final float[] n;
    public final Matrix r;
    public final Rect s;

    public f9f() {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        ?? constantState = new Drawable.ConstantState();
        constantState.c = null;
        constantState.d = w;
        constantState.b = new c9f();
        this.c = constantState;
    }

    public static f9f c(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            f9f f9fVar = new f9f();
            ThreadLocal threadLocal = zl9.a;
            f9fVar.b = resources.getDrawable(i, theme);
            new e9f(((Drawable) f9fVar.b).getConstantState());
            return f9fVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    f9f f9fVar2 = new f9f();
                    f9fVar2.inflate(resources, xml, asAttributeSet, theme);
                    return f9fVar2;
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
                d9f d9fVar = this.c;
                Bitmap bitmap = d9fVar.f;
                if (bitmap == null || min != bitmap.getWidth() || min2 != d9fVar.f.getHeight()) {
                    d9fVar.f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
                    d9fVar.k = true;
                }
                boolean z = this.h;
                d9f d9fVar2 = this.c;
                if (!z) {
                    d9fVar2.f.eraseColor(0);
                    Canvas canvas2 = new Canvas(d9fVar2.f);
                    c9f c9fVar = d9fVar2.b;
                    c9fVar.a(c9fVar.g, c9f.p, canvas2, min, min2);
                } else if (d9fVar2.k || d9fVar2.g != d9fVar2.c || d9fVar2.h != d9fVar2.d || d9fVar2.j != d9fVar2.e || d9fVar2.i != d9fVar2.b.getRootAlpha()) {
                    d9f d9fVar3 = this.c;
                    d9fVar3.f.eraseColor(0);
                    Canvas canvas3 = new Canvas(d9fVar3.f);
                    c9f c9fVar2 = d9fVar3.b;
                    c9fVar2.a(c9fVar2.g, c9f.p, canvas3, min, min2);
                    d9f d9fVar4 = this.c;
                    d9fVar4.g = d9fVar4.c;
                    d9fVar4.h = d9fVar4.d;
                    d9fVar4.i = d9fVar4.b.getRootAlpha();
                    d9fVar4.j = d9fVar4.e;
                    d9fVar4.k = false;
                }
                d9f d9fVar5 = this.c;
                if (d9fVar5.b.getRootAlpha() >= 255 && colorFilter == null) {
                    paint = null;
                } else {
                    if (d9fVar5.l == null) {
                        Paint paint2 = new Paint();
                        d9fVar5.l = paint2;
                        paint2.setFilterBitmap(true);
                    }
                    d9fVar5.l.setAlpha(d9fVar5.b.getRootAlpha());
                    d9fVar5.l.setColorFilter(colorFilter);
                    paint = d9fVar5.l;
                }
                canvas.drawBitmap(d9fVar5.f, (Rect) null, rect, paint);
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
            return new e9f(((Drawable) this.b).getConstantState());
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
        d9f d9fVar = this.c;
        d9fVar.b = new c9f();
        TypedArray d = a1i.d(resources, theme, attributeSet, pf0.b);
        d9f d9fVar2 = this.c;
        c9f c9fVar = d9fVar2.b;
        if (!a1i.c(xmlPullParser, "tintMode")) {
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
        d9fVar2.d = mode;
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
                    ThreadLocal threadLocal = qo2.a;
                    try {
                        colorStateList = qo2.a(resources2, resources2.getXml(resourceId), theme);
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
            d9fVar2.c = colorStateList2;
        }
        boolean z = d9fVar2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = d.getBoolean(5, z);
        }
        d9fVar2.e = z;
        float f = c9fVar.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = d.getFloat(7, f);
        }
        c9fVar.j = f;
        float f2 = c9fVar.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = d.getFloat(8, f2);
        }
        c9fVar.k = f2;
        if (c9fVar.j > 0.0f) {
            if (f2 > 0.0f) {
                c9fVar.h = d.getDimension(3, c9fVar.h);
                float dimension = d.getDimension(2, c9fVar.i);
                c9fVar.i = dimension;
                if (c9fVar.h > 0.0f) {
                    if (dimension > 0.0f) {
                        float alpha = c9fVar.getAlpha();
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
                            alpha = d.getFloat(4, alpha);
                        }
                        c9fVar.setAlpha(alpha);
                        String string = d.getString(0);
                        if (string != null) {
                            c9fVar.m = string;
                            c9fVar.o.put(string, c9fVar);
                        }
                        d.recycle();
                        d9fVar.a = getChangingConfigurations();
                        d9fVar.k = true;
                        d9f d9fVar3 = this.c;
                        c9f c9fVar2 = d9fVar3.b;
                        ArrayDeque arrayDeque = new ArrayDeque();
                        z8f z8fVar = c9fVar2.g;
                        bu buVar = c9fVar2.o;
                        arrayDeque.push(z8fVar);
                        int eventType = xmlPullParser.getEventType();
                        int depth = xmlPullParser.getDepth() + 1;
                        boolean z2 = true;
                        while (eventType != i7 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
                            if (eventType == 2) {
                                String name = xmlPullParser.getName();
                                z8f z8fVar2 = (z8f) arrayDeque.peek();
                                i2 = depth;
                                if ("path".equals(name)) {
                                    ?? b9fVar = new b9f();
                                    b9fVar.e = 0.0f;
                                    b9fVar.g = 1.0f;
                                    b9fVar.h = 1.0f;
                                    b9fVar.i = 0.0f;
                                    b9fVar.j = 1.0f;
                                    b9fVar.k = 0.0f;
                                    Paint.Cap cap2 = Paint.Cap.BUTT;
                                    b9fVar.l = cap2;
                                    Paint.Join join2 = Paint.Join.MITER;
                                    b9fVar.m = join2;
                                    b9fVar.n = 4.0f;
                                    TypedArray d2 = a1i.d(resources, theme, attributeSet, pf0.d);
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                        String string2 = d2.getString(0);
                                        if (string2 != null) {
                                            b9fVar.b = string2;
                                        }
                                        String string3 = d2.getString(2);
                                        if (string3 != null) {
                                            b9fVar.a = luh.c(string3);
                                        }
                                        b9fVar.f = a1i.a(d2, xmlPullParser, theme, "fillColor", 1);
                                        float f3 = b9fVar.h;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                                            f3 = d2.getFloat(12, f3);
                                        }
                                        b9fVar.h = f3;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null) {
                                            i5 = d2.getInt(8, -1);
                                        } else {
                                            i5 = -1;
                                        }
                                        Paint.Cap cap3 = b9fVar.l;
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
                                        b9fVar.l = cap;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null) {
                                            i6 = d2.getInt(9, -1);
                                        } else {
                                            i6 = -1;
                                        }
                                        Paint.Join join3 = b9fVar.m;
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
                                        b9fVar.m = join;
                                        float f4 = b9fVar.n;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                                            f4 = d2.getFloat(10, f4);
                                        }
                                        b9fVar.n = f4;
                                        b9fVar.d = a1i.a(d2, xmlPullParser, theme, "strokeColor", 3);
                                        float f5 = b9fVar.g;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                                            f5 = d2.getFloat(11, f5);
                                        }
                                        b9fVar.g = f5;
                                        float f6 = b9fVar.e;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                                            f6 = d2.getFloat(4, f6);
                                        }
                                        b9fVar.e = f6;
                                        float f7 = b9fVar.j;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                                            f7 = d2.getFloat(6, f7);
                                        }
                                        b9fVar.j = f7;
                                        float f8 = b9fVar.k;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                                            f8 = d2.getFloat(7, f8);
                                        }
                                        b9fVar.k = f8;
                                        float f9 = b9fVar.i;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                                            f9 = d2.getFloat(5, f9);
                                        }
                                        b9fVar.i = f9;
                                        int i9 = b9fVar.c;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                                            i9 = d2.getInt(13, i9);
                                        }
                                        b9fVar.c = i9;
                                    }
                                    d2.recycle();
                                    z8fVar2.b.add(b9fVar);
                                    if (b9fVar.getPathName() != null) {
                                        buVar.put(b9fVar.getPathName(), b9fVar);
                                    }
                                    d9fVar3.a = d9fVar3.a;
                                    z2 = false;
                                } else if ("clip-path".equals(name)) {
                                    b9f b9fVar2 = new b9f();
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                        TypedArray d3 = a1i.d(resources, theme, attributeSet, pf0.e);
                                        String string4 = d3.getString(0);
                                        if (string4 != null) {
                                            b9fVar2.b = string4;
                                        }
                                        String string5 = d3.getString(1);
                                        if (string5 != null) {
                                            b9fVar2.a = luh.c(string5);
                                        }
                                        if (!a1i.c(xmlPullParser, "fillType")) {
                                            i4 = 0;
                                        } else {
                                            i4 = d3.getInt(2, 0);
                                        }
                                        b9fVar2.c = i4;
                                        d3.recycle();
                                    }
                                    z8fVar2.b.add(b9fVar2);
                                    if (b9fVar2.getPathName() != null) {
                                        buVar.put(b9fVar2.getPathName(), b9fVar2);
                                    }
                                    d9fVar3.a = d9fVar3.a;
                                } else if ("group".equals(name)) {
                                    z8f z8fVar3 = new z8f();
                                    TypedArray d4 = a1i.d(resources, theme, attributeSet, pf0.c);
                                    float f10 = z8fVar3.c;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "rotation") != null) {
                                        f10 = d4.getFloat(5, f10);
                                    }
                                    z8fVar3.c = f10;
                                    z8fVar3.d = d4.getFloat(1, z8fVar3.d);
                                    z8fVar3.e = d4.getFloat(2, z8fVar3.e);
                                    float f11 = z8fVar3.f;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                                        f11 = d4.getFloat(3, f11);
                                    }
                                    z8fVar3.f = f11;
                                    float f12 = z8fVar3.g;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                                        f12 = d4.getFloat(4, f12);
                                    }
                                    z8fVar3.g = f12;
                                    float f13 = z8fVar3.h;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                                        f13 = d4.getFloat(6, f13);
                                    }
                                    z8fVar3.h = f13;
                                    float f14 = z8fVar3.i;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                                        f14 = d4.getFloat(7, f14);
                                    }
                                    z8fVar3.i = f14;
                                    String string6 = d4.getString(0);
                                    if (string6 != null) {
                                        z8fVar3.k = string6;
                                    }
                                    z8fVar3.c();
                                    d4.recycle();
                                    z8fVar2.b.add(z8fVar3);
                                    arrayDeque.push(z8fVar3);
                                    if (z8fVar3.getGroupName() != null) {
                                        buVar.put(z8fVar3.getGroupName(), z8fVar3);
                                    }
                                    d9fVar3.a = d9fVar3.a;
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
                            this.d = d(d9fVar.c, d9fVar.d);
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
            d9f d9fVar = this.c;
            if (d9fVar != null) {
                c9f c9fVar = d9fVar.b;
                Boolean bool = c9fVar.n;
                if (bool == null) {
                    bool = Boolean.valueOf(c9fVar.g.a());
                    c9fVar.n = bool;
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
            d9f d9fVar = this.c;
            ?? constantState = new Drawable.ConstantState();
            constantState.c = null;
            constantState.d = w;
            if (d9fVar != null) {
                constantState.a = d9fVar.a;
                c9f c9fVar = new c9f(d9fVar.b);
                constantState.b = c9fVar;
                if (d9fVar.b.e != null) {
                    c9fVar.e = new Paint(d9fVar.b.e);
                }
                if (d9fVar.b.d != null) {
                    constantState.b.d = new Paint(d9fVar.b.d);
                }
                constantState.c = d9fVar.c;
                constantState.d = d9fVar.d;
                constantState.e = d9fVar.e;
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
        d9f d9fVar = this.c;
        ColorStateList colorStateList = d9fVar.c;
        if (colorStateList != null && (mode = d9fVar.d) != null) {
            this.d = d(colorStateList, mode);
            invalidateSelf();
            z = true;
        } else {
            z = false;
        }
        c9f c9fVar = d9fVar.b;
        Boolean bool = c9fVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(c9fVar.g.a());
            c9fVar.n = bool;
        }
        if (bool.booleanValue()) {
            boolean b = d9fVar.b.g.b(iArr);
            d9fVar.k |= b;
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
        d9f d9fVar = this.c;
        if (d9fVar.c != colorStateList) {
            d9fVar.c = colorStateList;
            this.d = d(colorStateList, d9fVar.d);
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
        d9f d9fVar = this.c;
        if (d9fVar.d != mode) {
            d9fVar.d = mode;
            this.d = d(d9fVar.c, mode);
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

    public f9f(d9f d9fVar) {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        this.c = d9fVar;
        this.d = d(d9fVar.c, d9fVar.d);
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
