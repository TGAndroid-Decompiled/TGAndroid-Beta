package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
public final class cd2 {
    public final bd2 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public int f = 0;
    public ArrayList g;
    public boolean h;

    public cd2(bd2 bd2Var) {
        this.a = bd2Var;
    }

    public final void a() {
        int i;
        bd2 bd2Var = this.a;
        bd2Var.B0(0);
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
            bd2Var.v0 = hm.L(60.0f) + bd2Var.v0;
            if (z != this.f) {
                this.f = 0;
                int D = um8.D(75.0f, bd2Var.b7, i);
                float N = (bd2Var.b7 - hm.N(37.0f)) / i;
                ArrayList arrayList = this.g;
                if (arrayList == null) {
                    this.g = new ArrayList(i);
                } else {
                    arrayList.clear();
                }
                if (this.d) {
                    this.f |= 1;
                    this.g.add(bd2.x0(5, nd6.M0(2131743176, "ViewContact"), D, N));
                }
                if (this.c) {
                    this.f |= 2;
                    this.g.add(bd2.x0(30, nd6.M0(2131745113, "SharedContactMessage"), D, N));
                }
                if (this.e) {
                    this.f |= 4;
                    this.g.add(bd2.x0(31, nd6.M0(2131745114, "SharedContactAdd"), D, N));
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
        v51 v51Var;
        int i2;
        float f3;
        bd2 bd2Var = this.a;
        Drawable[] drawableArr = bd2Var.J2;
        nm nmVar = bd2Var.U0;
        td9 td9Var = bd2Var.q8;
        if (td9Var == null) {
            td9Var = new td9(bd2Var);
            bd2Var.q8 = td9Var;
        }
        int a = td9Var.a(bd2Var.Q5, bd2Var.wa, bd2Var.xa, bd2Var.dc, 4);
        if (bd2Var.Ta == null) {
            bd2Var.Ta = new v51(bd2Var, 2.0f, 2.0f);
        }
        int L = (int) (nmVar.L0 - hm.L(13.0f));
        int L2 = bd2Var.e7 - hm.L(62.0f);
        m79 m79Var = bd2Var.O;
        if (!m79Var.p) {
            L2 -= m79Var.n;
        }
        if (bd2Var.x7) {
            if (bd2Var.I3()) {
                f3 = 39.3f;
            } else {
                f3 = 41.0f;
            }
            L2 -= hm.L(f3);
        }
        int i3 = L2;
        if (bd2Var.v2 == null) {
            bd2Var.v2 = new RectF();
        }
        int backgroundDrawableRight = bd2Var.getBackgroundDrawableRight();
        int L3 = hm.L(10.0f);
        if (bd2Var.Q5.O3() && !bd2Var.C6 && !bd2Var.K) {
            i = hm.L(6.0f);
        } else {
            i = 0;
        }
        float extraTextX = (backgroundDrawableRight - (L3 + i)) - bd2Var.getExtraTextX();
        id2 id2Var = bd2Var.vb;
        if (id2Var.x0) {
            extraTextX += id2Var.i0;
        }
        bd2Var.v2.set(L, nmVar.M0 - hm.L(9.0f), extraTextX, hm.L(38.0f) + i3);
        float a2 = bd2Var.Ta.a(0.0125f);
        if (a2 != 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            canvas.save();
            canvas.scale(a2, a2, bd2Var.v2.centerX(), bd2Var.v2.centerY());
        }
        Drawable drawable = drawableArr[0];
        if (drawable != null) {
            bd2Var.L2[0] = 0;
            f = 2.0f;
            drawable.setBounds(L, (int) (nmVar.M0 - hm.L(9.0f)), (int) extraTextX, hm.L(38.0f) + i3);
            if (bd2Var.I2 != brb.p1(0.1f, bd2Var.q8.h())) {
                Drawable drawable2 = drawableArr[0];
                int p1 = brb.p1(0.1f, bd2Var.q8.h());
                bd2Var.I2 = p1;
                brb.F1(drawable2, p1, true);
            }
            drawableArr[0].draw(canvas);
        } else {
            f = 2.0f;
        }
        float floor = (float) Math.floor(rha.U0 / 3.0f);
        int i4 = (int) floor;
        float f4 = 1.0f;
        bd2Var.q8.c(floor, floor, floor, 1.0f, canvas, bd2Var.v2);
        bd2Var.q8.f(canvas, bd2Var.v2, 1.0f);
        brb.R2.setColor(a);
        brb.S2.setColor(brb.v0(brb.Xd, bd2Var.dc));
        if (bd2Var.Q5.O3()) {
            brb.S2.setColor(brb.v0(brb.Wc, bd2Var.dc));
        } else {
            brb.S2.setColor(brb.v0(brb.Vc, bd2Var.dc));
        }
        if (bd2Var.o2 != null) {
            canvas.save();
            canvas.translate(nmVar.L0 + nmVar.N0 + hm.L(9.0f), hm.L(27.0f) + bd2Var.hb);
            isa.f(canvas, bd2Var.o2);
            canvas.restore();
        }
        if (bd2Var.e3 != null) {
            canvas.save();
            canvas.translate(nmVar.L0 + nmVar.N0 + hm.L(9.0f), hm.L(50.0f) + bd2Var.hb);
            isa.f(canvas, bd2Var.e3);
            canvas.restore();
        }
        ArrayList arrayList = this.g;
        if (arrayList != null && arrayList.size() > 0) {
            brb.M2.setColor(a);
            brb.Y1.setColor(brb.p1(0.1f, a));
            int alpha = brb.M2.getAlpha();
            brb.M2.setAlpha((int) (alpha * 0.18f));
            canvas.drawRect(bd2Var.v2.left + hm.L(10.0f), hm.L(f) + i3, bd2Var.v2.right - hm.L(7.0f), Math.max(1, hm.L(0.66f)) + hm.L(f) + i3, brb.M2);
            brb.M2.setAlpha(alpha);
            int L4 = hm.L(f) + i3;
            float L5 = hm.L(3.0f) + L;
            ArrayList arrayList2 = this.g;
            if (arrayList2 != null && arrayList2.size() > 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i5 = bd2Var.q8.x;
            int i6 = 0;
            while (i6 < this.g.size()) {
                xc2 xc2Var = (xc2) this.g.get(i6);
                float f5 = xc2Var.b;
                RectF rectF = xc2Var.e;
                float min = Math.min(f5 + L5, bd2Var.v2.right);
                rectF.set(L5, L4, min, hm.L(36.0f) + L4);
                if (z2 && xc2Var.g == null) {
                    bd2Var.eb = i5;
                    if (i6 == this.g.size() - 1) {
                        i2 = i4;
                    } else {
                        i2 = 0;
                    }
                    z3 = false;
                    hg0 a0 = brb.a0(i5, 0, 0, i2, 0);
                    xc2Var.g = a0;
                    a0.setCallback(bd2Var);
                } else {
                    z3 = false;
                }
                hg0 hg0Var = xc2Var.g;
                float f6 = f4;
                if (hg0Var != null) {
                    hg0Var.setBounds((int) L5, L4, (int) min, hm.L(36.0f) + L4);
                    xc2Var.g.draw(canvas);
                }
                if (!z && (v51Var = xc2Var.f) != null) {
                    f2 = v51Var.a(0.02f);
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
                if (xc2Var.d != null) {
                    canvas.save();
                    canvas.translate(xc2Var.c + L5, hm.L(10.5f) + L4);
                    xc2Var.d.draw(canvas);
                    canvas.restore();
                }
                if (z4) {
                    canvas.restore();
                }
                L5 += xc2Var.b;
                i6++;
                f4 = f6;
            }
        }
        if (z) {
            canvas.restore();
        }
    }
}
