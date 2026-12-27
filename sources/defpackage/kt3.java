package defpackage;
public final class kt3 implements Runnable {
    public final byte a = 1;
    public final String b;
    public final qhe c;

    public kt3(qhe qheVar, String str) {
        this.c = qheVar;
        this.b = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qhe qheVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                qheVar.a(str);
                return;
            default:
                an.h3(new wg9(qheVar, gg9.c(str, an.M(240.0f), nb4.M, 0.75f, null), (byte) 7));
                return;
        }
    }

    public kt3(String str, qhe qheVar) {
        this.b = str;
        this.c = qheVar;
    }
}
