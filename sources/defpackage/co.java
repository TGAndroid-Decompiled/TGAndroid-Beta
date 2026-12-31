package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
public class co extends Drawable {
    public static final float[] w = new float[0];
    public final TextPaint a;
    public TextPaint b;
    public StaticLayout c;
    public CharSequence d;
    public final ArrayList e;
    public final ArrayList f;
    private final Path g;
    public final RectF h;
    public short i;
    public byte j;
    public short k;
    public float l;
    public float m;
    public t43 n;
    public int o;
    public Object[] p;
    public int q;
    public float r;
    public boolean[] s;
    public final Rect t;
    public StaticLayout u;
    public final SparseArray v;

    public co() {
        TextPaint textPaint = new TextPaint(1);
        this.a = textPaint;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new Path();
        this.h = new RectF();
        this.i = (short) 260;
        this.j = (byte) 14;
        this.k = (short) 300;
        this.l = 0.18f;
        this.m = 0.18f;
        this.n = t43.h;
        this.o = 255;
        this.s = new boolean[0];
        this.t = new Rect();
        this.v = new SparseArray();
        textPaint.setTextSize(pm.M(16.0f));
    }

    public static float c(StaticLayout staticLayout, int i, float f) {
        if (i == staticLayout.getLineCount() - 1) {
            return f + pm.M(4.0f);
        }
        return f;
    }

    public static boolean h(int i, int i2, CharSequence charSequence) {
        while (i < i2) {
            int codePointAt = Character.codePointAt(charSequence, i);
            byte directionality = Character.getDirectionality(codePointAt);
            if (directionality == 1 || directionality == 2) {
                return true;
            }
            i += Character.charCount(codePointAt);
        }
        return false;
    }

    public static float n(float f) {
        if (Math.abs(1.0f - f) < 0.001f) {
            return 1.0f;
        }
        return f;
    }

    public final void a(ArrayList arrayList, StaticLayout staticLayout, CharSequence charSequence, int i, int i2, Class cls, boolean z) {
        float primaryHorizontal;
        int lineForOffset = staticLayout.getLineForOffset(i);
        int lineForOffset2 = staticLayout.getLineForOffset(Math.max(i, i2 - 1));
        for (int i3 = lineForOffset; i3 <= lineForOffset2; i3++) {
            int max = Math.max(i, staticLayout.getLineStart(i3));
            int min = Math.min(i2, staticLayout.getLineEnd(i3));
            if (min > max) {
                RectF rectF = this.h;
                l(staticLayout, i3, max, min, rectF);
                if (rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
                    float primaryHorizontal2 = staticLayout.getPrimaryHorizontal(max);
                    if (min >= staticLayout.getLineEnd(i3)) {
                        primaryHorizontal = staticLayout.getLineRight(i3);
                    } else {
                        primaryHorizontal = staticLayout.getPrimaryHorizontal(min);
                    }
                    rectF.set(Math.min(primaryHorizontal2, primaryHorizontal), staticLayout.getLineTop(i3), Math.max(primaryHorizontal2, primaryHorizontal), staticLayout.getLineBottom(i3));
                }
                if (rectF.width() > 0.0f && rectF.height() > 0.0f) {
                    arrayList.add(new bo(charSequence.subSequence(max, min).toString(), cls, i3, max, min, new RectF((float) Math.floor(rectF.left), staticLayout.getLineTop(i3), (float) Math.ceil(rectF.right), staticLayout.getLineBottom(i3)), z));
                }
            }
        }
    }

    public final zn[] b(StaticLayout staticLayout, CharSequence charSequence, int i, int i2, int i3, float f, float f2, long j, int i4, float f3, long j2) {
        float primaryHorizontal;
        ArrayList arrayList = new ArrayList(i3 - i2);
        float lineTop = staticLayout.getLineTop(i);
        float lineBottom = staticLayout.getLineBottom(i);
        int i5 = i4;
        int i6 = i2;
        while (i6 < i3) {
            int charCount = Character.charCount(Character.codePointAt(charSequence, i6)) + i6;
            while (charCount < i3 && Character.getType(charSequence.charAt(charCount)) == 6) {
                charCount++;
            }
            RectF rectF = this.h;
            l(staticLayout, i, i6, charCount, rectF);
            if (rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
                float primaryHorizontal2 = staticLayout.getPrimaryHorizontal(i6);
                if (charCount >= staticLayout.getLineEnd(i)) {
                    primaryHorizontal = staticLayout.getLineRight(i);
                } else {
                    primaryHorizontal = staticLayout.getPrimaryHorizontal(charCount);
                }
                rectF.set(Math.min(primaryHorizontal2, primaryHorizontal), lineTop, Math.max(primaryHorizontal2, primaryHorizontal), lineBottom);
            }
            if (rectF.width() > 0.0f && rectF.height() > 0.0f) {
                float f4 = rectF.left;
                if (i6 == i2) {
                    f4 = (float) Math.floor(f4);
                }
                float f5 = rectF.right;
                if (charCount == i3) {
                    f5 = (float) Math.ceil(f5);
                }
                arrayList.add(new zn(i6, new RectF(f4, lineTop, f5, lineBottom), f, f2, j + Math.round(i5 * f3), j2));
                i5++;
            }
            i6 = charCount;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return (zn[]) arrayList.toArray(new zn[0]);
    }

    public final void d(Canvas canvas, RectF rectF, int i) {
        StaticLayout staticLayout = this.c;
        canvas.save();
        float f = rectF.left;
        float f2 = rectF.top;
        if (i == 0) {
            f2 -= pm.M(4.0f);
        }
        canvas.clipRect(f, f2, rectF.right, c(staticLayout, i, rectF.bottom));
        canvas.drawRenderNode(i(i));
        canvas.restore();
    }

    @Override
    public final void draw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        bo boVar;
        float lineBottom;
        float f;
        ArrayList arrayList2;
        float f2;
        int i4;
        int i5;
        StaticLayout staticLayout;
        int i6;
        int i7;
        float f3;
        float f4;
        int i8;
        int i9;
        float f5;
        int i10;
        float f6;
        float f7;
        ArrayList arrayList3;
        float f8;
        co coVar = this;
        Canvas canvas2 = canvas;
        if (coVar.c != null) {
            long uptimeMillis = SystemClock.uptimeMillis();
            int i11 = 0;
            int lineCount = coVar.c.getLineCount();
            int i12 = 0;
            boolean z = false;
            while (true) {
                arrayList = coVar.e;
                if (i12 >= arrayList.size()) {
                    break;
                }
                bo boVar2 = (bo) arrayList.get(i12);
                if (boVar2.a(uptimeMillis)) {
                    int i13 = boVar2.c;
                    if (i13 < lineCount) {
                        lineCount = i13;
                    }
                    z = true;
                }
                i12++;
            }
            int i14 = 255;
            float f9 = 0.0f;
            ArrayList arrayList4 = coVar.f;
            if (!z && arrayList4.isEmpty()) {
                StaticLayout staticLayout2 = coVar.c;
                int i15 = coVar.o;
                if (i15 > 0) {
                    canvas2.save();
                    canvas2.translate(0.0f, 0.0f);
                    if (i15 >= 255) {
                        staticLayout2.draw(canvas2);
                    } else {
                        TextPaint paint = staticLayout2.getPaint();
                        int alpha = paint.getAlpha();
                        paint.setAlpha((i15 * alpha) / 255);
                        staticLayout2.draw(canvas2);
                        paint.setAlpha(alpha);
                    }
                    canvas2.restore();
                    return;
                }
                return;
            }
            float f10 = 1.0f;
            if (Build.VERSION.SDK_INT >= 29 && canvas2.isHardwareAccelerated() && coVar.o >= 255 && (staticLayout = coVar.c) != null) {
                TextPaint paint2 = staticLayout.getPaint();
                if (paint2.getColor() != coVar.q || paint2.getTextSize() != coVar.r) {
                    coVar.q = paint2.getColor();
                    coVar.r = paint2.getTextSize();
                    Object[] objArr = coVar.p;
                    if (objArr != null) {
                        for (Object obj : objArr) {
                            if (obj != null && Build.VERSION.SDK_INT >= 29) {
                                jn0.h(obj).discardDisplayList();
                            }
                        }
                        coVar.p = new Object[coVar.c.getLineCount()];
                    }
                    int size = arrayList.size();
                    int i16 = 0;
                    while (i16 < size) {
                        Object obj2 = arrayList.get(i16);
                        i16++;
                        bo boVar3 = (bo) obj2;
                        boVar3.r = null;
                        zn[] znVarArr = boVar3.q;
                        if (znVarArr != null) {
                            for (zn znVar : znVarArr) {
                                znVar.i = null;
                            }
                        }
                    }
                }
                int size2 = arrayList4.size() - 1;
                while (size2 >= 0) {
                    ao aoVar = (ao) arrayList4.get(size2);
                    long j = aoVar.j;
                    long j2 = aoVar.k;
                    if (uptimeMillis >= j + j2) {
                        arrayList4.remove(size2);
                    } else {
                        if (j2 > 0) {
                            f6 = zo6.z((float) (uptimeMillis - j), (float) j2, f10, f9);
                        } else {
                            f6 = f10;
                        }
                        float f11 = coVar.f(f6);
                        float f12 = (f10 - f11) * aoVar.h;
                        if (f12 > 0.005f) {
                            f7 = f9;
                            arrayList3 = arrayList4;
                            f8 = f10;
                            coVar.e(canvas2, aoVar.a, aoVar.c, aoVar.b, aoVar.e, pm.V1(aoVar.f, aoVar.g, f11), n(pm.V1(aoVar.i, f10 - coVar.m, f11)), f12, aoVar.d);
                            size2--;
                            f9 = f7;
                            arrayList4 = arrayList3;
                            f10 = f8;
                        }
                    }
                    f7 = f9;
                    arrayList3 = arrayList4;
                    f8 = f10;
                    size2--;
                    f9 = f7;
                    arrayList4 = arrayList3;
                    f10 = f8;
                }
                float f13 = f9;
                float f14 = f10;
                int lineCount2 = coVar.c.getLineCount();
                boolean[] zArr = coVar.s;
                if (zArr.length < lineCount2) {
                    zArr = new boolean[lineCount2];
                    coVar.s = zArr;
                }
                Arrays.fill(zArr, 0, lineCount2, false);
                for (int i17 = 0; i17 < arrayList.size(); i17++) {
                    bo boVar4 = (bo) arrayList.get(i17);
                    if (boVar4.a(uptimeMillis) && (i10 = boVar4.c) < lineCount2) {
                        coVar.s[i10] = true;
                    }
                }
                canvas2.save();
                canvas2.translate(f13, f13);
                for (int i18 = 0; i18 < lineCount2; i18++) {
                    if (!coVar.s[i18]) {
                        canvas2.drawRenderNode(coVar.i(i18));
                    }
                }
                int i19 = 0;
                while (i19 < arrayList.size()) {
                    bo boVar5 = (bo) arrayList.get(i19);
                    int i20 = boVar5.c;
                    float f15 = boVar5.i;
                    float f16 = boVar5.h;
                    boolean z2 = boVar5.g;
                    RectF rectF = boVar5.f;
                    if (i20 < lineCount2 && coVar.s[i20]) {
                        if (!boVar5.a(uptimeMillis)) {
                            coVar.d(canvas2, rectF, i20);
                        } else {
                            if (boVar5.q != null) {
                                int i21 = i11;
                                while (true) {
                                    zn[] znVarArr2 = boVar5.q;
                                    if (i21 >= znVarArr2.length) {
                                        break;
                                    }
                                    zn znVar2 = znVarArr2[i21];
                                    float a = znVar2.a(uptimeMillis);
                                    RectF rectF2 = znVar2.b;
                                    if (a > f13) {
                                        if (a >= f14) {
                                            coVar.d(canvas2, rectF2, i20);
                                        } else {
                                            float f17 = coVar.f(a);
                                            if (f17 > 0.005f) {
                                                RenderNode j3 = coVar.j(znVar2.i, rectF2, i20, z2);
                                                znVar2.i = j3;
                                                f5 = f13;
                                                i8 = lineCount2;
                                                float f18 = (znVar2.c - f5) - rectF2.left;
                                                i9 = i19;
                                                float V1 = pm.V1(znVar2.e, znVar2.d, f17) - rectF2.top;
                                                float n = n(pm.V1(znVar2.f, f14, f17));
                                                j3.setTranslationX(f18);
                                                j3.setTranslationY(V1);
                                                j3.setScaleX(n);
                                                j3.setScaleY(n);
                                                j3.setAlpha(f17);
                                                canvas2.drawRenderNode(j3);
                                                i21++;
                                                i19 = i9;
                                                lineCount2 = i8;
                                                f13 = f5;
                                                f14 = 1.0f;
                                            }
                                        }
                                    }
                                    i8 = lineCount2;
                                    i9 = i19;
                                    f5 = f13;
                                    i21++;
                                    i19 = i9;
                                    lineCount2 = i8;
                                    f13 = f5;
                                    f14 = 1.0f;
                                }
                                i6 = lineCount2;
                                i7 = i19;
                                f3 = f13;
                            } else {
                                i6 = lineCount2;
                                i7 = i19;
                                f3 = f13;
                                float c = boVar5.c(uptimeMillis);
                                if (c > f3 || boVar5.l > 0.005f) {
                                    float f19 = coVar.f(c);
                                    float V12 = pm.V1(boVar5.l, 1.0f, f19);
                                    if (V12 > 0.005f) {
                                        RenderNode j4 = coVar.j(boVar5.r, rectF, i20, z2);
                                        boVar5.r = j4;
                                        float V13 = pm.V1(boVar5.j, f16, f19) - f16;
                                        f4 = 1.0f;
                                        float n2 = n(pm.V1(boVar5.m, 1.0f, f19));
                                        j4.setTranslationX(V13);
                                        j4.setTranslationY(pm.V1(boVar5.k, f15, f19) - f15);
                                        j4.setScaleX(n2);
                                        j4.setScaleY(n2);
                                        j4.setAlpha(V12);
                                        canvas2.drawRenderNode(j4);
                                        i19 = i7 + 1;
                                        f14 = f4;
                                        lineCount2 = i6;
                                        f13 = f3;
                                        i11 = 0;
                                    }
                                }
                            }
                            f4 = 1.0f;
                            i19 = i7 + 1;
                            f14 = f4;
                            lineCount2 = i6;
                            f13 = f3;
                            i11 = 0;
                        }
                    }
                    i6 = lineCount2;
                    i7 = i19;
                    f3 = f13;
                    f4 = f14;
                    i19 = i7 + 1;
                    f14 = f4;
                    lineCount2 = i6;
                    f13 = f3;
                    i11 = 0;
                }
                canvas2.restore();
                coVar.invalidateSelf();
                return;
            }
            float f20 = 0.0f;
            ArrayList arrayList5 = arrayList4;
            float f21 = 1.0f;
            int size3 = arrayList5.size() - 1;
            while (size3 >= 0) {
                ArrayList arrayList6 = arrayList5;
                ao aoVar2 = (ao) arrayList6.get(size3);
                long j5 = aoVar2.j;
                long j6 = aoVar2.k;
                if (uptimeMillis >= j5 + j6) {
                    arrayList6.remove(size3);
                } else {
                    if (j6 > 0) {
                        f = zo6.z((float) (uptimeMillis - j5), (float) j6, f21, f20);
                    } else {
                        f = f21;
                    }
                    float f22 = coVar.f(f);
                    float f23 = (f21 - f22) * aoVar2.h;
                    if (f23 > 0.005f) {
                        float V14 = pm.V1(aoVar2.f, aoVar2.g, f22);
                        float n3 = n(pm.V1(aoVar2.i, f21 - coVar.m, f22));
                        arrayList2 = arrayList6;
                        f2 = f21;
                        i4 = size3;
                        i5 = 255;
                        coVar.e(canvas2, aoVar2.a, aoVar2.c, aoVar2.b, aoVar2.e, V14, n3, f23, aoVar2.d);
                        size3 = i4 - 1;
                        i14 = i5;
                        arrayList5 = arrayList2;
                        f21 = f2;
                        f20 = 0.0f;
                    }
                }
                i4 = size3;
                arrayList2 = arrayList6;
                f2 = f21;
                i5 = i14;
                size3 = i4 - 1;
                i14 = i5;
                arrayList5 = arrayList2;
                f21 = f2;
                f20 = 0.0f;
            }
            float f24 = f21;
            ArrayList arrayList7 = arrayList5;
            int i22 = i14;
            if (lineCount > 0) {
                int min = Math.min(lineCount, coVar.c.getLineCount()) - 1;
                canvas2.save();
                canvas2.translate(0.0f, 0.0f);
                int lineCount3 = coVar.c.getLineCount() - 1;
                StaticLayout staticLayout3 = coVar.c;
                if (min == lineCount3) {
                    lineBottom = pm.M(4.0f) + staticLayout3.getHeight();
                } else {
                    lineBottom = staticLayout3.getLineBottom(min);
                }
                canvas2.clipRect(-pm.M(4.0f), -pm.M(4.0f), pm.M(4.0f) + coVar.c.getWidth(), lineBottom);
                StaticLayout staticLayout4 = coVar.c;
                int i23 = coVar.o;
                if (i23 >= i22) {
                    staticLayout4.draw(canvas2);
                } else {
                    TextPaint paint3 = staticLayout4.getPaint();
                    int alpha2 = paint3.getAlpha();
                    paint3.setAlpha((i23 * alpha2) / i22);
                    staticLayout4.draw(canvas2);
                    paint3.setAlpha(alpha2);
                }
                canvas2.restore();
            }
            int i24 = 0;
            while (i24 < arrayList.size()) {
                bo boVar6 = (bo) arrayList.get(i24);
                int i25 = boVar6.c;
                RectF rectF3 = boVar6.f;
                if (i25 >= lineCount) {
                    if (!boVar6.a(uptimeMillis)) {
                        coVar.e(canvas2, coVar.c, rectF3, boVar6.c, boVar6.h, boVar6.i, 1.0f, 1.0f, boVar6.g);
                    } else {
                        if (boVar6.q != null) {
                            int i26 = 0;
                            while (true) {
                                zn[] znVarArr3 = boVar6.q;
                                if (i26 >= znVarArr3.length) {
                                    break;
                                }
                                zn znVar3 = znVarArr3[i26];
                                float a2 = znVar3.a(uptimeMillis);
                                RectF rectF4 = znVar3.b;
                                if (a2 <= 0.0f) {
                                    i2 = i26;
                                    i3 = i24;
                                    boVar = boVar6;
                                } else if (a2 >= f24) {
                                    i3 = i24;
                                    boVar = boVar6;
                                    i2 = i26;
                                    coVar.e(canvas, coVar.c, rectF4, boVar6.c, znVar3.c, znVar3.d, 1.0f, 1.0f, boVar6.g);
                                } else {
                                    i2 = i26;
                                    i3 = i24;
                                    boVar = boVar6;
                                    float f25 = coVar.f(a2);
                                    if (f25 > 0.005f) {
                                        coVar.e(canvas, coVar.c, rectF4, boVar.c, znVar3.c, pm.V1(znVar3.e, znVar3.d, f25), n(pm.V1(znVar3.f, f24, f25)), f25, boVar.g);
                                    }
                                }
                                i26 = i2 + 1;
                                boVar6 = boVar;
                                i24 = i3;
                                f24 = 1.0f;
                            }
                            i = i24;
                        } else {
                            i = i24;
                            float c2 = boVar6.c(uptimeMillis);
                            if (c2 > 0.0f || boVar6.l > 0.005f) {
                                float f26 = coVar.f(c2);
                                float V15 = pm.V1(boVar6.l, 1.0f, f26);
                                if (V15 <= 0.005f) {
                                    f24 = 1.0f;
                                } else {
                                    f24 = 1.0f;
                                    coVar.e(canvas, coVar.c, rectF3, boVar6.c, pm.V1(boVar6.j, boVar6.h, f26), pm.V1(boVar6.k, boVar6.i, f26), n(pm.V1(boVar6.m, 1.0f, f26)), V15, boVar6.g);
                                }
                                i24 = i + 1;
                                coVar = this;
                                canvas2 = canvas;
                            }
                        }
                        f24 = 1.0f;
                        i24 = i + 1;
                        coVar = this;
                        canvas2 = canvas;
                    }
                }
                i = i24;
                i24 = i + 1;
                coVar = this;
                canvas2 = canvas;
            }
            if (!z && arrayList7.isEmpty()) {
                return;
            }
            invalidateSelf();
        }
    }

    public final void e(Canvas canvas, StaticLayout staticLayout, RectF rectF, int i, float f, float f2, float f3, float f4, boolean z) {
        int max = Math.max(0, Math.min(255, Math.round(this.o * f4)));
        if (max <= 0) {
            return;
        }
        float f5 = f - (rectF.left + 0.0f);
        float f6 = rectF.top;
        float f7 = f2 - f6;
        if (i == 0) {
            f6 -= pm.M(4.0f);
        }
        int lineCount = staticLayout.getLineCount() - 1;
        float f8 = rectF.bottom;
        if (i == lineCount) {
            f8 += pm.M(4.0f);
        }
        canvas.save();
        canvas.translate(f5, f7);
        if (f3 != 1.0f) {
            canvas.scale(f3, f3, rectF.centerX() + 0.0f, rectF.centerY());
        }
        canvas.translate(0.0f, 0.0f);
        canvas.clipRect(rectF.left, f6, rectF.right, f8);
        if (max < 255) {
            if (z) {
                int saveLayerAlpha = canvas.saveLayerAlpha(rectF.left, f6, rectF.right, f8, max, 31);
                staticLayout.draw(canvas);
                canvas.restoreToCount(saveLayerAlpha);
            } else {
                TextPaint paint = staticLayout.getPaint();
                int alpha = paint.getAlpha();
                paint.setAlpha((max * alpha) / 255);
                staticLayout.draw(canvas);
                paint.setAlpha(alpha);
            }
        } else {
            staticLayout.draw(canvas);
        }
        canvas.restore();
    }

    public final float f(float f) {
        if (f <= 0.0f) {
            return 0.0f;
        }
        if (f >= 1.0f) {
            return 1.0f;
        }
        t43 t43Var = this.n;
        if (t43Var == null) {
            return f;
        }
        return t43Var.getInterpolation(f);
    }

    public final boolean g() {
        if (!this.f.isEmpty()) {
            return true;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.e;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((bo) arrayList.get(i)).a(uptimeMillis)) {
                return true;
            }
            i++;
        }
    }

    @Override
    public final int getAlpha() {
        return this.o;
    }

    @Override
    public final int getOpacity() {
        return -3;
    }

    public final RenderNode i(int i) {
        StaticLayout staticLayout = this.c;
        Object[] objArr = this.p;
        if (objArr == null || objArr.length != staticLayout.getLineCount()) {
            this.p = new Object[staticLayout.getLineCount()];
        }
        RenderNode h = jn0.h(this.p[i]);
        if (h == null) {
            int M = pm.M(4.0f);
            float lineTop = staticLayout.getLineTop(i);
            if (i == 0) {
                lineTop -= pm.M(4.0f);
            }
            int floor = (int) Math.floor(lineTop);
            int ceil = (int) Math.ceil(c(staticLayout, i, staticLayout.getLineBottom(i)));
            RenderNode renderNode = new RenderNode("line");
            int i2 = -M;
            renderNode.setPosition(i2, floor, staticLayout.getWidth() + M, ceil);
            RecordingCanvas beginRecording = renderNode.beginRecording();
            beginRecording.translate(M, -floor);
            beginRecording.clipRect(i2, floor, staticLayout.getWidth() + M, ceil);
            staticLayout.draw(beginRecording);
            renderNode.endRecording();
            this.p[i] = renderNode;
            return renderNode;
        }
        return h;
    }

    public final RenderNode j(Object obj, RectF rectF, int i, boolean z) {
        if (obj != null) {
            return jn0.h(obj);
        }
        StaticLayout staticLayout = this.c;
        float f = rectF.top;
        if (i == 0) {
            f -= pm.M(4.0f);
        }
        float c = c(staticLayout, i, rectF.bottom);
        int floor = (int) Math.floor(rectF.left);
        int floor2 = (int) Math.floor(f);
        RenderNode renderNode = new RenderNode("part");
        renderNode.setPosition(floor, floor2, Math.max(floor + 1, (int) Math.ceil(rectF.right)), Math.max(floor2 + 1, (int) Math.ceil(c)));
        renderNode.setHasOverlappingRendering(z);
        renderNode.setPivotX(rectF.centerX() - floor);
        renderNode.setPivotY(rectF.centerY() - floor2);
        RecordingCanvas beginRecording = renderNode.beginRecording();
        beginRecording.translate(-floor, -floor2);
        beginRecording.clipRect(rectF.left, f, rectF.right, c);
        beginRecording.drawRenderNode(i(i));
        renderNode.endRecording();
        return renderNode;
    }

    public final void k() {
        Object[] objArr = this.p;
        if (objArr != null) {
            for (Object obj : objArr) {
                if (obj != null && Build.VERSION.SDK_INT >= 29) {
                    jn0.h(obj).discardDisplayList();
                }
            }
        }
        this.p = null;
        this.c = null;
        this.d = null;
        this.e.clear();
        this.f.clear();
    }

    public final void l(StaticLayout staticLayout, int i, int i2, int i3, RectF rectF) {
        float f;
        boolean z = false;
        if (i3 >= staticLayout.getLineEnd(i) && i < staticLayout.getLineCount() - 1) {
            float primaryHorizontal = staticLayout.getPrimaryHorizontal(i2);
            if (staticLayout.getParagraphDirection(i) == -1) {
                z = true;
            }
            if (z) {
                f = staticLayout.getLineLeft(i);
            } else {
                f = primaryHorizontal;
            }
            float lineTop = staticLayout.getLineTop(i);
            if (!z) {
                primaryHorizontal = staticLayout.getLineRight(i);
            }
            rectF.set(f, lineTop, primaryHorizontal, staticLayout.getLineBottom(i));
            o(staticLayout, i, i2, i3, rectF);
            return;
        }
        CharSequence text = staticLayout.getText();
        if (staticLayout.getParagraphDirection(i) == 1 && !h(i2, i3, text) && ((i3 >= text.length() || !h(i3, Math.min(text.length(), i3 + 1), text)) && (i2 <= 0 || !h(i2 - 1, i2, text)))) {
            if (Build.VERSION.SDK_INT >= 34) {
                StaticLayout staticLayout2 = this.u;
                SparseArray sparseArray = this.v;
                if (staticLayout2 != staticLayout) {
                    this.u = staticLayout;
                    sparseArray.clear();
                }
                int lineStart = staticLayout.getLineStart(i);
                float[] fArr = (float[]) sparseArray.get(i);
                if (fArr == null) {
                    int lineEnd = staticLayout.getLineEnd(i);
                    if (lineEnd > lineStart) {
                        try {
                            float[] fArr2 = new float[(lineEnd - lineStart) << 2];
                            staticLayout.fillCharacterBounds(lineStart, lineEnd, fArr2, 0);
                            fArr = fArr2;
                        } catch (Exception e) {
                            qe4.g(e, true);
                        }
                        sparseArray.put(i, fArr);
                    }
                    fArr = w;
                    sparseArray.put(i, fArr);
                }
                if (i2 >= lineStart && i3 > i2 && ((i3 - lineStart) << 2) <= fArr.length) {
                    float f2 = Float.MAX_VALUE;
                    float f3 = -3.4028235E38f;
                    for (int i4 = i2; i4 < i3; i4++) {
                        int i5 = (i4 - lineStart) << 2;
                        float f4 = fArr[i5];
                        float f5 = fArr[i5 + 2];
                        if (f5 > f4) {
                            if (f4 < f2) {
                                f2 = f4;
                            }
                            if (f5 > f3) {
                                f3 = f5;
                            }
                        }
                    }
                    if (f3 > f2) {
                        rectF.set(f2, staticLayout.getLineTop(i), f3, staticLayout.getLineBottom(i));
                        o(staticLayout, i, i2, i3, rectF);
                        return;
                    }
                }
            }
            rectF.set(staticLayout.getPrimaryHorizontal(i2), staticLayout.getLineTop(i), staticLayout.getPrimaryHorizontal(i3), staticLayout.getLineBottom(i));
            float f6 = rectF.right;
            float f7 = rectF.left;
            if (f6 < f7) {
                rectF.left = f6;
                rectF.right = f7;
            }
            o(staticLayout, i, i2, i3, rectF);
            return;
        }
        this.g.reset();
        staticLayout.getSelectionPath(i2, i3, this.g);
        this.g.computeBounds(rectF, true);
        o(staticLayout, i, i2, i3, rectF);
    }

    public final void m(android.text.StaticLayout r58, boolean r59) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.co.m(android.text.StaticLayout, boolean):void");
    }

    public final void o(StaticLayout staticLayout, int i, int i2, int i3, RectF rectF) {
        boolean z;
        try {
            CharSequence text = staticLayout.getText();
            int lineStart = staticLayout.getLineStart(i);
            int lineEnd = staticLayout.getLineEnd(i);
            boolean z2 = true;
            if (i2 > lineStart && !Character.isWhitespace(text.charAt(i2 - 1))) {
                z = false;
            } else {
                z = true;
            }
            if (i3 < lineEnd && i3 < text.length() && !Character.isWhitespace(text.charAt(i3))) {
                z2 = false;
            }
            if (z || z2) {
                int i4 = Build.VERSION.SDK_INT;
                Rect rect = this.t;
                if (i4 >= 29) {
                    staticLayout.getPaint().getTextBounds(text, i2, i3, rect);
                } else {
                    staticLayout.getPaint().getTextBounds(text.subSequence(i2, i3).toString(), 0, i3 - i2, rect);
                }
                if (!rect.isEmpty()) {
                    float textSize = staticLayout.getPaint().getTextSize() * 0.05f;
                    float f = rectF.left;
                    float f2 = (rect.left + f) - textSize;
                    float f3 = f + rect.right + textSize;
                    if (!staticLayout.isRtlCharAt(i2)) {
                        boolean z3 = z2;
                        z2 = z;
                        z = z3;
                    }
                    if (z2 && f2 < rectF.left) {
                        rectF.left = f2;
                    }
                    if (z && f3 > rectF.right) {
                        rectF.right = f3;
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override
    public final void setAlpha(int i) {
        this.o = Math.max(0, Math.min(255, i));
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        this.a.setColorFilter(colorFilter);
    }
}
