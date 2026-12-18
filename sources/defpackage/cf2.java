package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
public final class cf2 {
    public final bf2 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public int f = 0;
    public ArrayList g;
    public boolean h;

    public cf2(bf2 bf2Var) {
        this.a = bf2Var;
    }

    public final void a() {
        int i;
        bf2 bf2Var = this.a;
        bf2Var.A0(0);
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
            bf2Var.y0 = cm.M(60.0f) + bf2Var.y0;
            if (z != this.f) {
                this.f = 0;
                int E = wz8.E(75.0f, bf2Var.j7, i);
                float O = (bf2Var.j7 - cm.O(37.0f)) / i;
                ArrayList arrayList = this.g;
                if (arrayList == null) {
                    this.g = new ArrayList(i);
                } else {
                    arrayList.clear();
                }
                if (this.d) {
                    this.f |= 1;
                    this.g.add(bf2.v0(5, on6.M0(2131743075, "ViewContact"), E, O));
                }
                if (this.c) {
                    this.f |= 2;
                    this.g.add(bf2.v0(30, on6.M0(2131745015, "SharedContactMessage"), E, O));
                }
                if (this.e) {
                    this.f |= 4;
                    this.g.add(bf2.v0(31, on6.M0(2131745016, "SharedContactAdd"), E, O));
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
        v61 v61Var;
        int i2;
        float f3;
        bf2 bf2Var = this.a;
        Drawable[] drawableArr = bf2Var.M2;
        im imVar = bf2Var.X0;
        ar9 ar9Var = bf2Var.y8;
        if (ar9Var == null) {
            ar9Var = new ar9(bf2Var);
            bf2Var.y8 = ar9Var;
        }
        int a = ar9Var.a(bf2Var.W5, bf2Var.Ia, bf2Var.Ja, bf2Var.pc, 4);
        if (bf2Var.fb == null) {
            bf2Var.fb = new v61(bf2Var, 2.0f, 2.0f);
        }
        int M = (int) (imVar.O0 - cm.M(13.0f));
        int M2 = bf2Var.m7 - cm.M(62.0f);
        wk9 wk9Var = bf2Var.R;
        if (!wk9Var.p) {
            M2 -= wk9Var.n;
        }
        if (bf2Var.F7) {
            if (bf2Var.P3()) {
                f3 = 39.3f;
            } else {
                f3 = 41.0f;
            }
            M2 -= cm.M(f3);
        }
        int i3 = M2;
        if (bf2Var.y2 == null) {
            bf2Var.y2 = new RectF();
        }
        int backgroundDrawableRight = bf2Var.getBackgroundDrawableRight();
        int M3 = cm.M(10.0f);
        if (bf2Var.W5.T3() && !bf2Var.I6 && !bf2Var.M) {
            i = cm.M(6.0f);
        } else {
            i = 0;
        }
        float extraTextX = (backgroundDrawableRight - (M3 + i)) - bf2Var.getExtraTextX();
        if2 if2Var = bf2Var.Hb;
        if (if2Var.x0) {
            extraTextX += if2Var.i0;
        }
        bf2Var.y2.set(M, imVar.P0 - cm.M(9.0f), extraTextX, cm.M(38.0f) + i3);
        float a2 = bf2Var.fb.a(0.0125f);
        if (a2 != 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            canvas.save();
            canvas.scale(a2, a2, bf2Var.y2.centerX(), bf2Var.y2.centerY());
        }
        Drawable drawable = drawableArr[0];
        if (drawable != null) {
            bf2Var.O2[0] = 0;
            f = 2.0f;
            drawable.setBounds(M, (int) (imVar.P0 - cm.M(9.0f)), (int) extraTextX, cm.M(38.0f) + i3);
            if (bf2Var.L2 != j6c.p1(0.1f, bf2Var.y8.h())) {
                Drawable drawable2 = drawableArr[0];
                int p1 = j6c.p1(0.1f, bf2Var.y8.h());
                bf2Var.L2 = p1;
                j6c.F1(drawable2, p1, true);
            }
            drawableArr[0].draw(canvas);
        } else {
            f = 2.0f;
        }
        float floor = (float) Math.floor(hwa.U0 / 3.0f);
        int i4 = (int) floor;
        float f4 = 1.0f;
        bf2Var.y8.c(floor, floor, floor, 1.0f, canvas, bf2Var.y2);
        bf2Var.y8.f(canvas, bf2Var.y2, 1.0f);
        j6c.L2.setColor(a);
        j6c.M2.setColor(j6c.u0(j6c.Rd, bf2Var.pc));
        if (bf2Var.W5.T3()) {
            j6c.M2.setColor(j6c.u0(j6c.Qc, bf2Var.pc));
        } else {
            j6c.M2.setColor(j6c.u0(j6c.Pc, bf2Var.pc));
        }
        if (bf2Var.r2 != null) {
            canvas.save();
            canvas.translate(imVar.O0 + imVar.Q0 + cm.M(9.0f), cm.M(27.0f) + bf2Var.tb);
            bf2Var.r2.draw(canvas);
            canvas.restore();
        }
        if (bf2Var.k3 != null) {
            canvas.save();
            canvas.translate(imVar.O0 + imVar.Q0 + cm.M(9.0f), cm.M(50.0f) + bf2Var.tb);
            bf2Var.k3.draw(canvas);
            canvas.restore();
        }
        ArrayList arrayList = this.g;
        if (arrayList != null && arrayList.size() > 0) {
            j6c.G2.setColor(a);
            j6c.W1.setColor(j6c.p1(0.1f, a));
            int alpha = j6c.G2.getAlpha();
            j6c.G2.setAlpha((int) (alpha * 0.18f));
            canvas.drawRect(bf2Var.y2.left + cm.M(10.0f), cm.M(f) + i3, bf2Var.y2.right - cm.M(7.0f), Math.max(1, cm.M(0.66f)) + cm.M(f) + i3, j6c.G2);
            j6c.G2.setAlpha(alpha);
            int M4 = cm.M(f) + i3;
            float M5 = cm.M(3.0f) + M;
            ArrayList arrayList2 = this.g;
            if (arrayList2 != null && arrayList2.size() > 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i5 = bf2Var.y8.x;
            int i6 = 0;
            while (i6 < this.g.size()) {
                xe2 xe2Var = (xe2) this.g.get(i6);
                float f5 = xe2Var.b;
                RectF rectF = xe2Var.e;
                float min = Math.min(f5 + M5, bf2Var.y2.right);
                rectF.set(M5, M4, min, cm.M(36.0f) + M4);
                if (z2 && xe2Var.g == null) {
                    bf2Var.qb = i5;
                    if (i6 == this.g.size() - 1) {
                        i2 = i4;
                    } else {
                        i2 = 0;
                    }
                    z3 = false;
                    w2a X = j6c.X(i5, 0, 0, i2, 0);
                    xe2Var.g = X;
                    X.setCallback(bf2Var);
                } else {
                    z3 = false;
                }
                w2a w2aVar = xe2Var.g;
                float f6 = f4;
                if (w2aVar != null) {
                    w2aVar.setBounds((int) M5, M4, (int) min, cm.M(36.0f) + M4);
                    xe2Var.g.draw(canvas);
                }
                if (!z && (v61Var = xe2Var.f) != null) {
                    f2 = v61Var.a(0.02f);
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
                if (xe2Var.d != null) {
                    canvas.save();
                    canvas.translate(xe2Var.c + M5, cm.M(10.5f) + M4);
                    xe2Var.d.draw(canvas);
                    canvas.restore();
                }
                if (z4) {
                    canvas.restore();
                }
                M5 += xe2Var.b;
                i6++;
                f4 = f6;
            }
        }
        if (z) {
            canvas.restore();
        }
    }
}
