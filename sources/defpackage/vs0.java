package defpackage;

import android.content.Context;
public final class vs0 extends at0 {
    public final bt0 s;

    public vs0(bt0 bt0Var, Context context) {
        super(bt0Var, context);
        this.s = bt0Var;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        zab zabVar = this.s.s;
        if (zabVar != null) {
            qdb qdbVar = this.e;
            if (qdbVar != null && qdbVar.C) {
                z = true;
            } else {
                z = false;
            }
            zabVar.e(z, true);
        }
    }
}
