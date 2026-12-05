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
public final class hlc extends ir2 {
    public static final PorterDuff.Mode w = PorterDuff.Mode.SRC_IN;
    public flc c;
    public PorterDuffColorFilter d;
    public ColorFilter e;
    public boolean f;
    public boolean h;
    public final float[] n;
    public final Matrix r;
    public final Rect s;

    public hlc() {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        ?? constantState = new Drawable.ConstantState();
        constantState.c = null;
        constantState.d = w;
        constantState.b = new elc();
        this.c = constantState;
    }

    public static hlc c(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            hlc hlcVar = new hlc();
            ThreadLocal threadLocal = pk9.a;
            hlcVar.b = resources.getDrawable(i, theme);
            new glc(((Drawable) hlcVar.b).getConstantState());
            return hlcVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    hlc hlcVar2 = new hlc();
                    hlcVar2.inflate(resources, xml, asAttributeSet, theme);
                    return hlcVar2;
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
                flc flcVar = this.c;
                Bitmap bitmap = flcVar.f;
                if (bitmap == null || min != bitmap.getWidth() || min2 != flcVar.f.getHeight()) {
                    flcVar.f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
                    flcVar.k = true;
                }
                boolean z = this.h;
                flc flcVar2 = this.c;
                if (!z) {
                    flcVar2.f.eraseColor(0);
                    Canvas canvas2 = new Canvas(flcVar2.f);
                    elc elcVar = flcVar2.b;
                    elcVar.a(elcVar.g, elc.p, canvas2, min, min2);
                } else if (flcVar2.k || flcVar2.g != flcVar2.c || flcVar2.h != flcVar2.d || flcVar2.j != flcVar2.e || flcVar2.i != flcVar2.b.getRootAlpha()) {
                    flc flcVar3 = this.c;
                    flcVar3.f.eraseColor(0);
                    Canvas canvas3 = new Canvas(flcVar3.f);
                    elc elcVar2 = flcVar3.b;
                    elcVar2.a(elcVar2.g, elc.p, canvas3, min, min2);
                    flc flcVar4 = this.c;
                    flcVar4.g = flcVar4.c;
                    flcVar4.h = flcVar4.d;
                    flcVar4.i = flcVar4.b.getRootAlpha();
                    flcVar4.j = flcVar4.e;
                    flcVar4.k = false;
                }
                flc flcVar5 = this.c;
                if (flcVar5.b.getRootAlpha() >= 255 && colorFilter == null) {
                    paint = null;
                } else {
                    if (flcVar5.l == null) {
                        Paint paint2 = new Paint();
                        flcVar5.l = paint2;
                        paint2.setFilterBitmap(true);
                    }
                    flcVar5.l.setAlpha(flcVar5.b.getRootAlpha());
                    flcVar5.l.setColorFilter(colorFilter);
                    paint = flcVar5.l;
                }
                canvas.drawBitmap(flcVar5.f, (Rect) null, rect, paint);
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
            return new glc(((Drawable) this.b).getConstantState());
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
        flc flcVar = this.c;
        flcVar.b = new elc();
        TypedArray d = gaf.d(resources, theme, attributeSet, pe0.b);
        flc flcVar2 = this.c;
        elc elcVar = flcVar2.b;
        if (!gaf.c(xmlPullParser, "tintMode")) {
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
        flcVar2.d = mode;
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
                    ThreadLocal threadLocal = lo2.a;
                    try {
                        colorStateList = lo2.a(resources2, resources2.getXml(resourceId), theme);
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
            flcVar2.c = colorStateList2;
        }
        boolean z = flcVar2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = d.getBoolean(5, z);
        }
        flcVar2.e = z;
        float f = elcVar.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = d.getFloat(7, f);
        }
        elcVar.j = f;
        float f2 = elcVar.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = d.getFloat(8, f2);
        }
        elcVar.k = f2;
        if (elcVar.j > 0.0f) {
            if (f2 > 0.0f) {
                elcVar.h = d.getDimension(3, elcVar.h);
                float dimension = d.getDimension(2, elcVar.i);
                elcVar.i = dimension;
                if (elcVar.h > 0.0f) {
                    if (dimension > 0.0f) {
                        float alpha = elcVar.getAlpha();
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
                            alpha = d.getFloat(4, alpha);
                        }
                        elcVar.setAlpha(alpha);
                        String string = d.getString(0);
                        if (string != null) {
                            elcVar.m = string;
                            elcVar.o.put(string, elcVar);
                        }
                        d.recycle();
                        flcVar.a = getChangingConfigurations();
                        flcVar.k = true;
                        flc flcVar3 = this.c;
                        elc elcVar2 = flcVar3.b;
                        ArrayDeque arrayDeque = new ArrayDeque();
                        blc blcVar = elcVar2.g;
                        ct ctVar = elcVar2.o;
                        arrayDeque.push(blcVar);
                        int eventType = xmlPullParser.getEventType();
                        int depth = xmlPullParser.getDepth() + 1;
                        boolean z2 = true;
                        while (eventType != i7 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
                            if (eventType == 2) {
                                String name = xmlPullParser.getName();
                                blc blcVar2 = (blc) arrayDeque.peek();
                                i2 = depth;
                                if ("path".equals(name)) {
                                    ?? dlcVar = new dlc();
                                    dlcVar.e = 0.0f;
                                    dlcVar.g = 1.0f;
                                    dlcVar.h = 1.0f;
                                    dlcVar.i = 0.0f;
                                    dlcVar.j = 1.0f;
                                    dlcVar.k = 0.0f;
                                    Paint.Cap cap2 = Paint.Cap.BUTT;
                                    dlcVar.l = cap2;
                                    Paint.Join join2 = Paint.Join.MITER;
                                    dlcVar.m = join2;
                                    dlcVar.n = 4.0f;
                                    TypedArray d2 = gaf.d(resources, theme, attributeSet, pe0.d);
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                        String string2 = d2.getString(0);
                                        if (string2 != null) {
                                            dlcVar.b = string2;
                                        }
                                        String string3 = d2.getString(2);
                                        if (string3 != null) {
                                            dlcVar.a = y3f.c(string3);
                                        }
                                        dlcVar.f = gaf.a(d2, xmlPullParser, theme, "fillColor", 1);
                                        float f3 = dlcVar.h;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                                            f3 = d2.getFloat(12, f3);
                                        }
                                        dlcVar.h = f3;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null) {
                                            i5 = d2.getInt(8, -1);
                                        } else {
                                            i5 = -1;
                                        }
                                        Paint.Cap cap3 = dlcVar.l;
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
                                        dlcVar.l = cap;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null) {
                                            i6 = d2.getInt(9, -1);
                                        } else {
                                            i6 = -1;
                                        }
                                        Paint.Join join3 = dlcVar.m;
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
                                        dlcVar.m = join;
                                        float f4 = dlcVar.n;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                                            f4 = d2.getFloat(10, f4);
                                        }
                                        dlcVar.n = f4;
                                        dlcVar.d = gaf.a(d2, xmlPullParser, theme, "strokeColor", 3);
                                        float f5 = dlcVar.g;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                                            f5 = d2.getFloat(11, f5);
                                        }
                                        dlcVar.g = f5;
                                        float f6 = dlcVar.e;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                                            f6 = d2.getFloat(4, f6);
                                        }
                                        dlcVar.e = f6;
                                        float f7 = dlcVar.j;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                                            f7 = d2.getFloat(6, f7);
                                        }
                                        dlcVar.j = f7;
                                        float f8 = dlcVar.k;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                                            f8 = d2.getFloat(7, f8);
                                        }
                                        dlcVar.k = f8;
                                        float f9 = dlcVar.i;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                                            f9 = d2.getFloat(5, f9);
                                        }
                                        dlcVar.i = f9;
                                        int i9 = dlcVar.c;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                                            i9 = d2.getInt(13, i9);
                                        }
                                        dlcVar.c = i9;
                                    }
                                    d2.recycle();
                                    blcVar2.b.add(dlcVar);
                                    if (dlcVar.getPathName() != null) {
                                        ctVar.put(dlcVar.getPathName(), dlcVar);
                                    }
                                    flcVar3.a = flcVar3.a;
                                    z2 = false;
                                } else if ("clip-path".equals(name)) {
                                    dlc dlcVar2 = new dlc();
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                        TypedArray d3 = gaf.d(resources, theme, attributeSet, pe0.e);
                                        String string4 = d3.getString(0);
                                        if (string4 != null) {
                                            dlcVar2.b = string4;
                                        }
                                        String string5 = d3.getString(1);
                                        if (string5 != null) {
                                            dlcVar2.a = y3f.c(string5);
                                        }
                                        if (!gaf.c(xmlPullParser, "fillType")) {
                                            i4 = 0;
                                        } else {
                                            i4 = d3.getInt(2, 0);
                                        }
                                        dlcVar2.c = i4;
                                        d3.recycle();
                                    }
                                    blcVar2.b.add(dlcVar2);
                                    if (dlcVar2.getPathName() != null) {
                                        ctVar.put(dlcVar2.getPathName(), dlcVar2);
                                    }
                                    flcVar3.a = flcVar3.a;
                                } else if ("group".equals(name)) {
                                    blc blcVar3 = new blc();
                                    TypedArray d4 = gaf.d(resources, theme, attributeSet, pe0.c);
                                    float f10 = blcVar3.c;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "rotation") != null) {
                                        f10 = d4.getFloat(5, f10);
                                    }
                                    blcVar3.c = f10;
                                    blcVar3.d = d4.getFloat(1, blcVar3.d);
                                    blcVar3.e = d4.getFloat(2, blcVar3.e);
                                    float f11 = blcVar3.f;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                                        f11 = d4.getFloat(3, f11);
                                    }
                                    blcVar3.f = f11;
                                    float f12 = blcVar3.g;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                                        f12 = d4.getFloat(4, f12);
                                    }
                                    blcVar3.g = f12;
                                    float f13 = blcVar3.h;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                                        f13 = d4.getFloat(6, f13);
                                    }
                                    blcVar3.h = f13;
                                    float f14 = blcVar3.i;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                                        f14 = d4.getFloat(7, f14);
                                    }
                                    blcVar3.i = f14;
                                    String string6 = d4.getString(0);
                                    if (string6 != null) {
                                        blcVar3.k = string6;
                                    }
                                    blcVar3.c();
                                    d4.recycle();
                                    blcVar2.b.add(blcVar3);
                                    arrayDeque.push(blcVar3);
                                    if (blcVar3.getGroupName() != null) {
                                        ctVar.put(blcVar3.getGroupName(), blcVar3);
                                    }
                                    flcVar3.a = flcVar3.a;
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
                            this.d = d(flcVar.c, flcVar.d);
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
            flc flcVar = this.c;
            if (flcVar != null) {
                elc elcVar = flcVar.b;
                Boolean bool = elcVar.n;
                if (bool == null) {
                    bool = Boolean.valueOf(elcVar.g.a());
                    elcVar.n = bool;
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
            flc flcVar = this.c;
            ?? constantState = new Drawable.ConstantState();
            constantState.c = null;
            constantState.d = w;
            if (flcVar != null) {
                constantState.a = flcVar.a;
                elc elcVar = new elc(flcVar.b);
                constantState.b = elcVar;
                if (flcVar.b.e != null) {
                    elcVar.e = new Paint(flcVar.b.e);
                }
                if (flcVar.b.d != null) {
                    constantState.b.d = new Paint(flcVar.b.d);
                }
                constantState.c = flcVar.c;
                constantState.d = flcVar.d;
                constantState.e = flcVar.e;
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
        flc flcVar = this.c;
        ColorStateList colorStateList = flcVar.c;
        if (colorStateList != null && (mode = flcVar.d) != null) {
            this.d = d(colorStateList, mode);
            invalidateSelf();
            z = true;
        } else {
            z = false;
        }
        elc elcVar = flcVar.b;
        Boolean bool = elcVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(elcVar.g.a());
            elcVar.n = bool;
        }
        if (bool.booleanValue()) {
            boolean b = flcVar.b.g.b(iArr);
            flcVar.k |= b;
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
        flc flcVar = this.c;
        if (flcVar.c != colorStateList) {
            flcVar.c = colorStateList;
            this.d = d(colorStateList, flcVar.d);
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
        flc flcVar = this.c;
        if (flcVar.d != mode) {
            flcVar.d = mode;
            this.d = d(flcVar.c, mode);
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

    public hlc(flc flcVar) {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        this.c = flcVar;
        this.d = d(flcVar.c, flcVar.d);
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
