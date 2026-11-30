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
public final class igc extends aq2 {
    public static final PorterDuff.Mode w = PorterDuff.Mode.SRC_IN;
    public ggc c;
    public PorterDuffColorFilter d;
    public ColorFilter e;
    public boolean f;
    public boolean h;
    public final float[] n;
    public final Matrix r;
    public final Rect s;

    public igc() {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        ?? constantState = new Drawable.ConstantState();
        constantState.c = null;
        constantState.d = w;
        constantState.b = new fgc();
        this.c = constantState;
    }

    public static igc c(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            igc igcVar = new igc();
            ThreadLocal threadLocal = ig9.a;
            igcVar.b = resources.getDrawable(i, theme);
            new hgc(((Drawable) igcVar.b).getConstantState());
            return igcVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    igc igcVar2 = new igc();
                    igcVar2.inflate(resources, xml, asAttributeSet, theme);
                    return igcVar2;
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
                ggc ggcVar = this.c;
                Bitmap bitmap = ggcVar.f;
                if (bitmap == null || min != bitmap.getWidth() || min2 != ggcVar.f.getHeight()) {
                    ggcVar.f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
                    ggcVar.k = true;
                }
                boolean z = this.h;
                ggc ggcVar2 = this.c;
                if (!z) {
                    ggcVar2.f.eraseColor(0);
                    Canvas canvas2 = new Canvas(ggcVar2.f);
                    fgc fgcVar = ggcVar2.b;
                    fgcVar.a(fgcVar.g, fgc.p, canvas2, min, min2);
                } else if (ggcVar2.k || ggcVar2.g != ggcVar2.c || ggcVar2.h != ggcVar2.d || ggcVar2.j != ggcVar2.e || ggcVar2.i != ggcVar2.b.getRootAlpha()) {
                    ggc ggcVar3 = this.c;
                    ggcVar3.f.eraseColor(0);
                    Canvas canvas3 = new Canvas(ggcVar3.f);
                    fgc fgcVar2 = ggcVar3.b;
                    fgcVar2.a(fgcVar2.g, fgc.p, canvas3, min, min2);
                    ggc ggcVar4 = this.c;
                    ggcVar4.g = ggcVar4.c;
                    ggcVar4.h = ggcVar4.d;
                    ggcVar4.i = ggcVar4.b.getRootAlpha();
                    ggcVar4.j = ggcVar4.e;
                    ggcVar4.k = false;
                }
                ggc ggcVar5 = this.c;
                if (ggcVar5.b.getRootAlpha() >= 255 && colorFilter == null) {
                    paint = null;
                } else {
                    if (ggcVar5.l == null) {
                        Paint paint2 = new Paint();
                        ggcVar5.l = paint2;
                        paint2.setFilterBitmap(true);
                    }
                    ggcVar5.l.setAlpha(ggcVar5.b.getRootAlpha());
                    ggcVar5.l.setColorFilter(colorFilter);
                    paint = ggcVar5.l;
                }
                canvas.drawBitmap(ggcVar5.f, (Rect) null, rect, paint);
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
            return new hgc(((Drawable) this.b).getConstantState());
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
        ggc ggcVar = this.c;
        ggcVar.b = new fgc();
        TypedArray d = m4f.d(resources, theme, attributeSet, rd0.b);
        ggc ggcVar2 = this.c;
        fgc fgcVar = ggcVar2.b;
        if (!m4f.c(xmlPullParser, "tintMode")) {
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
        ggcVar2.d = mode;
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
                    ThreadLocal threadLocal = dn2.a;
                    try {
                        colorStateList = dn2.a(resources2, resources2.getXml(resourceId), theme);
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
            ggcVar2.c = colorStateList2;
        }
        boolean z = ggcVar2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = d.getBoolean(5, z);
        }
        ggcVar2.e = z;
        float f = fgcVar.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = d.getFloat(7, f);
        }
        fgcVar.j = f;
        float f2 = fgcVar.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = d.getFloat(8, f2);
        }
        fgcVar.k = f2;
        if (fgcVar.j > 0.0f) {
            if (f2 > 0.0f) {
                fgcVar.h = d.getDimension(3, fgcVar.h);
                float dimension = d.getDimension(2, fgcVar.i);
                fgcVar.i = dimension;
                if (fgcVar.h > 0.0f) {
                    if (dimension > 0.0f) {
                        float alpha = fgcVar.getAlpha();
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
                            alpha = d.getFloat(4, alpha);
                        }
                        fgcVar.setAlpha(alpha);
                        String string = d.getString(0);
                        if (string != null) {
                            fgcVar.m = string;
                            fgcVar.o.put(string, fgcVar);
                        }
                        d.recycle();
                        ggcVar.a = getChangingConfigurations();
                        ggcVar.k = true;
                        ggc ggcVar3 = this.c;
                        fgc fgcVar2 = ggcVar3.b;
                        ArrayDeque arrayDeque = new ArrayDeque();
                        cgc cgcVar = fgcVar2.g;
                        ps psVar = fgcVar2.o;
                        arrayDeque.push(cgcVar);
                        int eventType = xmlPullParser.getEventType();
                        int depth = xmlPullParser.getDepth() + 1;
                        boolean z2 = true;
                        while (eventType != i7 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
                            if (eventType == 2) {
                                String name = xmlPullParser.getName();
                                cgc cgcVar2 = (cgc) arrayDeque.peek();
                                i2 = depth;
                                if ("path".equals(name)) {
                                    ?? egcVar = new egc();
                                    egcVar.e = 0.0f;
                                    egcVar.g = 1.0f;
                                    egcVar.h = 1.0f;
                                    egcVar.i = 0.0f;
                                    egcVar.j = 1.0f;
                                    egcVar.k = 0.0f;
                                    Paint.Cap cap2 = Paint.Cap.BUTT;
                                    egcVar.l = cap2;
                                    Paint.Join join2 = Paint.Join.MITER;
                                    egcVar.m = join2;
                                    egcVar.n = 4.0f;
                                    TypedArray d2 = m4f.d(resources, theme, attributeSet, rd0.d);
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                        String string2 = d2.getString(0);
                                        if (string2 != null) {
                                            egcVar.b = string2;
                                        }
                                        String string3 = d2.getString(2);
                                        if (string3 != null) {
                                            egcVar.a = fye.c(string3);
                                        }
                                        egcVar.f = m4f.a(d2, xmlPullParser, theme, "fillColor", 1);
                                        float f3 = egcVar.h;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                                            f3 = d2.getFloat(12, f3);
                                        }
                                        egcVar.h = f3;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null) {
                                            i5 = d2.getInt(8, -1);
                                        } else {
                                            i5 = -1;
                                        }
                                        Paint.Cap cap3 = egcVar.l;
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
                                        egcVar.l = cap;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null) {
                                            i6 = d2.getInt(9, -1);
                                        } else {
                                            i6 = -1;
                                        }
                                        Paint.Join join3 = egcVar.m;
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
                                        egcVar.m = join;
                                        float f4 = egcVar.n;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                                            f4 = d2.getFloat(10, f4);
                                        }
                                        egcVar.n = f4;
                                        egcVar.d = m4f.a(d2, xmlPullParser, theme, "strokeColor", 3);
                                        float f5 = egcVar.g;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                                            f5 = d2.getFloat(11, f5);
                                        }
                                        egcVar.g = f5;
                                        float f6 = egcVar.e;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                                            f6 = d2.getFloat(4, f6);
                                        }
                                        egcVar.e = f6;
                                        float f7 = egcVar.j;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                                            f7 = d2.getFloat(6, f7);
                                        }
                                        egcVar.j = f7;
                                        float f8 = egcVar.k;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                                            f8 = d2.getFloat(7, f8);
                                        }
                                        egcVar.k = f8;
                                        float f9 = egcVar.i;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                                            f9 = d2.getFloat(5, f9);
                                        }
                                        egcVar.i = f9;
                                        int i9 = egcVar.c;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                                            i9 = d2.getInt(13, i9);
                                        }
                                        egcVar.c = i9;
                                    }
                                    d2.recycle();
                                    cgcVar2.b.add(egcVar);
                                    if (egcVar.getPathName() != null) {
                                        psVar.put(egcVar.getPathName(), egcVar);
                                    }
                                    ggcVar3.a = ggcVar3.a;
                                    z2 = false;
                                } else if ("clip-path".equals(name)) {
                                    egc egcVar2 = new egc();
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                        TypedArray d3 = m4f.d(resources, theme, attributeSet, rd0.e);
                                        String string4 = d3.getString(0);
                                        if (string4 != null) {
                                            egcVar2.b = string4;
                                        }
                                        String string5 = d3.getString(1);
                                        if (string5 != null) {
                                            egcVar2.a = fye.c(string5);
                                        }
                                        if (!m4f.c(xmlPullParser, "fillType")) {
                                            i4 = 0;
                                        } else {
                                            i4 = d3.getInt(2, 0);
                                        }
                                        egcVar2.c = i4;
                                        d3.recycle();
                                    }
                                    cgcVar2.b.add(egcVar2);
                                    if (egcVar2.getPathName() != null) {
                                        psVar.put(egcVar2.getPathName(), egcVar2);
                                    }
                                    ggcVar3.a = ggcVar3.a;
                                } else if ("group".equals(name)) {
                                    cgc cgcVar3 = new cgc();
                                    TypedArray d4 = m4f.d(resources, theme, attributeSet, rd0.c);
                                    float f10 = cgcVar3.c;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "rotation") != null) {
                                        f10 = d4.getFloat(5, f10);
                                    }
                                    cgcVar3.c = f10;
                                    cgcVar3.d = d4.getFloat(1, cgcVar3.d);
                                    cgcVar3.e = d4.getFloat(2, cgcVar3.e);
                                    float f11 = cgcVar3.f;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                                        f11 = d4.getFloat(3, f11);
                                    }
                                    cgcVar3.f = f11;
                                    float f12 = cgcVar3.g;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                                        f12 = d4.getFloat(4, f12);
                                    }
                                    cgcVar3.g = f12;
                                    float f13 = cgcVar3.h;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                                        f13 = d4.getFloat(6, f13);
                                    }
                                    cgcVar3.h = f13;
                                    float f14 = cgcVar3.i;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                                        f14 = d4.getFloat(7, f14);
                                    }
                                    cgcVar3.i = f14;
                                    String string6 = d4.getString(0);
                                    if (string6 != null) {
                                        cgcVar3.k = string6;
                                    }
                                    cgcVar3.c();
                                    d4.recycle();
                                    cgcVar2.b.add(cgcVar3);
                                    arrayDeque.push(cgcVar3);
                                    if (cgcVar3.getGroupName() != null) {
                                        psVar.put(cgcVar3.getGroupName(), cgcVar3);
                                    }
                                    ggcVar3.a = ggcVar3.a;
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
                            this.d = d(ggcVar.c, ggcVar.d);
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
            ggc ggcVar = this.c;
            if (ggcVar != null) {
                fgc fgcVar = ggcVar.b;
                Boolean bool = fgcVar.n;
                if (bool == null) {
                    bool = Boolean.valueOf(fgcVar.g.a());
                    fgcVar.n = bool;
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
            ggc ggcVar = this.c;
            ?? constantState = new Drawable.ConstantState();
            constantState.c = null;
            constantState.d = w;
            if (ggcVar != null) {
                constantState.a = ggcVar.a;
                fgc fgcVar = new fgc(ggcVar.b);
                constantState.b = fgcVar;
                if (ggcVar.b.e != null) {
                    fgcVar.e = new Paint(ggcVar.b.e);
                }
                if (ggcVar.b.d != null) {
                    constantState.b.d = new Paint(ggcVar.b.d);
                }
                constantState.c = ggcVar.c;
                constantState.d = ggcVar.d;
                constantState.e = ggcVar.e;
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
        ggc ggcVar = this.c;
        ColorStateList colorStateList = ggcVar.c;
        if (colorStateList != null && (mode = ggcVar.d) != null) {
            this.d = d(colorStateList, mode);
            invalidateSelf();
            z = true;
        } else {
            z = false;
        }
        fgc fgcVar = ggcVar.b;
        Boolean bool = fgcVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(fgcVar.g.a());
            fgcVar.n = bool;
        }
        if (bool.booleanValue()) {
            boolean b = ggcVar.b.g.b(iArr);
            ggcVar.k |= b;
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
        ggc ggcVar = this.c;
        if (ggcVar.c != colorStateList) {
            ggcVar.c = colorStateList;
            this.d = d(colorStateList, ggcVar.d);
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
        ggc ggcVar = this.c;
        if (ggcVar.d != mode) {
            ggcVar.d = mode;
            this.d = d(ggcVar.c, mode);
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

    public igc(ggc ggcVar) {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        this.c = ggcVar;
        this.d = d(ggcVar.c, ggcVar.d);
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
