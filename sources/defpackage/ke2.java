package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.util.ArrayList;
public final class ke2 implements orb {
    public boolean a = false;
    public final xe2 b;

    public ke2(xe2 xe2Var) {
        this.b = xe2Var;
    }

    @Override
    public final void a(float f) {
        ArrayList arrayList;
        xe2 xe2Var = this.b;
        ve2 ve2Var = xe2Var.q1;
        if (f == 0.0f && !this.a) {
            if (ve2Var != null && (arrayList = ve2Var.d) != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((we2) obj).c = xe2Var.G1 ? 1 : 0;
                }
            }
            if (!xe2Var.I1) {
                for (int i2 = 0; i2 < ve2Var.b(); i2++) {
                    ((we2) ve2Var.d.get(i2)).getClass();
                }
            }
            this.a = true;
        }
        j49 j49Var = xe2Var.y1;
        int i3 = pqb.Fi;
        int v0 = pqb.v0(i3, xe2Var.J0);
        xe2Var.d2 = v0;
        j49Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
        xe2Var.y0(pqb.v0(pqb.a7, xe2Var.J0));
        if (xe2Var.I1) {
            for (int i4 = 0; i4 < ve2Var.b(); i4++) {
                ((we2) ve2Var.d.get(i4)).getClass();
            }
        }
        if (f == 1.0f && this.a) {
            xe2Var.I1 = false;
            this.a = false;
        }
        xe2Var.U0();
        st stVar = xe2Var.S1;
        if (stVar != null) {
            int M = gl.M(0.0f);
            int v02 = pqb.v0(pqb.d6, xe2Var.J0);
            int o = en2.o(pqb.v0(i3, xe2Var.J0), 76);
            stVar.setBackground(pqb.i0(M, M, M, M, v02, o, o));
        }
        hn hnVar = xe2Var.T1;
        if (hnVar != null) {
            hnVar.setTextColor(pqb.v0(i3, xe2Var.J0));
        }
        int v03 = pqb.v0(pqb.h5, xe2Var.J0);
        xe2Var.e2 = v03;
        xe2Var.s0(v03);
    }

    @Override
    public final void b() {
        this.b.I0();
    }
}
