package defpackage;
public final class df implements Runnable {
    public final byte a;
    public final fkc b;
    public final long c;

    public df(fkc fkcVar, long j, byte b) {
        this.a = b;
        this.b = fkcVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        fkc fkcVar = this.b;
        switch (b) {
            case 0:
                fkcVar.a(Long.valueOf(j));
                return;
            default:
                fkcVar.a(Long.valueOf(j));
                return;
        }
    }
}
