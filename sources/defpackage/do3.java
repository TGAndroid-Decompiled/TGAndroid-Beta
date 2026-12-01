package defpackage;
public final class do3 implements Runnable {
    public final byte a = 1;
    public final String b;
    public final phc c;

    public do3(phc phcVar, String str) {
        this.c = phcVar;
        this.b = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        phc phcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                phcVar.a(str);
                return;
            default:
                gl.d3(new c49(phcVar, g39.c(str, gl.M(240.0f), y54.M, 0.75f, null), (byte) 5));
                return;
        }
    }

    public do3(String str, phc phcVar) {
        this.b = str;
        this.c = phcVar;
    }
}
