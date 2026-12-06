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
public final class olc extends mr2 {
    public static final PorterDuff.Mode w = PorterDuff.Mode.SRC_IN;
    public mlc c;
    public PorterDuffColorFilter d;
    public ColorFilter e;
    public boolean f;
    public boolean h;
    public final float[] n;
    public final Matrix r;
    public final Rect s;

    public olc() {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        ?? constantState = new Drawable.ConstantState();
        constantState.c = null;
        constantState.d = w;
        constantState.b = new llc();
        this.c = constantState;
    }

    public static olc c(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            olc olcVar = new olc();
            ThreadLocal threadLocal = al9.a;
            olcVar.b = resources.getDrawable(i, theme);
            new nlc(((Drawable) olcVar.b).getConstantState());
            return olcVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    olc olcVar2 = new olc();
                    olcVar2.inflate(resources, xml, asAttributeSet, theme);
                    return olcVar2;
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
                mlc mlcVar = this.c;
                Bitmap bitmap = mlcVar.f;
                if (bitmap == null || min != bitmap.getWidth() || min2 != mlcVar.f.getHeight()) {
                    mlcVar.f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
                    mlcVar.k = true;
                }
                boolean z = this.h;
                mlc mlcVar2 = this.c;
                if (!z) {
                    mlcVar2.f.eraseColor(0);
                    Canvas canvas2 = new Canvas(mlcVar2.f);
                    llc llcVar = mlcVar2.b;
                    llcVar.a(llcVar.g, llc.p, canvas2, min, min2);
                } else if (mlcVar2.k || mlcVar2.g != mlcVar2.c || mlcVar2.h != mlcVar2.d || mlcVar2.j != mlcVar2.e || mlcVar2.i != mlcVar2.b.getRootAlpha()) {
                    mlc mlcVar3 = this.c;
                    mlcVar3.f.eraseColor(0);
                    Canvas canvas3 = new Canvas(mlcVar3.f);
                    llc llcVar2 = mlcVar3.b;
                    llcVar2.a(llcVar2.g, llc.p, canvas3, min, min2);
                    mlc mlcVar4 = this.c;
                    mlcVar4.g = mlcVar4.c;
                    mlcVar4.h = mlcVar4.d;
                    mlcVar4.i = mlcVar4.b.getRootAlpha();
                    mlcVar4.j = mlcVar4.e;
                    mlcVar4.k = false;
                }
                mlc mlcVar5 = this.c;
                if (mlcVar5.b.getRootAlpha() >= 255 && colorFilter == null) {
                    paint = null;
                } else {
                    if (mlcVar5.l == null) {
                        Paint paint2 = new Paint();
                        mlcVar5.l = paint2;
                        paint2.setFilterBitmap(true);
                    }
                    mlcVar5.l.setAlpha(mlcVar5.b.getRootAlpha());
                    mlcVar5.l.setColorFilter(colorFilter);
                    paint = mlcVar5.l;
                }
                canvas.drawBitmap(mlcVar5.f, (Rect) null, rect, paint);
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
            return new nlc(((Drawable) this.b).getConstantState());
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
        mlc mlcVar = this.c;
        mlcVar.b = new llc();
        TypedArray d = maf.d(resources, theme, attributeSet, ue0.b);
        mlc mlcVar2 = this.c;
        llc llcVar = mlcVar2.b;
        if (!maf.c(xmlPullParser, "tintMode")) {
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
        mlcVar2.d = mode;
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
                    ThreadLocal threadLocal = po2.a;
                    try {
                        colorStateList = po2.a(resources2, resources2.getXml(resourceId), theme);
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
            mlcVar2.c = colorStateList2;
        }
        boolean z = mlcVar2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = d.getBoolean(5, z);
        }
        mlcVar2.e = z;
        float f = llcVar.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = d.getFloat(7, f);
        }
        llcVar.j = f;
        float f2 = llcVar.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = d.getFloat(8, f2);
        }
        llcVar.k = f2;
        if (llcVar.j > 0.0f) {
            if (f2 > 0.0f) {
                llcVar.h = d.getDimension(3, llcVar.h);
                float dimension = d.getDimension(2, llcVar.i);
                llcVar.i = dimension;
                if (llcVar.h > 0.0f) {
                    if (dimension > 0.0f) {
                        float alpha = llcVar.getAlpha();
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
                            alpha = d.getFloat(4, alpha);
                        }
                        llcVar.setAlpha(alpha);
                        String string = d.getString(0);
                        if (string != null) {
                            llcVar.m = string;
                            llcVar.o.put(string, llcVar);
                        }
                        d.recycle();
                        mlcVar.a = getChangingConfigurations();
                        mlcVar.k = true;
                        mlc mlcVar3 = this.c;
                        llc llcVar2 = mlcVar3.b;
                        ArrayDeque arrayDeque = new ArrayDeque();
                        ilc ilcVar = llcVar2.g;
                        ht htVar = llcVar2.o;
                        arrayDeque.push(ilcVar);
                        int eventType = xmlPullParser.getEventType();
                        int depth = xmlPullParser.getDepth() + 1;
                        boolean z2 = true;
                        while (eventType != i7 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
                            if (eventType == 2) {
                                String name = xmlPullParser.getName();
                                ilc ilcVar2 = (ilc) arrayDeque.peek();
                                i2 = depth;
                                if ("path".equals(name)) {
                                    ?? klcVar = new klc();
                                    klcVar.e = 0.0f;
                                    klcVar.g = 1.0f;
                                    klcVar.h = 1.0f;
                                    klcVar.i = 0.0f;
                                    klcVar.j = 1.0f;
                                    klcVar.k = 0.0f;
                                    Paint.Cap cap2 = Paint.Cap.BUTT;
                                    klcVar.l = cap2;
                                    Paint.Join join2 = Paint.Join.MITER;
                                    klcVar.m = join2;
                                    klcVar.n = 4.0f;
                                    TypedArray d2 = maf.d(resources, theme, attributeSet, ue0.d);
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                        String string2 = d2.getString(0);
                                        if (string2 != null) {
                                            klcVar.b = string2;
                                        }
                                        String string3 = d2.getString(2);
                                        if (string3 != null) {
                                            klcVar.a = c4f.c(string3);
                                        }
                                        klcVar.f = maf.a(d2, xmlPullParser, theme, "fillColor", 1);
                                        float f3 = klcVar.h;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                                            f3 = d2.getFloat(12, f3);
                                        }
                                        klcVar.h = f3;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null) {
                                            i5 = d2.getInt(8, -1);
                                        } else {
                                            i5 = -1;
                                        }
                                        Paint.Cap cap3 = klcVar.l;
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
                                        klcVar.l = cap;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null) {
                                            i6 = d2.getInt(9, -1);
                                        } else {
                                            i6 = -1;
                                        }
                                        Paint.Join join3 = klcVar.m;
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
                                        klcVar.m = join;
                                        float f4 = klcVar.n;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                                            f4 = d2.getFloat(10, f4);
                                        }
                                        klcVar.n = f4;
                                        klcVar.d = maf.a(d2, xmlPullParser, theme, "strokeColor", 3);
                                        float f5 = klcVar.g;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                                            f5 = d2.getFloat(11, f5);
                                        }
                                        klcVar.g = f5;
                                        float f6 = klcVar.e;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                                            f6 = d2.getFloat(4, f6);
                                        }
                                        klcVar.e = f6;
                                        float f7 = klcVar.j;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                                            f7 = d2.getFloat(6, f7);
                                        }
                                        klcVar.j = f7;
                                        float f8 = klcVar.k;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                                            f8 = d2.getFloat(7, f8);
                                        }
                                        klcVar.k = f8;
                                        float f9 = klcVar.i;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                                            f9 = d2.getFloat(5, f9);
                                        }
                                        klcVar.i = f9;
                                        int i9 = klcVar.c;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                                            i9 = d2.getInt(13, i9);
                                        }
                                        klcVar.c = i9;
                                    }
                                    d2.recycle();
                                    ilcVar2.b.add(klcVar);
                                    if (klcVar.getPathName() != null) {
                                        htVar.put(klcVar.getPathName(), klcVar);
                                    }
                                    mlcVar3.a = mlcVar3.a;
                                    z2 = false;
                                } else if ("clip-path".equals(name)) {
                                    klc klcVar2 = new klc();
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                        TypedArray d3 = maf.d(resources, theme, attributeSet, ue0.e);
                                        String string4 = d3.getString(0);
                                        if (string4 != null) {
                                            klcVar2.b = string4;
                                        }
                                        String string5 = d3.getString(1);
                                        if (string5 != null) {
                                            klcVar2.a = c4f.c(string5);
                                        }
                                        if (!maf.c(xmlPullParser, "fillType")) {
                                            i4 = 0;
                                        } else {
                                            i4 = d3.getInt(2, 0);
                                        }
                                        klcVar2.c = i4;
                                        d3.recycle();
                                    }
                                    ilcVar2.b.add(klcVar2);
                                    if (klcVar2.getPathName() != null) {
                                        htVar.put(klcVar2.getPathName(), klcVar2);
                                    }
                                    mlcVar3.a = mlcVar3.a;
                                } else if ("group".equals(name)) {
                                    ilc ilcVar3 = new ilc();
                                    TypedArray d4 = maf.d(resources, theme, attributeSet, ue0.c);
                                    float f10 = ilcVar3.c;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "rotation") != null) {
                                        f10 = d4.getFloat(5, f10);
                                    }
                                    ilcVar3.c = f10;
                                    ilcVar3.d = d4.getFloat(1, ilcVar3.d);
                                    ilcVar3.e = d4.getFloat(2, ilcVar3.e);
                                    float f11 = ilcVar3.f;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                                        f11 = d4.getFloat(3, f11);
                                    }
                                    ilcVar3.f = f11;
                                    float f12 = ilcVar3.g;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                                        f12 = d4.getFloat(4, f12);
                                    }
                                    ilcVar3.g = f12;
                                    float f13 = ilcVar3.h;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                                        f13 = d4.getFloat(6, f13);
                                    }
                                    ilcVar3.h = f13;
                                    float f14 = ilcVar3.i;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                                        f14 = d4.getFloat(7, f14);
                                    }
                                    ilcVar3.i = f14;
                                    String string6 = d4.getString(0);
                                    if (string6 != null) {
                                        ilcVar3.k = string6;
                                    }
                                    ilcVar3.c();
                                    d4.recycle();
                                    ilcVar2.b.add(ilcVar3);
                                    arrayDeque.push(ilcVar3);
                                    if (ilcVar3.getGroupName() != null) {
                                        htVar.put(ilcVar3.getGroupName(), ilcVar3);
                                    }
                                    mlcVar3.a = mlcVar3.a;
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
                            this.d = d(mlcVar.c, mlcVar.d);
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
            mlc mlcVar = this.c;
            if (mlcVar != null) {
                llc llcVar = mlcVar.b;
                Boolean bool = llcVar.n;
                if (bool == null) {
                    bool = Boolean.valueOf(llcVar.g.a());
                    llcVar.n = bool;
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
            mlc mlcVar = this.c;
            ?? constantState = new Drawable.ConstantState();
            constantState.c = null;
            constantState.d = w;
            if (mlcVar != null) {
                constantState.a = mlcVar.a;
                llc llcVar = new llc(mlcVar.b);
                constantState.b = llcVar;
                if (mlcVar.b.e != null) {
                    llcVar.e = new Paint(mlcVar.b.e);
                }
                if (mlcVar.b.d != null) {
                    constantState.b.d = new Paint(mlcVar.b.d);
                }
                constantState.c = mlcVar.c;
                constantState.d = mlcVar.d;
                constantState.e = mlcVar.e;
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
        mlc mlcVar = this.c;
        ColorStateList colorStateList = mlcVar.c;
        if (colorStateList != null && (mode = mlcVar.d) != null) {
            this.d = d(colorStateList, mode);
            invalidateSelf();
            z = true;
        } else {
            z = false;
        }
        llc llcVar = mlcVar.b;
        Boolean bool = llcVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(llcVar.g.a());
            llcVar.n = bool;
        }
        if (bool.booleanValue()) {
            boolean b = mlcVar.b.g.b(iArr);
            mlcVar.k |= b;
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
        mlc mlcVar = this.c;
        if (mlcVar.c != colorStateList) {
            mlcVar.c = colorStateList;
            this.d = d(colorStateList, mlcVar.d);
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
        mlc mlcVar = this.c;
        if (mlcVar.d != mode) {
            mlcVar.d = mode;
            this.d = d(mlcVar.c, mode);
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

    public olc(mlc mlcVar) {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        this.c = mlcVar;
        this.d = d(mlcVar.c, mlcVar.d);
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
