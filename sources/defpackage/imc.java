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
public final class imc extends rr2 {
    public static final PorterDuff.Mode w = PorterDuff.Mode.SRC_IN;
    public gmc c;
    public PorterDuffColorFilter d;
    public ColorFilter e;
    public boolean f;
    public boolean h;
    public final float[] n;
    public final Matrix r;
    public final Rect s;

    public imc() {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        ?? constantState = new Drawable.ConstantState();
        constantState.c = null;
        constantState.d = w;
        constantState.b = new fmc();
        this.c = constantState;
    }

    public static imc c(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            imc imcVar = new imc();
            ThreadLocal threadLocal = ul9.a;
            imcVar.b = resources.getDrawable(i, theme);
            new hmc(((Drawable) imcVar.b).getConstantState());
            return imcVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    imc imcVar2 = new imc();
                    imcVar2.inflate(resources, xml, asAttributeSet, theme);
                    return imcVar2;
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
                gmc gmcVar = this.c;
                Bitmap bitmap = gmcVar.f;
                if (bitmap == null || min != bitmap.getWidth() || min2 != gmcVar.f.getHeight()) {
                    gmcVar.f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
                    gmcVar.k = true;
                }
                boolean z = this.h;
                gmc gmcVar2 = this.c;
                if (!z) {
                    gmcVar2.f.eraseColor(0);
                    Canvas canvas2 = new Canvas(gmcVar2.f);
                    fmc fmcVar = gmcVar2.b;
                    fmcVar.a(fmcVar.g, fmc.p, canvas2, min, min2);
                } else if (gmcVar2.k || gmcVar2.g != gmcVar2.c || gmcVar2.h != gmcVar2.d || gmcVar2.j != gmcVar2.e || gmcVar2.i != gmcVar2.b.getRootAlpha()) {
                    gmc gmcVar3 = this.c;
                    gmcVar3.f.eraseColor(0);
                    Canvas canvas3 = new Canvas(gmcVar3.f);
                    fmc fmcVar2 = gmcVar3.b;
                    fmcVar2.a(fmcVar2.g, fmc.p, canvas3, min, min2);
                    gmc gmcVar4 = this.c;
                    gmcVar4.g = gmcVar4.c;
                    gmcVar4.h = gmcVar4.d;
                    gmcVar4.i = gmcVar4.b.getRootAlpha();
                    gmcVar4.j = gmcVar4.e;
                    gmcVar4.k = false;
                }
                gmc gmcVar5 = this.c;
                if (gmcVar5.b.getRootAlpha() >= 255 && colorFilter == null) {
                    paint = null;
                } else {
                    if (gmcVar5.l == null) {
                        Paint paint2 = new Paint();
                        gmcVar5.l = paint2;
                        paint2.setFilterBitmap(true);
                    }
                    gmcVar5.l.setAlpha(gmcVar5.b.getRootAlpha());
                    gmcVar5.l.setColorFilter(colorFilter);
                    paint = gmcVar5.l;
                }
                canvas.drawBitmap(gmcVar5.f, (Rect) null, rect, paint);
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
            return new hmc(((Drawable) this.b).getConstantState());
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
        gmc gmcVar = this.c;
        gmcVar.b = new fmc();
        TypedArray d = ibf.d(resources, theme, attributeSet, ze0.b);
        gmc gmcVar2 = this.c;
        fmc fmcVar = gmcVar2.b;
        if (!ibf.c(xmlPullParser, "tintMode")) {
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
        gmcVar2.d = mode;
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
                    ThreadLocal threadLocal = uo2.a;
                    try {
                        colorStateList = uo2.a(resources2, resources2.getXml(resourceId), theme);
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
            gmcVar2.c = colorStateList2;
        }
        boolean z = gmcVar2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = d.getBoolean(5, z);
        }
        gmcVar2.e = z;
        float f = fmcVar.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = d.getFloat(7, f);
        }
        fmcVar.j = f;
        float f2 = fmcVar.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = d.getFloat(8, f2);
        }
        fmcVar.k = f2;
        if (fmcVar.j > 0.0f) {
            if (f2 > 0.0f) {
                fmcVar.h = d.getDimension(3, fmcVar.h);
                float dimension = d.getDimension(2, fmcVar.i);
                fmcVar.i = dimension;
                if (fmcVar.h > 0.0f) {
                    if (dimension > 0.0f) {
                        float alpha = fmcVar.getAlpha();
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
                            alpha = d.getFloat(4, alpha);
                        }
                        fmcVar.setAlpha(alpha);
                        String string = d.getString(0);
                        if (string != null) {
                            fmcVar.m = string;
                            fmcVar.o.put(string, fmcVar);
                        }
                        d.recycle();
                        gmcVar.a = getChangingConfigurations();
                        gmcVar.k = true;
                        gmc gmcVar3 = this.c;
                        fmc fmcVar2 = gmcVar3.b;
                        ArrayDeque arrayDeque = new ArrayDeque();
                        cmc cmcVar = fmcVar2.g;
                        ot otVar = fmcVar2.o;
                        arrayDeque.push(cmcVar);
                        int eventType = xmlPullParser.getEventType();
                        int depth = xmlPullParser.getDepth() + 1;
                        boolean z2 = true;
                        while (eventType != i7 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
                            if (eventType == 2) {
                                String name = xmlPullParser.getName();
                                cmc cmcVar2 = (cmc) arrayDeque.peek();
                                i2 = depth;
                                if ("path".equals(name)) {
                                    ?? emcVar = new emc();
                                    emcVar.e = 0.0f;
                                    emcVar.g = 1.0f;
                                    emcVar.h = 1.0f;
                                    emcVar.i = 0.0f;
                                    emcVar.j = 1.0f;
                                    emcVar.k = 0.0f;
                                    Paint.Cap cap2 = Paint.Cap.BUTT;
                                    emcVar.l = cap2;
                                    Paint.Join join2 = Paint.Join.MITER;
                                    emcVar.m = join2;
                                    emcVar.n = 4.0f;
                                    TypedArray d2 = ibf.d(resources, theme, attributeSet, ze0.d);
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                        String string2 = d2.getString(0);
                                        if (string2 != null) {
                                            emcVar.b = string2;
                                        }
                                        String string3 = d2.getString(2);
                                        if (string3 != null) {
                                            emcVar.a = x4f.c(string3);
                                        }
                                        emcVar.f = ibf.a(d2, xmlPullParser, theme, "fillColor", 1);
                                        float f3 = emcVar.h;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                                            f3 = d2.getFloat(12, f3);
                                        }
                                        emcVar.h = f3;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null) {
                                            i5 = d2.getInt(8, -1);
                                        } else {
                                            i5 = -1;
                                        }
                                        Paint.Cap cap3 = emcVar.l;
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
                                        emcVar.l = cap;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null) {
                                            i6 = d2.getInt(9, -1);
                                        } else {
                                            i6 = -1;
                                        }
                                        Paint.Join join3 = emcVar.m;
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
                                        emcVar.m = join;
                                        float f4 = emcVar.n;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                                            f4 = d2.getFloat(10, f4);
                                        }
                                        emcVar.n = f4;
                                        emcVar.d = ibf.a(d2, xmlPullParser, theme, "strokeColor", 3);
                                        float f5 = emcVar.g;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                                            f5 = d2.getFloat(11, f5);
                                        }
                                        emcVar.g = f5;
                                        float f6 = emcVar.e;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                                            f6 = d2.getFloat(4, f6);
                                        }
                                        emcVar.e = f6;
                                        float f7 = emcVar.j;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                                            f7 = d2.getFloat(6, f7);
                                        }
                                        emcVar.j = f7;
                                        float f8 = emcVar.k;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                                            f8 = d2.getFloat(7, f8);
                                        }
                                        emcVar.k = f8;
                                        float f9 = emcVar.i;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                                            f9 = d2.getFloat(5, f9);
                                        }
                                        emcVar.i = f9;
                                        int i9 = emcVar.c;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                                            i9 = d2.getInt(13, i9);
                                        }
                                        emcVar.c = i9;
                                    }
                                    d2.recycle();
                                    cmcVar2.b.add(emcVar);
                                    if (emcVar.getPathName() != null) {
                                        otVar.put(emcVar.getPathName(), emcVar);
                                    }
                                    gmcVar3.a = gmcVar3.a;
                                    z2 = false;
                                } else if ("clip-path".equals(name)) {
                                    emc emcVar2 = new emc();
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                        TypedArray d3 = ibf.d(resources, theme, attributeSet, ze0.e);
                                        String string4 = d3.getString(0);
                                        if (string4 != null) {
                                            emcVar2.b = string4;
                                        }
                                        String string5 = d3.getString(1);
                                        if (string5 != null) {
                                            emcVar2.a = x4f.c(string5);
                                        }
                                        if (!ibf.c(xmlPullParser, "fillType")) {
                                            i4 = 0;
                                        } else {
                                            i4 = d3.getInt(2, 0);
                                        }
                                        emcVar2.c = i4;
                                        d3.recycle();
                                    }
                                    cmcVar2.b.add(emcVar2);
                                    if (emcVar2.getPathName() != null) {
                                        otVar.put(emcVar2.getPathName(), emcVar2);
                                    }
                                    gmcVar3.a = gmcVar3.a;
                                } else if ("group".equals(name)) {
                                    cmc cmcVar3 = new cmc();
                                    TypedArray d4 = ibf.d(resources, theme, attributeSet, ze0.c);
                                    float f10 = cmcVar3.c;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "rotation") != null) {
                                        f10 = d4.getFloat(5, f10);
                                    }
                                    cmcVar3.c = f10;
                                    cmcVar3.d = d4.getFloat(1, cmcVar3.d);
                                    cmcVar3.e = d4.getFloat(2, cmcVar3.e);
                                    float f11 = cmcVar3.f;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                                        f11 = d4.getFloat(3, f11);
                                    }
                                    cmcVar3.f = f11;
                                    float f12 = cmcVar3.g;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                                        f12 = d4.getFloat(4, f12);
                                    }
                                    cmcVar3.g = f12;
                                    float f13 = cmcVar3.h;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                                        f13 = d4.getFloat(6, f13);
                                    }
                                    cmcVar3.h = f13;
                                    float f14 = cmcVar3.i;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                                        f14 = d4.getFloat(7, f14);
                                    }
                                    cmcVar3.i = f14;
                                    String string6 = d4.getString(0);
                                    if (string6 != null) {
                                        cmcVar3.k = string6;
                                    }
                                    cmcVar3.c();
                                    d4.recycle();
                                    cmcVar2.b.add(cmcVar3);
                                    arrayDeque.push(cmcVar3);
                                    if (cmcVar3.getGroupName() != null) {
                                        otVar.put(cmcVar3.getGroupName(), cmcVar3);
                                    }
                                    gmcVar3.a = gmcVar3.a;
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
                            this.d = d(gmcVar.c, gmcVar.d);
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
            gmc gmcVar = this.c;
            if (gmcVar != null) {
                fmc fmcVar = gmcVar.b;
                Boolean bool = fmcVar.n;
                if (bool == null) {
                    bool = Boolean.valueOf(fmcVar.g.a());
                    fmcVar.n = bool;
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
            gmc gmcVar = this.c;
            ?? constantState = new Drawable.ConstantState();
            constantState.c = null;
            constantState.d = w;
            if (gmcVar != null) {
                constantState.a = gmcVar.a;
                fmc fmcVar = new fmc(gmcVar.b);
                constantState.b = fmcVar;
                if (gmcVar.b.e != null) {
                    fmcVar.e = new Paint(gmcVar.b.e);
                }
                if (gmcVar.b.d != null) {
                    constantState.b.d = new Paint(gmcVar.b.d);
                }
                constantState.c = gmcVar.c;
                constantState.d = gmcVar.d;
                constantState.e = gmcVar.e;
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
        gmc gmcVar = this.c;
        ColorStateList colorStateList = gmcVar.c;
        if (colorStateList != null && (mode = gmcVar.d) != null) {
            this.d = d(colorStateList, mode);
            invalidateSelf();
            z = true;
        } else {
            z = false;
        }
        fmc fmcVar = gmcVar.b;
        Boolean bool = fmcVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(fmcVar.g.a());
            fmcVar.n = bool;
        }
        if (bool.booleanValue()) {
            boolean b = gmcVar.b.g.b(iArr);
            gmcVar.k |= b;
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
        gmc gmcVar = this.c;
        if (gmcVar.c != colorStateList) {
            gmcVar.c = colorStateList;
            this.d = d(colorStateList, gmcVar.d);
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
        gmc gmcVar = this.c;
        if (gmcVar.d != mode) {
            gmcVar.d = mode;
            this.d = d(gmcVar.c, mode);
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

    public imc(gmc gmcVar) {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        this.c = gmcVar;
        this.d = d(gmcVar.c, gmcVar.d);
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
