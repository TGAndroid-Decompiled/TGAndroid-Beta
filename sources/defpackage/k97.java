package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
public final class k97 implements ewb {
    public final TextPaint a;
    public final TextPaint b;
    public final TextPaint c;
    public final Paint d;
    public final Paint e;
    public final c48 f;

    public k97(c48 c48Var) {
        this.f = c48Var;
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
        textPaint.setTextSize(am.M(Math.max(16, uma.R0) - 2));
        textPaint2.setTextSize(am.M(Math.max(16, uma.R0) - 2));
        textPaint3.setTextSize(am.M(15.0f));
        textPaint3.setTypeface(am.o());
        paint.setColor(352321536);
    }

    @Override
    public final boolean b() {
        return this.f.D0;
    }

    @Override
    public final void c(float f, float f2, int i, int i2) {
        jwb.q(f, f2, i, i2);
    }

    @Override
    public final ColorFilter d() {
        return jwb.v3;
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
                return jwb.U0(str);
        }
    }

    @Override
    public final boolean f() {
        return uma.C0;
    }

    @Override
    public final int g(int i) {
        return j(i);
    }

    @Override
    public final Drawable getDrawable(String str) {
        c48 c48Var = this.f;
        k97 k97Var = c48Var.F0;
        if (str.equals("drawableMsgIn")) {
            b97 b97Var = c48Var.G0;
            if (b97Var == null) {
                b97 b97Var2 = new b97(0, false, false, k97Var);
                c48Var.G0 = b97Var2;
                return b97Var2;
            }
            return b97Var;
        } else if (str.equals("drawableMsgInSelected")) {
            b97 b97Var3 = c48Var.H0;
            if (b97Var3 == null) {
                b97 b97Var4 = new b97(0, false, true, k97Var);
                c48Var.H0 = b97Var4;
                return b97Var4;
            }
            return b97Var3;
        } else if (str.equals("drawableMsgOut")) {
            b97 b97Var5 = c48Var.I0;
            if (b97Var5 == null) {
                b97 b97Var6 = new b97(0, true, false, k97Var);
                c48Var.I0 = b97Var6;
                return b97Var6;
            }
            return b97Var5;
        } else if (str.equals("drawableMsgOutSelected")) {
            b97 b97Var7 = c48Var.J0;
            if (b97Var7 == null) {
                b97 b97Var8 = new b97(0, true, true, k97Var);
                c48Var.J0 = b97Var8;
                return b97Var8;
            }
            return b97Var7;
        } else if (str.equals("drawableMsgInMedia")) {
            b97 b97Var9 = c48Var.K0;
            if (b97Var9 == null) {
                b97Var9 = new b97(1, false, false, k97Var);
                c48Var.K0 = b97Var9;
            }
            b97Var9.invalidateSelf();
            return c48Var.K0;
        } else if (str.equals("drawableMsgInMediaSelected")) {
            b97 b97Var10 = c48Var.L0;
            if (b97Var10 == null) {
                b97 b97Var11 = new b97(1, false, true, k97Var);
                c48Var.L0 = b97Var11;
                return b97Var11;
            }
            return b97Var10;
        } else if (str.equals("drawableMsgOutMedia")) {
            b97 b97Var12 = c48Var.M0;
            if (b97Var12 == null) {
                b97 b97Var13 = new b97(1, true, false, k97Var);
                c48Var.M0 = b97Var13;
                return b97Var13;
            }
            return b97Var12;
        } else if (str.equals("drawableMsgOutMediaSelected")) {
            b97 b97Var14 = c48Var.N0;
            if (b97Var14 == null) {
                b97 b97Var15 = new b97(1, true, true, k97Var);
                c48Var.N0 = b97Var15;
                return b97Var15;
            }
            return b97Var14;
        } else {
            return jwb.Q0(str);
        }
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final int j(int i) {
        return this.f.E0.get(i, jwb.x0(null, i, false));
    }

    @Override
    public final int l(int i) {
        return j(i);
    }

    @Override
    public final ewb i() {
        return this;
    }

    @Override
    public final void k(int i, int i2) {
    }
}
