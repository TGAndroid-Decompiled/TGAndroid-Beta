package defpackage;
public final class ue implements Runnable {
    public final byte a;
    public final shc b;
    public final long c;

    public ue(shc shcVar, long j, byte b) {
        this.a = b;
        this.b = shcVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        shc shcVar = this.b;
        switch (b) {
            case 0:
                shcVar.a(Long.valueOf(j));
                return;
            default:
                shcVar.a(Long.valueOf(j));
                return;
        }
    }
}
