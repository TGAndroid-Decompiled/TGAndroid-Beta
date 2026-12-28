package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
public final class fa7 implements wie {
    public final TextPaint a = new TextPaint();
    public final TextPaint b = new TextPaint();
    public final TextPaint c = new TextPaint();
    public final bha d = new bha();
    public final q58 e;

    public fa7(q58 q58Var) {
        this.e = q58Var;
        for (int i : vs8.G(3)) {
            this.d.i(i).c.a(-16777216);
        }
        this.a.setTextSize(nm.M(Math.max(16, fna.S0) - 2));
        this.b.setTextSize(nm.M(Math.max(16, fna.S0) - 2));
        this.c.setTextSize(nm.M(15.0f));
        this.c.setTypeface(nm.o());
    }

    @Override
    public final boolean a() {
        return this.e.G0;
    }

    @Override
    public final ColorFilter b() {
        return aje.p3;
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
                return aje.W0(str);
        }
    }

    @Override
    public final bha d() {
        return this.d;
    }

    @Override
    public final boolean e() {
        return fna.B0;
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
        q58 q58Var = this.e;
        fa7 fa7Var = q58Var.I0;
        if (str.equals("drawableMsgIn")) {
            x97 x97Var = q58Var.J0;
            if (x97Var == null) {
                x97 x97Var2 = new x97(0, false, false, fa7Var);
                q58Var.J0 = x97Var2;
                return x97Var2;
            }
            return x97Var;
        } else if (str.equals("drawableMsgInSelected")) {
            x97 x97Var3 = q58Var.K0;
            if (x97Var3 == null) {
                x97 x97Var4 = new x97(0, false, true, fa7Var);
                q58Var.K0 = x97Var4;
                return x97Var4;
            }
            return x97Var3;
        } else if (str.equals("drawableMsgOut")) {
            x97 x97Var5 = q58Var.L0;
            if (x97Var5 == null) {
                x97 x97Var6 = new x97(0, true, false, fa7Var);
                q58Var.L0 = x97Var6;
                return x97Var6;
            }
            return x97Var5;
        } else if (str.equals("drawableMsgOutSelected")) {
            x97 x97Var7 = q58Var.M0;
            if (x97Var7 == null) {
                x97 x97Var8 = new x97(0, true, true, fa7Var);
                q58Var.M0 = x97Var8;
                return x97Var8;
            }
            return x97Var7;
        } else if (str.equals("drawableMsgInMedia")) {
            x97 x97Var9 = q58Var.N0;
            if (x97Var9 == null) {
                x97Var9 = new x97(1, false, false, fa7Var);
                q58Var.N0 = x97Var9;
            }
            x97Var9.invalidateSelf();
            return q58Var.N0;
        } else if (str.equals("drawableMsgInMediaSelected")) {
            x97 x97Var10 = q58Var.O0;
            if (x97Var10 == null) {
                x97 x97Var11 = new x97(1, false, true, fa7Var);
                q58Var.O0 = x97Var11;
                return x97Var11;
            }
            return x97Var10;
        } else if (str.equals("drawableMsgOutMedia")) {
            x97 x97Var12 = q58Var.P0;
            if (x97Var12 == null) {
                x97 x97Var13 = new x97(1, true, false, fa7Var);
                q58Var.P0 = x97Var13;
                return x97Var13;
            }
            return x97Var12;
        } else if (str.equals("drawableMsgOutMediaSelected")) {
            x97 x97Var14 = q58Var.Q0;
            if (x97Var14 == null) {
                x97 x97Var15 = new x97(1, true, true, fa7Var);
                q58Var.Q0 = x97Var15;
                return x97Var15;
            }
            return x97Var14;
        } else {
            return aje.R0(str);
        }
    }

    @Override
    public final int h(int i) {
        return this.e.H0.get(i, aje.v0(null, i, false));
    }

    @Override
    public final int j(int i) {
        return h(i);
    }

    @Override
    public final void i(int i, int i2) {
    }
}
