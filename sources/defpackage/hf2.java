package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.util.ArrayList;
public final class hf2 implements bsb {
    public boolean a = false;
    public final uf2 b;

    public hf2(uf2 uf2Var) {
        this.b = uf2Var;
    }

    @Override
    public final void a(float f) {
        ArrayList arrayList;
        uf2 uf2Var = this.b;
        sf2 sf2Var = uf2Var.q1;
        if (f == 0.0f && !this.a) {
            if (sf2Var != null && (arrayList = sf2Var.d) != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((tf2) obj).c = uf2Var.G1 ? 1 : 0;
                }
            }
            if (!uf2Var.I1) {
                for (int i2 = 0; i2 < sf2Var.b(); i2++) {
                    ((tf2) sf2Var.d.get(i2)).getClass();
                }
            }
            this.a = true;
        }
        q49 q49Var = uf2Var.y1;
        int i3 = brb.Fi;
        int v0 = brb.v0(i3, uf2Var.J0);
        uf2Var.d2 = v0;
        q49Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
        uf2Var.y0(brb.v0(brb.a7, uf2Var.J0));
        if (uf2Var.I1) {
            for (int i4 = 0; i4 < sf2Var.b(); i4++) {
                ((tf2) sf2Var.d.get(i4)).getClass();
            }
        }
        if (f == 1.0f && this.a) {
            uf2Var.I1 = false;
            this.a = false;
        }
        uf2Var.U0();
        su suVar = uf2Var.S1;
        if (suVar != null) {
            int L = hm.L(0.0f);
            int v02 = brb.v0(brb.d6, uf2Var.J0);
            int p = co2.p(brb.v0(i3, uf2Var.J0), 76);
            suVar.setBackground(brb.i0(L, L, L, L, v02, p, p));
        }
        jo joVar = uf2Var.T1;
        if (joVar != null) {
            joVar.setTextColor(brb.v0(i3, uf2Var.J0));
        }
        int v03 = brb.v0(brb.h5, uf2Var.J0);
        uf2Var.e2 = v03;
        uf2Var.t0(v03);
    }

    @Override
    public final void b() {
        this.b.I0();
    }
}
