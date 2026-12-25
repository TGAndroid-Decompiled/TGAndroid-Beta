package defpackage;
public final class rg implements Runnable {
    public final byte a;
    public final cxc b;
    public final long c;

    public rg(cxc cxcVar, long j, byte b) {
        this.a = b;
        this.b = cxcVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        cxc cxcVar = this.b;
        switch (b) {
            case 0:
                cxcVar.a(Long.valueOf(j));
                return;
            default:
                cxcVar.a(Long.valueOf(j));
                return;
        }
    }
}
