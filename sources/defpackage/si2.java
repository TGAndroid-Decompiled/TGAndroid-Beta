package defpackage;
public final class si2 extends l26 implements ri2 {
    public final ui2 e;

    public si2(ui2 ui2Var) {
        this.e = ui2Var;
    }

    @Override
    public final boolean a(Throwable th) {
        return j().m(th);
    }

    @Override
    public final h26 getParent() {
        return j();
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final void l(Throwable th) {
        ((v26) this.e).i(j());
    }
}
