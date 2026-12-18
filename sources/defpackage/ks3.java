package defpackage;
public final class ks3 implements Runnable {
    public final byte a = 1;
    public final String b;
    public final yvc c;

    public ks3(yvc yvcVar, String str) {
        this.c = yvcVar;
        this.b = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yvc yvcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                yvcVar.a(str);
                return;
            default:
                cm.f3(new of9(yvcVar, se9.c(str, cm.M(240.0f), ma4.M, 0.75f, null), (byte) 3));
                return;
        }
    }

    public ks3(String str, yvc yvcVar) {
        this.b = str;
        this.c = yvcVar;
    }
}
