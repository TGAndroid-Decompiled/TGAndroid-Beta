package defpackage;

import android.os.Build;
public final class paa implements i45, h45 {
    public final qaa a;

    public paa(qaa qaaVar) {
        this.a = qaaVar;
    }

    @Override
    public final int h() {
        return cyb.u0(cyb.X5, this.a.H0);
    }

    @Override
    public final void q(int i) {
        qaa qaaVar = this.a;
        st3 st3Var = qaaVar.c2;
        if (Build.VERSION.SDK_INT >= 31 && st3Var != null) {
            if (j4e.a(i, 4)) {
                st3Var.h(qaaVar.V0.e());
            }
            st3Var.e(qaaVar.e2, qaaVar.b.getWidth(), qaaVar.b.getHeight());
        }
    }
}
