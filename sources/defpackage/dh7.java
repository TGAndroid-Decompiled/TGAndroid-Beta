package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
public final class dh7 implements krd {
    public final TextPaint a = new TextPaint();
    public final TextPaint b = new TextPaint();
    public final TextPaint c = new TextPaint();
    public final era d = new era();
    public final kd8 e;

    public dh7(kd8 kd8Var) {
        this.e = kd8Var;
        for (int i : g19.G(3)) {
            this.d.i(i).c.a(-16777216);
        }
        this.a.setTextSize(an.M(Math.max(16, pxa.S0) - 2));
        this.b.setTextSize(an.M(Math.max(16, pxa.S0) - 2));
        this.c.setTextSize(an.M(15.0f));
        this.c.setTypeface(an.o());
    }

    @Override
    public final boolean a() {
        return this.e.G0;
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
                return ord.W0(str);
        }
    }

    @Override
    public final era d() {
        return this.d;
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
        return false;
    }

    @Override
    public final Drawable getDrawable(String str) {
        kd8 kd8Var = this.e;
        dh7 dh7Var = kd8Var.I0;
        if (str.equals("drawableMsgIn")) {
            vg7 vg7Var = kd8Var.J0;
            if (vg7Var == null) {
                vg7 vg7Var2 = new vg7(0, false, false, dh7Var);
                kd8Var.J0 = vg7Var2;
                return vg7Var2;
            }
            return vg7Var;
        } else if (str.equals("drawableMsgInSelected")) {
            vg7 vg7Var3 = kd8Var.K0;
            if (vg7Var3 == null) {
                vg7 vg7Var4 = new vg7(0, false, true, dh7Var);
                kd8Var.K0 = vg7Var4;
                return vg7Var4;
            }
            return vg7Var3;
        } else if (str.equals("drawableMsgOut")) {
            vg7 vg7Var5 = kd8Var.L0;
            if (vg7Var5 == null) {
                vg7 vg7Var6 = new vg7(0, true, false, dh7Var);
                kd8Var.L0 = vg7Var6;
                return vg7Var6;
            }
            return vg7Var5;
        } else if (str.equals("drawableMsgOutSelected")) {
            vg7 vg7Var7 = kd8Var.M0;
            if (vg7Var7 == null) {
                vg7 vg7Var8 = new vg7(0, true, true, dh7Var);
                kd8Var.M0 = vg7Var8;
                return vg7Var8;
            }
            return vg7Var7;
        } else if (str.equals("drawableMsgInMedia")) {
            vg7 vg7Var9 = kd8Var.N0;
            if (vg7Var9 == null) {
                vg7Var9 = new vg7(1, false, false, dh7Var);
                kd8Var.N0 = vg7Var9;
            }
            vg7Var9.invalidateSelf();
            return kd8Var.N0;
        } else if (str.equals("drawableMsgInMediaSelected")) {
            vg7 vg7Var10 = kd8Var.O0;
            if (vg7Var10 == null) {
                vg7 vg7Var11 = new vg7(1, false, true, dh7Var);
                kd8Var.O0 = vg7Var11;
                return vg7Var11;
            }
            return vg7Var10;
        } else if (str.equals("drawableMsgOutMedia")) {
            vg7 vg7Var12 = kd8Var.P0;
            if (vg7Var12 == null) {
                vg7 vg7Var13 = new vg7(1, true, false, dh7Var);
                kd8Var.P0 = vg7Var13;
                return vg7Var13;
            }
            return vg7Var12;
        } else if (str.equals("drawableMsgOutMediaSelected")) {
            vg7 vg7Var14 = kd8Var.Q0;
            if (vg7Var14 == null) {
                vg7 vg7Var15 = new vg7(1, true, true, dh7Var);
                kd8Var.Q0 = vg7Var15;
                return vg7Var15;
            }
            return vg7Var14;
        } else {
            return ord.R0(str);
        }
    }

    @Override
    public final int h(int i) {
        return this.e.H0.get(i, ord.v0(null, i, false));
    }

    @Override
    public final int j(int i) {
        return h(i);
    }

    @Override
    public final void i(int i, int i2) {
    }
}
