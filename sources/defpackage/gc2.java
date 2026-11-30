package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
public final class gc2 {
    public final fc2 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public int f = 0;
    public ArrayList g;
    public boolean h;

    public gc2(fc2 fc2Var) {
        this.a = fc2Var;
    }

    public final void a() {
        int i;
        fc2 fc2Var = this.a;
        fc2Var.B0(0);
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
            fc2Var.v0 = hl.M(60.0f) + fc2Var.v0;
            if (z != this.f) {
                this.f = 0;
                int D = tn8.D(75.0f, fc2Var.b7, i);
                float O = (fc2Var.b7 - hl.O(37.0f)) / i;
                ArrayList arrayList = this.g;
                if (arrayList == null) {
                    this.g = new ArrayList(i);
                } else {
                    arrayList.clear();
                }
                if (this.d) {
                    this.f |= 1;
                    this.g.add(fc2.x0(5, xd6.M0(2131743200, "ViewContact"), D, O));
                }
                if (this.c) {
                    this.f |= 2;
                    this.g.add(fc2.x0(30, xd6.M0(2131745137, "SharedContactMessage"), D, O));
                }
                if (this.e) {
                    this.f |= 4;
                    this.g.add(fc2.x0(31, xd6.M0(2131745138, "SharedContactAdd"), D, O));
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
        w41 w41Var;
        int i2;
        float f3;
        fc2 fc2Var = this.a;
        Drawable[] drawableArr = fc2Var.J2;
        nl nlVar = fc2Var.U0;
        qe9 qe9Var = fc2Var.q8;
        if (qe9Var == null) {
            qe9Var = new qe9(fc2Var);
            fc2Var.q8 = qe9Var;
        }
        int a = qe9Var.a(fc2Var.Q5, fc2Var.wa, fc2Var.xa, fc2Var.dc, 4);
        if (fc2Var.Ta == null) {
            fc2Var.Ta = new w41(fc2Var, 2.0f, 2.0f);
        }
        int M = (int) (nlVar.L0 - hl.M(13.0f));
        int M2 = fc2Var.e7 - hl.M(62.0f);
        l89 l89Var = fc2Var.O;
        if (!l89Var.p) {
            M2 -= l89Var.n;
        }
        if (fc2Var.x7) {
            if (fc2Var.I3()) {
                f3 = 39.3f;
            } else {
                f3 = 41.0f;
            }
            M2 -= hl.M(f3);
        }
        int i3 = M2;
        if (fc2Var.v2 == null) {
            fc2Var.v2 = new RectF();
        }
        int backgroundDrawableRight = fc2Var.getBackgroundDrawableRight();
        int M3 = hl.M(10.0f);
        if (fc2Var.Q5.O3() && !fc2Var.C6 && !fc2Var.K) {
            i = hl.M(6.0f);
        } else {
            i = 0;
        }
        float extraTextX = (backgroundDrawableRight - (M3 + i)) - fc2Var.getExtraTextX();
        mc2 mc2Var = fc2Var.vb;
        if (mc2Var.x0) {
            extraTextX += mc2Var.i0;
        }
        fc2Var.v2.set(M, nlVar.M0 - hl.M(9.0f), extraTextX, hl.M(38.0f) + i3);
        float a2 = fc2Var.Ta.a(0.0125f);
        if (a2 != 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            canvas.save();
            canvas.scale(a2, a2, fc2Var.v2.centerX(), fc2Var.v2.centerY());
        }
        Drawable drawable = drawableArr[0];
        if (drawable != null) {
            fc2Var.L2[0] = 0;
            f = 2.0f;
            drawable.setBounds(M, (int) (nlVar.M0 - hl.M(9.0f)), (int) extraTextX, hl.M(38.0f) + i3);
            if (fc2Var.I2 != xrb.p1(0.1f, fc2Var.q8.h())) {
                Drawable drawable2 = drawableArr[0];
                int p1 = xrb.p1(0.1f, fc2Var.q8.h());
                fc2Var.I2 = p1;
                xrb.F1(drawable2, p1, true);
            }
            drawableArr[0].draw(canvas);
        } else {
            f = 2.0f;
        }
        float floor = (float) Math.floor(qia.U0 / 3.0f);
        int i4 = (int) floor;
        float f4 = 1.0f;
        fc2Var.q8.c(floor, floor, floor, 1.0f, canvas, fc2Var.v2);
        fc2Var.q8.f(canvas, fc2Var.v2, 1.0f);
        xrb.R2.setColor(a);
        xrb.S2.setColor(xrb.v0(xrb.Xd, fc2Var.dc));
        if (fc2Var.Q5.O3()) {
            xrb.S2.setColor(xrb.v0(xrb.Wc, fc2Var.dc));
        } else {
            xrb.S2.setColor(xrb.v0(xrb.Vc, fc2Var.dc));
        }
        if (fc2Var.o2 != null) {
            canvas.save();
            canvas.translate(nlVar.L0 + nlVar.N0 + hl.M(9.0f), hl.M(27.0f) + fc2Var.hb);
            hta.g(canvas, fc2Var.o2);
            canvas.restore();
        }
        if (fc2Var.e3 != null) {
            canvas.save();
            canvas.translate(nlVar.L0 + nlVar.N0 + hl.M(9.0f), hl.M(50.0f) + fc2Var.hb);
            hta.g(canvas, fc2Var.e3);
            canvas.restore();
        }
        ArrayList arrayList = this.g;
        if (arrayList != null && arrayList.size() > 0) {
            xrb.M2.setColor(a);
            xrb.Y1.setColor(xrb.p1(0.1f, a));
            int alpha = xrb.M2.getAlpha();
            xrb.M2.setAlpha((int) (alpha * 0.18f));
            canvas.drawRect(fc2Var.v2.left + hl.M(10.0f), hl.M(f) + i3, fc2Var.v2.right - hl.M(7.0f), Math.max(1, hl.M(0.66f)) + hl.M(f) + i3, xrb.M2);
            xrb.M2.setAlpha(alpha);
            int M4 = hl.M(f) + i3;
            float M5 = hl.M(3.0f) + M;
            ArrayList arrayList2 = this.g;
            if (arrayList2 != null && arrayList2.size() > 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i5 = fc2Var.q8.x;
            int i6 = 0;
            while (i6 < this.g.size()) {
                bc2 bc2Var = (bc2) this.g.get(i6);
                float f5 = bc2Var.b;
                RectF rectF = bc2Var.e;
                float min = Math.min(f5 + M5, fc2Var.v2.right);
                rectF.set(M5, M4, min, hl.M(36.0f) + M4);
                if (z2 && bc2Var.g == null) {
                    fc2Var.eb = i5;
                    if (i6 == this.g.size() - 1) {
                        i2 = i4;
                    } else {
                        i2 = 0;
                    }
                    z3 = false;
                    hf0 a0 = xrb.a0(i5, 0, 0, i2, 0);
                    bc2Var.g = a0;
                    a0.setCallback(fc2Var);
                } else {
                    z3 = false;
                }
                hf0 hf0Var = bc2Var.g;
                float f6 = f4;
                if (hf0Var != null) {
                    hf0Var.setBounds((int) M5, M4, (int) min, hl.M(36.0f) + M4);
                    bc2Var.g.draw(canvas);
                }
                if (!z && (w41Var = bc2Var.f) != null) {
                    f2 = w41Var.a(0.02f);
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
                if (bc2Var.d != null) {
                    canvas.save();
                    canvas.translate(bc2Var.c + M5, hl.M(10.5f) + M4);
                    bc2Var.d.draw(canvas);
                    canvas.restore();
                }
                if (z4) {
                    canvas.restore();
                }
                M5 += bc2Var.b;
                i6++;
                f4 = f6;
            }
        }
        if (z) {
            canvas.restore();
        }
    }
}
