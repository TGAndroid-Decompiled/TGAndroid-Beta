package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.util.ArrayList;
public final class ig2 implements s1c {
    public boolean a = false;
    public final vg2 b;

    public ig2(vg2 vg2Var) {
        this.b = vg2Var;
    }

    @Override
    public final void a(float f) {
        ArrayList arrayList;
        vg2 vg2Var = this.b;
        tg2 tg2Var = vg2Var.m1;
        if (f == 0.0f && !this.a) {
            if (tg2Var != null && (arrayList = tg2Var.d) != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((ug2) obj).c = vg2Var.C1 ? 1 : 0;
                }
            }
            if (!vg2Var.E1) {
                for (int i2 = 0; i2 < tg2Var.b(); i2++) {
                    ((ug2) tg2Var.d.get(i2)).getClass();
                }
            }
            this.a = true;
        }
        cd9 cd9Var = vg2Var.u1;
        int i3 = p0c.xi;
        int u0 = p0c.u0(i3, vg2Var.H0);
        vg2Var.Z1 = u0;
        cd9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        vg2Var.u0(p0c.u0(p0c.U6, vg2Var.H0));
        if (vg2Var.E1) {
            for (int i4 = 0; i4 < tg2Var.b(); i4++) {
                ((ug2) tg2Var.d.get(i4)).getClass();
            }
        }
        if (f == 1.0f && this.a) {
            vg2Var.E1 = false;
            this.a = false;
        }
        vg2Var.P0();
        k9a k9aVar = vg2Var.O1;
        if (k9aVar != null) {
            int M = bm.M(0.0f);
            int u02 = p0c.u0(p0c.X5, vg2Var.H0);
            int p = fp2.p(p0c.u0(i3, vg2Var.H0), 76);
            k9aVar.setBackground(p0c.h0(M, M, M, M, u02, p, p));
        }
        jo joVar = vg2Var.P1;
        if (joVar != null) {
            joVar.setTextColor(p0c.u0(i3, vg2Var.H0));
        }
        int u03 = p0c.u0(p0c.b5, vg2Var.H0);
        vg2Var.a2 = u03;
        vg2Var.p0(u03);
    }

    @Override
    public final void b() {
        this.b.D0();
    }
}
