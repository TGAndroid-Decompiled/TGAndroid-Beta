package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.util.ArrayList;
public final class lh2 implements n7c {
    public boolean a = false;
    public final yh2 b;

    public lh2(yh2 yh2Var) {
        this.b = yh2Var;
    }

    @Override
    public final void a(float f) {
        ArrayList arrayList;
        yh2 yh2Var = this.b;
        wh2 wh2Var = yh2Var.p1;
        if (f == 0.0f && !this.a) {
            if (wh2Var != null && (arrayList = wh2Var.d) != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((xh2) obj).c = yh2Var.F1 ? 1 : 0;
                }
            }
            if (!yh2Var.H1) {
                for (int i2 = 0; i2 < wh2Var.b(); i2++) {
                    ((xh2) wh2Var.d.get(i2)).getClass();
                }
            }
            this.a = true;
        }
        bi9 bi9Var = yh2Var.x1;
        int i3 = j6c.xi;
        int u0 = j6c.u0(i3, yh2Var.K0);
        yh2Var.c2 = u0;
        bi9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        yh2Var.s0(j6c.u0(j6c.U6, yh2Var.K0));
        if (yh2Var.H1) {
            for (int i4 = 0; i4 < wh2Var.b(); i4++) {
                ((xh2) wh2Var.d.get(i4)).getClass();
            }
        }
        if (f == 1.0f && this.a) {
            yh2Var.H1 = false;
            this.a = false;
        }
        yh2Var.O0();
        gfa gfaVar = yh2Var.R1;
        if (gfaVar != null) {
            int M = cm.M(0.0f);
            int u02 = j6c.u0(j6c.X5, yh2Var.K0);
            int o = lq2.o(j6c.u0(i3, yh2Var.K0), 76);
            gfaVar.setBackground(j6c.g0(M, M, M, M, u02, o, o));
        }
        ko koVar = yh2Var.S1;
        if (koVar != null) {
            koVar.setTextColor(j6c.u0(i3, yh2Var.K0));
        }
        int u03 = j6c.u0(j6c.b5, yh2Var.K0);
        yh2Var.d2 = u03;
        yh2Var.n0(u03);
    }

    @Override
    public final void b() {
        this.b.C0();
    }
}
