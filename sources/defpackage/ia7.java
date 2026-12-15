package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
public final class ia7 implements yxb {
    public final TextPaint a = new TextPaint();
    public final TextPaint b = new TextPaint();
    public final TextPaint c = new TextPaint();
    public final vha d = new vha();
    public final i58 e;

    public ia7(i58 i58Var) {
        this.e = i58Var;
        for (int i : ct8.G(3)) {
            this.d.i(i).c.a(-16777216);
        }
        this.a.setTextSize(bm.M(Math.max(16, goa.S0) - 2));
        this.b.setTextSize(bm.M(Math.max(16, goa.S0) - 2));
        this.c.setTextSize(bm.M(15.0f));
        this.c.setTypeface(bm.o());
    }

    @Override
    public final boolean a() {
        return this.e.D0;
    }

    @Override
    public final ColorFilter b() {
        return cyb.p3;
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
                return cyb.U0(str);
        }
    }

    @Override
    public final vha d() {
        return this.d;
    }

    @Override
    public final boolean e() {
        return goa.C0;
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
        i58 i58Var = this.e;
        ia7 ia7Var = i58Var.F0;
        if (str.equals("drawableMsgIn")) {
            z97 z97Var = i58Var.G0;
            if (z97Var == null) {
                z97 z97Var2 = new z97(0, false, false, ia7Var);
                i58Var.G0 = z97Var2;
                return z97Var2;
            }
            return z97Var;
        } else if (str.equals("drawableMsgInSelected")) {
            z97 z97Var3 = i58Var.H0;
            if (z97Var3 == null) {
                z97 z97Var4 = new z97(0, false, true, ia7Var);
                i58Var.H0 = z97Var4;
                return z97Var4;
            }
            return z97Var3;
        } else if (str.equals("drawableMsgOut")) {
            z97 z97Var5 = i58Var.I0;
            if (z97Var5 == null) {
                z97 z97Var6 = new z97(0, true, false, ia7Var);
                i58Var.I0 = z97Var6;
                return z97Var6;
            }
            return z97Var5;
        } else if (str.equals("drawableMsgOutSelected")) {
            z97 z97Var7 = i58Var.J0;
            if (z97Var7 == null) {
                z97 z97Var8 = new z97(0, true, true, ia7Var);
                i58Var.J0 = z97Var8;
                return z97Var8;
            }
            return z97Var7;
        } else if (str.equals("drawableMsgInMedia")) {
            z97 z97Var9 = i58Var.K0;
            if (z97Var9 == null) {
                z97Var9 = new z97(1, false, false, ia7Var);
                i58Var.K0 = z97Var9;
            }
            z97Var9.invalidateSelf();
            return i58Var.K0;
        } else if (str.equals("drawableMsgInMediaSelected")) {
            z97 z97Var10 = i58Var.L0;
            if (z97Var10 == null) {
                z97 z97Var11 = new z97(1, false, true, ia7Var);
                i58Var.L0 = z97Var11;
                return z97Var11;
            }
            return z97Var10;
        } else if (str.equals("drawableMsgOutMedia")) {
            z97 z97Var12 = i58Var.M0;
            if (z97Var12 == null) {
                z97 z97Var13 = new z97(1, true, false, ia7Var);
                i58Var.M0 = z97Var13;
                return z97Var13;
            }
            return z97Var12;
        } else if (str.equals("drawableMsgOutMediaSelected")) {
            z97 z97Var14 = i58Var.N0;
            if (z97Var14 == null) {
                z97 z97Var15 = new z97(1, true, true, ia7Var);
                i58Var.N0 = z97Var15;
                return z97Var15;
            }
            return z97Var14;
        } else {
            return cyb.P0(str);
        }
    }

    @Override
    public final int i(int i) {
        return this.e.E0.get(i, cyb.v0(null, i, false));
    }

    @Override
    public final int k(int i) {
        return i(i);
    }

    @Override
    public final yxb h() {
        return this;
    }

    @Override
    public final void j(int i, int i2) {
    }
}
