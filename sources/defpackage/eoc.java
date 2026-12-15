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
public final class eoc extends cs2 {
    public static final PorterDuff.Mode w = PorterDuff.Mode.SRC_IN;
    public coc c;
    public PorterDuffColorFilter d;
    public ColorFilter e;
    public boolean f;
    public boolean h;
    public final float[] n;
    public final Matrix r;
    public final Rect s;

    public eoc() {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        ?? constantState = new Drawable.ConstantState();
        constantState.c = null;
        constantState.d = w;
        constantState.b = new boc();
        this.c = constantState;
    }

    public static eoc c(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            eoc eocVar = new eoc();
            ThreadLocal threadLocal = vm9.a;
            eocVar.b = resources.getDrawable(i, theme);
            new doc(((Drawable) eocVar.b).getConstantState());
            return eocVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    eoc eocVar2 = new eoc();
                    eocVar2.inflate(resources, xml, asAttributeSet, theme);
                    return eocVar2;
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
                coc cocVar = this.c;
                Bitmap bitmap = cocVar.f;
                if (bitmap == null || min != bitmap.getWidth() || min2 != cocVar.f.getHeight()) {
                    cocVar.f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
                    cocVar.k = true;
                }
                boolean z = this.h;
                coc cocVar2 = this.c;
                if (!z) {
                    cocVar2.f.eraseColor(0);
                    Canvas canvas2 = new Canvas(cocVar2.f);
                    boc bocVar = cocVar2.b;
                    bocVar.a(bocVar.g, boc.p, canvas2, min, min2);
                } else if (cocVar2.k || cocVar2.g != cocVar2.c || cocVar2.h != cocVar2.d || cocVar2.j != cocVar2.e || cocVar2.i != cocVar2.b.getRootAlpha()) {
                    coc cocVar3 = this.c;
                    cocVar3.f.eraseColor(0);
                    Canvas canvas3 = new Canvas(cocVar3.f);
                    boc bocVar2 = cocVar3.b;
                    bocVar2.a(bocVar2.g, boc.p, canvas3, min, min2);
                    coc cocVar4 = this.c;
                    cocVar4.g = cocVar4.c;
                    cocVar4.h = cocVar4.d;
                    cocVar4.i = cocVar4.b.getRootAlpha();
                    cocVar4.j = cocVar4.e;
                    cocVar4.k = false;
                }
                coc cocVar5 = this.c;
                if (cocVar5.b.getRootAlpha() >= 255 && colorFilter == null) {
                    paint = null;
                } else {
                    if (cocVar5.l == null) {
                        Paint paint2 = new Paint();
                        cocVar5.l = paint2;
                        paint2.setFilterBitmap(true);
                    }
                    cocVar5.l.setAlpha(cocVar5.b.getRootAlpha());
                    cocVar5.l.setColorFilter(colorFilter);
                    paint = cocVar5.l;
                }
                canvas.drawBitmap(cocVar5.f, (Rect) null, rect, paint);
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
            return new doc(((Drawable) this.b).getConstantState());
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
        coc cocVar = this.c;
        cocVar.b = new boc();
        TypedArray d = hdf.d(resources, theme, attributeSet, af0.b);
        coc cocVar2 = this.c;
        boc bocVar = cocVar2.b;
        if (!hdf.c(xmlPullParser, "tintMode")) {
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
        cocVar2.d = mode;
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
                    ThreadLocal threadLocal = gp2.a;
                    try {
                        colorStateList = gp2.a(resources2, resources2.getXml(resourceId), theme);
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
            cocVar2.c = colorStateList2;
        }
        boolean z = cocVar2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = d.getBoolean(5, z);
        }
        cocVar2.e = z;
        float f = bocVar.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = d.getFloat(7, f);
        }
        bocVar.j = f;
        float f2 = bocVar.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = d.getFloat(8, f2);
        }
        bocVar.k = f2;
        if (bocVar.j > 0.0f) {
            if (f2 > 0.0f) {
                bocVar.h = d.getDimension(3, bocVar.h);
                float dimension = d.getDimension(2, bocVar.i);
                bocVar.i = dimension;
                if (bocVar.h > 0.0f) {
                    if (dimension > 0.0f) {
                        float alpha = bocVar.getAlpha();
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
                            alpha = d.getFloat(4, alpha);
                        }
                        bocVar.setAlpha(alpha);
                        String string = d.getString(0);
                        if (string != null) {
                            bocVar.m = string;
                            bocVar.o.put(string, bocVar);
                        }
                        d.recycle();
                        cocVar.a = getChangingConfigurations();
                        cocVar.k = true;
                        coc cocVar3 = this.c;
                        boc bocVar2 = cocVar3.b;
                        ArrayDeque arrayDeque = new ArrayDeque();
                        ync yncVar = bocVar2.g;
                        pt ptVar = bocVar2.o;
                        arrayDeque.push(yncVar);
                        int eventType = xmlPullParser.getEventType();
                        int depth = xmlPullParser.getDepth() + 1;
                        boolean z2 = true;
                        while (eventType != i7 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
                            if (eventType == 2) {
                                String name = xmlPullParser.getName();
                                ync yncVar2 = (ync) arrayDeque.peek();
                                i2 = depth;
                                if ("path".equals(name)) {
                                    ?? aocVar = new aoc();
                                    aocVar.e = 0.0f;
                                    aocVar.g = 1.0f;
                                    aocVar.h = 1.0f;
                                    aocVar.i = 0.0f;
                                    aocVar.j = 1.0f;
                                    aocVar.k = 0.0f;
                                    Paint.Cap cap2 = Paint.Cap.BUTT;
                                    aocVar.l = cap2;
                                    Paint.Join join2 = Paint.Join.MITER;
                                    aocVar.m = join2;
                                    aocVar.n = 4.0f;
                                    TypedArray d2 = hdf.d(resources, theme, attributeSet, af0.d);
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                        String string2 = d2.getString(0);
                                        if (string2 != null) {
                                            aocVar.b = string2;
                                        }
                                        String string3 = d2.getString(2);
                                        if (string3 != null) {
                                            aocVar.a = z6f.c(string3);
                                        }
                                        aocVar.f = hdf.a(d2, xmlPullParser, theme, "fillColor", 1);
                                        float f3 = aocVar.h;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                                            f3 = d2.getFloat(12, f3);
                                        }
                                        aocVar.h = f3;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null) {
                                            i5 = d2.getInt(8, -1);
                                        } else {
                                            i5 = -1;
                                        }
                                        Paint.Cap cap3 = aocVar.l;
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
                                        aocVar.l = cap;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null) {
                                            i6 = d2.getInt(9, -1);
                                        } else {
                                            i6 = -1;
                                        }
                                        Paint.Join join3 = aocVar.m;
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
                                        aocVar.m = join;
                                        float f4 = aocVar.n;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                                            f4 = d2.getFloat(10, f4);
                                        }
                                        aocVar.n = f4;
                                        aocVar.d = hdf.a(d2, xmlPullParser, theme, "strokeColor", 3);
                                        float f5 = aocVar.g;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                                            f5 = d2.getFloat(11, f5);
                                        }
                                        aocVar.g = f5;
                                        float f6 = aocVar.e;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                                            f6 = d2.getFloat(4, f6);
                                        }
                                        aocVar.e = f6;
                                        float f7 = aocVar.j;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                                            f7 = d2.getFloat(6, f7);
                                        }
                                        aocVar.j = f7;
                                        float f8 = aocVar.k;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                                            f8 = d2.getFloat(7, f8);
                                        }
                                        aocVar.k = f8;
                                        float f9 = aocVar.i;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                                            f9 = d2.getFloat(5, f9);
                                        }
                                        aocVar.i = f9;
                                        int i9 = aocVar.c;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                                            i9 = d2.getInt(13, i9);
                                        }
                                        aocVar.c = i9;
                                    }
                                    d2.recycle();
                                    yncVar2.b.add(aocVar);
                                    if (aocVar.getPathName() != null) {
                                        ptVar.put(aocVar.getPathName(), aocVar);
                                    }
                                    cocVar3.a = cocVar3.a;
                                    z2 = false;
                                } else if ("clip-path".equals(name)) {
                                    aoc aocVar2 = new aoc();
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                        TypedArray d3 = hdf.d(resources, theme, attributeSet, af0.e);
                                        String string4 = d3.getString(0);
                                        if (string4 != null) {
                                            aocVar2.b = string4;
                                        }
                                        String string5 = d3.getString(1);
                                        if (string5 != null) {
                                            aocVar2.a = z6f.c(string5);
                                        }
                                        if (!hdf.c(xmlPullParser, "fillType")) {
                                            i4 = 0;
                                        } else {
                                            i4 = d3.getInt(2, 0);
                                        }
                                        aocVar2.c = i4;
                                        d3.recycle();
                                    }
                                    yncVar2.b.add(aocVar2);
                                    if (aocVar2.getPathName() != null) {
                                        ptVar.put(aocVar2.getPathName(), aocVar2);
                                    }
                                    cocVar3.a = cocVar3.a;
                                } else if ("group".equals(name)) {
                                    ync yncVar3 = new ync();
                                    TypedArray d4 = hdf.d(resources, theme, attributeSet, af0.c);
                                    float f10 = yncVar3.c;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "rotation") != null) {
                                        f10 = d4.getFloat(5, f10);
                                    }
                                    yncVar3.c = f10;
                                    yncVar3.d = d4.getFloat(1, yncVar3.d);
                                    yncVar3.e = d4.getFloat(2, yncVar3.e);
                                    float f11 = yncVar3.f;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                                        f11 = d4.getFloat(3, f11);
                                    }
                                    yncVar3.f = f11;
                                    float f12 = yncVar3.g;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                                        f12 = d4.getFloat(4, f12);
                                    }
                                    yncVar3.g = f12;
                                    float f13 = yncVar3.h;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                                        f13 = d4.getFloat(6, f13);
                                    }
                                    yncVar3.h = f13;
                                    float f14 = yncVar3.i;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                                        f14 = d4.getFloat(7, f14);
                                    }
                                    yncVar3.i = f14;
                                    String string6 = d4.getString(0);
                                    if (string6 != null) {
                                        yncVar3.k = string6;
                                    }
                                    yncVar3.c();
                                    d4.recycle();
                                    yncVar2.b.add(yncVar3);
                                    arrayDeque.push(yncVar3);
                                    if (yncVar3.getGroupName() != null) {
                                        ptVar.put(yncVar3.getGroupName(), yncVar3);
                                    }
                                    cocVar3.a = cocVar3.a;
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
                            this.d = d(cocVar.c, cocVar.d);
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
            coc cocVar = this.c;
            if (cocVar != null) {
                boc bocVar = cocVar.b;
                Boolean bool = bocVar.n;
                if (bool == null) {
                    bool = Boolean.valueOf(bocVar.g.a());
                    bocVar.n = bool;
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
            coc cocVar = this.c;
            ?? constantState = new Drawable.ConstantState();
            constantState.c = null;
            constantState.d = w;
            if (cocVar != null) {
                constantState.a = cocVar.a;
                boc bocVar = new boc(cocVar.b);
                constantState.b = bocVar;
                if (cocVar.b.e != null) {
                    bocVar.e = new Paint(cocVar.b.e);
                }
                if (cocVar.b.d != null) {
                    constantState.b.d = new Paint(cocVar.b.d);
                }
                constantState.c = cocVar.c;
                constantState.d = cocVar.d;
                constantState.e = cocVar.e;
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
        coc cocVar = this.c;
        ColorStateList colorStateList = cocVar.c;
        if (colorStateList != null && (mode = cocVar.d) != null) {
            this.d = d(colorStateList, mode);
            invalidateSelf();
            z = true;
        } else {
            z = false;
        }
        boc bocVar = cocVar.b;
        Boolean bool = bocVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(bocVar.g.a());
            bocVar.n = bool;
        }
        if (bool.booleanValue()) {
            boolean b = cocVar.b.g.b(iArr);
            cocVar.k |= b;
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
        coc cocVar = this.c;
        if (cocVar.c != colorStateList) {
            cocVar.c = colorStateList;
            this.d = d(colorStateList, cocVar.d);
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
        coc cocVar = this.c;
        if (cocVar.d != mode) {
            cocVar.d = mode;
            this.d = d(cocVar.c, mode);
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

    public eoc(coc cocVar) {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        this.c = cocVar;
        this.d = d(cocVar.c, cocVar.d);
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
