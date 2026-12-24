package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
public final class fg2 {
    public final eg2 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public int f = 0;
    public ArrayList g;
    public boolean h;

    public fg2(eg2 eg2Var) {
        this.a = eg2Var;
    }

    public final void a() {
        int i;
        eg2 eg2Var = this.a;
        eg2Var.B0(0);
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
            eg2Var.y0 = cn.M(60.0f) + eg2Var.y0;
            if (z != this.f) {
                this.f = 0;
                int E = j19.E(75.0f, eg2Var.j7, i);
                float O = (eg2Var.j7 - cn.O(37.0f)) / i;
                ArrayList arrayList = this.g;
                if (arrayList == null) {
                    this.g = new ArrayList(i);
                } else {
                    arrayList.clear();
                }
                if (this.d) {
                    this.f |= 1;
                    this.g.add(eg2.x0(5, xo6.M0(2131742999, "ViewContact"), E, O));
                }
                if (this.c) {
                    this.f |= 2;
                    this.g.add(eg2.x0(30, xo6.M0(2131744970, "SharedContactMessage"), E, O));
                }
                if (this.e) {
                    this.f |= 4;
                    this.g.add(eg2.x0(31, xo6.M0(2131744971, "SharedContactAdd"), E, O));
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
        v71 v71Var;
        int i2;
        float f3;
        eg2 eg2Var = this.a;
        Drawable[] drawableArr = eg2Var.M2;
        sf2 sf2Var = eg2Var.X0;
        ss9 ss9Var = eg2Var.y8;
        if (ss9Var == null) {
            ss9Var = new ss9(eg2Var);
            eg2Var.y8 = ss9Var;
        }
        int a = ss9Var.a(eg2Var.W5, eg2Var.Ia, eg2Var.Ja, eg2Var.pc, 4);
        if (eg2Var.fb == null) {
            eg2Var.fb = new v71(eg2Var, 2.0f, 2.0f);
        }
        int M = (int) (sf2Var.O0 - cn.M(13.0f));
        int M2 = eg2Var.m7 - cn.M(62.0f);
        qm9 qm9Var = eg2Var.R;
        if (!qm9Var.p) {
            M2 -= qm9Var.n;
        }
        if (eg2Var.F7) {
            if (eg2Var.Y3()) {
                f3 = 39.3f;
            } else {
                f3 = 41.0f;
            }
            M2 -= cn.M(f3);
        }
        int i3 = M2;
        if (eg2Var.y2 == null) {
            eg2Var.y2 = new RectF();
        }
        int backgroundDrawableRight = eg2Var.getBackgroundDrawableRight();
        int M3 = cn.M(10.0f);
        if (eg2Var.W5.a4() && !eg2Var.I6 && !eg2Var.M) {
            i = cn.M(6.0f);
        } else {
            i = 0;
        }
        float extraTextX = (backgroundDrawableRight - (M3 + i)) - eg2Var.getExtraTextX();
        lg2 lg2Var = eg2Var.Hb;
        if (lg2Var.x0) {
            extraTextX += lg2Var.i0;
        }
        eg2Var.y2.set(M, sf2Var.P0 - cn.M(9.0f), extraTextX, cn.M(38.0f) + i3);
        float a2 = eg2Var.fb.a(0.0125f);
        if (a2 != 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            canvas.save();
            canvas.scale(a2, a2, eg2Var.y2.centerX(), eg2Var.y2.centerY());
        }
        Drawable drawable = drawableArr[0];
        if (drawable != null) {
            eg2Var.O2[0] = 0;
            f = 2.0f;
            drawable.setBounds(M, (int) (sf2Var.P0 - cn.M(9.0f)), (int) extraTextX, cn.M(38.0f) + i3);
            if (eg2Var.L2 != l8c.q1(0.1f, eg2Var.y8.h())) {
                Drawable drawable2 = drawableArr[0];
                int q1 = l8c.q1(0.1f, eg2Var.y8.h());
                eg2Var.L2 = q1;
                l8c.G1(drawable2, q1, true);
            }
            drawableArr[0].draw(canvas);
        } else {
            f = 2.0f;
        }
        float floor = (float) Math.floor(yxa.U0 / 3.0f);
        int i4 = (int) floor;
        float f4 = 1.0f;
        eg2Var.y8.c(floor, floor, floor, 1.0f, canvas, eg2Var.y2);
        eg2Var.y8.f(canvas, eg2Var.y2, 1.0f);
        l8c.L2.setColor(a);
        l8c.M2.setColor(l8c.u0(l8c.Rd, eg2Var.pc));
        if (eg2Var.W5.a4()) {
            l8c.M2.setColor(l8c.u0(l8c.Qc, eg2Var.pc));
        } else {
            l8c.M2.setColor(l8c.u0(l8c.Pc, eg2Var.pc));
        }
        if (eg2Var.r2 != null) {
            canvas.save();
            canvas.translate(sf2Var.O0 + sf2Var.Q0 + cn.M(9.0f), cn.M(27.0f) + eg2Var.tb);
            eg2Var.r2.draw(canvas);
            canvas.restore();
        }
        if (eg2Var.k3 != null) {
            canvas.save();
            canvas.translate(sf2Var.O0 + sf2Var.Q0 + cn.M(9.0f), cn.M(50.0f) + eg2Var.tb);
            eg2Var.k3.draw(canvas);
            canvas.restore();
        }
        ArrayList arrayList = this.g;
        if (arrayList != null && arrayList.size() > 0) {
            l8c.G2.setColor(a);
            l8c.W1.setColor(l8c.q1(0.1f, a));
            int alpha = l8c.G2.getAlpha();
            l8c.G2.setAlpha((int) (alpha * 0.18f));
            canvas.drawRect(eg2Var.y2.left + cn.M(10.0f), cn.M(f) + i3, eg2Var.y2.right - cn.M(7.0f), Math.max(1, cn.M(0.66f)) + cn.M(f) + i3, l8c.G2);
            l8c.G2.setAlpha(alpha);
            int M4 = cn.M(f) + i3;
            float M5 = cn.M(3.0f) + M;
            ArrayList arrayList2 = this.g;
            if (arrayList2 != null && arrayList2.size() > 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i5 = eg2Var.y8.x;
            int i6 = 0;
            while (i6 < this.g.size()) {
                zf2 zf2Var = (zf2) this.g.get(i6);
                float f5 = zf2Var.b;
                RectF rectF = zf2Var.e;
                float min = Math.min(f5 + M5, eg2Var.y2.right);
                rectF.set(M5, M4, min, cn.M(36.0f) + M4);
                if (z2 && zf2Var.g == null) {
                    eg2Var.qb = i5;
                    if (i6 == this.g.size() - 1) {
                        i2 = i4;
                    } else {
                        i2 = 0;
                    }
                    z3 = false;
                    l4a Y = l8c.Y(i5, 0, 0, i2, 0);
                    zf2Var.g = Y;
                    Y.setCallback(eg2Var);
                } else {
                    z3 = false;
                }
                l4a l4aVar = zf2Var.g;
                float f6 = f4;
                if (l4aVar != null) {
                    l4aVar.setBounds((int) M5, M4, (int) min, cn.M(36.0f) + M4);
                    zf2Var.g.draw(canvas);
                }
                if (!z && (v71Var = zf2Var.f) != null) {
                    f2 = v71Var.a(0.02f);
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
                if (zf2Var.d != null) {
                    canvas.save();
                    canvas.translate(zf2Var.c + M5, cn.M(10.5f) + M4);
                    zf2Var.d.draw(canvas);
                    canvas.restore();
                }
                if (z4) {
                    canvas.restore();
                }
                M5 += zf2Var.b;
                i6++;
                f4 = f6;
            }
        }
        if (z) {
            canvas.restore();
        }
    }
}
