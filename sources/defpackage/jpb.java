package defpackage;
public final class jpb implements Runnable {
    public final byte a;
    public final mpb b;

    public jpb(mpb mpbVar, byte b) {
        this.a = b;
        this.b = mpbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mpb mpbVar = this.b;
        switch (b) {
            case 0:
                mpbVar.e();
                return;
            default:
                mpbVar.b();
                return;
        }
    }
}
