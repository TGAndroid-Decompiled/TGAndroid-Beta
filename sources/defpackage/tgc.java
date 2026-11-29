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
public final class tgc extends xq2 {
    public static final PorterDuff.Mode w = PorterDuff.Mode.SRC_IN;
    public rgc c;
    public PorterDuffColorFilter d;
    public ColorFilter e;
    public boolean f;
    public boolean h;
    public final float[] n;
    public final Matrix r;
    public final Rect s;

    public tgc() {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        ?? constantState = new Drawable.ConstantState();
        constantState.c = null;
        constantState.d = w;
        constantState.b = new qgc();
        this.c = constantState;
    }

    public static tgc c(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            tgc tgcVar = new tgc();
            ThreadLocal threadLocal = sg9.a;
            tgcVar.b = resources.getDrawable(i, theme);
            new sgc(((Drawable) tgcVar.b).getConstantState());
            return tgcVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    tgc tgcVar2 = new tgc();
                    tgcVar2.inflate(resources, xml, asAttributeSet, theme);
                    return tgcVar2;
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
                rgc rgcVar = this.c;
                Bitmap bitmap = rgcVar.f;
                if (bitmap == null || min != bitmap.getWidth() || min2 != rgcVar.f.getHeight()) {
                    rgcVar.f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
                    rgcVar.k = true;
                }
                boolean z = this.h;
                rgc rgcVar2 = this.c;
                if (!z) {
                    rgcVar2.f.eraseColor(0);
                    Canvas canvas2 = new Canvas(rgcVar2.f);
                    qgc qgcVar = rgcVar2.b;
                    qgcVar.a(qgcVar.g, qgc.p, canvas2, min, min2);
                } else if (rgcVar2.k || rgcVar2.g != rgcVar2.c || rgcVar2.h != rgcVar2.d || rgcVar2.j != rgcVar2.e || rgcVar2.i != rgcVar2.b.getRootAlpha()) {
                    rgc rgcVar3 = this.c;
                    rgcVar3.f.eraseColor(0);
                    Canvas canvas3 = new Canvas(rgcVar3.f);
                    qgc qgcVar2 = rgcVar3.b;
                    qgcVar2.a(qgcVar2.g, qgc.p, canvas3, min, min2);
                    rgc rgcVar4 = this.c;
                    rgcVar4.g = rgcVar4.c;
                    rgcVar4.h = rgcVar4.d;
                    rgcVar4.i = rgcVar4.b.getRootAlpha();
                    rgcVar4.j = rgcVar4.e;
                    rgcVar4.k = false;
                }
                rgc rgcVar5 = this.c;
                if (rgcVar5.b.getRootAlpha() >= 255 && colorFilter == null) {
                    paint = null;
                } else {
                    if (rgcVar5.l == null) {
                        Paint paint2 = new Paint();
                        rgcVar5.l = paint2;
                        paint2.setFilterBitmap(true);
                    }
                    rgcVar5.l.setAlpha(rgcVar5.b.getRootAlpha());
                    rgcVar5.l.setColorFilter(colorFilter);
                    paint = rgcVar5.l;
                }
                canvas.drawBitmap(rgcVar5.f, (Rect) null, rect, paint);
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
            return new sgc(((Drawable) this.b).getConstantState());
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
        rgc rgcVar = this.c;
        rgcVar.b = new qgc();
        TypedArray d = y4f.d(resources, theme, attributeSet, re0.b);
        rgc rgcVar2 = this.c;
        qgc qgcVar = rgcVar2.b;
        if (!y4f.c(xmlPullParser, "tintMode")) {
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
        rgcVar2.d = mode;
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
                    ThreadLocal threadLocal = bo2.a;
                    try {
                        colorStateList = bo2.a(resources2, resources2.getXml(resourceId), theme);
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
            rgcVar2.c = colorStateList2;
        }
        boolean z = rgcVar2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = d.getBoolean(5, z);
        }
        rgcVar2.e = z;
        float f = qgcVar.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = d.getFloat(7, f);
        }
        qgcVar.j = f;
        float f2 = qgcVar.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = d.getFloat(8, f2);
        }
        qgcVar.k = f2;
        if (qgcVar.j > 0.0f) {
            if (f2 > 0.0f) {
                qgcVar.h = d.getDimension(3, qgcVar.h);
                float dimension = d.getDimension(2, qgcVar.i);
                qgcVar.i = dimension;
                if (qgcVar.h > 0.0f) {
                    if (dimension > 0.0f) {
                        float alpha = qgcVar.getAlpha();
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
                            alpha = d.getFloat(4, alpha);
                        }
                        qgcVar.setAlpha(alpha);
                        String string = d.getString(0);
                        if (string != null) {
                            qgcVar.m = string;
                            qgcVar.o.put(string, qgcVar);
                        }
                        d.recycle();
                        rgcVar.a = getChangingConfigurations();
                        rgcVar.k = true;
                        rgc rgcVar3 = this.c;
                        qgc qgcVar2 = rgcVar3.b;
                        ArrayDeque arrayDeque = new ArrayDeque();
                        ngc ngcVar = qgcVar2.g;
                        qt qtVar = qgcVar2.o;
                        arrayDeque.push(ngcVar);
                        int eventType = xmlPullParser.getEventType();
                        int depth = xmlPullParser.getDepth() + 1;
                        boolean z2 = true;
                        while (eventType != i7 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
                            if (eventType == 2) {
                                String name = xmlPullParser.getName();
                                ngc ngcVar2 = (ngc) arrayDeque.peek();
                                i2 = depth;
                                if ("path".equals(name)) {
                                    ?? pgcVar = new pgc();
                                    pgcVar.e = 0.0f;
                                    pgcVar.g = 1.0f;
                                    pgcVar.h = 1.0f;
                                    pgcVar.i = 0.0f;
                                    pgcVar.j = 1.0f;
                                    pgcVar.k = 0.0f;
                                    Paint.Cap cap2 = Paint.Cap.BUTT;
                                    pgcVar.l = cap2;
                                    Paint.Join join2 = Paint.Join.MITER;
                                    pgcVar.m = join2;
                                    pgcVar.n = 4.0f;
                                    TypedArray d2 = y4f.d(resources, theme, attributeSet, re0.d);
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                        String string2 = d2.getString(0);
                                        if (string2 != null) {
                                            pgcVar.b = string2;
                                        }
                                        String string3 = d2.getString(2);
                                        if (string3 != null) {
                                            pgcVar.a = rye.c(string3);
                                        }
                                        pgcVar.f = y4f.a(d2, xmlPullParser, theme, "fillColor", 1);
                                        float f3 = pgcVar.h;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                                            f3 = d2.getFloat(12, f3);
                                        }
                                        pgcVar.h = f3;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null) {
                                            i5 = d2.getInt(8, -1);
                                        } else {
                                            i5 = -1;
                                        }
                                        Paint.Cap cap3 = pgcVar.l;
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
                                        pgcVar.l = cap;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null) {
                                            i6 = d2.getInt(9, -1);
                                        } else {
                                            i6 = -1;
                                        }
                                        Paint.Join join3 = pgcVar.m;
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
                                        pgcVar.m = join;
                                        float f4 = pgcVar.n;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                                            f4 = d2.getFloat(10, f4);
                                        }
                                        pgcVar.n = f4;
                                        pgcVar.d = y4f.a(d2, xmlPullParser, theme, "strokeColor", 3);
                                        float f5 = pgcVar.g;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                                            f5 = d2.getFloat(11, f5);
                                        }
                                        pgcVar.g = f5;
                                        float f6 = pgcVar.e;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                                            f6 = d2.getFloat(4, f6);
                                        }
                                        pgcVar.e = f6;
                                        float f7 = pgcVar.j;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                                            f7 = d2.getFloat(6, f7);
                                        }
                                        pgcVar.j = f7;
                                        float f8 = pgcVar.k;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                                            f8 = d2.getFloat(7, f8);
                                        }
                                        pgcVar.k = f8;
                                        float f9 = pgcVar.i;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                                            f9 = d2.getFloat(5, f9);
                                        }
                                        pgcVar.i = f9;
                                        int i9 = pgcVar.c;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                                            i9 = d2.getInt(13, i9);
                                        }
                                        pgcVar.c = i9;
                                    }
                                    d2.recycle();
                                    ngcVar2.b.add(pgcVar);
                                    if (pgcVar.getPathName() != null) {
                                        qtVar.put(pgcVar.getPathName(), pgcVar);
                                    }
                                    rgcVar3.a = rgcVar3.a;
                                    z2 = false;
                                } else if ("clip-path".equals(name)) {
                                    pgc pgcVar2 = new pgc();
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                        TypedArray d3 = y4f.d(resources, theme, attributeSet, re0.e);
                                        String string4 = d3.getString(0);
                                        if (string4 != null) {
                                            pgcVar2.b = string4;
                                        }
                                        String string5 = d3.getString(1);
                                        if (string5 != null) {
                                            pgcVar2.a = rye.c(string5);
                                        }
                                        if (!y4f.c(xmlPullParser, "fillType")) {
                                            i4 = 0;
                                        } else {
                                            i4 = d3.getInt(2, 0);
                                        }
                                        pgcVar2.c = i4;
                                        d3.recycle();
                                    }
                                    ngcVar2.b.add(pgcVar2);
                                    if (pgcVar2.getPathName() != null) {
                                        qtVar.put(pgcVar2.getPathName(), pgcVar2);
                                    }
                                    rgcVar3.a = rgcVar3.a;
                                } else if ("group".equals(name)) {
                                    ngc ngcVar3 = new ngc();
                                    TypedArray d4 = y4f.d(resources, theme, attributeSet, re0.c);
                                    float f10 = ngcVar3.c;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "rotation") != null) {
                                        f10 = d4.getFloat(5, f10);
                                    }
                                    ngcVar3.c = f10;
                                    ngcVar3.d = d4.getFloat(1, ngcVar3.d);
                                    ngcVar3.e = d4.getFloat(2, ngcVar3.e);
                                    float f11 = ngcVar3.f;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                                        f11 = d4.getFloat(3, f11);
                                    }
                                    ngcVar3.f = f11;
                                    float f12 = ngcVar3.g;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                                        f12 = d4.getFloat(4, f12);
                                    }
                                    ngcVar3.g = f12;
                                    float f13 = ngcVar3.h;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                                        f13 = d4.getFloat(6, f13);
                                    }
                                    ngcVar3.h = f13;
                                    float f14 = ngcVar3.i;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                                        f14 = d4.getFloat(7, f14);
                                    }
                                    ngcVar3.i = f14;
                                    String string6 = d4.getString(0);
                                    if (string6 != null) {
                                        ngcVar3.k = string6;
                                    }
                                    ngcVar3.c();
                                    d4.recycle();
                                    ngcVar2.b.add(ngcVar3);
                                    arrayDeque.push(ngcVar3);
                                    if (ngcVar3.getGroupName() != null) {
                                        qtVar.put(ngcVar3.getGroupName(), ngcVar3);
                                    }
                                    rgcVar3.a = rgcVar3.a;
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
                            this.d = d(rgcVar.c, rgcVar.d);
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
            rgc rgcVar = this.c;
            if (rgcVar != null) {
                qgc qgcVar = rgcVar.b;
                Boolean bool = qgcVar.n;
                if (bool == null) {
                    bool = Boolean.valueOf(qgcVar.g.a());
                    qgcVar.n = bool;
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
            rgc rgcVar = this.c;
            ?? constantState = new Drawable.ConstantState();
            constantState.c = null;
            constantState.d = w;
            if (rgcVar != null) {
                constantState.a = rgcVar.a;
                qgc qgcVar = new qgc(rgcVar.b);
                constantState.b = qgcVar;
                if (rgcVar.b.e != null) {
                    qgcVar.e = new Paint(rgcVar.b.e);
                }
                if (rgcVar.b.d != null) {
                    constantState.b.d = new Paint(rgcVar.b.d);
                }
                constantState.c = rgcVar.c;
                constantState.d = rgcVar.d;
                constantState.e = rgcVar.e;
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
        rgc rgcVar = this.c;
        ColorStateList colorStateList = rgcVar.c;
        if (colorStateList != null && (mode = rgcVar.d) != null) {
            this.d = d(colorStateList, mode);
            invalidateSelf();
            z = true;
        } else {
            z = false;
        }
        qgc qgcVar = rgcVar.b;
        Boolean bool = qgcVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(qgcVar.g.a());
            qgcVar.n = bool;
        }
        if (bool.booleanValue()) {
            boolean b = rgcVar.b.g.b(iArr);
            rgcVar.k |= b;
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
        rgc rgcVar = this.c;
        if (rgcVar.c != colorStateList) {
            rgcVar.c = colorStateList;
            this.d = d(colorStateList, rgcVar.d);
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
        rgc rgcVar = this.c;
        if (rgcVar.d != mode) {
            rgcVar.d = mode;
            this.d = d(rgcVar.c, mode);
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

    public tgc(rgc rgcVar) {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        this.c = rgcVar;
        this.d = d(rgcVar.c, rgcVar.d);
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
