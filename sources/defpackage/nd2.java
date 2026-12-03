package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
public final class nd2 {
    public final md2 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public int f = 0;
    public ArrayList g;
    public boolean h;

    public nd2(md2 md2Var) {
        this.a = md2Var;
    }

    public final void a() {
        int i;
        md2 md2Var = this.a;
        md2Var.B0(0);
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
            md2Var.v0 = pl.M(60.0f) + md2Var.v0;
            if (z != this.f) {
                this.f = 0;
                int D = op8.D(75.0f, md2Var.e7, i);
                float O = (md2Var.e7 - pl.O(37.0f)) / i;
                ArrayList arrayList = this.g;
                if (arrayList == null) {
                    this.g = new ArrayList(i);
                } else {
                    arrayList.clear();
                }
                if (this.d) {
                    this.f |= 1;
                    this.g.add(md2.x0(5, qf6.M0(2131743191, "ViewContact"), D, O));
                }
                if (this.c) {
                    this.f |= 2;
                    this.g.add(md2.x0(30, qf6.M0(2131745129, "SharedContactMessage"), D, O));
                }
                if (this.e) {
                    this.f |= 4;
                    this.g.add(md2.x0(31, qf6.M0(2131745130, "SharedContactAdd"), D, O));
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
        u51 u51Var;
        int i2;
        float f3;
        md2 md2Var = this.a;
        Drawable[] drawableArr = md2Var.J2;
        vl vlVar = md2Var.U0;
        kg9 kg9Var = md2Var.t8;
        if (kg9Var == null) {
            kg9Var = new kg9(md2Var);
            md2Var.t8 = kg9Var;
        }
        int a = kg9Var.a(md2Var.T5, md2Var.za, md2Var.Aa, md2Var.gc, 4);
        if (md2Var.Wa == null) {
            md2Var.Wa = new u51(md2Var, 2.0f, 2.0f);
        }
        int M = (int) (vlVar.L0 - pl.M(13.0f));
        int M2 = md2Var.h7 - pl.M(62.0f);
        ha9 ha9Var = md2Var.O;
        if (!ha9Var.p) {
            M2 -= ha9Var.n;
        }
        if (md2Var.A7) {
            if (md2Var.J3()) {
                f3 = 39.3f;
            } else {
                f3 = 41.0f;
            }
            M2 -= pl.M(f3);
        }
        int i3 = M2;
        if (md2Var.v2 == null) {
            md2Var.v2 = new RectF();
        }
        int backgroundDrawableRight = md2Var.getBackgroundDrawableRight();
        int M3 = pl.M(10.0f);
        if (md2Var.T5.P3() && !md2Var.F6 && !md2Var.K) {
            i = pl.M(6.0f);
        } else {
            i = 0;
        }
        float extraTextX = (backgroundDrawableRight - (M3 + i)) - md2Var.getExtraTextX();
        td2 td2Var = md2Var.yb;
        if (td2Var.x0) {
            extraTextX += td2Var.i0;
        }
        md2Var.v2.set(M, vlVar.M0 - pl.M(9.0f), extraTextX, pl.M(38.0f) + i3);
        float a2 = md2Var.Wa.a(0.0125f);
        if (a2 != 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            canvas.save();
            canvas.scale(a2, a2, md2Var.v2.centerX(), md2Var.v2.centerY());
        }
        Drawable drawable = drawableArr[0];
        if (drawable != null) {
            md2Var.L2[0] = 0;
            f = 2.0f;
            drawable.setBounds(M, (int) (vlVar.M0 - pl.M(9.0f)), (int) extraTextX, pl.M(38.0f) + i3);
            if (md2Var.I2 != wtb.p1(0.1f, md2Var.t8.h())) {
                Drawable drawable2 = drawableArr[0];
                int p1 = wtb.p1(0.1f, md2Var.t8.h());
                md2Var.I2 = p1;
                wtb.F1(drawable2, p1, true);
            }
            drawableArr[0].draw(canvas);
        } else {
            f = 2.0f;
        }
        float floor = (float) Math.floor(mka.T0 / 3.0f);
        int i4 = (int) floor;
        float f4 = 1.0f;
        md2Var.t8.c(floor, floor, floor, 1.0f, canvas, md2Var.v2);
        md2Var.t8.f(canvas, md2Var.v2, 1.0f);
        wtb.R2.setColor(a);
        wtb.S2.setColor(wtb.v0(wtb.Xd, md2Var.gc));
        if (md2Var.T5.P3()) {
            wtb.S2.setColor(wtb.v0(wtb.Wc, md2Var.gc));
        } else {
            wtb.S2.setColor(wtb.v0(wtb.Vc, md2Var.gc));
        }
        if (md2Var.o2 != null) {
            canvas.save();
            canvas.translate(vlVar.L0 + vlVar.N0 + pl.M(9.0f), pl.M(27.0f) + md2Var.kb);
            fva.g(canvas, md2Var.o2);
            canvas.restore();
        }
        if (md2Var.h3 != null) {
            canvas.save();
            canvas.translate(vlVar.L0 + vlVar.N0 + pl.M(9.0f), pl.M(50.0f) + md2Var.kb);
            fva.g(canvas, md2Var.h3);
            canvas.restore();
        }
        ArrayList arrayList = this.g;
        if (arrayList != null && arrayList.size() > 0) {
            wtb.M2.setColor(a);
            wtb.Y1.setColor(wtb.p1(0.1f, a));
            int alpha = wtb.M2.getAlpha();
            wtb.M2.setAlpha((int) (alpha * 0.18f));
            canvas.drawRect(md2Var.v2.left + pl.M(10.0f), pl.M(f) + i3, md2Var.v2.right - pl.M(7.0f), Math.max(1, pl.M(0.66f)) + pl.M(f) + i3, wtb.M2);
            wtb.M2.setAlpha(alpha);
            int M4 = pl.M(f) + i3;
            float M5 = pl.M(3.0f) + M;
            ArrayList arrayList2 = this.g;
            if (arrayList2 != null && arrayList2.size() > 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i5 = md2Var.t8.x;
            int i6 = 0;
            while (i6 < this.g.size()) {
                id2 id2Var = (id2) this.g.get(i6);
                float f5 = id2Var.b;
                RectF rectF = id2Var.e;
                float min = Math.min(f5 + M5, md2Var.v2.right);
                rectF.set(M5, M4, min, pl.M(36.0f) + M4);
                if (z2 && id2Var.g == null) {
                    md2Var.hb = i5;
                    if (i6 == this.g.size() - 1) {
                        i2 = i4;
                    } else {
                        i2 = 0;
                    }
                    z3 = false;
                    fg0 a0 = wtb.a0(i5, 0, 0, i2, 0);
                    id2Var.g = a0;
                    a0.setCallback(md2Var);
                } else {
                    z3 = false;
                }
                fg0 fg0Var = id2Var.g;
                float f6 = f4;
                if (fg0Var != null) {
                    fg0Var.setBounds((int) M5, M4, (int) min, pl.M(36.0f) + M4);
                    id2Var.g.draw(canvas);
                }
                if (!z && (u51Var = id2Var.f) != null) {
                    f2 = u51Var.a(0.02f);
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
                if (id2Var.d != null) {
                    canvas.save();
                    canvas.translate(id2Var.c + M5, pl.M(10.5f) + M4);
                    id2Var.d.draw(canvas);
                    canvas.restore();
                }
                if (z4) {
                    canvas.restore();
                }
                M5 += id2Var.b;
                i6++;
                f4 = f6;
            }
        }
        if (z) {
            canvas.restore();
        }
    }
}
