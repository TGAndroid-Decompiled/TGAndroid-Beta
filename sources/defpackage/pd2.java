package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
public final class pd2 {
    public final od2 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public int f = 0;
    public ArrayList g;
    public boolean h;

    public pd2(od2 od2Var) {
        this.a = od2Var;
    }

    public final void a() {
        int i;
        od2 od2Var = this.a;
        od2Var.C0(0);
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
            od2Var.y0 = nm.M(60.0f) + od2Var.y0;
            if (z != this.f) {
                this.f = 0;
                int E = vs8.E(75.0f, od2Var.j7, i);
                float O = (od2Var.j7 - nm.O(37.0f)) / i;
                ArrayList arrayList = this.g;
                if (arrayList == null) {
                    this.g = new ArrayList(i);
                } else {
                    arrayList.clear();
                }
                if (this.d) {
                    this.f |= 1;
                    this.g.add(od2.y0(5, ki6.M0(2131743002, "ViewContact"), E, O));
                }
                if (this.c) {
                    this.f |= 2;
                    this.g.add(od2.y0(30, ki6.M0(2131744973, "SharedContactMessage"), E, O));
                }
                if (this.e) {
                    this.f |= 4;
                    this.g.add(od2.y0(31, ki6.M0(2131744974, "SharedContactAdd"), E, O));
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
        l61 l61Var;
        int i2;
        float f3;
        od2 od2Var = this.a;
        Drawable[] drawableArr = od2Var.M2;
        cd2 cd2Var = od2Var.X0;
        ij9 ij9Var = od2Var.y8;
        if (ij9Var == null) {
            ij9Var = new ij9(od2Var);
            od2Var.y8 = ij9Var;
        }
        int a = ij9Var.a(od2Var.W5, od2Var.Ia, od2Var.Ja, od2Var.pc, 4);
        if (od2Var.fb == null) {
            od2Var.fb = new l61(od2Var, 2.0f, 2.0f);
        }
        int M = (int) (cd2Var.O0 - nm.M(13.0f));
        int M2 = od2Var.m7 - nm.M(62.0f);
        jd9 jd9Var = od2Var.R;
        if (!jd9Var.p) {
            M2 -= jd9Var.n;
        }
        if (od2Var.F7) {
            if (od2Var.Z3()) {
                f3 = 39.3f;
            } else {
                f3 = 41.0f;
            }
            M2 -= nm.M(f3);
        }
        int i3 = M2;
        if (od2Var.y2 == null) {
            od2Var.y2 = new RectF();
        }
        int backgroundDrawableRight = od2Var.getBackgroundDrawableRight();
        int M3 = nm.M(10.0f);
        if (od2Var.W5.b4() && !od2Var.I6 && !od2Var.M) {
            i = nm.M(6.0f);
        } else {
            i = 0;
        }
        float extraTextX = (backgroundDrawableRight - (M3 + i)) - od2Var.getExtraTextX();
        vd2 vd2Var = od2Var.Hb;
        if (vd2Var.x0) {
            extraTextX += vd2Var.i0;
        }
        od2Var.y2.set(M, cd2Var.P0 - nm.M(9.0f), extraTextX, nm.M(38.0f) + i3);
        float a2 = od2Var.fb.a(0.0125f);
        if (a2 != 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            canvas.save();
            canvas.scale(a2, a2, od2Var.y2.centerX(), od2Var.y2.centerY());
        }
        Drawable drawable = drawableArr[0];
        if (drawable != null) {
            od2Var.O2[0] = 0;
            f = 2.0f;
            drawable.setBounds(M, (int) (cd2Var.P0 - nm.M(9.0f)), (int) extraTextX, nm.M(38.0f) + i3);
            if (od2Var.L2 != aje.q1(0.1f, od2Var.y8.h())) {
                Drawable drawable2 = drawableArr[0];
                int q1 = aje.q1(0.1f, od2Var.y8.h());
                od2Var.L2 = q1;
                aje.G1(drawable2, q1, true);
            }
            drawableArr[0].draw(canvas);
        } else {
            f = 2.0f;
        }
        float floor = (float) Math.floor(fna.U0 / 3.0f);
        int i4 = (int) floor;
        float f4 = 1.0f;
        od2Var.y8.c(floor, floor, floor, 1.0f, canvas, od2Var.y2);
        od2Var.y8.f(canvas, od2Var.y2, 1.0f);
        aje.L2.setColor(a);
        aje.M2.setColor(aje.u0(aje.Rd, od2Var.pc));
        if (od2Var.W5.b4()) {
            aje.M2.setColor(aje.u0(aje.Qc, od2Var.pc));
        } else {
            aje.M2.setColor(aje.u0(aje.Pc, od2Var.pc));
        }
        if (od2Var.r2 != null) {
            canvas.save();
            canvas.translate(cd2Var.O0 + cd2Var.Q0 + nm.M(9.0f), nm.M(27.0f) + od2Var.tb);
            od2Var.r2.draw(canvas);
            canvas.restore();
        }
        if (od2Var.k3 != null) {
            canvas.save();
            canvas.translate(cd2Var.O0 + cd2Var.Q0 + nm.M(9.0f), nm.M(50.0f) + od2Var.tb);
            od2Var.k3.draw(canvas);
            canvas.restore();
        }
        ArrayList arrayList = this.g;
        if (arrayList != null && arrayList.size() > 0) {
            aje.G2.setColor(a);
            aje.W1.setColor(aje.q1(0.1f, a));
            int alpha = aje.G2.getAlpha();
            aje.G2.setAlpha((int) (alpha * 0.18f));
            canvas.drawRect(od2Var.y2.left + nm.M(10.0f), nm.M(f) + i3, od2Var.y2.right - nm.M(7.0f), Math.max(1, nm.M(0.66f)) + nm.M(f) + i3, aje.G2);
            aje.G2.setAlpha(alpha);
            int M4 = nm.M(f) + i3;
            float M5 = nm.M(3.0f) + M;
            ArrayList arrayList2 = this.g;
            if (arrayList2 != null && arrayList2.size() > 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i5 = od2Var.y8.x;
            int i6 = 0;
            while (i6 < this.g.size()) {
                jd2 jd2Var = (jd2) this.g.get(i6);
                float f5 = jd2Var.b;
                RectF rectF = jd2Var.e;
                float min = Math.min(f5 + M5, od2Var.y2.right);
                rectF.set(M5, M4, min, nm.M(36.0f) + M4);
                if (z2 && jd2Var.g == null) {
                    od2Var.qb = i5;
                    if (i6 == this.g.size() - 1) {
                        i2 = i4;
                    } else {
                        i2 = 0;
                    }
                    z3 = false;
                    wu9 Y = aje.Y(i5, 0, 0, i2, 0);
                    jd2Var.g = Y;
                    Y.setCallback(od2Var);
                } else {
                    z3 = false;
                }
                wu9 wu9Var = jd2Var.g;
                float f6 = f4;
                if (wu9Var != null) {
                    wu9Var.setBounds((int) M5, M4, (int) min, nm.M(36.0f) + M4);
                    jd2Var.g.draw(canvas);
                }
                if (!z && (l61Var = jd2Var.f) != null) {
                    f2 = l61Var.a(0.02f);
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
                if (jd2Var.d != null) {
                    canvas.save();
                    canvas.translate(jd2Var.c + M5, nm.M(10.5f) + M4);
                    jd2Var.d.draw(canvas);
                    canvas.restore();
                }
                if (z4) {
                    canvas.restore();
                }
                M5 += jd2Var.b;
                i6++;
                f4 = f6;
            }
        }
        if (z) {
            canvas.restore();
        }
    }
}
