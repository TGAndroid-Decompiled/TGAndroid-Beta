package defpackage;
public final class do3 implements Runnable {
    public final byte a = 1;
    public final String b;
    public final vhc c;

    public do3(vhc vhcVar, String str) {
        this.c = vhcVar;
        this.b = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vhc vhcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                vhcVar.a(str);
                return;
            default:
                gl.d3(new b49(vhcVar, k39.c(str, gl.M(240.0f), y54.M, 0.75f, null), (byte) 6));
                return;
        }
    }

    public do3(String str, vhc vhcVar) {
        this.b = str;
        this.c = vhcVar;
    }
}
