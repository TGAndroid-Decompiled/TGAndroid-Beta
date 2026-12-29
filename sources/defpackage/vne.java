package defpackage;

import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.SparseIntArray;
public final class vne implements ule {
    public ule a;
    public final SparseIntArray b = new SparseIntArray();
    public final via c;
    public final TextPaint d;
    public final TextPaint e;
    public final TextPaint f;
    public final ooe g;
    public final ooe h;

    public vne(ooe ooeVar) {
        this.h = ooeVar;
        this.g = ooeVar;
        via viaVar = new via();
        this.c = viaVar;
        TextPaint textPaint = new TextPaint();
        this.d = textPaint;
        TextPaint textPaint2 = new TextPaint();
        this.e = textPaint2;
        TextPaint textPaint3 = new TextPaint();
        this.f = textPaint3;
        textPaint.setTextSize(nm.M(Math.max(16, apa.S0) - 2));
        textPaint2.setTextSize(nm.M(Math.max(16, apa.S0) - 2));
        textPaint3.setTextSize(nm.M(15.0f));
        textPaint3.setTypeface(nm.o());
        viaVar.i(3).c.a(1073741824);
        if (viaVar.f != Integer.MAX_VALUE) {
            viaVar.f = Integer.MAX_VALUE;
            viaVar.j++;
        }
    }

    @Override
    public final boolean a() {
        hoe hoeVar = this.h.u1;
        if (hoeVar != null) {
            return hoeVar.a();
        }
        hoe hoeVar2 = this.g.u1;
        if (hoeVar2 != null) {
            return hoeVar2.a();
        }
        ule uleVar = this.a;
        if (uleVar != null) {
            return uleVar.a();
        }
        return yle.I.o();
    }

    @Override
    public final ColorFilter b() {
        return yle.p3;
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
        via viaVar = this.c;
        switch (c) {
            case 0:
                return this.e;
            case 1:
                return viaVar.c(1);
            case 2:
                return this.f;
            case 3:
                return viaVar.c(2);
            case 4:
                return this.d;
            default:
                ule uleVar = this.a;
                if (uleVar != null) {
                    return uleVar.c(str);
                }
                return yle.W0(str);
        }
    }

    @Override
    public final via d() {
        return this.c;
    }

    @Override
    public final boolean e() {
        return apa.B0;
    }

    @Override
    public final int f(int i) {
        return h(i);
    }

    @Override
    public final boolean g() {
        ule uleVar = this.a;
        if (uleVar != null) {
            return uleVar.g();
        }
        return yle.X.e();
    }

    @Override
    public final Drawable getDrawable(String str) {
        ule uleVar = this.a;
        if (uleVar != null) {
            return uleVar.getDrawable(str);
        }
        return yle.R0(str);
    }

    @Override
    public final int h(int i) {
        ule uleVar = this.a;
        if (uleVar != null) {
            return uleVar.h(i);
        }
        return yle.v0(null, i, false);
    }

    @Override
    public final int j(int i) {
        ule uleVar = this.a;
        if (uleVar != null) {
            return uleVar.j(i);
        }
        return h(i);
    }

    public final void k(Drawable drawable, Drawable drawable2, Float f) {
        Bitmap bitmap;
        hj8 hj8Var;
        float f2;
        float f3;
        float f4;
        float f5;
        int i = yle.Wc;
        int h = h(i);
        int h2 = h(yle.Xc);
        if (drawable == null) {
            drawable = drawable2;
        }
        boolean z = drawable instanceof bp7;
        TextPaint textPaint = this.e;
        TextPaint textPaint2 = this.d;
        via viaVar = this.c;
        if ((z || (drawable instanceof BitmapDrawable)) && tuh.e(32)) {
            if (z) {
                bp7 bp7Var = (bp7) drawable;
                bitmap = bp7Var.h;
                hj8Var = new hj8(bp7Var, (byte) 26);
            } else if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
                hj8Var = null;
            } else {
                bitmap = null;
                hj8Var = null;
            }
            viaVar.h(bitmap, hj8Var);
            textPaint2.setColor(-1);
            textPaint.setColor(-1);
            textPaint2.linkColor = -1;
            this.f.setColor(-1);
        } else {
            viaVar.h(null, null);
            int i2 = yle.Tc;
            textPaint2.setColor(h(i2));
            textPaint.setColor(h(i2));
            textPaint2.linkColor = h(yle.Uc);
        }
        viaVar.i(1).c.a(h);
        viaVar.i(2).c.a(h2);
        int i3 = 0;
        if (viaVar.a[0].g != null && (this.b.indexOfKey(i) < 0 || z || (drawable instanceof BitmapDrawable))) {
            ColorMatrix colorMatrix = new ColorMatrix();
            if (z) {
                float f6 = -0.06f;
                if (((bp7) drawable).s >= 0.0f) {
                    colorMatrix.setSaturation(1.6f);
                    if (a()) {
                        f5 = 0.97f;
                    } else {
                        f5 = 0.92f;
                    }
                    nm.p2(colorMatrix, f5);
                    if (a()) {
                        f6 = 0.12f;
                    }
                    nm.h(colorMatrix, f6);
                } else {
                    colorMatrix.setSaturation(1.1f);
                    if (a()) {
                        f4 = 0.4f;
                    } else {
                        f4 = 0.8f;
                    }
                    nm.p2(colorMatrix, f4);
                    if (a()) {
                        f6 = 0.08f;
                    }
                    nm.h(colorMatrix, f6);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                if (a()) {
                    f2 = 0.9f;
                } else {
                    f2 = 0.84f;
                }
                nm.p2(colorMatrix, f2);
                if (a()) {
                    f3 = -0.04f;
                } else {
                    f3 = 0.06f;
                }
                nm.h(colorMatrix, f3);
            }
            if (z) {
                float f7 = ((bp7) drawable).s;
                if (f != null) {
                    f7 = f.floatValue();
                }
                if (f7 >= 0.0f) {
                    colorMatrix.setSaturation(1.8f);
                    nm.p2(colorMatrix, 0.97f);
                    nm.h(colorMatrix, 0.03f);
                } else {
                    colorMatrix.setSaturation(0.5f);
                    nm.p2(colorMatrix, 0.35f);
                    nm.h(colorMatrix, 0.03f);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                nm.p2(colorMatrix, 0.97f);
                nm.h(colorMatrix, 0.06f);
            }
            viaVar.f(1, colorMatrix, 255);
            ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
            nm.p2(colorMatrix2, 0.85f);
            viaVar.f(2, colorMatrix2, 255);
        } else {
            viaVar.f(1, null, 255);
            viaVar.f(2, null, 255);
        }
        if (g()) {
            i3 = 352321536;
        }
        if (viaVar.g != i3) {
            viaVar.g = i3;
            viaVar.j++;
        }
    }

    @Override
    public final void i(int i, int i2) {
    }
}
