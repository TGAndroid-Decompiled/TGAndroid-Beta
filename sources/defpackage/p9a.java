package defpackage;

import android.os.Build;
public final class p9a implements v35, u35 {
    public final q9a a;

    public p9a(q9a q9aVar) {
        this.a = q9aVar;
    }

    @Override
    public final int g() {
        return nwb.w0(nwb.d6, this.a.H0);
    }

    @Override
    public final void p(int i) {
        q9a q9aVar = this.a;
        et3 et3Var = q9aVar.c2;
        if (Build.VERSION.SDK_INT >= 31 && et3Var != null) {
            if (o2e.a(i, 4)) {
                et3Var.h(q9aVar.V0.e());
            }
            et3Var.e(q9aVar.e2, q9aVar.b.getWidth(), q9aVar.b.getHeight());
        }
    }
}
