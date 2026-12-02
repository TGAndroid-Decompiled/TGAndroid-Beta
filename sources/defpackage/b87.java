package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
public final class b87 implements stb {
    public final TextPaint a;
    public final TextPaint b;
    public final TextPaint c;
    public final Paint d;
    public final Paint e;
    public final t18 f;

    public b87(t18 t18Var) {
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
        textPaint.setTextSize(ol.M(Math.max(16, mka.R0) - 2));
        textPaint2.setTextSize(ol.M(Math.max(16, mka.R0) - 2));
        textPaint3.setTextSize(ol.M(15.0f));
        textPaint3.setTypeface(ol.o());
        paint.setColor(352321536);
    }

    @Override
    public final boolean b() {
        return this.f.D0;
    }

    @Override
    public final void c(float f, float f2, int i, int i2) {
        xtb.q(f, f2, i, i2);
    }

    @Override
    public final ColorFilter d() {
        return xtb.v3;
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
                return xtb.T0(str);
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
        b87 b87Var = t18Var.F0;
        if (str.equals("drawableMsgIn")) {
            s77 s77Var = t18Var.G0;
            if (s77Var == null) {
                s77 s77Var2 = new s77(0, false, false, b87Var);
                t18Var.G0 = s77Var2;
                return s77Var2;
            }
            return s77Var;
        } else if (str.equals("drawableMsgInSelected")) {
            s77 s77Var3 = t18Var.H0;
            if (s77Var3 == null) {
                s77 s77Var4 = new s77(0, false, true, b87Var);
                t18Var.H0 = s77Var4;
                return s77Var4;
            }
            return s77Var3;
        } else if (str.equals("drawableMsgOut")) {
            s77 s77Var5 = t18Var.I0;
            if (s77Var5 == null) {
                s77 s77Var6 = new s77(0, true, false, b87Var);
                t18Var.I0 = s77Var6;
                return s77Var6;
            }
            return s77Var5;
        } else if (str.equals("drawableMsgOutSelected")) {
            s77 s77Var7 = t18Var.J0;
            if (s77Var7 == null) {
                s77 s77Var8 = new s77(0, true, true, b87Var);
                t18Var.J0 = s77Var8;
                return s77Var8;
            }
            return s77Var7;
        } else if (str.equals("drawableMsgInMedia")) {
            s77 s77Var9 = t18Var.K0;
            if (s77Var9 == null) {
                s77Var9 = new s77(1, false, false, b87Var);
                t18Var.K0 = s77Var9;
            }
            s77Var9.invalidateSelf();
            return t18Var.K0;
        } else if (str.equals("drawableMsgInMediaSelected")) {
            s77 s77Var10 = t18Var.L0;
            if (s77Var10 == null) {
                s77 s77Var11 = new s77(1, false, true, b87Var);
                t18Var.L0 = s77Var11;
                return s77Var11;
            }
            return s77Var10;
        } else if (str.equals("drawableMsgOutMedia")) {
            s77 s77Var12 = t18Var.M0;
            if (s77Var12 == null) {
                s77 s77Var13 = new s77(1, true, false, b87Var);
                t18Var.M0 = s77Var13;
                return s77Var13;
            }
            return s77Var12;
        } else if (str.equals("drawableMsgOutMediaSelected")) {
            s77 s77Var14 = t18Var.N0;
            if (s77Var14 == null) {
                s77 s77Var15 = new s77(1, true, true, b87Var);
                t18Var.N0 = s77Var15;
                return s77Var15;
            }
            return s77Var14;
        } else {
            return xtb.P0(str);
        }
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final int i(int i) {
        return this.f.E0.get(i, xtb.w0(null, i, false));
    }

    @Override
    public final int k(int i) {
        return i(i);
    }

    @Override
    public final void j(int i, int i2) {
    }
}
