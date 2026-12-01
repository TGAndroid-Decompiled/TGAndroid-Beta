package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
public final class i77 implements ysb {
    public final TextPaint a;
    public final TextPaint b;
    public final TextPaint c;
    public final Paint d;
    public final Paint e;
    public final c18 f;

    public i77(c18 c18Var) {
        this.f = c18Var;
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
        textPaint.setTextSize(gl.M(Math.max(16, vja.S0) - 2));
        textPaint2.setTextSize(gl.M(Math.max(16, vja.S0) - 2));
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
        ctb.q(f, f2, i, i2);
    }

    @Override
    public final ColorFilter d() {
        return ctb.v3;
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
                return ctb.T0(str);
        }
    }

    @Override
    public final boolean f() {
        return vja.D0;
    }

    @Override
    public final int g(int i) {
        return i(i);
    }

    @Override
    public final Drawable getDrawable(String str) {
        c18 c18Var = this.f;
        i77 i77Var = c18Var.F0;
        if (str.equals("drawableMsgIn")) {
            z67 z67Var = c18Var.G0;
            if (z67Var == null) {
                z67 z67Var2 = new z67(0, false, false, i77Var);
                c18Var.G0 = z67Var2;
                return z67Var2;
            }
            return z67Var;
        } else if (str.equals("drawableMsgInSelected")) {
            z67 z67Var3 = c18Var.H0;
            if (z67Var3 == null) {
                z67 z67Var4 = new z67(0, false, true, i77Var);
                c18Var.H0 = z67Var4;
                return z67Var4;
            }
            return z67Var3;
        } else if (str.equals("drawableMsgOut")) {
            z67 z67Var5 = c18Var.I0;
            if (z67Var5 == null) {
                z67 z67Var6 = new z67(0, true, false, i77Var);
                c18Var.I0 = z67Var6;
                return z67Var6;
            }
            return z67Var5;
        } else if (str.equals("drawableMsgOutSelected")) {
            z67 z67Var7 = c18Var.J0;
            if (z67Var7 == null) {
                z67 z67Var8 = new z67(0, true, true, i77Var);
                c18Var.J0 = z67Var8;
                return z67Var8;
            }
            return z67Var7;
        } else if (str.equals("drawableMsgInMedia")) {
            z67 z67Var9 = c18Var.K0;
            if (z67Var9 == null) {
                z67Var9 = new z67(1, false, false, i77Var);
                c18Var.K0 = z67Var9;
            }
            z67Var9.invalidateSelf();
            return c18Var.K0;
        } else if (str.equals("drawableMsgInMediaSelected")) {
            z67 z67Var10 = c18Var.L0;
            if (z67Var10 == null) {
                z67 z67Var11 = new z67(1, false, true, i77Var);
                c18Var.L0 = z67Var11;
                return z67Var11;
            }
            return z67Var10;
        } else if (str.equals("drawableMsgOutMedia")) {
            z67 z67Var12 = c18Var.M0;
            if (z67Var12 == null) {
                z67 z67Var13 = new z67(1, true, false, i77Var);
                c18Var.M0 = z67Var13;
                return z67Var13;
            }
            return z67Var12;
        } else if (str.equals("drawableMsgOutMediaSelected")) {
            z67 z67Var14 = c18Var.N0;
            if (z67Var14 == null) {
                z67 z67Var15 = new z67(1, true, true, i77Var);
                c18Var.N0 = z67Var15;
                return z67Var15;
            }
            return z67Var14;
        } else {
            return ctb.P0(str);
        }
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final int i(int i) {
        return this.f.E0.get(i, ctb.w0(null, i, false));
    }

    @Override
    public final int k(int i) {
        return i(i);
    }

    @Override
    public final void j(int i, int i2) {
    }
}
