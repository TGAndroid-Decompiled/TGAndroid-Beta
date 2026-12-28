package defpackage;

import org.telegram.ui.m;
public final class ab8 implements lb8 {
    public final byte a;
    public final m b;

    public ab8(m mVar, byte b) {
        this.a = b;
        this.b = mVar;
    }

    @Override
    public final void N(h7e h7eVar) {
        switch (this.a) {
            case 0:
                m mVar = this.b;
                mVar.M0 = h7eVar;
                mVar.P0(h7eVar.info);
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
    public final boolean v(String str, String str2, boolean z, n5c n5cVar, bic bicVar) {
        switch (this.a) {
            case 0:
                return false;
            default:
                m mVar = this.b;
                lb8 lb8Var = mVar.X;
                if (lb8Var != null) {
                    lb8Var.v(str, str2, z, n5cVar, bicVar);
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
    public final void w(p3d p3dVar) {
        switch (this.a) {
            case 0:
                return;
            default:
                this.b.e0 = p3dVar;
                return;
        }
    }

    private final void c() {
    }

    private final void a(p3d p3dVar) {
    }

    private final void b(h7e h7eVar) {
    }
}
