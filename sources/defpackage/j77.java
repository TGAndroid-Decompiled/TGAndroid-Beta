package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
public final class j77 implements wue {
    public final TextPaint a = new TextPaint();
    public final TextPaint b = new TextPaint();
    public final TextPaint c = new TextPaint();
    public final oca d = new oca();
    public final y28 e;

    public j77(y28 y28Var) {
        this.e = y28Var;
        for (int i : qp8.G(3)) {
            this.d.i(i).c.a(-16777216);
        }
        this.a.setTextSize(pm.M(Math.max(16, oia.S0) - 2));
        this.b.setTextSize(pm.M(Math.max(16, oia.S0) - 2));
        this.c.setTextSize(pm.M(15.0f));
        this.c.setTypeface(pm.o());
    }

    @Override
    public final boolean a() {
        return this.e.G0;
    }

    @Override
    public final ColorFilter b() {
        return ave.p3;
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
            case 1712385955:
                if (str.equals("paintChatBotButton")) {
                    c = 1;
                    break;
                }
                break;
            case 2030114297:
                if (str.equals("paintChatActionText")) {
                    c = 2;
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
                return this.a;
            default:
                return ave.W0(str);
        }
    }

    @Override
    public final oca d() {
        return this.d;
    }

    @Override
    public final boolean e() {
        return oia.B0;
    }

    @Override
    public final int f(int i) {
        return h(i);
    }

    @Override
    public final boolean g() {
        return false;
    }

    @Override
    public final Drawable getDrawable(String str) {
        y28 y28Var = this.e;
        j77 j77Var = y28Var.I0;
        if (str.equals("drawableMsgIn")) {
            c77 c77Var = y28Var.J0;
            if (c77Var == null) {
                c77 c77Var2 = new c77(0, false, false, j77Var);
                y28Var.J0 = c77Var2;
                return c77Var2;
            }
            return c77Var;
        } else if (str.equals("drawableMsgInSelected")) {
            c77 c77Var3 = y28Var.K0;
            if (c77Var3 == null) {
                c77 c77Var4 = new c77(0, false, true, j77Var);
                y28Var.K0 = c77Var4;
                return c77Var4;
            }
            return c77Var3;
        } else if (str.equals("drawableMsgOut")) {
            c77 c77Var5 = y28Var.L0;
            if (c77Var5 == null) {
                c77 c77Var6 = new c77(0, true, false, j77Var);
                y28Var.L0 = c77Var6;
                return c77Var6;
            }
            return c77Var5;
        } else if (str.equals("drawableMsgOutSelected")) {
            c77 c77Var7 = y28Var.M0;
            if (c77Var7 == null) {
                c77 c77Var8 = new c77(0, true, true, j77Var);
                y28Var.M0 = c77Var8;
                return c77Var8;
            }
            return c77Var7;
        } else if (str.equals("drawableMsgInMedia")) {
            c77 c77Var9 = y28Var.N0;
            if (c77Var9 == null) {
                c77Var9 = new c77(1, false, false, j77Var);
                y28Var.N0 = c77Var9;
            }
            c77Var9.invalidateSelf();
            return y28Var.N0;
        } else if (str.equals("drawableMsgInMediaSelected")) {
            c77 c77Var10 = y28Var.O0;
            if (c77Var10 == null) {
                c77 c77Var11 = new c77(1, false, true, j77Var);
                y28Var.O0 = c77Var11;
                return c77Var11;
            }
            return c77Var10;
        } else if (str.equals("drawableMsgOutMedia")) {
            c77 c77Var12 = y28Var.P0;
            if (c77Var12 == null) {
                c77 c77Var13 = new c77(1, true, false, j77Var);
                y28Var.P0 = c77Var13;
                return c77Var13;
            }
            return c77Var12;
        } else if (str.equals("drawableMsgOutMediaSelected")) {
            c77 c77Var14 = y28Var.Q0;
            if (c77Var14 == null) {
                c77 c77Var15 = new c77(1, true, true, j77Var);
                y28Var.Q0 = c77Var15;
                return c77Var15;
            }
            return c77Var14;
        } else {
            return ave.R0(str);
        }
    }

    @Override
    public final int h(int i) {
        return this.e.H0.get(i, ave.v0(null, i, false));
    }

    @Override
    public final int j(int i) {
        return h(i);
    }

    @Override
    public final void i(int i, int i2) {
    }
}
