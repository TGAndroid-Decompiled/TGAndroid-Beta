package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
public final class eg2 {
    public final dg2 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public int f = 0;
    public ArrayList g;
    public boolean h;

    public eg2(dg2 dg2Var) {
        this.a = dg2Var;
    }

    public final void a() {
        int i;
        dg2 dg2Var = this.a;
        dg2Var.B0(0);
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
            dg2Var.y0 = cn.M(60.0f) + dg2Var.y0;
            if (z != this.f) {
                this.f = 0;
                int E = k09.E(75.0f, dg2Var.j7, i);
                float O = (dg2Var.j7 - cn.O(37.0f)) / i;
                ArrayList arrayList = this.g;
                if (arrayList == null) {
                    this.g = new ArrayList(i);
                } else {
                    arrayList.clear();
                }
                if (this.d) {
                    this.f |= 1;
                    this.g.add(dg2.x0(5, uo6.M0(2131743002, "ViewContact"), E, O));
                }
                if (this.c) {
                    this.f |= 2;
                    this.g.add(dg2.x0(30, uo6.M0(2131744973, "SharedContactMessage"), E, O));
                }
                if (this.e) {
                    this.f |= 4;
                    this.g.add(dg2.x0(31, uo6.M0(2131744974, "SharedContactAdd"), E, O));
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
        t71 t71Var;
        int i2;
        float f3;
        dg2 dg2Var = this.a;
        Drawable[] drawableArr = dg2Var.M2;
        rf2 rf2Var = dg2Var.X0;
        sr9 sr9Var = dg2Var.y8;
        if (sr9Var == null) {
            sr9Var = new sr9(dg2Var);
            dg2Var.y8 = sr9Var;
        }
        int a = sr9Var.a(dg2Var.W5, dg2Var.Ia, dg2Var.Ja, dg2Var.pc, 4);
        if (dg2Var.fb == null) {
            dg2Var.fb = new t71(dg2Var, 2.0f, 2.0f);
        }
        int M = (int) (rf2Var.O0 - cn.M(13.0f));
        int M2 = dg2Var.m7 - cn.M(62.0f);
        ql9 ql9Var = dg2Var.R;
        if (!ql9Var.p) {
            M2 -= ql9Var.n;
        }
        if (dg2Var.F7) {
            if (dg2Var.Y3()) {
                f3 = 39.3f;
            } else {
                f3 = 41.0f;
            }
            M2 -= cn.M(f3);
        }
        int i3 = M2;
        if (dg2Var.y2 == null) {
            dg2Var.y2 = new RectF();
        }
        int backgroundDrawableRight = dg2Var.getBackgroundDrawableRight();
        int M3 = cn.M(10.0f);
        if (dg2Var.W5.a4() && !dg2Var.I6 && !dg2Var.M) {
            i = cn.M(6.0f);
        } else {
            i = 0;
        }
        float extraTextX = (backgroundDrawableRight - (M3 + i)) - dg2Var.getExtraTextX();
        kg2 kg2Var = dg2Var.Hb;
        if (kg2Var.x0) {
            extraTextX += kg2Var.i0;
        }
        dg2Var.y2.set(M, rf2Var.P0 - cn.M(9.0f), extraTextX, cn.M(38.0f) + i3);
        float a2 = dg2Var.fb.a(0.0125f);
        if (a2 != 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            canvas.save();
            canvas.scale(a2, a2, dg2Var.y2.centerX(), dg2Var.y2.centerY());
        }
        Drawable drawable = drawableArr[0];
        if (drawable != null) {
            dg2Var.O2[0] = 0;
            f = 2.0f;
            drawable.setBounds(M, (int) (rf2Var.P0 - cn.M(9.0f)), (int) extraTextX, cn.M(38.0f) + i3);
            if (dg2Var.L2 != d7c.q1(0.1f, dg2Var.y8.h())) {
                Drawable drawable2 = drawableArr[0];
                int q1 = d7c.q1(0.1f, dg2Var.y8.h());
                dg2Var.L2 = q1;
                d7c.G1(drawable2, q1, true);
            }
            drawableArr[0].draw(canvas);
        } else {
            f = 2.0f;
        }
        float floor = (float) Math.floor(xwa.U0 / 3.0f);
        int i4 = (int) floor;
        float f4 = 1.0f;
        dg2Var.y8.c(floor, floor, floor, 1.0f, canvas, dg2Var.y2);
        dg2Var.y8.f(canvas, dg2Var.y2, 1.0f);
        d7c.L2.setColor(a);
        d7c.M2.setColor(d7c.u0(d7c.Rd, dg2Var.pc));
        if (dg2Var.W5.a4()) {
            d7c.M2.setColor(d7c.u0(d7c.Qc, dg2Var.pc));
        } else {
            d7c.M2.setColor(d7c.u0(d7c.Pc, dg2Var.pc));
        }
        if (dg2Var.r2 != null) {
            canvas.save();
            canvas.translate(rf2Var.O0 + rf2Var.Q0 + cn.M(9.0f), cn.M(27.0f) + dg2Var.tb);
            dg2Var.r2.draw(canvas);
            canvas.restore();
        }
        if (dg2Var.k3 != null) {
            canvas.save();
            canvas.translate(rf2Var.O0 + rf2Var.Q0 + cn.M(9.0f), cn.M(50.0f) + dg2Var.tb);
            dg2Var.k3.draw(canvas);
            canvas.restore();
        }
        ArrayList arrayList = this.g;
        if (arrayList != null && arrayList.size() > 0) {
            d7c.G2.setColor(a);
            d7c.W1.setColor(d7c.q1(0.1f, a));
            int alpha = d7c.G2.getAlpha();
            d7c.G2.setAlpha((int) (alpha * 0.18f));
            canvas.drawRect(dg2Var.y2.left + cn.M(10.0f), cn.M(f) + i3, dg2Var.y2.right - cn.M(7.0f), Math.max(1, cn.M(0.66f)) + cn.M(f) + i3, d7c.G2);
            d7c.G2.setAlpha(alpha);
            int M4 = cn.M(f) + i3;
            float M5 = cn.M(3.0f) + M;
            ArrayList arrayList2 = this.g;
            if (arrayList2 != null && arrayList2.size() > 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i5 = dg2Var.y8.x;
            int i6 = 0;
            while (i6 < this.g.size()) {
                yf2 yf2Var = (yf2) this.g.get(i6);
                float f5 = yf2Var.b;
                RectF rectF = yf2Var.e;
                float min = Math.min(f5 + M5, dg2Var.y2.right);
                rectF.set(M5, M4, min, cn.M(36.0f) + M4);
                if (z2 && yf2Var.g == null) {
                    dg2Var.qb = i5;
                    if (i6 == this.g.size() - 1) {
                        i2 = i4;
                    } else {
                        i2 = 0;
                    }
                    z3 = false;
                    k3a Y = d7c.Y(i5, 0, 0, i2, 0);
                    yf2Var.g = Y;
                    Y.setCallback(dg2Var);
                } else {
                    z3 = false;
                }
                k3a k3aVar = yf2Var.g;
                float f6 = f4;
                if (k3aVar != null) {
                    k3aVar.setBounds((int) M5, M4, (int) min, cn.M(36.0f) + M4);
                    yf2Var.g.draw(canvas);
                }
                if (!z && (t71Var = yf2Var.f) != null) {
                    f2 = t71Var.a(0.02f);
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
                if (yf2Var.d != null) {
                    canvas.save();
                    canvas.translate(yf2Var.c + M5, cn.M(10.5f) + M4);
                    yf2Var.d.draw(canvas);
                    canvas.restore();
                }
                if (z4) {
                    canvas.restore();
                }
                M5 += yf2Var.b;
                i6++;
                f4 = f6;
            }
        }
        if (z) {
            canvas.restore();
        }
    }
}
