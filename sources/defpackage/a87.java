package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
public final class a87 implements rtb {
    public final TextPaint a;
    public final TextPaint b;
    public final TextPaint c;
    public final Paint d;
    public final Paint e;
    public final s18 f;

    public a87(s18 s18Var) {
        this.f = s18Var;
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
        textPaint.setTextSize(ol.M(Math.max(16, lka.R0) - 2));
        textPaint2.setTextSize(ol.M(Math.max(16, lka.R0) - 2));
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
        return lka.C0;
    }

    @Override
    public final int g(int i) {
        return i(i);
    }

    @Override
    public final Drawable getDrawable(String str) {
        s18 s18Var = this.f;
        a87 a87Var = s18Var.F0;
        if (str.equals("drawableMsgIn")) {
            r77 r77Var = s18Var.G0;
            if (r77Var == null) {
                r77 r77Var2 = new r77(0, false, false, a87Var);
                s18Var.G0 = r77Var2;
                return r77Var2;
            }
            return r77Var;
        } else if (str.equals("drawableMsgInSelected")) {
            r77 r77Var3 = s18Var.H0;
            if (r77Var3 == null) {
                r77 r77Var4 = new r77(0, false, true, a87Var);
                s18Var.H0 = r77Var4;
                return r77Var4;
            }
            return r77Var3;
        } else if (str.equals("drawableMsgOut")) {
            r77 r77Var5 = s18Var.I0;
            if (r77Var5 == null) {
                r77 r77Var6 = new r77(0, true, false, a87Var);
                s18Var.I0 = r77Var6;
                return r77Var6;
            }
            return r77Var5;
        } else if (str.equals("drawableMsgOutSelected")) {
            r77 r77Var7 = s18Var.J0;
            if (r77Var7 == null) {
                r77 r77Var8 = new r77(0, true, true, a87Var);
                s18Var.J0 = r77Var8;
                return r77Var8;
            }
            return r77Var7;
        } else if (str.equals("drawableMsgInMedia")) {
            r77 r77Var9 = s18Var.K0;
            if (r77Var9 == null) {
                r77Var9 = new r77(1, false, false, a87Var);
                s18Var.K0 = r77Var9;
            }
            r77Var9.invalidateSelf();
            return s18Var.K0;
        } else if (str.equals("drawableMsgInMediaSelected")) {
            r77 r77Var10 = s18Var.L0;
            if (r77Var10 == null) {
                r77 r77Var11 = new r77(1, false, true, a87Var);
                s18Var.L0 = r77Var11;
                return r77Var11;
            }
            return r77Var10;
        } else if (str.equals("drawableMsgOutMedia")) {
            r77 r77Var12 = s18Var.M0;
            if (r77Var12 == null) {
                r77 r77Var13 = new r77(1, true, false, a87Var);
                s18Var.M0 = r77Var13;
                return r77Var13;
            }
            return r77Var12;
        } else if (str.equals("drawableMsgOutMediaSelected")) {
            r77 r77Var14 = s18Var.N0;
            if (r77Var14 == null) {
                r77 r77Var15 = new r77(1, true, true, a87Var);
                s18Var.N0 = r77Var15;
                return r77Var15;
            }
            return r77Var14;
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
