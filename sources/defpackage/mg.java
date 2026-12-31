package defpackage;
public final class mg implements Runnable {
    public final byte a;
    public final yjf b;
    public final long c;

    public mg(yjf yjfVar, long j, byte b) {
        this.a = b;
        this.b = yjfVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        yjf yjfVar = this.b;
        switch (b) {
            case 0:
                yjfVar.a(Long.valueOf(j));
                return;
            default:
                yjfVar.a(Long.valueOf(j));
                return;
        }
    }
}
