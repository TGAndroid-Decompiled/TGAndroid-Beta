package defpackage;

import org.telegram.ui.ActionBar.e;
public final class jg0 implements d21 {
    public final byte a;
    public final e b;

    public jg0(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override
    public final boolean a() {
        byte b = this.a;
        return true;
    }

    @Override
    public final void b(float f) {
        byte b = this.a;
    }

    @Override
    public final void c(h31 h31Var) {
        byte b = this.a;
    }

    @Override
    public final boolean d() {
        byte b = this.a;
        return true;
    }

    @Override
    public final int e(int i) {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                if (eVar.isSupportEdgeToEdge()) {
                    return gl.n;
                }
                return 0;
            default:
                return eVar.getBottomInset();
        }
    }

    @Override
    public final boolean f(int i) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void g(h31 h31Var) {
        byte b = this.a;
    }

    @Override
    public final int h(int i) {
        byte b = this.a;
        return 0;
    }

    private final void i(float f) {
    }

    private final void j(float f) {
    }

    private final void k(h31 h31Var) {
    }

    private final void l(h31 h31Var) {
    }

    private final void m(h31 h31Var) {
    }

    private final void n(h31 h31Var) {
    }
}
