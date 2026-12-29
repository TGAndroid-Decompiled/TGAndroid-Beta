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
        scb scbVar = this.s.s;
        if (scbVar != null) {
            jfb jfbVar = this.e;
            if (jfbVar != null && jfbVar.C) {
                z = true;
            } else {
                z = false;
            }
            scbVar.e(z, true);
        }
    }
}
