package defpackage;

import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.SparseIntArray;
public final class ktd implements krd {
    public krd a;
    public final SparseIntArray b = new SparseIntArray();
    public final era c;
    public final TextPaint d;
    public final TextPaint e;
    public final TextPaint f;
    public final jud g;
    public final jud h;

    public ktd(jud judVar) {
        this.h = judVar;
        this.g = judVar;
        era eraVar = new era();
        this.c = eraVar;
        TextPaint textPaint = new TextPaint();
        this.d = textPaint;
        TextPaint textPaint2 = new TextPaint();
        this.e = textPaint2;
        TextPaint textPaint3 = new TextPaint();
        this.f = textPaint3;
        textPaint.setTextSize(an.M(Math.max(16, pxa.S0) - 2));
        textPaint2.setTextSize(an.M(Math.max(16, pxa.S0) - 2));
        textPaint3.setTextSize(an.M(15.0f));
        textPaint3.setTypeface(an.o());
        eraVar.i(3).c.a(1073741824);
        if (eraVar.f != Integer.MAX_VALUE) {
            eraVar.f = Integer.MAX_VALUE;
            eraVar.j++;
        }
    }

    @Override
    public final boolean a() {
        bud budVar = this.h.u1;
        if (budVar != null) {
            return budVar.a();
        }
        bud budVar2 = this.g.u1;
        if (budVar2 != null) {
            return budVar2.a();
        }
        krd krdVar = this.a;
        if (krdVar != null) {
            return krdVar.a();
        }
        return ord.I.o();
    }

    @Override
    public final ColorFilter b() {
        return ord.p3;
    }

    @Override
    public final Paint c(String str) {
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1490966183:
                if (str.equals("paintChatActionText2")) {
                    c = 0;
                    break;
                }
                break;
            case 561929466:
                if (str.equals("paintChatActionBackground")) {
                    c = 1;
                    break;
                }
                break;
            case 1712385955:
                if (str.equals("paintChatBotButton")) {
                    c = 2;
                    break;
                }
                break;
            case 1897339317:
                if (str.equals("paintChatActionBackgroundSelected")) {
                    c = 3;
                    break;
                }
                break;
            case 2030114297:
                if (str.equals("paintChatActionText")) {
                    c = 4;
                    break;
                }
                break;
        }
        era eraVar = this.c;
        switch (c) {
            case 0:
                return this.e;
            case 1:
                return eraVar.c(1);
            case 2:
                return this.f;
            case 3:
                return eraVar.c(2);
            case 4:
                return this.d;
            default:
                krd krdVar = this.a;
                if (krdVar != null) {
                    return krdVar.c(str);
                }
                return ord.W0(str);
        }
    }

    @Override
    public final era d() {
        return this.c;
    }

    @Override
    public final boolean e() {
        return pxa.B0;
    }

    @Override
    public final int f(int i) {
        return h(i);
    }

    @Override
    public final boolean g() {
        krd krdVar = this.a;
        if (krdVar != null) {
            return krdVar.g();
        }
        return ord.X.e();
    }

    @Override
    public final Drawable getDrawable(String str) {
        krd krdVar = this.a;
        if (krdVar != null) {
            return krdVar.getDrawable(str);
        }
        return ord.R0(str);
    }

    @Override
    public final int h(int i) {
        krd krdVar = this.a;
        if (krdVar != null) {
            return krdVar.h(i);
        }
        return ord.v0(null, i, false);
    }

    @Override
    public final int j(int i) {
        krd krdVar = this.a;
        if (krdVar != null) {
            return krdVar.j(i);
        }
        return h(i);
    }

    public final void k(Drawable drawable, Drawable drawable2, Float f) {
        Bitmap bitmap;
        qs8 qs8Var;
        float f2;
        float f3;
        float f4;
        float f5;
        int i = ord.Wc;
        int h = h(i);
        int h2 = h(ord.Xc);
        if (drawable == null) {
            drawable = drawable2;
        }
        boolean z = drawable instanceof zu7;
        TextPaint textPaint = this.e;
        TextPaint textPaint2 = this.d;
        era eraVar = this.c;
        if ((z || (drawable instanceof BitmapDrawable)) && il6.e(32)) {
            if (z) {
                zu7 zu7Var = (zu7) drawable;
                bitmap = zu7Var.h;
                qs8Var = new qs8(zu7Var, (byte) 21);
            } else if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
                qs8Var = null;
            } else {
                bitmap = null;
                qs8Var = null;
            }
            eraVar.h(bitmap, qs8Var);
            textPaint2.setColor(-1);
            textPaint.setColor(-1);
            textPaint2.linkColor = -1;
            this.f.setColor(-1);
        } else {
            eraVar.h(null, null);
            int i2 = ord.Tc;
            textPaint2.setColor(h(i2));
            textPaint.setColor(h(i2));
            textPaint2.linkColor = h(ord.Uc);
        }
        eraVar.i(1).c.a(h);
        eraVar.i(2).c.a(h2);
        int i3 = 0;
        if (eraVar.a[0].g != null && (this.b.indexOfKey(i) < 0 || z || (drawable instanceof BitmapDrawable))) {
            ColorMatrix colorMatrix = new ColorMatrix();
            if (z) {
                float f6 = -0.06f;
                if (((zu7) drawable).s >= 0.0f) {
                    colorMatrix.setSaturation(1.6f);
                    if (a()) {
                        f5 = 0.97f;
                    } else {
                        f5 = 0.92f;
                    }
                    an.p2(colorMatrix, f5);
                    if (a()) {
                        f6 = 0.12f;
                    }
                    an.h(colorMatrix, f6);
                } else {
                    colorMatrix.setSaturation(1.1f);
                    if (a()) {
                        f4 = 0.4f;
                    } else {
                        f4 = 0.8f;
                    }
                    an.p2(colorMatrix, f4);
                    if (a()) {
                        f6 = 0.08f;
                    }
                    an.h(colorMatrix, f6);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                if (a()) {
                    f2 = 0.9f;
                } else {
                    f2 = 0.84f;
                }
                an.p2(colorMatrix, f2);
                if (a()) {
                    f3 = -0.04f;
                } else {
                    f3 = 0.06f;
                }
                an.h(colorMatrix, f3);
            }
            if (z) {
                float f7 = ((zu7) drawable).s;
                if (f != null) {
                    f7 = f.floatValue();
                }
                if (f7 >= 0.0f) {
                    colorMatrix.setSaturation(1.8f);
                    an.p2(colorMatrix, 0.97f);
                    an.h(colorMatrix, 0.03f);
                } else {
                    colorMatrix.setSaturation(0.5f);
                    an.p2(colorMatrix, 0.35f);
                    an.h(colorMatrix, 0.03f);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                an.p2(colorMatrix, 0.97f);
                an.h(colorMatrix, 0.06f);
            }
            eraVar.f(1, colorMatrix, 255);
            ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
            an.p2(colorMatrix2, 0.85f);
            eraVar.f(2, colorMatrix2, 255);
        } else {
            eraVar.f(1, null, 255);
            eraVar.f(2, null, 255);
        }
        if (g()) {
            i3 = 352321536;
        }
        if (eraVar.g != i3) {
            eraVar.g = i3;
            eraVar.j++;
        }
    }

    @Override
    public final void i(int i, int i2) {
    }
}
