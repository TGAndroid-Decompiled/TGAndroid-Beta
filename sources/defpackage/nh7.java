package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
public final class nh7 implements h8c {
    public final TextPaint a = new TextPaint();
    public final TextPaint b = new TextPaint();
    public final TextPaint c = new TextPaint();
    public final mra d = new mra();
    public final pd8 e;

    public nh7(pd8 pd8Var) {
        this.e = pd8Var;
        for (int i : j19.G(3)) {
            this.d.i(i).c.a(-16777216);
        }
        this.a.setTextSize(cn.M(Math.max(16, yxa.S0) - 2));
        this.b.setTextSize(cn.M(Math.max(16, yxa.S0) - 2));
        this.c.setTextSize(cn.M(15.0f));
        this.c.setTypeface(cn.o());
    }

    @Override
    public final boolean a() {
        return this.e.G0;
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
                return l8c.W0(str);
        }
    }

    @Override
    public final mra d() {
        return this.d;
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
        return false;
    }

    @Override
    public final Drawable getDrawable(String str) {
        pd8 pd8Var = this.e;
        nh7 nh7Var = pd8Var.I0;
        if (str.equals("drawableMsgIn")) {
            fh7 fh7Var = pd8Var.J0;
            if (fh7Var == null) {
                fh7 fh7Var2 = new fh7(0, false, false, nh7Var);
                pd8Var.J0 = fh7Var2;
                return fh7Var2;
            }
            return fh7Var;
        } else if (str.equals("drawableMsgInSelected")) {
            fh7 fh7Var3 = pd8Var.K0;
            if (fh7Var3 == null) {
                fh7 fh7Var4 = new fh7(0, false, true, nh7Var);
                pd8Var.K0 = fh7Var4;
                return fh7Var4;
            }
            return fh7Var3;
        } else if (str.equals("drawableMsgOut")) {
            fh7 fh7Var5 = pd8Var.L0;
            if (fh7Var5 == null) {
                fh7 fh7Var6 = new fh7(0, true, false, nh7Var);
                pd8Var.L0 = fh7Var6;
                return fh7Var6;
            }
            return fh7Var5;
        } else if (str.equals("drawableMsgOutSelected")) {
            fh7 fh7Var7 = pd8Var.M0;
            if (fh7Var7 == null) {
                fh7 fh7Var8 = new fh7(0, true, true, nh7Var);
                pd8Var.M0 = fh7Var8;
                return fh7Var8;
            }
            return fh7Var7;
        } else if (str.equals("drawableMsgInMedia")) {
            fh7 fh7Var9 = pd8Var.N0;
            if (fh7Var9 == null) {
                fh7Var9 = new fh7(1, false, false, nh7Var);
                pd8Var.N0 = fh7Var9;
            }
            fh7Var9.invalidateSelf();
            return pd8Var.N0;
        } else if (str.equals("drawableMsgInMediaSelected")) {
            fh7 fh7Var10 = pd8Var.O0;
            if (fh7Var10 == null) {
                fh7 fh7Var11 = new fh7(1, false, true, nh7Var);
                pd8Var.O0 = fh7Var11;
                return fh7Var11;
            }
            return fh7Var10;
        } else if (str.equals("drawableMsgOutMedia")) {
            fh7 fh7Var12 = pd8Var.P0;
            if (fh7Var12 == null) {
                fh7 fh7Var13 = new fh7(1, true, false, nh7Var);
                pd8Var.P0 = fh7Var13;
                return fh7Var13;
            }
            return fh7Var12;
        } else if (str.equals("drawableMsgOutMediaSelected")) {
            fh7 fh7Var14 = pd8Var.Q0;
            if (fh7Var14 == null) {
                fh7 fh7Var15 = new fh7(1, true, true, nh7Var);
                pd8Var.Q0 = fh7Var15;
                return fh7Var15;
            }
            return fh7Var14;
        } else {
            return l8c.R0(str);
        }
    }

    @Override
    public final int h(int i) {
        return this.e.H0.get(i, l8c.v0(null, i, false));
    }

    @Override
    public final int j(int i) {
        return h(i);
    }

    @Override
    public final void i(int i, int i2) {
    }
}
