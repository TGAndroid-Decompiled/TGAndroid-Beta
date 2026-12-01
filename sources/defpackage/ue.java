package defpackage;
public final class ue implements Runnable {
    public final byte a;
    public final vhc b;
    public final long c;

    public ue(vhc vhcVar, long j, byte b) {
        this.a = b;
        this.b = vhcVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        vhc vhcVar = this.b;
        switch (b) {
            case 0:
                vhcVar.a(Long.valueOf(j));
                return;
            default:
                vhcVar.a(Long.valueOf(j));
                return;
        }
    }
}
