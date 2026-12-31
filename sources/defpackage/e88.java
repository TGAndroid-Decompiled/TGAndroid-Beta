package defpackage;

import org.telegram.ui.m;
public final class e88 implements q88 {
    public final byte a;
    public final m b;

    public e88(m mVar, byte b) {
        this.a = b;
        this.b = mVar;
    }

    @Override
    public final void G0(fje fjeVar) {
        switch (this.a) {
            case 0:
                m mVar = this.b;
                mVar.M0 = fjeVar;
                mVar.P0(fjeVar.info);
                return;
            default:
                return;
        }
    }

    @Override
    public final void Q() {
        switch (this.a) {
            case 0:
                return;
            default:
                this.b.j0 = null;
                return;
        }
    }

    @Override
    public final boolean R(String str, String str2, boolean z, f4c f4cVar, anc ancVar) {
        switch (this.a) {
            case 0:
                return false;
            default:
                m mVar = this.b;
                q88 q88Var = mVar.X;
                if (q88Var != null) {
                    q88Var.R(str, str2, z, f4cVar, ancVar);
                }
                if (mVar.W0) {
                    mVar.removeSelfFromStack();
                }
                if (mVar.X == null) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void Y(led ledVar) {
        switch (this.a) {
            case 0:
                return;
            default:
                this.b.e0 = ledVar;
                return;
        }
    }

    private final void c() {
    }

    private final void a(led ledVar) {
    }

    private final void b(fje fjeVar) {
    }
}
