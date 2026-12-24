package defpackage;
public final class qpb implements Runnable {
    public final byte a;
    public final tpb b;

    public qpb(tpb tpbVar, byte b) {
        this.a = b;
        this.b = tpbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tpb tpbVar = this.b;
        switch (b) {
            case 0:
                tpbVar.e();
                return;
            default:
                tpbVar.b();
                return;
        }
    }
}
