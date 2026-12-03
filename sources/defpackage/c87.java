package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
public final class c87 implements stb {
    public final TextPaint a;
    public final TextPaint b;
    public final TextPaint c;
    public final Paint d;
    public final Paint e;
    public final t18 f;

    public c87(t18 t18Var) {
        this.f = t18Var;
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
        textPaint.setTextSize(pl.M(Math.max(16, mka.R0) - 2));
        textPaint2.setTextSize(pl.M(Math.max(16, mka.R0) - 2));
        textPaint3.setTextSize(pl.M(15.0f));
        textPaint3.setTypeface(pl.o());
        paint.setColor(352321536);
    }

    @Override
    public final boolean b() {
        return this.f.D0;
    }

    @Override
    public final void c(float f, float f2, int i, int i2) {
        wtb.q(f, f2, i, i2);
    }

    @Override
    public final ColorFilter d() {
        return wtb.v3;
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
                return wtb.T0(str);
        }
    }

    @Override
    public final boolean f() {
        return mka.C0;
    }

    @Override
    public final int g(int i) {
        return i(i);
    }

    @Override
    public final Drawable getDrawable(String str) {
        t18 t18Var = this.f;
        c87 c87Var = t18Var.F0;
        if (str.equals("drawableMsgIn")) {
            t77 t77Var = t18Var.G0;
            if (t77Var == null) {
                t77 t77Var2 = new t77(0, false, false, c87Var);
                t18Var.G0 = t77Var2;
                return t77Var2;
            }
            return t77Var;
        } else if (str.equals("drawableMsgInSelected")) {
            t77 t77Var3 = t18Var.H0;
            if (t77Var3 == null) {
                t77 t77Var4 = new t77(0, false, true, c87Var);
                t18Var.H0 = t77Var4;
                return t77Var4;
            }
            return t77Var3;
        } else if (str.equals("drawableMsgOut")) {
            t77 t77Var5 = t18Var.I0;
            if (t77Var5 == null) {
                t77 t77Var6 = new t77(0, true, false, c87Var);
                t18Var.I0 = t77Var6;
                return t77Var6;
            }
            return t77Var5;
        } else if (str.equals("drawableMsgOutSelected")) {
            t77 t77Var7 = t18Var.J0;
            if (t77Var7 == null) {
                t77 t77Var8 = new t77(0, true, true, c87Var);
                t18Var.J0 = t77Var8;
                return t77Var8;
            }
            return t77Var7;
        } else if (str.equals("drawableMsgInMedia")) {
            t77 t77Var9 = t18Var.K0;
            if (t77Var9 == null) {
                t77Var9 = new t77(1, false, false, c87Var);
                t18Var.K0 = t77Var9;
            }
            t77Var9.invalidateSelf();
            return t18Var.K0;
        } else if (str.equals("drawableMsgInMediaSelected")) {
            t77 t77Var10 = t18Var.L0;
            if (t77Var10 == null) {
                t77 t77Var11 = new t77(1, false, true, c87Var);
                t18Var.L0 = t77Var11;
                return t77Var11;
            }
            return t77Var10;
        } else if (str.equals("drawableMsgOutMedia")) {
            t77 t77Var12 = t18Var.M0;
            if (t77Var12 == null) {
                t77 t77Var13 = new t77(1, true, false, c87Var);
                t18Var.M0 = t77Var13;
                return t77Var13;
            }
            return t77Var12;
        } else if (str.equals("drawableMsgOutMediaSelected")) {
            t77 t77Var14 = t18Var.N0;
            if (t77Var14 == null) {
                t77 t77Var15 = new t77(1, true, true, c87Var);
                t18Var.N0 = t77Var15;
                return t77Var15;
            }
            return t77Var14;
        } else {
            return wtb.P0(str);
        }
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final int i(int i) {
        return this.f.E0.get(i, wtb.w0(null, i, false));
    }

    @Override
    public final int k(int i) {
        return i(i);
    }

    @Override
    public final void j(int i, int i2) {
    }
}
