package defpackage;
public final class jq3 implements Runnable {
    public final byte a = 0;
    public final String b;
    public final d8f c;

    public jq3(d8f d8fVar, String str) {
        this.c = d8fVar;
        this.b = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d8f d8fVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                d8fVar.a(str);
                return;
            default:
                nm.h3(new e89(d8fVar, g79.c(str, nm.M(240.0f), x74.M, 0.75f, null), (byte) 4));
                return;
        }
    }

    public jq3(String str, d8f d8fVar) {
        this.b = str;
        this.c = d8fVar;
    }
}
