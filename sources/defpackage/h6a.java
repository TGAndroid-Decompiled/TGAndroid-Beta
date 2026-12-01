package defpackage;

import android.os.Build;
public final class h6a implements g15, f15 {
    public final i6a a;

    public h6a(i6a i6aVar) {
        this.a = i6aVar;
    }

    @Override
    public final int g() {
        return zsb.v0(zsb.d6, this.a.H0);
    }

    @Override
    public final void o(int i) {
        i6a i6aVar = this.a;
        as3 as3Var = i6aVar.c2;
        if (Build.VERSION.SDK_INT >= 31 && as3Var != null) {
            if (xyd.a(i, 4)) {
                as3Var.h(i6aVar.V0.e());
            }
            as3Var.e(i6aVar.e2, i6aVar.b.getWidth(), i6aVar.b.getHeight());
        }
    }
}
