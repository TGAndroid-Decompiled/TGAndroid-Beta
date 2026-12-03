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
public final class rjc extends hr2 {
    public static final PorterDuff.Mode w = PorterDuff.Mode.SRC_IN;
    public pjc c;
    public PorterDuffColorFilter d;
    public ColorFilter e;
    public boolean f;
    public boolean h;
    public final float[] n;
    public final Matrix r;
    public final Rect s;

    public rjc() {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        ?? constantState = new Drawable.ConstantState();
        constantState.c = null;
        constantState.d = w;
        constantState.b = new ojc();
        this.c = constantState;
    }

    public static rjc c(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            rjc rjcVar = new rjc();
            ThreadLocal threadLocal = ij9.a;
            rjcVar.b = resources.getDrawable(i, theme);
            new qjc(((Drawable) rjcVar.b).getConstantState());
            return rjcVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    rjc rjcVar2 = new rjc();
                    rjcVar2.inflate(resources, xml, asAttributeSet, theme);
                    return rjcVar2;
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
                pjc pjcVar = this.c;
                Bitmap bitmap = pjcVar.f;
                if (bitmap == null || min != bitmap.getWidth() || min2 != pjcVar.f.getHeight()) {
                    pjcVar.f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
                    pjcVar.k = true;
                }
                boolean z = this.h;
                pjc pjcVar2 = this.c;
                if (!z) {
                    pjcVar2.f.eraseColor(0);
                    Canvas canvas2 = new Canvas(pjcVar2.f);
                    ojc ojcVar = pjcVar2.b;
                    ojcVar.a(ojcVar.g, ojc.p, canvas2, min, min2);
                } else if (pjcVar2.k || pjcVar2.g != pjcVar2.c || pjcVar2.h != pjcVar2.d || pjcVar2.j != pjcVar2.e || pjcVar2.i != pjcVar2.b.getRootAlpha()) {
                    pjc pjcVar3 = this.c;
                    pjcVar3.f.eraseColor(0);
                    Canvas canvas3 = new Canvas(pjcVar3.f);
                    ojc ojcVar2 = pjcVar3.b;
                    ojcVar2.a(ojcVar2.g, ojc.p, canvas3, min, min2);
                    pjc pjcVar4 = this.c;
                    pjcVar4.g = pjcVar4.c;
                    pjcVar4.h = pjcVar4.d;
                    pjcVar4.i = pjcVar4.b.getRootAlpha();
                    pjcVar4.j = pjcVar4.e;
                    pjcVar4.k = false;
                }
                pjc pjcVar5 = this.c;
                if (pjcVar5.b.getRootAlpha() >= 255 && colorFilter == null) {
                    paint = null;
                } else {
                    if (pjcVar5.l == null) {
                        Paint paint2 = new Paint();
                        pjcVar5.l = paint2;
                        paint2.setFilterBitmap(true);
                    }
                    pjcVar5.l.setAlpha(pjcVar5.b.getRootAlpha());
                    pjcVar5.l.setColorFilter(colorFilter);
                    paint = pjcVar5.l;
                }
                canvas.drawBitmap(pjcVar5.f, (Rect) null, rect, paint);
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
            return new qjc(((Drawable) this.b).getConstantState());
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
        pjc pjcVar = this.c;
        pjcVar.b = new ojc();
        TypedArray d = k8f.d(resources, theme, attributeSet, oe0.b);
        pjc pjcVar2 = this.c;
        ojc ojcVar = pjcVar2.b;
        if (!k8f.c(xmlPullParser, "tintMode")) {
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
        pjcVar2.d = mode;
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
                    ThreadLocal threadLocal = ko2.a;
                    try {
                        colorStateList = ko2.a(resources2, resources2.getXml(resourceId), theme);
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
            pjcVar2.c = colorStateList2;
        }
        boolean z = pjcVar2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = d.getBoolean(5, z);
        }
        pjcVar2.e = z;
        float f = ojcVar.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = d.getFloat(7, f);
        }
        ojcVar.j = f;
        float f2 = ojcVar.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = d.getFloat(8, f2);
        }
        ojcVar.k = f2;
        if (ojcVar.j > 0.0f) {
            if (f2 > 0.0f) {
                ojcVar.h = d.getDimension(3, ojcVar.h);
                float dimension = d.getDimension(2, ojcVar.i);
                ojcVar.i = dimension;
                if (ojcVar.h > 0.0f) {
                    if (dimension > 0.0f) {
                        float alpha = ojcVar.getAlpha();
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
                            alpha = d.getFloat(4, alpha);
                        }
                        ojcVar.setAlpha(alpha);
                        String string = d.getString(0);
                        if (string != null) {
                            ojcVar.m = string;
                            ojcVar.o.put(string, ojcVar);
                        }
                        d.recycle();
                        pjcVar.a = getChangingConfigurations();
                        pjcVar.k = true;
                        pjc pjcVar3 = this.c;
                        ojc ojcVar2 = pjcVar3.b;
                        ArrayDeque arrayDeque = new ArrayDeque();
                        ljc ljcVar = ojcVar2.g;
                        bt btVar = ojcVar2.o;
                        arrayDeque.push(ljcVar);
                        int eventType = xmlPullParser.getEventType();
                        int depth = xmlPullParser.getDepth() + 1;
                        boolean z2 = true;
                        while (eventType != i7 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
                            if (eventType == 2) {
                                String name = xmlPullParser.getName();
                                ljc ljcVar2 = (ljc) arrayDeque.peek();
                                i2 = depth;
                                if ("path".equals(name)) {
                                    ?? njcVar = new njc();
                                    njcVar.e = 0.0f;
                                    njcVar.g = 1.0f;
                                    njcVar.h = 1.0f;
                                    njcVar.i = 0.0f;
                                    njcVar.j = 1.0f;
                                    njcVar.k = 0.0f;
                                    Paint.Cap cap2 = Paint.Cap.BUTT;
                                    njcVar.l = cap2;
                                    Paint.Join join2 = Paint.Join.MITER;
                                    njcVar.m = join2;
                                    njcVar.n = 4.0f;
                                    TypedArray d2 = k8f.d(resources, theme, attributeSet, oe0.d);
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                        String string2 = d2.getString(0);
                                        if (string2 != null) {
                                            njcVar.b = string2;
                                        }
                                        String string3 = d2.getString(2);
                                        if (string3 != null) {
                                            njcVar.a = d2f.c(string3);
                                        }
                                        njcVar.f = k8f.a(d2, xmlPullParser, theme, "fillColor", 1);
                                        float f3 = njcVar.h;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                                            f3 = d2.getFloat(12, f3);
                                        }
                                        njcVar.h = f3;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null) {
                                            i5 = d2.getInt(8, -1);
                                        } else {
                                            i5 = -1;
                                        }
                                        Paint.Cap cap3 = njcVar.l;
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
                                        njcVar.l = cap;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null) {
                                            i6 = d2.getInt(9, -1);
                                        } else {
                                            i6 = -1;
                                        }
                                        Paint.Join join3 = njcVar.m;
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
                                        njcVar.m = join;
                                        float f4 = njcVar.n;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                                            f4 = d2.getFloat(10, f4);
                                        }
                                        njcVar.n = f4;
                                        njcVar.d = k8f.a(d2, xmlPullParser, theme, "strokeColor", 3);
                                        float f5 = njcVar.g;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                                            f5 = d2.getFloat(11, f5);
                                        }
                                        njcVar.g = f5;
                                        float f6 = njcVar.e;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                                            f6 = d2.getFloat(4, f6);
                                        }
                                        njcVar.e = f6;
                                        float f7 = njcVar.j;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                                            f7 = d2.getFloat(6, f7);
                                        }
                                        njcVar.j = f7;
                                        float f8 = njcVar.k;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                                            f8 = d2.getFloat(7, f8);
                                        }
                                        njcVar.k = f8;
                                        float f9 = njcVar.i;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                                            f9 = d2.getFloat(5, f9);
                                        }
                                        njcVar.i = f9;
                                        int i9 = njcVar.c;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                                            i9 = d2.getInt(13, i9);
                                        }
                                        njcVar.c = i9;
                                    }
                                    d2.recycle();
                                    ljcVar2.b.add(njcVar);
                                    if (njcVar.getPathName() != null) {
                                        btVar.put(njcVar.getPathName(), njcVar);
                                    }
                                    pjcVar3.a = pjcVar3.a;
                                    z2 = false;
                                } else if ("clip-path".equals(name)) {
                                    njc njcVar2 = new njc();
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                        TypedArray d3 = k8f.d(resources, theme, attributeSet, oe0.e);
                                        String string4 = d3.getString(0);
                                        if (string4 != null) {
                                            njcVar2.b = string4;
                                        }
                                        String string5 = d3.getString(1);
                                        if (string5 != null) {
                                            njcVar2.a = d2f.c(string5);
                                        }
                                        if (!k8f.c(xmlPullParser, "fillType")) {
                                            i4 = 0;
                                        } else {
                                            i4 = d3.getInt(2, 0);
                                        }
                                        njcVar2.c = i4;
                                        d3.recycle();
                                    }
                                    ljcVar2.b.add(njcVar2);
                                    if (njcVar2.getPathName() != null) {
                                        btVar.put(njcVar2.getPathName(), njcVar2);
                                    }
                                    pjcVar3.a = pjcVar3.a;
                                } else if ("group".equals(name)) {
                                    ljc ljcVar3 = new ljc();
                                    TypedArray d4 = k8f.d(resources, theme, attributeSet, oe0.c);
                                    float f10 = ljcVar3.c;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "rotation") != null) {
                                        f10 = d4.getFloat(5, f10);
                                    }
                                    ljcVar3.c = f10;
                                    ljcVar3.d = d4.getFloat(1, ljcVar3.d);
                                    ljcVar3.e = d4.getFloat(2, ljcVar3.e);
                                    float f11 = ljcVar3.f;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                                        f11 = d4.getFloat(3, f11);
                                    }
                                    ljcVar3.f = f11;
                                    float f12 = ljcVar3.g;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                                        f12 = d4.getFloat(4, f12);
                                    }
                                    ljcVar3.g = f12;
                                    float f13 = ljcVar3.h;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                                        f13 = d4.getFloat(6, f13);
                                    }
                                    ljcVar3.h = f13;
                                    float f14 = ljcVar3.i;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                                        f14 = d4.getFloat(7, f14);
                                    }
                                    ljcVar3.i = f14;
                                    String string6 = d4.getString(0);
                                    if (string6 != null) {
                                        ljcVar3.k = string6;
                                    }
                                    ljcVar3.c();
                                    d4.recycle();
                                    ljcVar2.b.add(ljcVar3);
                                    arrayDeque.push(ljcVar3);
                                    if (ljcVar3.getGroupName() != null) {
                                        btVar.put(ljcVar3.getGroupName(), ljcVar3);
                                    }
                                    pjcVar3.a = pjcVar3.a;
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
                            this.d = d(pjcVar.c, pjcVar.d);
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
            pjc pjcVar = this.c;
            if (pjcVar != null) {
                ojc ojcVar = pjcVar.b;
                Boolean bool = ojcVar.n;
                if (bool == null) {
                    bool = Boolean.valueOf(ojcVar.g.a());
                    ojcVar.n = bool;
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
            pjc pjcVar = this.c;
            ?? constantState = new Drawable.ConstantState();
            constantState.c = null;
            constantState.d = w;
            if (pjcVar != null) {
                constantState.a = pjcVar.a;
                ojc ojcVar = new ojc(pjcVar.b);
                constantState.b = ojcVar;
                if (pjcVar.b.e != null) {
                    ojcVar.e = new Paint(pjcVar.b.e);
                }
                if (pjcVar.b.d != null) {
                    constantState.b.d = new Paint(pjcVar.b.d);
                }
                constantState.c = pjcVar.c;
                constantState.d = pjcVar.d;
                constantState.e = pjcVar.e;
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
        pjc pjcVar = this.c;
        ColorStateList colorStateList = pjcVar.c;
        if (colorStateList != null && (mode = pjcVar.d) != null) {
            this.d = d(colorStateList, mode);
            invalidateSelf();
            z = true;
        } else {
            z = false;
        }
        ojc ojcVar = pjcVar.b;
        Boolean bool = ojcVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(ojcVar.g.a());
            ojcVar.n = bool;
        }
        if (bool.booleanValue()) {
            boolean b = pjcVar.b.g.b(iArr);
            pjcVar.k |= b;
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
        pjc pjcVar = this.c;
        if (pjcVar.c != colorStateList) {
            pjcVar.c = colorStateList;
            this.d = d(colorStateList, pjcVar.d);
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
        pjc pjcVar = this.c;
        if (pjcVar.d != mode) {
            pjcVar.d = mode;
            this.d = d(pjcVar.c, mode);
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

    public rjc(pjc pjcVar) {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        this.c = pjcVar;
        this.d = d(pjcVar.c, pjcVar.d);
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
