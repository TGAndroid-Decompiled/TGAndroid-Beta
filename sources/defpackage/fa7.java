package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
public final class fa7 implements rxb {
    public final TextPaint a = new TextPaint();
    public final TextPaint b = new TextPaint();
    public final TextPaint c = new TextPaint();
    public final sha d = new sha();
    public final f58 e;

    public fa7(f58 f58Var) {
        this.e = f58Var;
        for (int i : zs8.G(3)) {
            this.d.i(i).c.a(-16777216);
        }
        this.a.setTextSize(bm.M(Math.max(16, doa.S0) - 2));
        this.b.setTextSize(bm.M(Math.max(16, doa.S0) - 2));
        this.c.setTextSize(bm.M(15.0f));
        this.c.setTypeface(bm.o());
    }

    @Override
    public final boolean a() {
        return this.e.D0;
    }

    @Override
    public final ColorFilter b() {
        return vxb.p3;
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
                return vxb.U0(str);
        }
    }

    @Override
    public final sha d() {
        return this.d;
    }

    @Override
    public final boolean e() {
        return doa.C0;
    }

    @Override
    public final int f(int i) {
        return i(i);
    }

    @Override
    public final boolean g() {
        return false;
    }

    @Override
    public final Drawable getDrawable(String str) {
        f58 f58Var = this.e;
        fa7 fa7Var = f58Var.F0;
        if (str.equals("drawableMsgIn")) {
            w97 w97Var = f58Var.G0;
            if (w97Var == null) {
                w97 w97Var2 = new w97(0, false, false, fa7Var);
                f58Var.G0 = w97Var2;
                return w97Var2;
            }
            return w97Var;
        } else if (str.equals("drawableMsgInSelected")) {
            w97 w97Var3 = f58Var.H0;
            if (w97Var3 == null) {
                w97 w97Var4 = new w97(0, false, true, fa7Var);
                f58Var.H0 = w97Var4;
                return w97Var4;
            }
            return w97Var3;
        } else if (str.equals("drawableMsgOut")) {
            w97 w97Var5 = f58Var.I0;
            if (w97Var5 == null) {
                w97 w97Var6 = new w97(0, true, false, fa7Var);
                f58Var.I0 = w97Var6;
                return w97Var6;
            }
            return w97Var5;
        } else if (str.equals("drawableMsgOutSelected")) {
            w97 w97Var7 = f58Var.J0;
            if (w97Var7 == null) {
                w97 w97Var8 = new w97(0, true, true, fa7Var);
                f58Var.J0 = w97Var8;
                return w97Var8;
            }
            return w97Var7;
        } else if (str.equals("drawableMsgInMedia")) {
            w97 w97Var9 = f58Var.K0;
            if (w97Var9 == null) {
                w97Var9 = new w97(1, false, false, fa7Var);
                f58Var.K0 = w97Var9;
            }
            w97Var9.invalidateSelf();
            return f58Var.K0;
        } else if (str.equals("drawableMsgInMediaSelected")) {
            w97 w97Var10 = f58Var.L0;
            if (w97Var10 == null) {
                w97 w97Var11 = new w97(1, false, true, fa7Var);
                f58Var.L0 = w97Var11;
                return w97Var11;
            }
            return w97Var10;
        } else if (str.equals("drawableMsgOutMedia")) {
            w97 w97Var12 = f58Var.M0;
            if (w97Var12 == null) {
                w97 w97Var13 = new w97(1, true, false, fa7Var);
                f58Var.M0 = w97Var13;
                return w97Var13;
            }
            return w97Var12;
        } else if (str.equals("drawableMsgOutMediaSelected")) {
            w97 w97Var14 = f58Var.N0;
            if (w97Var14 == null) {
                w97 w97Var15 = new w97(1, true, true, fa7Var);
                f58Var.N0 = w97Var15;
                return w97Var15;
            }
            return w97Var14;
        } else {
            return vxb.P0(str);
        }
    }

    @Override
    public final int i(int i) {
        return this.e.E0.get(i, vxb.v0(null, i, false));
    }

    @Override
    public final int k(int i) {
        return i(i);
    }

    @Override
    public final rxb h() {
        return this;
    }

    @Override
    public final void j(int i, int i2) {
    }
}
