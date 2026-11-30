package defpackage;
public final class ve implements Runnable {
    public final byte a;
    public final ngc b;
    public final long c;

    public ve(ngc ngcVar, long j, byte b) {
        this.a = b;
        this.b = ngcVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        ngc ngcVar = this.b;
        switch (b) {
            case 0:
                ngcVar.a(Long.valueOf(j));
                return;
            default:
                ngcVar.a(Long.valueOf(j));
                return;
        }
    }
}
