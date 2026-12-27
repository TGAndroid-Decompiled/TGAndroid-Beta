package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.util.ArrayList;
public final class fi2 implements rsd {
    public boolean a = false;
    public final ti2 b;

    public fi2(ti2 ti2Var) {
        this.b = ti2Var;
    }

    @Override
    public final void a(float f) {
        ArrayList arrayList;
        ti2 ti2Var = this.b;
        ri2 ri2Var = ti2Var.p1;
        if (f == 0.0f && !this.a) {
            if (ri2Var != null && (arrayList = ri2Var.d) != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((si2) obj).c = ti2Var.F1 ? 1 : 0;
                }
            }
            if (!ti2Var.H1) {
                for (int i2 = 0; i2 < ri2Var.b(); i2++) {
                    ((si2) ri2Var.d.get(i2)).getClass();
                }
            }
            this.a = true;
        }
        qj9 qj9Var = ti2Var.x1;
        int i3 = ord.xi;
        int u0 = ord.u0(i3, ti2Var.K0);
        ti2Var.c2 = u0;
        qj9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        ti2Var.u0(ord.u0(ord.U6, ti2Var.K0));
        if (ti2Var.H1) {
            for (int i4 = 0; i4 < ri2Var.b(); i4++) {
                ((si2) ri2Var.d.get(i4)).getClass();
            }
        }
        if (f == 1.0f && this.a) {
            ti2Var.H1 = false;
            this.a = false;
        }
        ti2Var.P0();
        pga pgaVar = ti2Var.R1;
        if (pgaVar != null) {
            int M = an.M(0.0f);
            int u02 = ord.u0(ord.X5, ti2Var.K0);
            int p = gr2.p(ord.u0(i3, ti2Var.K0), 76);
            pgaVar.setBackground(ord.h0(M, M, M, M, u02, p, p));
        }
        ip ipVar = ti2Var.S1;
        if (ipVar != null) {
            ipVar.setTextColor(ord.u0(i3, ti2Var.K0));
        }
        int u03 = ord.u0(ord.b5, ti2Var.K0);
        ti2Var.d2 = u03;
        ti2Var.p0(u03);
    }

    @Override
    public final void b() {
        this.b.D0();
    }
}
