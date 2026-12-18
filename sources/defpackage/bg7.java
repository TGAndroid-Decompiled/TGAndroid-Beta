package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
public final class bg7 implements f6c {
    public final TextPaint a = new TextPaint();
    public final TextPaint b = new TextPaint();
    public final TextPaint c = new TextPaint();
    public final vpa d = new vpa();
    public final zb8 e;

    public bg7(zb8 zb8Var) {
        this.e = zb8Var;
        for (int i : wz8.G(3)) {
            this.d.i(i).c.a(-16777216);
        }
        this.a.setTextSize(cm.M(Math.max(16, hwa.S0) - 2));
        this.b.setTextSize(cm.M(Math.max(16, hwa.S0) - 2));
        this.c.setTextSize(cm.M(15.0f));
        this.c.setTypeface(cm.o());
    }

    @Override
    public final boolean a() {
        return this.e.G0;
    }

    @Override
    public final ColorFilter b() {
        return j6c.p3;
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
                return j6c.U0(str);
        }
    }

    @Override
    public final vpa d() {
        return this.d;
    }

    @Override
    public final boolean e() {
        return hwa.C0;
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
        zb8 zb8Var = this.e;
        bg7 bg7Var = zb8Var.I0;
        if (str.equals("drawableMsgIn")) {
            sf7 sf7Var = zb8Var.J0;
            if (sf7Var == null) {
                sf7 sf7Var2 = new sf7(0, false, false, bg7Var);
                zb8Var.J0 = sf7Var2;
                return sf7Var2;
            }
            return sf7Var;
        } else if (str.equals("drawableMsgInSelected")) {
            sf7 sf7Var3 = zb8Var.K0;
            if (sf7Var3 == null) {
                sf7 sf7Var4 = new sf7(0, false, true, bg7Var);
                zb8Var.K0 = sf7Var4;
                return sf7Var4;
            }
            return sf7Var3;
        } else if (str.equals("drawableMsgOut")) {
            sf7 sf7Var5 = zb8Var.L0;
            if (sf7Var5 == null) {
                sf7 sf7Var6 = new sf7(0, true, false, bg7Var);
                zb8Var.L0 = sf7Var6;
                return sf7Var6;
            }
            return sf7Var5;
        } else if (str.equals("drawableMsgOutSelected")) {
            sf7 sf7Var7 = zb8Var.M0;
            if (sf7Var7 == null) {
                sf7 sf7Var8 = new sf7(0, true, true, bg7Var);
                zb8Var.M0 = sf7Var8;
                return sf7Var8;
            }
            return sf7Var7;
        } else if (str.equals("drawableMsgInMedia")) {
            sf7 sf7Var9 = zb8Var.N0;
            if (sf7Var9 == null) {
                sf7Var9 = new sf7(1, false, false, bg7Var);
                zb8Var.N0 = sf7Var9;
            }
            sf7Var9.invalidateSelf();
            return zb8Var.N0;
        } else if (str.equals("drawableMsgInMediaSelected")) {
            sf7 sf7Var10 = zb8Var.O0;
            if (sf7Var10 == null) {
                sf7 sf7Var11 = new sf7(1, false, true, bg7Var);
                zb8Var.O0 = sf7Var11;
                return sf7Var11;
            }
            return sf7Var10;
        } else if (str.equals("drawableMsgOutMedia")) {
            sf7 sf7Var12 = zb8Var.P0;
            if (sf7Var12 == null) {
                sf7 sf7Var13 = new sf7(1, true, false, bg7Var);
                zb8Var.P0 = sf7Var13;
                return sf7Var13;
            }
            return sf7Var12;
        } else if (str.equals("drawableMsgOutMediaSelected")) {
            sf7 sf7Var14 = zb8Var.Q0;
            if (sf7Var14 == null) {
                sf7 sf7Var15 = new sf7(1, true, true, bg7Var);
                zb8Var.Q0 = sf7Var15;
                return sf7Var15;
            }
            return sf7Var14;
        } else {
            return j6c.P0(str);
        }
    }

    @Override
    public final int i(int i) {
        return this.e.H0.get(i, j6c.v0(null, i, false));
    }

    @Override
    public final int k(int i) {
        return i(i);
    }

    @Override
    public final f6c h() {
        return this;
    }

    @Override
    public final void j(int i, int i2) {
    }
}
