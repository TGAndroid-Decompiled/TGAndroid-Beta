package defpackage;

import org.telegram.ui.m;
public final class f88 implements q88 {
    public final m a;

    public f88(m mVar) {
        this.a = mVar;
    }

    @Override
    public final void G0(fje fjeVar) {
        m mVar = this.a;
        mVar.M0 = fjeVar;
        mVar.P0(fjeVar.info);
    }

    @Override
    public final boolean R(String str, String str2, boolean z, f4c f4cVar, anc ancVar) {
        return false;
    }

    public final void a(Exception exc) {
        m mVar = this.a;
        if (mVar.U0) {
            return;
        }
        mVar.V0(true, false);
        mVar.R0(false);
        if (!(exc instanceof e1) && !(exc instanceof f1)) {
            sk.t0(exc.getMessage(), mVar);
        } else {
            sk.t0(rf6.M0(2131746936, null), mVar);
        }
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void Y(led ledVar) {
    }
}
