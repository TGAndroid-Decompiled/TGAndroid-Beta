package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
public final class ic2 {
    public final hc2 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public int f = 0;
    public ArrayList g;
    public boolean h;

    public ic2(hc2 hc2Var) {
        this.a = hc2Var;
    }

    public final void a() {
        int i;
        hc2 hc2Var = this.a;
        hc2Var.B0(0);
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
            hc2Var.y0 = pm.M(60.0f) + hc2Var.y0;
            if (z != this.f) {
                this.f = 0;
                int E = qp8.E(75.0f, hc2Var.j7, i);
                float O = (hc2Var.j7 - pm.O(37.0f)) / i;
                ArrayList arrayList = this.g;
                if (arrayList == null) {
                    this.g = new ArrayList(i);
                } else {
                    arrayList.clear();
                }
                if (this.d) {
                    this.f |= 1;
                    this.g.add(hc2.x0(5, rf6.M0(2131742965, "ViewContact"), E, O));
                }
                if (this.c) {
                    this.f |= 2;
                    this.g.add(hc2.x0(30, rf6.M0(2131744940, "SharedContactMessage"), E, O));
                }
                if (this.e) {
                    this.f |= 4;
                    this.g.add(hc2.x0(31, rf6.M0(2131744941, "SharedContactAdd"), E, O));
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
        a61 a61Var;
        int i2;
        float f3;
        hc2 hc2Var = this.a;
        Drawable[] drawableArr = hc2Var.M2;
        vb2 vb2Var = hc2Var.X0;
        pf9 pf9Var = hc2Var.y8;
        if (pf9Var == null) {
            pf9Var = new pf9(hc2Var);
            hc2Var.y8 = pf9Var;
        }
        int a = pf9Var.a(hc2Var.W5, hc2Var.Va, hc2Var.Wa, hc2Var.Dc, 4);
        if (hc2Var.sb == null) {
            hc2Var.sb = new a61(hc2Var, 2.0f, 2.0f);
        }
        int M = (int) (vb2Var.O0 - pm.M(13.0f));
        int M2 = hc2Var.m7 - pm.M(62.0f);
        q99 q99Var = hc2Var.R;
        if (!q99Var.p) {
            M2 -= q99Var.n;
        }
        if (hc2Var.F7) {
            if (hc2Var.c4()) {
                f3 = 39.3f;
            } else {
                f3 = 41.0f;
            }
            M2 -= pm.M(f3);
        }
        int i3 = M2;
        if (hc2Var.y2 == null) {
            hc2Var.y2 = new RectF();
        }
        int backgroundDrawableRight = hc2Var.getBackgroundDrawableRight();
        int M3 = pm.M(10.0f);
        if (hc2Var.W5.c4() && !hc2Var.I6 && !hc2Var.M) {
            i = pm.M(6.0f);
        } else {
            i = 0;
        }
        float extraTextX = (backgroundDrawableRight - (M3 + i)) - hc2Var.getExtraTextX();
        nc2 nc2Var = hc2Var.Vb;
        if (nc2Var.x0) {
            extraTextX += nc2Var.i0;
        }
        hc2Var.y2.set(M, vb2Var.P0 - pm.M(9.0f), extraTextX, pm.M(38.0f) + i3);
        float a2 = hc2Var.sb.a(0.0125f);
        if (a2 != 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            canvas.save();
            canvas.scale(a2, a2, hc2Var.y2.centerX(), hc2Var.y2.centerY());
        }
        Drawable drawable = drawableArr[0];
        if (drawable != null) {
            hc2Var.O2[0] = 0;
            f = 2.0f;
            drawable.setBounds(M, (int) (vb2Var.P0 - pm.M(9.0f)), (int) extraTextX, pm.M(38.0f) + i3);
            if (hc2Var.L2 != ave.q1(0.1f, hc2Var.y8.h())) {
                Drawable drawable2 = drawableArr[0];
                int q1 = ave.q1(0.1f, hc2Var.y8.h());
                hc2Var.L2 = q1;
                ave.G1(drawable2, q1, true);
            }
            drawableArr[0].draw(canvas);
        } else {
            f = 2.0f;
        }
        float floor = (float) Math.floor(oia.U0 / 3.0f);
        int i4 = (int) floor;
        float f4 = 1.0f;
        hc2Var.y8.c(floor, floor, floor, 1.0f, canvas, hc2Var.y2);
        hc2Var.y8.f(canvas, hc2Var.y2, 1.0f);
        ave.L2.setColor(a);
        ave.M2.setColor(ave.u0(ave.Rd, hc2Var.Dc));
        if (hc2Var.W5.c4()) {
            ave.M2.setColor(ave.u0(ave.Qc, hc2Var.Dc));
        } else {
            ave.M2.setColor(ave.u0(ave.Pc, hc2Var.Dc));
        }
        if (hc2Var.r2 != null) {
            canvas.save();
            canvas.translate(vb2Var.O0 + vb2Var.Q0 + pm.M(9.0f), pm.M(27.0f) + hc2Var.Gb);
            hc2Var.r2.draw(canvas);
            canvas.restore();
        }
        if (hc2Var.k3 != null) {
            canvas.save();
            canvas.translate(vb2Var.O0 + vb2Var.Q0 + pm.M(9.0f), pm.M(50.0f) + hc2Var.Gb);
            hc2Var.k3.draw(canvas);
            canvas.restore();
        }
        ArrayList arrayList = this.g;
        if (arrayList != null && arrayList.size() > 0) {
            ave.G2.setColor(a);
            ave.W1.setColor(ave.q1(0.1f, a));
            int alpha = ave.G2.getAlpha();
            ave.G2.setAlpha((int) (alpha * 0.18f));
            canvas.drawRect(hc2Var.y2.left + pm.M(10.0f), pm.M(f) + i3, hc2Var.y2.right - pm.M(7.0f), Math.max(1, pm.M(0.66f)) + pm.M(f) + i3, ave.G2);
            ave.G2.setAlpha(alpha);
            int M4 = pm.M(f) + i3;
            float M5 = pm.M(3.0f) + M;
            ArrayList arrayList2 = this.g;
            if (arrayList2 != null && arrayList2.size() > 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i5 = hc2Var.y8.x;
            int i6 = 0;
            while (i6 < this.g.size()) {
                cc2 cc2Var = (cc2) this.g.get(i6);
                float f5 = cc2Var.b;
                RectF rectF = cc2Var.e;
                float min = Math.min(f5 + M5, hc2Var.y2.right);
                rectF.set(M5, M4, min, pm.M(36.0f) + M4);
                if (z2 && cc2Var.g == null) {
                    hc2Var.Db = i5;
                    if (i6 == this.g.size() - 1) {
                        i2 = i4;
                    } else {
                        i2 = 0;
                    }
                    z3 = false;
                    rq9 Y = ave.Y(i5, 0, 0, i2, 0);
                    cc2Var.g = Y;
                    Y.setCallback(hc2Var);
                } else {
                    z3 = false;
                }
                rq9 rq9Var = cc2Var.g;
                float f6 = f4;
                if (rq9Var != null) {
                    rq9Var.setBounds((int) M5, M4, (int) min, pm.M(36.0f) + M4);
                    cc2Var.g.draw(canvas);
                }
                if (!z && (a61Var = cc2Var.f) != null) {
                    f2 = a61Var.a(0.02f);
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
                if (cc2Var.d != null) {
                    canvas.save();
                    canvas.translate(cc2Var.c + M5, pm.M(10.5f) + M4);
                    cc2Var.d.draw(canvas);
                    canvas.restore();
                }
                if (z4) {
                    canvas.restore();
                }
                M5 += cc2Var.b;
                i6++;
                f4 = f6;
            }
        }
        if (z) {
            canvas.restore();
        }
    }
}
