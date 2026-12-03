package defpackage;
public final class cf implements Runnable {
    public final byte a;
    public final pic b;
    public final long c;

    public cf(pic picVar, long j, byte b) {
        this.a = b;
        this.b = picVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        pic picVar = this.b;
        switch (b) {
            case 0:
                picVar.a(Long.valueOf(j));
                return;
            default:
                picVar.a(Long.valueOf(j));
                return;
        }
    }
}
