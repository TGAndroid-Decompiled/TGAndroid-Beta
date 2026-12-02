package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
public final class md2 {
    public final ld2 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public int f = 0;
    public ArrayList g;
    public boolean h;

    public md2(ld2 ld2Var) {
        this.a = ld2Var;
    }

    public final void a() {
        int i;
        ld2 ld2Var = this.a;
        ld2Var.B0(0);
        if (this.b) {
            boolean z = this.d;
            if (this.c) {
                boolean z2 = (z ? 1 : 0) | true;
                i = (z ? 1 : 0) + 1;
                z = z2;
            } else {
                i = z ? 1 : 0;
            }
            if (this.e) {
                z = (z ? 1 : 0) | true;
                i++;
            }
            if (i == 0) {
                this.g = null;
                this.f = 0;
                return;
            }
            ld2Var.v0 = ol.M(60.0f) + ld2Var.v0;
            if (z != this.f) {
                this.f = 0;
                int D = op8.D(75.0f, ld2Var.e7, i);
                float O = (ld2Var.e7 - ol.O(37.0f)) / i;
                ArrayList arrayList = this.g;
                if (arrayList == null) {
                    this.g = new ArrayList(i);
                } else {
                    arrayList.clear();
                }
                if (this.d) {
                    this.f |= 1;
                    this.g.add(ld2.x0(5, pf6.M0(2131743194, "ViewContact"), D, O));
                }
                if (this.c) {
                    this.f |= 2;
                    this.g.add(ld2.x0(30, pf6.M0(2131745132, "SharedContactMessage"), D, O));
                }
                if (this.e) {
                    this.f |= 4;
                    this.g.add(ld2.x0(31, pf6.M0(2131745133, "SharedContactAdd"), D, O));
                }
            }
        }
    }

    public final void b(Canvas canvas) {
        int i;
        boolean z;
        float f;
        boolean z2;
        boolean z3;
        boolean z4;
        float f2;
        t51 t51Var;
        int i2;
        float f3;
        ld2 ld2Var = this.a;
        Drawable[] drawableArr = ld2Var.J2;
        ul ulVar = ld2Var.U0;
        kg9 kg9Var = ld2Var.t8;
        if (kg9Var == null) {
            kg9Var = new kg9(ld2Var);
            ld2Var.t8 = kg9Var;
        }
        int a = kg9Var.a(ld2Var.T5, ld2Var.za, ld2Var.Aa, ld2Var.gc, 4);
        if (ld2Var.Wa == null) {
            ld2Var.Wa = new t51(ld2Var, 2.0f, 2.0f);
        }
        int M = (int) (ulVar.L0 - ol.M(13.0f));
        int M2 = ld2Var.h7 - ol.M(62.0f);
        ga9 ga9Var = ld2Var.O;
        if (!ga9Var.p) {
            M2 -= ga9Var.n;
        }
        if (ld2Var.A7) {
            if (ld2Var.J3()) {
                f3 = 39.3f;
            } else {
                f3 = 41.0f;
            }
            M2 -= ol.M(f3);
        }
        int i3 = M2;
        if (ld2Var.v2 == null) {
            ld2Var.v2 = new RectF();
        }
        int backgroundDrawableRight = ld2Var.getBackgroundDrawableRight();
        int M3 = ol.M(10.0f);
        if (ld2Var.T5.O3() && !ld2Var.F6 && !ld2Var.K) {
            i = ol.M(6.0f);
        } else {
            i = 0;
        }
        float extraTextX = (backgroundDrawableRight - (M3 + i)) - ld2Var.getExtraTextX();
        sd2 sd2Var = ld2Var.yb;
        if (sd2Var.x0) {
            extraTextX += sd2Var.i0;
        }
        ld2Var.v2.set(M, ulVar.M0 - ol.M(9.0f), extraTextX, ol.M(38.0f) + i3);
        float a2 = ld2Var.Wa.a(0.0125f);
        if (a2 != 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            canvas.save();
            canvas.scale(a2, a2, ld2Var.v2.centerX(), ld2Var.v2.centerY());
        }
        Drawable drawable = drawableArr[0];
        if (drawable != null) {
            ld2Var.L2[0] = 0;
            f = 2.0f;
            drawable.setBounds(M, (int) (ulVar.M0 - ol.M(9.0f)), (int) extraTextX, ol.M(38.0f) + i3);
            if (ld2Var.I2 != xtb.p1(0.1f, ld2Var.t8.h())) {
                Drawable drawable2 = drawableArr[0];
                int p1 = xtb.p1(0.1f, ld2Var.t8.h());
                ld2Var.I2 = p1;
                xtb.F1(drawable2, p1, true);
            }
            drawableArr[0].draw(canvas);
        } else {
            f = 2.0f;
        }
        float floor = (float) Math.floor(mka.T0 / 3.0f);
        int i4 = (int) floor;
        float f4 = 1.0f;
        ld2Var.t8.c(floor, floor, floor, 1.0f, canvas, ld2Var.v2);
        ld2Var.t8.f(canvas, ld2Var.v2, 1.0f);
        xtb.R2.setColor(a);
        xtb.S2.setColor(xtb.v0(xtb.Xd, ld2Var.gc));
        if (ld2Var.T5.O3()) {
            xtb.S2.setColor(xtb.v0(xtb.Wc, ld2Var.gc));
        } else {
            xtb.S2.setColor(xtb.v0(xtb.Vc, ld2Var.gc));
        }
        if (ld2Var.o2 != null) {
            canvas.save();
            canvas.translate(ulVar.L0 + ulVar.N0 + ol.M(9.0f), ol.M(27.0f) + ld2Var.kb);
            fva.g(canvas, ld2Var.o2);
            canvas.restore();
        }
        if (ld2Var.h3 != null) {
            canvas.save();
            canvas.translate(ulVar.L0 + ulVar.N0 + ol.M(9.0f), ol.M(50.0f) + ld2Var.kb);
            fva.g(canvas, ld2Var.h3);
            canvas.restore();
        }
        ArrayList arrayList = this.g;
        if (arrayList != null && arrayList.size() > 0) {
            xtb.M2.setColor(a);
            xtb.Y1.setColor(xtb.p1(0.1f, a));
            int alpha = xtb.M2.getAlpha();
            xtb.M2.setAlpha((int) (alpha * 0.18f));
            canvas.drawRect(ld2Var.v2.left + ol.M(10.0f), ol.M(f) + i3, ld2Var.v2.right - ol.M(7.0f), Math.max(1, ol.M(0.66f)) + ol.M(f) + i3, xtb.M2);
            xtb.M2.setAlpha(alpha);
            int M4 = ol.M(f) + i3;
            float M5 = ol.M(3.0f) + M;
            ArrayList arrayList2 = this.g;
            if (arrayList2 != null && arrayList2.size() > 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i5 = ld2Var.t8.x;
            int i6 = 0;
            while (i6 < this.g.size()) {
                hd2 hd2Var = (hd2) this.g.get(i6);
                float f5 = hd2Var.b;
                RectF rectF = hd2Var.e;
                float min = Math.min(f5 + M5, ld2Var.v2.right);
                rectF.set(M5, M4, min, ol.M(36.0f) + M4);
                if (z2 && hd2Var.g == null) {
                    ld2Var.hb = i5;
                    if (i6 == this.g.size() - 1) {
                        i2 = i4;
                    } else {
                        i2 = 0;
                    }
                    z3 = false;
                    eg0 a0 = xtb.a0(i5, 0, 0, i2, 0);
                    hd2Var.g = a0;
                    a0.setCallback(ld2Var);
                } else {
                    z3 = false;
                }
                eg0 eg0Var = hd2Var.g;
                float f6 = f4;
                if (eg0Var != null) {
                    eg0Var.setBounds((int) M5, M4, (int) min, ol.M(36.0f) + M4);
                    hd2Var.g.draw(canvas);
                }
                if (!z && (t51Var = hd2Var.f) != null) {
                    f2 = t51Var.a(0.02f);
                    if (f2 != f6) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                } else {
                    z4 = z3;
                    f2 = f6;
                }
                if (z4) {
                    canvas.save();
                    canvas.scale(f2, f2, rectF.centerX(), rectF.centerY());
                }
                if (hd2Var.d != null) {
                    canvas.save();
                    canvas.translate(hd2Var.c + M5, ol.M(10.5f) + M4);
                    hd2Var.d.draw(canvas);
                    canvas.restore();
                }
                if (z4) {
                    canvas.restore();
                }
                M5 += hd2Var.b;
                i6++;
                f4 = f6;
            }
        }
        if (z) {
            canvas.restore();
        }
    }
}
