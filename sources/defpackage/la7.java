package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
public final class la7 implements cyb {
    public final TextPaint a = new TextPaint();
    public final TextPaint b = new TextPaint();
    public final TextPaint c = new TextPaint();
    public final yha d = new yha();
    public final l58 e;

    public la7(l58 l58Var) {
        this.e = l58Var;
        for (int i : ft8.G(3)) {
            this.d.i(i).c.a(-16777216);
        }
        this.a.setTextSize(bm.M(Math.max(16, joa.S0) - 2));
        this.b.setTextSize(bm.M(Math.max(16, joa.S0) - 2));
        this.c.setTextSize(bm.M(15.0f));
        this.c.setTypeface(bm.o());
    }

    @Override
    public final boolean a() {
        return this.e.D0;
    }

    @Override
    public final ColorFilter b() {
        return gyb.p3;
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
                return gyb.U0(str);
        }
    }

    @Override
    public final yha d() {
        return this.d;
    }

    @Override
    public final boolean e() {
        return joa.C0;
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
        l58 l58Var = this.e;
        la7 la7Var = l58Var.F0;
        if (str.equals("drawableMsgIn")) {
            ca7 ca7Var = l58Var.G0;
            if (ca7Var == null) {
                ca7 ca7Var2 = new ca7(0, false, false, la7Var);
                l58Var.G0 = ca7Var2;
                return ca7Var2;
            }
            return ca7Var;
        } else if (str.equals("drawableMsgInSelected")) {
            ca7 ca7Var3 = l58Var.H0;
            if (ca7Var3 == null) {
                ca7 ca7Var4 = new ca7(0, false, true, la7Var);
                l58Var.H0 = ca7Var4;
                return ca7Var4;
            }
            return ca7Var3;
        } else if (str.equals("drawableMsgOut")) {
            ca7 ca7Var5 = l58Var.I0;
            if (ca7Var5 == null) {
                ca7 ca7Var6 = new ca7(0, true, false, la7Var);
                l58Var.I0 = ca7Var6;
                return ca7Var6;
            }
            return ca7Var5;
        } else if (str.equals("drawableMsgOutSelected")) {
            ca7 ca7Var7 = l58Var.J0;
            if (ca7Var7 == null) {
                ca7 ca7Var8 = new ca7(0, true, true, la7Var);
                l58Var.J0 = ca7Var8;
                return ca7Var8;
            }
            return ca7Var7;
        } else if (str.equals("drawableMsgInMedia")) {
            ca7 ca7Var9 = l58Var.K0;
            if (ca7Var9 == null) {
                ca7Var9 = new ca7(1, false, false, la7Var);
                l58Var.K0 = ca7Var9;
            }
            ca7Var9.invalidateSelf();
            return l58Var.K0;
        } else if (str.equals("drawableMsgInMediaSelected")) {
            ca7 ca7Var10 = l58Var.L0;
            if (ca7Var10 == null) {
                ca7 ca7Var11 = new ca7(1, false, true, la7Var);
                l58Var.L0 = ca7Var11;
                return ca7Var11;
            }
            return ca7Var10;
        } else if (str.equals("drawableMsgOutMedia")) {
            ca7 ca7Var12 = l58Var.M0;
            if (ca7Var12 == null) {
                ca7 ca7Var13 = new ca7(1, true, false, la7Var);
                l58Var.M0 = ca7Var13;
                return ca7Var13;
            }
            return ca7Var12;
        } else if (str.equals("drawableMsgOutMediaSelected")) {
            ca7 ca7Var14 = l58Var.N0;
            if (ca7Var14 == null) {
                ca7 ca7Var15 = new ca7(1, true, true, la7Var);
                l58Var.N0 = ca7Var15;
                return ca7Var15;
            }
            return ca7Var14;
        } else {
            return gyb.P0(str);
        }
    }

    @Override
    public final int i(int i) {
        return this.e.E0.get(i, gyb.v0(null, i, false));
    }

    @Override
    public final int k(int i) {
        return i(i);
    }

    @Override
    public final cyb h() {
        return this;
    }

    @Override
    public final void j(int i, int i2) {
    }
}
