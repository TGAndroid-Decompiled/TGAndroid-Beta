package defpackage;

import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.SparseIntArray;
public final class iac implements h8c {
    public h8c a;
    public final SparseIntArray b = new SparseIntArray();
    public final mra c;
    public final TextPaint d;
    public final TextPaint e;
    public final TextPaint f;
    public final hbc g;
    public final hbc h;

    public iac(hbc hbcVar) {
        this.h = hbcVar;
        this.g = hbcVar;
        mra mraVar = new mra();
        this.c = mraVar;
        TextPaint textPaint = new TextPaint();
        this.d = textPaint;
        TextPaint textPaint2 = new TextPaint();
        this.e = textPaint2;
        TextPaint textPaint3 = new TextPaint();
        this.f = textPaint3;
        textPaint.setTextSize(cn.M(Math.max(16, yxa.S0) - 2));
        textPaint2.setTextSize(cn.M(Math.max(16, yxa.S0) - 2));
        textPaint3.setTextSize(cn.M(15.0f));
        textPaint3.setTypeface(cn.o());
        mraVar.i(3).c.a(1073741824);
        if (mraVar.f != Integer.MAX_VALUE) {
            mraVar.f = Integer.MAX_VALUE;
            mraVar.j++;
        }
    }

    @Override
    public final boolean a() {
        zac zacVar = this.h.u1;
        if (zacVar != null) {
            return zacVar.a();
        }
        zac zacVar2 = this.g.u1;
        if (zacVar2 != null) {
            return zacVar2.a();
        }
        h8c h8cVar = this.a;
        if (h8cVar != null) {
            return h8cVar.a();
        }
        return l8c.I.o();
    }

    @Override
    public final ColorFilter b() {
        return l8c.p3;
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
        mra mraVar = this.c;
        switch (c) {
            case 0:
                return this.e;
            case 1:
                return mraVar.c(1);
            case 2:
                return this.f;
            case 3:
                return mraVar.c(2);
            case 4:
                return this.d;
            default:
                h8c h8cVar = this.a;
                if (h8cVar != null) {
                    return h8cVar.c(str);
                }
                return l8c.W0(str);
        }
    }

    @Override
    public final mra d() {
        return this.c;
    }

    @Override
    public final boolean e() {
        return yxa.B0;
    }

    @Override
    public final int f(int i) {
        return h(i);
    }

    @Override
    public final boolean g() {
        h8c h8cVar = this.a;
        if (h8cVar != null) {
            return h8cVar.g();
        }
        return l8c.X.e();
    }

    @Override
    public final Drawable getDrawable(String str) {
        h8c h8cVar = this.a;
        if (h8cVar != null) {
            return h8cVar.getDrawable(str);
        }
        return l8c.R0(str);
    }

    @Override
    public final int h(int i) {
        h8c h8cVar = this.a;
        if (h8cVar != null) {
            return h8cVar.h(i);
        }
        return l8c.v0(null, i, false);
    }

    @Override
    public final int j(int i) {
        h8c h8cVar = this.a;
        if (h8cVar != null) {
            return h8cVar.j(i);
        }
        return h(i);
    }

    public final void k(Drawable drawable, Drawable drawable2, Float f) {
        Bitmap bitmap;
        zp8 zp8Var;
        float f2;
        float f3;
        float f4;
        float f5;
        int i = l8c.Wc;
        int h = h(i);
        int h2 = h(l8c.Xc);
        if (drawable == null) {
            drawable = drawable2;
        }
        boolean z = drawable instanceof dv7;
        TextPaint textPaint = this.e;
        TextPaint textPaint2 = this.d;
        mra mraVar = this.c;
        if ((z || (drawable instanceof BitmapDrawable)) && ol6.e(32)) {
            if (z) {
                dv7 dv7Var = (dv7) drawable;
                bitmap = dv7Var.h;
                zp8Var = new zp8(dv7Var, (byte) 26);
            } else if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
                zp8Var = null;
            } else {
                bitmap = null;
                zp8Var = null;
            }
            mraVar.h(bitmap, zp8Var);
            textPaint2.setColor(-1);
            textPaint.setColor(-1);
            textPaint2.linkColor = -1;
            this.f.setColor(-1);
        } else {
            mraVar.h(null, null);
            int i2 = l8c.Tc;
            textPaint2.setColor(h(i2));
            textPaint.setColor(h(i2));
            textPaint2.linkColor = h(l8c.Uc);
        }
        mraVar.i(1).c.a(h);
        mraVar.i(2).c.a(h2);
        int i3 = 0;
        if (mraVar.a[0].g != null && (this.b.indexOfKey(i) < 0 || z || (drawable instanceof BitmapDrawable))) {
            ColorMatrix colorMatrix = new ColorMatrix();
            if (z) {
                float f6 = -0.06f;
                if (((dv7) drawable).s >= 0.0f) {
                    colorMatrix.setSaturation(1.6f);
                    if (a()) {
                        f5 = 0.97f;
                    } else {
                        f5 = 0.92f;
                    }
                    cn.p2(colorMatrix, f5);
                    if (a()) {
                        f6 = 0.12f;
                    }
                    cn.h(colorMatrix, f6);
                } else {
                    colorMatrix.setSaturation(1.1f);
                    if (a()) {
                        f4 = 0.4f;
                    } else {
                        f4 = 0.8f;
                    }
                    cn.p2(colorMatrix, f4);
                    if (a()) {
                        f6 = 0.08f;
                    }
                    cn.h(colorMatrix, f6);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                if (a()) {
                    f2 = 0.9f;
                } else {
                    f2 = 0.84f;
                }
                cn.p2(colorMatrix, f2);
                if (a()) {
                    f3 = -0.04f;
                } else {
                    f3 = 0.06f;
                }
                cn.h(colorMatrix, f3);
            }
            if (z) {
                float f7 = ((dv7) drawable).s;
                if (f != null) {
                    f7 = f.floatValue();
                }
                if (f7 >= 0.0f) {
                    colorMatrix.setSaturation(1.8f);
                    cn.p2(colorMatrix, 0.97f);
                    cn.h(colorMatrix, 0.03f);
                } else {
                    colorMatrix.setSaturation(0.5f);
                    cn.p2(colorMatrix, 0.35f);
                    cn.h(colorMatrix, 0.03f);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                cn.p2(colorMatrix, 0.97f);
                cn.h(colorMatrix, 0.06f);
            }
            mraVar.f(1, colorMatrix, 255);
            ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
            cn.p2(colorMatrix2, 0.85f);
            mraVar.f(2, colorMatrix2, 255);
        } else {
            mraVar.f(1, null, 255);
            mraVar.f(2, null, 255);
        }
        if (g()) {
            i3 = 352321536;
        }
        if (mraVar.g != i3) {
            mraVar.g = i3;
            mraVar.j++;
        }
    }

    @Override
    public final void i(int i, int i2) {
    }
}
