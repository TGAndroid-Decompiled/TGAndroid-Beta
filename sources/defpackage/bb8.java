package defpackage;

import org.telegram.ui.m;
public final class bb8 implements lb8 {
    public final m a;

    public bb8(m mVar) {
        this.a = mVar;
    }

    @Override
    public final void N(h7e h7eVar) {
        m mVar = this.a;
        mVar.M0 = h7eVar;
        mVar.P0(h7eVar.info);
    }

    public final void a(Exception exc) {
        m mVar = this.a;
        if (mVar.U0) {
            return;
        }
        mVar.V0(true, false);
        mVar.R0(false);
        if (!(exc instanceof e1) && !(exc instanceof f1)) {
            qk.t0(exc.getMessage(), mVar);
        } else {
            qk.t0(ki6.M0(2131746969, null), mVar);
        }
    }

    @Override
    public final boolean v(String str, String str2, boolean z, n5c n5cVar, bic bicVar) {
        return false;
    }

    @Override
    public final void t() {
    }

    @Override
    public final void w(p3d p3dVar) {
    }
}
