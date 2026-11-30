package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
public final class g57 implements kqb {
    public final TextPaint a;
    public final TextPaint b;
    public final TextPaint c;
    public final Paint d;
    public final Paint e;
    public final ry7 f;

    public g57(ry7 ry7Var) {
        this.f = ry7Var;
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
        textPaint.setTextSize(gl.M(Math.max(16, kha.S0) - 2));
        textPaint2.setTextSize(gl.M(Math.max(16, kha.S0) - 2));
        textPaint3.setTextSize(gl.M(15.0f));
        textPaint3.setTypeface(gl.o());
        paint.setColor(352321536);
    }

    @Override
    public final boolean a() {
        return this.f.D0;
    }

    @Override
    public final void b(float f, float f2, int i, int i2) {
        pqb.q(f, f2, i, i2);
    }

    @Override
    public final ColorFilter c() {
        return pqb.v3;
    }

    @Override
    public final Paint d(String str) {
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
                return pqb.T0(str);
        }
    }

    @Override
    public final boolean e() {
        return kha.D0;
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
        ry7 ry7Var = this.f;
        g57 g57Var = ry7Var.F0;
        if (str.equals("drawableMsgIn")) {
            y47 y47Var = ry7Var.G0;
            if (y47Var == null) {
                y47 y47Var2 = new y47(0, false, false, g57Var);
                ry7Var.G0 = y47Var2;
                return y47Var2;
            }
            return y47Var;
        } else if (str.equals("drawableMsgInSelected")) {
            y47 y47Var3 = ry7Var.H0;
            if (y47Var3 == null) {
                y47 y47Var4 = new y47(0, false, true, g57Var);
                ry7Var.H0 = y47Var4;
                return y47Var4;
            }
            return y47Var3;
        } else if (str.equals("drawableMsgOut")) {
            y47 y47Var5 = ry7Var.I0;
            if (y47Var5 == null) {
                y47 y47Var6 = new y47(0, true, false, g57Var);
                ry7Var.I0 = y47Var6;
                return y47Var6;
            }
            return y47Var5;
        } else if (str.equals("drawableMsgOutSelected")) {
            y47 y47Var7 = ry7Var.J0;
            if (y47Var7 == null) {
                y47 y47Var8 = new y47(0, true, true, g57Var);
                ry7Var.J0 = y47Var8;
                return y47Var8;
            }
            return y47Var7;
        } else if (str.equals("drawableMsgInMedia")) {
            y47 y47Var9 = ry7Var.K0;
            if (y47Var9 == null) {
                y47Var9 = new y47(1, false, false, g57Var);
                ry7Var.K0 = y47Var9;
            }
            y47Var9.invalidateSelf();
            return ry7Var.K0;
        } else if (str.equals("drawableMsgInMediaSelected")) {
            y47 y47Var10 = ry7Var.L0;
            if (y47Var10 == null) {
                y47 y47Var11 = new y47(1, false, true, g57Var);
                ry7Var.L0 = y47Var11;
                return y47Var11;
            }
            return y47Var10;
        } else if (str.equals("drawableMsgOutMedia")) {
            y47 y47Var12 = ry7Var.M0;
            if (y47Var12 == null) {
                y47 y47Var13 = new y47(1, true, false, g57Var);
                ry7Var.M0 = y47Var13;
                return y47Var13;
            }
            return y47Var12;
        } else if (str.equals("drawableMsgOutMediaSelected")) {
            y47 y47Var14 = ry7Var.N0;
            if (y47Var14 == null) {
                y47 y47Var15 = new y47(1, true, true, g57Var);
                ry7Var.N0 = y47Var15;
                return y47Var15;
            }
            return y47Var14;
        } else {
            return pqb.P0(str);
        }
    }

    @Override
    public final int h(int i) {
        return this.f.E0.get(i, pqb.w0(null, i, false));
    }

    @Override
    public final int j(int i) {
        return h(i);
    }

    @Override
    public final void i(int i, int i2) {
    }
}
