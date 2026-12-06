package defpackage;
public final class kf implements Runnable {
    public final byte a;
    public final mkc b;
    public final long c;

    public kf(mkc mkcVar, long j, byte b) {
        this.a = b;
        this.b = mkcVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        mkc mkcVar = this.b;
        switch (b) {
            case 0:
                mkcVar.a(Long.valueOf(j));
                return;
            default:
                mkcVar.a(Long.valueOf(j));
                return;
        }
    }
}
