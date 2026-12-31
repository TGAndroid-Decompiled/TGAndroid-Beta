package defpackage;
public final class sj1 implements Runnable {
    public final byte a;
    public final jxb b;

    public sj1(jxb jxbVar, byte b) {
        this.a = b;
        this.b = jxbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jxb jxbVar = this.b;
        switch (b) {
            case 0:
                j41.c0(jxbVar);
                return;
            default:
                if (jxbVar != null) {
                    j41.c0(jxbVar);
                    return;
                }
                return;
        }
    }
}
