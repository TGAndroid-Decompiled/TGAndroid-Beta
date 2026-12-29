package defpackage;

import org.telegram.ui.m;
public final class vc8 implements fd8 {
    public final m a;

    public vc8(m mVar) {
        this.a = mVar;
    }

    @Override
    public final void N(eae eaeVar) {
        m mVar = this.a;
        mVar.M0 = eaeVar;
        mVar.P0(eaeVar.info);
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
            qk.t0(fj6.M0(2131746936, null), mVar);
        }
    }

    @Override
    public final boolean v(String str, String str2, boolean z, e8c e8cVar, tkc tkcVar) {
        return false;
    }

    @Override
    public final void t() {
    }

    @Override
    public final void w(j6d j6dVar) {
    }
}
