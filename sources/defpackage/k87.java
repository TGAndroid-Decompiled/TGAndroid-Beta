package defpackage;
public final class k87 implements Runnable {
    public final byte a;
    public final s87 b;

    public k87(s87 s87Var, byte b) {
        this.a = b;
        this.b = s87Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s87 s87Var = this.b;
        switch (b) {
            case 0:
                boolean z = s87Var.g0.d.r;
                pv pvVar = s87Var.f;
                if (z) {
                    pvVar.D0(-pvVar.computeVerticalScrollOffset(), 250, jb2.V);
                    return;
                }
                pvVar.D0(pvVar.computeVerticalScrollRange() - (pvVar.computeVerticalScrollExtent() + pvVar.computeVerticalScrollOffset()), 250, jb2.V);
                return;
            default:
                s87Var.g(true, false);
                return;
        }
    }
}
