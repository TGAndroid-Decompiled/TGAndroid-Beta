package defpackage;

import org.telegram.ui.m;
public final class uc8 implements fd8 {
    public final byte a;
    public final m b;

    public uc8(m mVar, byte b) {
        this.a = b;
        this.b = mVar;
    }

    @Override
    public final void N(eae eaeVar) {
        switch (this.a) {
            case 0:
                m mVar = this.b;
                mVar.M0 = eaeVar;
                mVar.P0(eaeVar.info);
                return;
            default:
                return;
        }
    }

    @Override
    public final void t() {
        switch (this.a) {
            case 0:
                return;
            default:
                this.b.j0 = null;
                return;
        }
    }

    @Override
    public final boolean v(String str, String str2, boolean z, e8c e8cVar, tkc tkcVar) {
        switch (this.a) {
            case 0:
                return false;
            default:
                m mVar = this.b;
                fd8 fd8Var = mVar.X;
                if (fd8Var != null) {
                    fd8Var.v(str, str2, z, e8cVar, tkcVar);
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
    public final void w(j6d j6dVar) {
        switch (this.a) {
            case 0:
                return;
            default:
                this.b.e0 = j6dVar;
                return;
        }
    }

    private final void c() {
    }

    private final void a(j6d j6dVar) {
    }

    private final void b(eae eaeVar) {
    }
}
