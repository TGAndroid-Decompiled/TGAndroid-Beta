package defpackage;
public final class in3 implements Runnable {
    public final byte a = 0;
    public final String b;
    public final gfc c;

    public in3(gfc gfcVar, String str) {
        this.c = gfcVar;
        this.b = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gfc gfcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                gfcVar.a(str);
                return;
            default:
                gl.d3(new v19(gfcVar, z09.c(str, gl.M(240.0f), a54.M, 0.75f, null), (byte) 4));
                return;
        }
    }

    public in3(String str, gfc gfcVar) {
        this.b = str;
        this.c = gfcVar;
    }
}
