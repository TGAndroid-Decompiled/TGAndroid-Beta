package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.util.ArrayList;
public final class ag2 implements mxb {
    public boolean a = false;
    public final ng2 b;

    public ag2(ng2 ng2Var) {
        this.b = ng2Var;
    }

    @Override
    public final void a(float f) {
        ArrayList arrayList;
        ng2 ng2Var = this.b;
        lg2 lg2Var = ng2Var.m1;
        if (f == 0.0f && !this.a) {
            if (lg2Var != null && (arrayList = lg2Var.d) != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((mg2) obj).c = ng2Var.C1 ? 1 : 0;
                }
            }
            if (!ng2Var.E1) {
                for (int i2 = 0; i2 < lg2Var.b(); i2++) {
                    ((mg2) lg2Var.d.get(i2)).getClass();
                }
            }
            this.a = true;
        }
        ia9 ia9Var = ng2Var.u1;
        int i3 = nwb.Di;
        int w0 = nwb.w0(i3, ng2Var.H0);
        ng2Var.Z1 = w0;
        ia9Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
        ng2Var.t0(nwb.w0(nwb.a7, ng2Var.H0));
        if (ng2Var.E1) {
            for (int i4 = 0; i4 < lg2Var.b(); i4++) {
                ((mg2) lg2Var.d.get(i4)).getClass();
            }
        }
        if (f == 1.0f && this.a) {
            ng2Var.E1 = false;
            this.a = false;
        }
        ng2Var.O0();
        pu puVar = ng2Var.O1;
        if (puVar != null) {
            int M = bm.M(0.0f);
            int w02 = nwb.w0(nwb.d6, ng2Var.H0);
            int o = vo2.o(nwb.w0(i3, ng2Var.H0), 76);
            puVar.setBackground(nwb.i0(M, M, M, M, w02, o, o));
        }
        io ioVar = ng2Var.P1;
        if (ioVar != null) {
            ioVar.setTextColor(nwb.w0(i3, ng2Var.H0));
        }
        int w03 = nwb.w0(nwb.h5, ng2Var.H0);
        ng2Var.a2 = w03;
        ng2Var.o0(w03);
    }

    @Override
    public final void b() {
        this.b.C0();
    }
}
