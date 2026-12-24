package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
public final class nb7 implements k0c {
    public final TextPaint a = new TextPaint();
    public final TextPaint b = new TextPaint();
    public final TextPaint c = new TextPaint();
    public final uja d = new uja();
    public final c78 e;

    public nb7(c78 c78Var) {
        this.e = c78Var;
        for (int i : vu8.G(3)) {
            this.d.i(i).c.a(-16777216);
        }
        this.a.setTextSize(bm.M(Math.max(16, hqa.T0) - 2));
        this.b.setTextSize(bm.M(Math.max(16, hqa.T0) - 2));
        this.c.setTextSize(bm.M(15.0f));
        this.c.setTypeface(bm.o());
    }

    @Override
    public final boolean a() {
        return this.e.D0;
    }

    @Override
    public final ColorFilter b() {
        return p0c.p3;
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
                return p0c.V0(str);
        }
    }

    @Override
    public final uja d() {
        return this.d;
    }

    @Override
    public final boolean e() {
        return hqa.B0;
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
        c78 c78Var = this.e;
        nb7 nb7Var = c78Var.F0;
        if (str.equals("drawableMsgIn")) {
            eb7 eb7Var = c78Var.G0;
            if (eb7Var == null) {
                eb7 eb7Var2 = new eb7(0, false, false, nb7Var);
                c78Var.G0 = eb7Var2;
                return eb7Var2;
            }
            return eb7Var;
        } else if (str.equals("drawableMsgInSelected")) {
            eb7 eb7Var3 = c78Var.H0;
            if (eb7Var3 == null) {
                eb7 eb7Var4 = new eb7(0, false, true, nb7Var);
                c78Var.H0 = eb7Var4;
                return eb7Var4;
            }
            return eb7Var3;
        } else if (str.equals("drawableMsgOut")) {
            eb7 eb7Var5 = c78Var.I0;
            if (eb7Var5 == null) {
                eb7 eb7Var6 = new eb7(0, true, false, nb7Var);
                c78Var.I0 = eb7Var6;
                return eb7Var6;
            }
            return eb7Var5;
        } else if (str.equals("drawableMsgOutSelected")) {
            eb7 eb7Var7 = c78Var.J0;
            if (eb7Var7 == null) {
                eb7 eb7Var8 = new eb7(0, true, true, nb7Var);
                c78Var.J0 = eb7Var8;
                return eb7Var8;
            }
            return eb7Var7;
        } else if (str.equals("drawableMsgInMedia")) {
            eb7 eb7Var9 = c78Var.K0;
            if (eb7Var9 == null) {
                eb7Var9 = new eb7(1, false, false, nb7Var);
                c78Var.K0 = eb7Var9;
            }
            eb7Var9.invalidateSelf();
            return c78Var.K0;
        } else if (str.equals("drawableMsgInMediaSelected")) {
            eb7 eb7Var10 = c78Var.L0;
            if (eb7Var10 == null) {
                eb7 eb7Var11 = new eb7(1, false, true, nb7Var);
                c78Var.L0 = eb7Var11;
                return eb7Var11;
            }
            return eb7Var10;
        } else if (str.equals("drawableMsgOutMedia")) {
            eb7 eb7Var12 = c78Var.M0;
            if (eb7Var12 == null) {
                eb7 eb7Var13 = new eb7(1, true, false, nb7Var);
                c78Var.M0 = eb7Var13;
                return eb7Var13;
            }
            return eb7Var12;
        } else if (str.equals("drawableMsgOutMediaSelected")) {
            eb7 eb7Var14 = c78Var.N0;
            if (eb7Var14 == null) {
                eb7 eb7Var15 = new eb7(1, true, true, nb7Var);
                c78Var.N0 = eb7Var15;
                return eb7Var15;
            }
            return eb7Var14;
        } else {
            return p0c.Q0(str);
        }
    }

    @Override
    public final int h(int i) {
        return this.e.E0.get(i, p0c.v0(null, i, false));
    }

    @Override
    public final int j(int i) {
        return h(i);
    }

    @Override
    public final void i(int i, int i2) {
    }
}
