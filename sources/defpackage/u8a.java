package defpackage;

import android.os.Build;
public final class u8a implements q25, p25 {
    public final v8a a;

    public u8a(v8a v8aVar) {
        this.a = v8aVar;
    }

    @Override
    public final int i() {
        return svb.w0(svb.d6, this.a.H0);
    }

    @Override
    public final void j(int i) {
        v8a v8aVar = this.a;
        at3 at3Var = v8aVar.c2;
        if (Build.VERSION.SDK_INT >= 31 && at3Var != null) {
            if (v1e.a(i, 4)) {
                at3Var.h(v8aVar.V0.e());
            }
            at3Var.e(v8aVar.e2, v8aVar.b.getWidth(), v8aVar.b.getHeight());
        }
    }
}
