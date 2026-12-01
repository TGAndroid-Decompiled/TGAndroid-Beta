package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
public final class h77 implements atb {
    public final TextPaint a;
    public final TextPaint b;
    public final TextPaint c;
    public final Paint d;
    public final Paint e;
    public final d18 f;

    public h77(d18 d18Var) {
        this.f = d18Var;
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
        textPaint.setTextSize(gl.M(Math.max(16, wja.S0) - 2));
        textPaint2.setTextSize(gl.M(Math.max(16, wja.S0) - 2));
        textPaint3.setTextSize(gl.M(15.0f));
        textPaint3.setTypeface(gl.o());
        paint.setColor(352321536);
    }

    @Override
    public final boolean b() {
        return this.f.D0;
    }

    @Override
    public final void c(float f, float f2, int i, int i2) {
        etb.q(f, f2, i, i2);
    }

    @Override
    public final ColorFilter d() {
        return etb.v3;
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
                return etb.T0(str);
        }
    }

    @Override
    public final boolean f() {
        return wja.D0;
    }

    @Override
    public final int g(int i) {
        return i(i);
    }

    @Override
    public final Drawable getDrawable(String str) {
        d18 d18Var = this.f;
        h77 h77Var = d18Var.F0;
        if (str.equals("drawableMsgIn")) {
            y67 y67Var = d18Var.G0;
            if (y67Var == null) {
                y67 y67Var2 = new y67(0, false, false, h77Var);
                d18Var.G0 = y67Var2;
                return y67Var2;
            }
            return y67Var;
        } else if (str.equals("drawableMsgInSelected")) {
            y67 y67Var3 = d18Var.H0;
            if (y67Var3 == null) {
                y67 y67Var4 = new y67(0, false, true, h77Var);
                d18Var.H0 = y67Var4;
                return y67Var4;
            }
            return y67Var3;
        } else if (str.equals("drawableMsgOut")) {
            y67 y67Var5 = d18Var.I0;
            if (y67Var5 == null) {
                y67 y67Var6 = new y67(0, true, false, h77Var);
                d18Var.I0 = y67Var6;
                return y67Var6;
            }
            return y67Var5;
        } else if (str.equals("drawableMsgOutSelected")) {
            y67 y67Var7 = d18Var.J0;
            if (y67Var7 == null) {
                y67 y67Var8 = new y67(0, true, true, h77Var);
                d18Var.J0 = y67Var8;
                return y67Var8;
            }
            return y67Var7;
        } else if (str.equals("drawableMsgInMedia")) {
            y67 y67Var9 = d18Var.K0;
            if (y67Var9 == null) {
                y67Var9 = new y67(1, false, false, h77Var);
                d18Var.K0 = y67Var9;
            }
            y67Var9.invalidateSelf();
            return d18Var.K0;
        } else if (str.equals("drawableMsgInMediaSelected")) {
            y67 y67Var10 = d18Var.L0;
            if (y67Var10 == null) {
                y67 y67Var11 = new y67(1, false, true, h77Var);
                d18Var.L0 = y67Var11;
                return y67Var11;
            }
            return y67Var10;
        } else if (str.equals("drawableMsgOutMedia")) {
            y67 y67Var12 = d18Var.M0;
            if (y67Var12 == null) {
                y67 y67Var13 = new y67(1, true, false, h77Var);
                d18Var.M0 = y67Var13;
                return y67Var13;
            }
            return y67Var12;
        } else if (str.equals("drawableMsgOutMediaSelected")) {
            y67 y67Var14 = d18Var.N0;
            if (y67Var14 == null) {
                y67 y67Var15 = new y67(1, true, true, h77Var);
                d18Var.N0 = y67Var15;
                return y67Var15;
            }
            return y67Var14;
        } else {
            return etb.P0(str);
        }
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final int i(int i) {
        return this.f.E0.get(i, etb.w0(null, i, false));
    }

    @Override
    public final int k(int i) {
        return i(i);
    }

    @Override
    public final void j(int i, int i2) {
    }
}
