package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
public final class i67 implements trb {
    public final TextPaint a;
    public final TextPaint b;
    public final TextPaint c;
    public final Paint d;
    public final Paint e;
    public final yz7 f;

    public i67(yz7 yz7Var) {
        this.f = yz7Var;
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
        textPaint.setTextSize(hl.M(Math.max(16, qia.S0) - 2));
        textPaint2.setTextSize(hl.M(Math.max(16, qia.S0) - 2));
        textPaint3.setTextSize(hl.M(15.0f));
        textPaint3.setTypeface(hl.o());
        paint.setColor(352321536);
    }

    @Override
    public final boolean a() {
        return this.f.D0;
    }

    @Override
    public final void b(float f, float f2, int i, int i2) {
        xrb.q(f, f2, i, i2);
    }

    @Override
    public final ColorFilter c() {
        return xrb.v3;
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
                return xrb.T0(str);
        }
    }

    @Override
    public final boolean e() {
        return qia.D0;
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
        yz7 yz7Var = this.f;
        i67 i67Var = yz7Var.F0;
        if (str.equals("drawableMsgIn")) {
            a67 a67Var = yz7Var.G0;
            if (a67Var == null) {
                a67 a67Var2 = new a67(0, false, false, i67Var);
                yz7Var.G0 = a67Var2;
                return a67Var2;
            }
            return a67Var;
        } else if (str.equals("drawableMsgInSelected")) {
            a67 a67Var3 = yz7Var.H0;
            if (a67Var3 == null) {
                a67 a67Var4 = new a67(0, false, true, i67Var);
                yz7Var.H0 = a67Var4;
                return a67Var4;
            }
            return a67Var3;
        } else if (str.equals("drawableMsgOut")) {
            a67 a67Var5 = yz7Var.I0;
            if (a67Var5 == null) {
                a67 a67Var6 = new a67(0, true, false, i67Var);
                yz7Var.I0 = a67Var6;
                return a67Var6;
            }
            return a67Var5;
        } else if (str.equals("drawableMsgOutSelected")) {
            a67 a67Var7 = yz7Var.J0;
            if (a67Var7 == null) {
                a67 a67Var8 = new a67(0, true, true, i67Var);
                yz7Var.J0 = a67Var8;
                return a67Var8;
            }
            return a67Var7;
        } else if (str.equals("drawableMsgInMedia")) {
            a67 a67Var9 = yz7Var.K0;
            if (a67Var9 == null) {
                a67Var9 = new a67(1, false, false, i67Var);
                yz7Var.K0 = a67Var9;
            }
            a67Var9.invalidateSelf();
            return yz7Var.K0;
        } else if (str.equals("drawableMsgInMediaSelected")) {
            a67 a67Var10 = yz7Var.L0;
            if (a67Var10 == null) {
                a67 a67Var11 = new a67(1, false, true, i67Var);
                yz7Var.L0 = a67Var11;
                return a67Var11;
            }
            return a67Var10;
        } else if (str.equals("drawableMsgOutMedia")) {
            a67 a67Var12 = yz7Var.M0;
            if (a67Var12 == null) {
                a67 a67Var13 = new a67(1, true, false, i67Var);
                yz7Var.M0 = a67Var13;
                return a67Var13;
            }
            return a67Var12;
        } else if (str.equals("drawableMsgOutMediaSelected")) {
            a67 a67Var14 = yz7Var.N0;
            if (a67Var14 == null) {
                a67 a67Var15 = new a67(1, true, true, i67Var);
                yz7Var.N0 = a67Var15;
                return a67Var15;
            }
            return a67Var14;
        } else {
            return xrb.P0(str);
        }
    }

    @Override
    public final int h(int i) {
        return this.f.E0.get(i, xrb.w0(null, i, false));
    }

    @Override
    public final int j(int i) {
        return h(i);
    }

    @Override
    public final void i(int i, int i2) {
    }
}
