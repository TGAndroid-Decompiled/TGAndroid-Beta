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
public final class qhc extends bq2 {
    public static final PorterDuff.Mode w = PorterDuff.Mode.SRC_IN;
    public ohc c;
    public PorterDuffColorFilter d;
    public ColorFilter e;
    public boolean f;
    public boolean h;
    public final float[] n;
    public final Matrix r;
    public final Rect s;

    public qhc() {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        ?? constantState = new Drawable.ConstantState();
        constantState.c = null;
        constantState.d = w;
        constantState.b = new nhc();
        this.c = constantState;
    }

    public static qhc c(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            qhc qhcVar = new qhc();
            ThreadLocal threadLocal = ph9.a;
            qhcVar.b = resources.getDrawable(i, theme);
            new phc(((Drawable) qhcVar.b).getConstantState());
            return qhcVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    qhc qhcVar2 = new qhc();
                    qhcVar2.inflate(resources, xml, asAttributeSet, theme);
                    return qhcVar2;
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
                ohc ohcVar = this.c;
                Bitmap bitmap = ohcVar.f;
                if (bitmap == null || min != bitmap.getWidth() || min2 != ohcVar.f.getHeight()) {
                    ohcVar.f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
                    ohcVar.k = true;
                }
                boolean z = this.h;
                ohc ohcVar2 = this.c;
                if (!z) {
                    ohcVar2.f.eraseColor(0);
                    Canvas canvas2 = new Canvas(ohcVar2.f);
                    nhc nhcVar = ohcVar2.b;
                    nhcVar.a(nhcVar.g, nhc.p, canvas2, min, min2);
                } else if (ohcVar2.k || ohcVar2.g != ohcVar2.c || ohcVar2.h != ohcVar2.d || ohcVar2.j != ohcVar2.e || ohcVar2.i != ohcVar2.b.getRootAlpha()) {
                    ohc ohcVar3 = this.c;
                    ohcVar3.f.eraseColor(0);
                    Canvas canvas3 = new Canvas(ohcVar3.f);
                    nhc nhcVar2 = ohcVar3.b;
                    nhcVar2.a(nhcVar2.g, nhc.p, canvas3, min, min2);
                    ohc ohcVar4 = this.c;
                    ohcVar4.g = ohcVar4.c;
                    ohcVar4.h = ohcVar4.d;
                    ohcVar4.i = ohcVar4.b.getRootAlpha();
                    ohcVar4.j = ohcVar4.e;
                    ohcVar4.k = false;
                }
                ohc ohcVar5 = this.c;
                if (ohcVar5.b.getRootAlpha() >= 255 && colorFilter == null) {
                    paint = null;
                } else {
                    if (ohcVar5.l == null) {
                        Paint paint2 = new Paint();
                        ohcVar5.l = paint2;
                        paint2.setFilterBitmap(true);
                    }
                    ohcVar5.l.setAlpha(ohcVar5.b.getRootAlpha());
                    ohcVar5.l.setColorFilter(colorFilter);
                    paint = ohcVar5.l;
                }
                canvas.drawBitmap(ohcVar5.f, (Rect) null, rect, paint);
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
            return new phc(((Drawable) this.b).getConstantState());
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
        ohc ohcVar = this.c;
        ohcVar.b = new nhc();
        TypedArray d = g6f.d(resources, theme, attributeSet, rd0.b);
        ohc ohcVar2 = this.c;
        nhc nhcVar = ohcVar2.b;
        if (!g6f.c(xmlPullParser, "tintMode")) {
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
        ohcVar2.d = mode;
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
                    ThreadLocal threadLocal = en2.a;
                    try {
                        colorStateList = en2.a(resources2, resources2.getXml(resourceId), theme);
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
            ohcVar2.c = colorStateList2;
        }
        boolean z = ohcVar2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = d.getBoolean(5, z);
        }
        ohcVar2.e = z;
        float f = nhcVar.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = d.getFloat(7, f);
        }
        nhcVar.j = f;
        float f2 = nhcVar.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = d.getFloat(8, f2);
        }
        nhcVar.k = f2;
        if (nhcVar.j > 0.0f) {
            if (f2 > 0.0f) {
                nhcVar.h = d.getDimension(3, nhcVar.h);
                float dimension = d.getDimension(2, nhcVar.i);
                nhcVar.i = dimension;
                if (nhcVar.h > 0.0f) {
                    if (dimension > 0.0f) {
                        float alpha = nhcVar.getAlpha();
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
                            alpha = d.getFloat(4, alpha);
                        }
                        nhcVar.setAlpha(alpha);
                        String string = d.getString(0);
                        if (string != null) {
                            nhcVar.m = string;
                            nhcVar.o.put(string, nhcVar);
                        }
                        d.recycle();
                        ohcVar.a = getChangingConfigurations();
                        ohcVar.k = true;
                        ohc ohcVar3 = this.c;
                        nhc nhcVar2 = ohcVar3.b;
                        ArrayDeque arrayDeque = new ArrayDeque();
                        khc khcVar = nhcVar2.g;
                        ps psVar = nhcVar2.o;
                        arrayDeque.push(khcVar);
                        int eventType = xmlPullParser.getEventType();
                        int depth = xmlPullParser.getDepth() + 1;
                        boolean z2 = true;
                        while (eventType != i7 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
                            if (eventType == 2) {
                                String name = xmlPullParser.getName();
                                khc khcVar2 = (khc) arrayDeque.peek();
                                i2 = depth;
                                if ("path".equals(name)) {
                                    ?? mhcVar = new mhc();
                                    mhcVar.e = 0.0f;
                                    mhcVar.g = 1.0f;
                                    mhcVar.h = 1.0f;
                                    mhcVar.i = 0.0f;
                                    mhcVar.j = 1.0f;
                                    mhcVar.k = 0.0f;
                                    Paint.Cap cap2 = Paint.Cap.BUTT;
                                    mhcVar.l = cap2;
                                    Paint.Join join2 = Paint.Join.MITER;
                                    mhcVar.m = join2;
                                    mhcVar.n = 4.0f;
                                    TypedArray d2 = g6f.d(resources, theme, attributeSet, rd0.d);
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                        String string2 = d2.getString(0);
                                        if (string2 != null) {
                                            mhcVar.b = string2;
                                        }
                                        String string3 = d2.getString(2);
                                        if (string3 != null) {
                                            mhcVar.a = zze.c(string3);
                                        }
                                        mhcVar.f = g6f.a(d2, xmlPullParser, theme, "fillColor", 1);
                                        float f3 = mhcVar.h;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                                            f3 = d2.getFloat(12, f3);
                                        }
                                        mhcVar.h = f3;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null) {
                                            i5 = d2.getInt(8, -1);
                                        } else {
                                            i5 = -1;
                                        }
                                        Paint.Cap cap3 = mhcVar.l;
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
                                        mhcVar.l = cap;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null) {
                                            i6 = d2.getInt(9, -1);
                                        } else {
                                            i6 = -1;
                                        }
                                        Paint.Join join3 = mhcVar.m;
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
                                        mhcVar.m = join;
                                        float f4 = mhcVar.n;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                                            f4 = d2.getFloat(10, f4);
                                        }
                                        mhcVar.n = f4;
                                        mhcVar.d = g6f.a(d2, xmlPullParser, theme, "strokeColor", 3);
                                        float f5 = mhcVar.g;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                                            f5 = d2.getFloat(11, f5);
                                        }
                                        mhcVar.g = f5;
                                        float f6 = mhcVar.e;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                                            f6 = d2.getFloat(4, f6);
                                        }
                                        mhcVar.e = f6;
                                        float f7 = mhcVar.j;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                                            f7 = d2.getFloat(6, f7);
                                        }
                                        mhcVar.j = f7;
                                        float f8 = mhcVar.k;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                                            f8 = d2.getFloat(7, f8);
                                        }
                                        mhcVar.k = f8;
                                        float f9 = mhcVar.i;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                                            f9 = d2.getFloat(5, f9);
                                        }
                                        mhcVar.i = f9;
                                        int i9 = mhcVar.c;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                                            i9 = d2.getInt(13, i9);
                                        }
                                        mhcVar.c = i9;
                                    }
                                    d2.recycle();
                                    khcVar2.b.add(mhcVar);
                                    if (mhcVar.getPathName() != null) {
                                        psVar.put(mhcVar.getPathName(), mhcVar);
                                    }
                                    ohcVar3.a = ohcVar3.a;
                                    z2 = false;
                                } else if ("clip-path".equals(name)) {
                                    mhc mhcVar2 = new mhc();
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                        TypedArray d3 = g6f.d(resources, theme, attributeSet, rd0.e);
                                        String string4 = d3.getString(0);
                                        if (string4 != null) {
                                            mhcVar2.b = string4;
                                        }
                                        String string5 = d3.getString(1);
                                        if (string5 != null) {
                                            mhcVar2.a = zze.c(string5);
                                        }
                                        if (!g6f.c(xmlPullParser, "fillType")) {
                                            i4 = 0;
                                        } else {
                                            i4 = d3.getInt(2, 0);
                                        }
                                        mhcVar2.c = i4;
                                        d3.recycle();
                                    }
                                    khcVar2.b.add(mhcVar2);
                                    if (mhcVar2.getPathName() != null) {
                                        psVar.put(mhcVar2.getPathName(), mhcVar2);
                                    }
                                    ohcVar3.a = ohcVar3.a;
                                } else if ("group".equals(name)) {
                                    khc khcVar3 = new khc();
                                    TypedArray d4 = g6f.d(resources, theme, attributeSet, rd0.c);
                                    float f10 = khcVar3.c;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "rotation") != null) {
                                        f10 = d4.getFloat(5, f10);
                                    }
                                    khcVar3.c = f10;
                                    khcVar3.d = d4.getFloat(1, khcVar3.d);
                                    khcVar3.e = d4.getFloat(2, khcVar3.e);
                                    float f11 = khcVar3.f;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                                        f11 = d4.getFloat(3, f11);
                                    }
                                    khcVar3.f = f11;
                                    float f12 = khcVar3.g;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                                        f12 = d4.getFloat(4, f12);
                                    }
                                    khcVar3.g = f12;
                                    float f13 = khcVar3.h;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                                        f13 = d4.getFloat(6, f13);
                                    }
                                    khcVar3.h = f13;
                                    float f14 = khcVar3.i;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                                        f14 = d4.getFloat(7, f14);
                                    }
                                    khcVar3.i = f14;
                                    String string6 = d4.getString(0);
                                    if (string6 != null) {
                                        khcVar3.k = string6;
                                    }
                                    khcVar3.c();
                                    d4.recycle();
                                    khcVar2.b.add(khcVar3);
                                    arrayDeque.push(khcVar3);
                                    if (khcVar3.getGroupName() != null) {
                                        psVar.put(khcVar3.getGroupName(), khcVar3);
                                    }
                                    ohcVar3.a = ohcVar3.a;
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
                            this.d = d(ohcVar.c, ohcVar.d);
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
            ohc ohcVar = this.c;
            if (ohcVar != null) {
                nhc nhcVar = ohcVar.b;
                Boolean bool = nhcVar.n;
                if (bool == null) {
                    bool = Boolean.valueOf(nhcVar.g.a());
                    nhcVar.n = bool;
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
            ohc ohcVar = this.c;
            ?? constantState = new Drawable.ConstantState();
            constantState.c = null;
            constantState.d = w;
            if (ohcVar != null) {
                constantState.a = ohcVar.a;
                nhc nhcVar = new nhc(ohcVar.b);
                constantState.b = nhcVar;
                if (ohcVar.b.e != null) {
                    nhcVar.e = new Paint(ohcVar.b.e);
                }
                if (ohcVar.b.d != null) {
                    constantState.b.d = new Paint(ohcVar.b.d);
                }
                constantState.c = ohcVar.c;
                constantState.d = ohcVar.d;
                constantState.e = ohcVar.e;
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
        ohc ohcVar = this.c;
        ColorStateList colorStateList = ohcVar.c;
        if (colorStateList != null && (mode = ohcVar.d) != null) {
            this.d = d(colorStateList, mode);
            invalidateSelf();
            z = true;
        } else {
            z = false;
        }
        nhc nhcVar = ohcVar.b;
        Boolean bool = nhcVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(nhcVar.g.a());
            nhcVar.n = bool;
        }
        if (bool.booleanValue()) {
            boolean b = ohcVar.b.g.b(iArr);
            ohcVar.k |= b;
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
        ohc ohcVar = this.c;
        if (ohcVar.c != colorStateList) {
            ohcVar.c = colorStateList;
            this.d = d(colorStateList, ohcVar.d);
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
        ohc ohcVar = this.c;
        if (ohcVar.d != mode) {
            ohcVar.d = mode;
            this.d = d(ohcVar.c, mode);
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

    public qhc(ohc ohcVar) {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        this.c = ohcVar;
        this.d = d(ohcVar.c, ohcVar.d);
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
