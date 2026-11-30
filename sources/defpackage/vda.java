package defpackage;
public final class vda implements Runnable {
    public final byte a;
    public final gea b;

    public vda(gea geaVar, byte b) {
        this.a = b;
        this.b = geaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gea geaVar = this.b;
        switch (b) {
            case 0:
                geaVar.a0();
                return;
            case 1:
                n01.u(geaVar.getParentActivity(), sc6.M0(2131752111, null));
                return;
            default:
                geaVar.c.g3.O(true);
                return;
        }
    }
}
