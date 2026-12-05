package defpackage;

import android.os.Build;
public final class j8a implements k25, j25 {
    public final k8a a;

    public j8a(k8a k8aVar) {
        this.a = k8aVar;
    }

    @Override
    public final int g() {
        return lvb.v0(lvb.d6, this.a.H0);
    }

    @Override
    public final void o(int i) {
        k8a k8aVar = this.a;
        ws3 ws3Var = k8aVar.c2;
        if (Build.VERSION.SDK_INT >= 31 && ws3Var != null) {
            if (q1e.a(i, 4)) {
                ws3Var.h(k8aVar.V0.e());
            }
            ws3Var.e(k8aVar.e2, k8aVar.b.getWidth(), k8aVar.b.getHeight());
        }
    }
}
