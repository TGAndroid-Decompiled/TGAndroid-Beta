package defpackage;

import android.content.Context;
public final class ks0 extends os0 {
    public final ps0 w;

    public ks0(ps0 ps0Var, Context context) {
        super(ps0Var, context);
        this.w = ps0Var;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        ps0 ps0Var = this.w;
        if (ps0Var.r.getVisibility() == 0) {
            ps0Var.x.f();
        }
        xcb xcbVar = ps0Var.E;
        if (xcbVar != null) {
            pfb pfbVar = this.e;
            if (pfbVar != null && pfbVar.C) {
                z = true;
            } else {
                z = false;
            }
            xcbVar.e(z, true);
        }
    }
}
