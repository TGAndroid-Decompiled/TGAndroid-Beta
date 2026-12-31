package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.util.ArrayList;
public final class ne2 implements cwe {
    public boolean a = false;
    public final we2 b;

    public ne2(we2 we2Var) {
        this.b = we2Var;
    }

    @Override
    public final void a(float f) {
        ArrayList arrayList;
        we2 we2Var = this.b;
        ue2 ue2Var = we2Var.p1;
        if (f == 0.0f && !this.a) {
            if (ue2Var != null && (arrayList = ue2Var.d) != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((ve2) obj).c = we2Var.F1 ? 1 : 0;
                }
            }
            if (!we2Var.H1) {
                for (int i2 = 0; i2 < ue2Var.b(); i2++) {
                    ((ve2) ue2Var.d.get(i2)).getClass();
                }
            }
            this.a = true;
        }
        a79 a79Var = we2Var.x1;
        int i3 = ave.xi;
        int u0 = ave.u0(i3, we2Var.K0);
        we2Var.c2 = u0;
        a79Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        we2Var.t0(ave.u0(ave.U6, we2Var.K0));
        if (we2Var.H1) {
            for (int i4 = 0; i4 < ue2Var.b(); i4++) {
                ((ve2) ue2Var.d.get(i4)).getClass();
            }
        }
        if (f == 1.0f && this.a) {
            we2Var.H1 = false;
            this.a = false;
        }
        we2Var.P0();
        o2a o2aVar = we2Var.R1;
        if (o2aVar != null) {
            int M = pm.M(0.0f);
            int u02 = ave.u0(ave.X5, we2Var.K0);
            int p = en2.p(ave.u0(i3, we2Var.K0), 76);
            o2aVar.setBackground(ave.h0(M, M, M, M, u02, p, p));
        }
        xo xoVar = we2Var.S1;
        if (xoVar != null) {
            xoVar.setTextColor(ave.u0(i3, we2Var.K0));
        }
        int u03 = ave.u0(ave.b5, we2Var.K0);
        we2Var.d2 = u03;
        we2Var.o0(u03);
    }

    @Override
    public final void b() {
        this.b.C0();
    }
}
