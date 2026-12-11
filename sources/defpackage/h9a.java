package defpackage;

import android.os.Build;
public final class h9a implements v35, u35 {
    public final i9a a;

    public h9a(i9a i9aVar) {
        this.a = i9aVar;
    }

    @Override
    public final int f() {
        return jwb.w0(jwb.d6, this.a.H0);
    }

    @Override
    public final void o(int i) {
        i9a i9aVar = this.a;
        ct3 ct3Var = i9aVar.c2;
        if (Build.VERSION.SDK_INT >= 31 && ct3Var != null) {
            if (h2e.a(i, 4)) {
                ct3Var.h(i9aVar.V0.e());
            }
            ct3Var.e(i9aVar.e2, i9aVar.b.getWidth(), i9aVar.b.getHeight());
        }
    }
}
