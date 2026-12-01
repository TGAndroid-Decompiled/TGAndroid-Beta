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
public final class vic extends uq2 {
    public static final PorterDuff.Mode w = PorterDuff.Mode.SRC_IN;
    public tic c;
    public PorterDuffColorFilter d;
    public ColorFilter e;
    public boolean f;
    public boolean h;
    public final float[] n;
    public final Matrix r;
    public final Rect s;

    public vic() {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        ?? constantState = new Drawable.ConstantState();
        constantState.c = null;
        constantState.d = w;
        constantState.b = new sic();
        this.c = constantState;
    }

    public static vic c(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            vic vicVar = new vic();
            ThreadLocal threadLocal = ti9.a;
            vicVar.b = resources.getDrawable(i, theme);
            new uic(((Drawable) vicVar.b).getConstantState());
            return vicVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    vic vicVar2 = new vic();
                    vicVar2.inflate(resources, xml, asAttributeSet, theme);
                    return vicVar2;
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
                tic ticVar = this.c;
                Bitmap bitmap = ticVar.f;
                if (bitmap == null || min != bitmap.getWidth() || min2 != ticVar.f.getHeight()) {
                    ticVar.f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
                    ticVar.k = true;
                }
                boolean z = this.h;
                tic ticVar2 = this.c;
                if (!z) {
                    ticVar2.f.eraseColor(0);
                    Canvas canvas2 = new Canvas(ticVar2.f);
                    sic sicVar = ticVar2.b;
                    sicVar.a(sicVar.g, sic.p, canvas2, min, min2);
                } else if (ticVar2.k || ticVar2.g != ticVar2.c || ticVar2.h != ticVar2.d || ticVar2.j != ticVar2.e || ticVar2.i != ticVar2.b.getRootAlpha()) {
                    tic ticVar3 = this.c;
                    ticVar3.f.eraseColor(0);
                    Canvas canvas3 = new Canvas(ticVar3.f);
                    sic sicVar2 = ticVar3.b;
                    sicVar2.a(sicVar2.g, sic.p, canvas3, min, min2);
                    tic ticVar4 = this.c;
                    ticVar4.g = ticVar4.c;
                    ticVar4.h = ticVar4.d;
                    ticVar4.i = ticVar4.b.getRootAlpha();
                    ticVar4.j = ticVar4.e;
                    ticVar4.k = false;
                }
                tic ticVar5 = this.c;
                if (ticVar5.b.getRootAlpha() >= 255 && colorFilter == null) {
                    paint = null;
                } else {
                    if (ticVar5.l == null) {
                        Paint paint2 = new Paint();
                        ticVar5.l = paint2;
                        paint2.setFilterBitmap(true);
                    }
                    ticVar5.l.setAlpha(ticVar5.b.getRootAlpha());
                    ticVar5.l.setColorFilter(colorFilter);
                    paint = ticVar5.l;
                }
                canvas.drawBitmap(ticVar5.f, (Rect) null, rect, paint);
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
            return new uic(((Drawable) this.b).getConstantState());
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
        tic ticVar = this.c;
        ticVar.b = new sic();
        TypedArray d = l7f.d(resources, theme, attributeSet, be0.b);
        tic ticVar2 = this.c;
        sic sicVar = ticVar2.b;
        if (!l7f.c(xmlPullParser, "tintMode")) {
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
        ticVar2.d = mode;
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
                    ThreadLocal threadLocal = xn2.a;
                    try {
                        colorStateList = xn2.a(resources2, resources2.getXml(resourceId), theme);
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
            ticVar2.c = colorStateList2;
        }
        boolean z = ticVar2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = d.getBoolean(5, z);
        }
        ticVar2.e = z;
        float f = sicVar.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = d.getFloat(7, f);
        }
        sicVar.j = f;
        float f2 = sicVar.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = d.getFloat(8, f2);
        }
        sicVar.k = f2;
        if (sicVar.j > 0.0f) {
            if (f2 > 0.0f) {
                sicVar.h = d.getDimension(3, sicVar.h);
                float dimension = d.getDimension(2, sicVar.i);
                sicVar.i = dimension;
                if (sicVar.h > 0.0f) {
                    if (dimension > 0.0f) {
                        float alpha = sicVar.getAlpha();
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
                            alpha = d.getFloat(4, alpha);
                        }
                        sicVar.setAlpha(alpha);
                        String string = d.getString(0);
                        if (string != null) {
                            sicVar.m = string;
                            sicVar.o.put(string, sicVar);
                        }
                        d.recycle();
                        ticVar.a = getChangingConfigurations();
                        ticVar.k = true;
                        tic ticVar3 = this.c;
                        sic sicVar2 = ticVar3.b;
                        ArrayDeque arrayDeque = new ArrayDeque();
                        pic picVar = sicVar2.g;
                        os osVar = sicVar2.o;
                        arrayDeque.push(picVar);
                        int eventType = xmlPullParser.getEventType();
                        int depth = xmlPullParser.getDepth() + 1;
                        boolean z2 = true;
                        while (eventType != i7 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
                            if (eventType == 2) {
                                String name = xmlPullParser.getName();
                                pic picVar2 = (pic) arrayDeque.peek();
                                i2 = depth;
                                if ("path".equals(name)) {
                                    ?? ricVar = new ric();
                                    ricVar.e = 0.0f;
                                    ricVar.g = 1.0f;
                                    ricVar.h = 1.0f;
                                    ricVar.i = 0.0f;
                                    ricVar.j = 1.0f;
                                    ricVar.k = 0.0f;
                                    Paint.Cap cap2 = Paint.Cap.BUTT;
                                    ricVar.l = cap2;
                                    Paint.Join join2 = Paint.Join.MITER;
                                    ricVar.m = join2;
                                    ricVar.n = 4.0f;
                                    TypedArray d2 = l7f.d(resources, theme, attributeSet, be0.d);
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                        String string2 = d2.getString(0);
                                        if (string2 != null) {
                                            ricVar.b = string2;
                                        }
                                        String string3 = d2.getString(2);
                                        if (string3 != null) {
                                            ricVar.a = f1f.c(string3);
                                        }
                                        ricVar.f = l7f.a(d2, xmlPullParser, theme, "fillColor", 1);
                                        float f3 = ricVar.h;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                                            f3 = d2.getFloat(12, f3);
                                        }
                                        ricVar.h = f3;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null) {
                                            i5 = d2.getInt(8, -1);
                                        } else {
                                            i5 = -1;
                                        }
                                        Paint.Cap cap3 = ricVar.l;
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
                                        ricVar.l = cap;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null) {
                                            i6 = d2.getInt(9, -1);
                                        } else {
                                            i6 = -1;
                                        }
                                        Paint.Join join3 = ricVar.m;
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
                                        ricVar.m = join;
                                        float f4 = ricVar.n;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                                            f4 = d2.getFloat(10, f4);
                                        }
                                        ricVar.n = f4;
                                        ricVar.d = l7f.a(d2, xmlPullParser, theme, "strokeColor", 3);
                                        float f5 = ricVar.g;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                                            f5 = d2.getFloat(11, f5);
                                        }
                                        ricVar.g = f5;
                                        float f6 = ricVar.e;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                                            f6 = d2.getFloat(4, f6);
                                        }
                                        ricVar.e = f6;
                                        float f7 = ricVar.j;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                                            f7 = d2.getFloat(6, f7);
                                        }
                                        ricVar.j = f7;
                                        float f8 = ricVar.k;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                                            f8 = d2.getFloat(7, f8);
                                        }
                                        ricVar.k = f8;
                                        float f9 = ricVar.i;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                                            f9 = d2.getFloat(5, f9);
                                        }
                                        ricVar.i = f9;
                                        int i9 = ricVar.c;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                                            i9 = d2.getInt(13, i9);
                                        }
                                        ricVar.c = i9;
                                    }
                                    d2.recycle();
                                    picVar2.b.add(ricVar);
                                    if (ricVar.getPathName() != null) {
                                        osVar.put(ricVar.getPathName(), ricVar);
                                    }
                                    ticVar3.a = ticVar3.a;
                                    z2 = false;
                                } else if ("clip-path".equals(name)) {
                                    ric ricVar2 = new ric();
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                        TypedArray d3 = l7f.d(resources, theme, attributeSet, be0.e);
                                        String string4 = d3.getString(0);
                                        if (string4 != null) {
                                            ricVar2.b = string4;
                                        }
                                        String string5 = d3.getString(1);
                                        if (string5 != null) {
                                            ricVar2.a = f1f.c(string5);
                                        }
                                        if (!l7f.c(xmlPullParser, "fillType")) {
                                            i4 = 0;
                                        } else {
                                            i4 = d3.getInt(2, 0);
                                        }
                                        ricVar2.c = i4;
                                        d3.recycle();
                                    }
                                    picVar2.b.add(ricVar2);
                                    if (ricVar2.getPathName() != null) {
                                        osVar.put(ricVar2.getPathName(), ricVar2);
                                    }
                                    ticVar3.a = ticVar3.a;
                                } else if ("group".equals(name)) {
                                    pic picVar3 = new pic();
                                    TypedArray d4 = l7f.d(resources, theme, attributeSet, be0.c);
                                    float f10 = picVar3.c;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "rotation") != null) {
                                        f10 = d4.getFloat(5, f10);
                                    }
                                    picVar3.c = f10;
                                    picVar3.d = d4.getFloat(1, picVar3.d);
                                    picVar3.e = d4.getFloat(2, picVar3.e);
                                    float f11 = picVar3.f;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                                        f11 = d4.getFloat(3, f11);
                                    }
                                    picVar3.f = f11;
                                    float f12 = picVar3.g;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                                        f12 = d4.getFloat(4, f12);
                                    }
                                    picVar3.g = f12;
                                    float f13 = picVar3.h;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                                        f13 = d4.getFloat(6, f13);
                                    }
                                    picVar3.h = f13;
                                    float f14 = picVar3.i;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                                        f14 = d4.getFloat(7, f14);
                                    }
                                    picVar3.i = f14;
                                    String string6 = d4.getString(0);
                                    if (string6 != null) {
                                        picVar3.k = string6;
                                    }
                                    picVar3.c();
                                    d4.recycle();
                                    picVar2.b.add(picVar3);
                                    arrayDeque.push(picVar3);
                                    if (picVar3.getGroupName() != null) {
                                        osVar.put(picVar3.getGroupName(), picVar3);
                                    }
                                    ticVar3.a = ticVar3.a;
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
                            this.d = d(ticVar.c, ticVar.d);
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
            tic ticVar = this.c;
            if (ticVar != null) {
                sic sicVar = ticVar.b;
                Boolean bool = sicVar.n;
                if (bool == null) {
                    bool = Boolean.valueOf(sicVar.g.a());
                    sicVar.n = bool;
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
            tic ticVar = this.c;
            ?? constantState = new Drawable.ConstantState();
            constantState.c = null;
            constantState.d = w;
            if (ticVar != null) {
                constantState.a = ticVar.a;
                sic sicVar = new sic(ticVar.b);
                constantState.b = sicVar;
                if (ticVar.b.e != null) {
                    sicVar.e = new Paint(ticVar.b.e);
                }
                if (ticVar.b.d != null) {
                    constantState.b.d = new Paint(ticVar.b.d);
                }
                constantState.c = ticVar.c;
                constantState.d = ticVar.d;
                constantState.e = ticVar.e;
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
        tic ticVar = this.c;
        ColorStateList colorStateList = ticVar.c;
        if (colorStateList != null && (mode = ticVar.d) != null) {
            this.d = d(colorStateList, mode);
            invalidateSelf();
            z = true;
        } else {
            z = false;
        }
        sic sicVar = ticVar.b;
        Boolean bool = sicVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(sicVar.g.a());
            sicVar.n = bool;
        }
        if (bool.booleanValue()) {
            boolean b = ticVar.b.g.b(iArr);
            ticVar.k |= b;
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
        tic ticVar = this.c;
        if (ticVar.c != colorStateList) {
            ticVar.c = colorStateList;
            this.d = d(colorStateList, ticVar.d);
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
        tic ticVar = this.c;
        if (ticVar.d != mode) {
            ticVar.d = mode;
            this.d = d(ticVar.c, mode);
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

    public vic(tic ticVar) {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        this.c = ticVar;
        this.d = d(ticVar.c, ticVar.d);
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
