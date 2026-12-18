package defpackage;
public final class snb implements Runnable {
    public final byte a;
    public final unb b;

    public snb(unb unbVar, byte b) {
        this.a = b;
        this.b = unbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        unb unbVar = this.b;
        switch (b) {
            case 0:
                unbVar.e();
                return;
            default:
                unbVar.b();
                return;
        }
    }
}
