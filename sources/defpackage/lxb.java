package defpackage;
public final class lxb implements Runnable {
    public final byte a;
    public final nxb b;
    public final mxb c;

    public lxb(nxb nxbVar, mxb mxbVar, byte b) {
        this.a = b;
        this.b = nxbVar;
        this.c = mxbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mxb mxbVar = this.c;
        nxb nxbVar = this.b;
        switch (b) {
            case 0:
                nxbVar.a(mxbVar);
                return;
            case 1:
                nxbVar.a(mxbVar);
                return;
            default:
                nxbVar.a(mxbVar);
                return;
        }
    }
}
