package defpackage;
public final class ibd extends wbd {
    public final byte b = 0;
    public final Object c;

    public ibd(jbd jbdVar, jbd jbdVar2) {
        super(jbdVar2);
        this.c = jbdVar;
    }

    @Override
    public final void a() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((jbd) obj).I0(1);
                return;
            default:
                ((qg0) obj).a(new zt2(16, null, null));
                return;
        }
    }

    public ibd(mbd mbdVar, vbd vbdVar, qg0 qg0Var) {
        super(vbdVar);
        this.c = qg0Var;
    }
}
