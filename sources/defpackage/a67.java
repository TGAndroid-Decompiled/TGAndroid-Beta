package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
public final class a67 implements wqb {
    public final TextPaint a;
    public final TextPaint b;
    public final TextPaint c;
    public final Paint d;
    public final Paint e;
    public final cz7 f;

    public a67(cz7 cz7Var) {
        this.f = cz7Var;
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
        textPaint.setTextSize(hm.L(Math.max(16, rha.S0) - 2));
        textPaint2.setTextSize(hm.L(Math.max(16, rha.S0) - 2));
        textPaint3.setTextSize(hm.L(15.0f));
        textPaint3.setTypeface(hm.o());
        paint.setColor(352321536);
    }

    @Override
    public final boolean a() {
        return this.f.D0;
    }

    @Override
    public final void b(float f, float f2, int i, int i2) {
        brb.q(f, f2, i, i2);
    }

    @Override
    public final ColorFilter c() {
        return brb.v3;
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
                return brb.T0(str);
        }
    }

    @Override
    public final boolean e() {
        return rha.D0;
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
        cz7 cz7Var = this.f;
        a67 a67Var = cz7Var.F0;
        if (str.equals("drawableMsgIn")) {
            s57 s57Var = cz7Var.G0;
            if (s57Var == null) {
                s57 s57Var2 = new s57(0, false, false, a67Var);
                cz7Var.G0 = s57Var2;
                return s57Var2;
            }
            return s57Var;
        } else if (str.equals("drawableMsgInSelected")) {
            s57 s57Var3 = cz7Var.H0;
            if (s57Var3 == null) {
                s57 s57Var4 = new s57(0, false, true, a67Var);
                cz7Var.H0 = s57Var4;
                return s57Var4;
            }
            return s57Var3;
        } else if (str.equals("drawableMsgOut")) {
            s57 s57Var5 = cz7Var.I0;
            if (s57Var5 == null) {
                s57 s57Var6 = new s57(0, true, false, a67Var);
                cz7Var.I0 = s57Var6;
                return s57Var6;
            }
            return s57Var5;
        } else if (str.equals("drawableMsgOutSelected")) {
            s57 s57Var7 = cz7Var.J0;
            if (s57Var7 == null) {
                s57 s57Var8 = new s57(0, true, true, a67Var);
                cz7Var.J0 = s57Var8;
                return s57Var8;
            }
            return s57Var7;
        } else if (str.equals("drawableMsgInMedia")) {
            s57 s57Var9 = cz7Var.K0;
            if (s57Var9 == null) {
                s57Var9 = new s57(1, false, false, a67Var);
                cz7Var.K0 = s57Var9;
            }
            s57Var9.invalidateSelf();
            return cz7Var.K0;
        } else if (str.equals("drawableMsgInMediaSelected")) {
            s57 s57Var10 = cz7Var.L0;
            if (s57Var10 == null) {
                s57 s57Var11 = new s57(1, false, true, a67Var);
                cz7Var.L0 = s57Var11;
                return s57Var11;
            }
            return s57Var10;
        } else if (str.equals("drawableMsgOutMedia")) {
            s57 s57Var12 = cz7Var.M0;
            if (s57Var12 == null) {
                s57 s57Var13 = new s57(1, true, false, a67Var);
                cz7Var.M0 = s57Var13;
                return s57Var13;
            }
            return s57Var12;
        } else if (str.equals("drawableMsgOutMediaSelected")) {
            s57 s57Var14 = cz7Var.N0;
            if (s57Var14 == null) {
                s57 s57Var15 = new s57(1, true, true, a67Var);
                cz7Var.N0 = s57Var15;
                return s57Var15;
            }
            return s57Var14;
        } else {
            return brb.P0(str);
        }
    }

    @Override
    public final int h(int i) {
        return this.f.E0.get(i, brb.w0(null, i, false));
    }

    @Override
    public final int j(int i) {
        return h(i);
    }

    @Override
    public final void i(int i, int i2) {
    }
}
