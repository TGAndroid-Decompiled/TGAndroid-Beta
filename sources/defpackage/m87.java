package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
public final class m87 implements hvb {
    public final TextPaint a;
    public final TextPaint b;
    public final TextPaint c;
    public final Paint d;
    public final Paint e;
    public final a38 f;

    public m87(a38 a38Var) {
        this.f = a38Var;
        TextPaint textPaint = new TextPaint();
        this.a = textPaint;
        TextPaint textPaint2 = new TextPaint();
        this.b = textPaint2;
        TextPaint textPaint3 = new TextPaint();
        this.c = textPaint3;
        new Paint(3);
        this.d = new Paint(3);
        Paint paint = new Paint(3);
        this.e = paint;
        textPaint.setTextSize(pl.M(Math.max(16, tla.R0) - 2));
        textPaint2.setTextSize(pl.M(Math.max(16, tla.R0) - 2));
        textPaint3.setTextSize(pl.M(15.0f));
        textPaint3.setTypeface(pl.o());
        paint.setColor(352321536);
    }

    @Override
    public final boolean b() {
        return this.f.D0;
    }

    @Override
    public final void c(float f, float f2, int i, int i2) {
        lvb.q(f, f2, i, i2);
    }

    @Override
    public final ColorFilter d() {
        return lvb.v3;
    }

    @Override
    public final Paint e(String str) {
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1490966183:
                if (str.equals("paintChatActionText2")) {
                    c = 0;
                    break;
                }
                break;
            case 1712385955:
                if (str.equals("paintChatBotButton")) {
                    c = 1;
                    break;
                }
                break;
            case 1790254137:
                if (str.equals("paintChatActionBackgroundDarken")) {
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
        switch (c) {
            case 0:
                return this.b;
            case 1:
                return this.c;
            case 2:
                return this.e;
            case 3:
                return this.d;
            case 4:
                return this.a;
            default:
                return lvb.T0(str);
        }
    }

    @Override
    public final boolean f() {
        return tla.C0;
    }

    @Override
    public final int g(int i) {
        return i(i);
    }

    @Override
    public final Drawable getDrawable(String str) {
        a38 a38Var = this.f;
        m87 m87Var = a38Var.F0;
        if (str.equals("drawableMsgIn")) {
            d87 d87Var = a38Var.G0;
            if (d87Var == null) {
                d87 d87Var2 = new d87(0, false, false, m87Var);
                a38Var.G0 = d87Var2;
                return d87Var2;
            }
            return d87Var;
        } else if (str.equals("drawableMsgInSelected")) {
            d87 d87Var3 = a38Var.H0;
            if (d87Var3 == null) {
                d87 d87Var4 = new d87(0, false, true, m87Var);
                a38Var.H0 = d87Var4;
                return d87Var4;
            }
            return d87Var3;
        } else if (str.equals("drawableMsgOut")) {
            d87 d87Var5 = a38Var.I0;
            if (d87Var5 == null) {
                d87 d87Var6 = new d87(0, true, false, m87Var);
                a38Var.I0 = d87Var6;
                return d87Var6;
            }
            return d87Var5;
        } else if (str.equals("drawableMsgOutSelected")) {
            d87 d87Var7 = a38Var.J0;
            if (d87Var7 == null) {
                d87 d87Var8 = new d87(0, true, true, m87Var);
                a38Var.J0 = d87Var8;
                return d87Var8;
            }
            return d87Var7;
        } else if (str.equals("drawableMsgInMedia")) {
            d87 d87Var9 = a38Var.K0;
            if (d87Var9 == null) {
                d87Var9 = new d87(1, false, false, m87Var);
                a38Var.K0 = d87Var9;
            }
            d87Var9.invalidateSelf();
            return a38Var.K0;
        } else if (str.equals("drawableMsgInMediaSelected")) {
            d87 d87Var10 = a38Var.L0;
            if (d87Var10 == null) {
                d87 d87Var11 = new d87(1, false, true, m87Var);
                a38Var.L0 = d87Var11;
                return d87Var11;
            }
            return d87Var10;
        } else if (str.equals("drawableMsgOutMedia")) {
            d87 d87Var12 = a38Var.M0;
            if (d87Var12 == null) {
                d87 d87Var13 = new d87(1, true, false, m87Var);
                a38Var.M0 = d87Var13;
                return d87Var13;
            }
            return d87Var12;
        } else if (str.equals("drawableMsgOutMediaSelected")) {
            d87 d87Var14 = a38Var.N0;
            if (d87Var14 == null) {
                d87 d87Var15 = new d87(1, true, true, m87Var);
                a38Var.N0 = d87Var15;
                return d87Var15;
            }
            return d87Var14;
        } else {
            return lvb.P0(str);
        }
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final int i(int i) {
        return this.f.E0.get(i, lvb.w0(null, i, false));
    }

    @Override
    public final int k(int i) {
        return i(i);
    }

    @Override
    public final void j(int i, int i2) {
    }
}
