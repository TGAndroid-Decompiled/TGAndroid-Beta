package defpackage;
public final class dyb implements Runnable {
    public final byte a;
    public final lyb b;

    public dyb(lyb lybVar, byte b) {
        this.a = b;
        this.b = lybVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lyb lybVar = this.b;
        switch (b) {
            case 0:
                lybVar.b(false);
                return;
            case 1:
                lybVar.c();
                return;
            default:
                lybVar.b(false);
                return;
        }
    }
}
