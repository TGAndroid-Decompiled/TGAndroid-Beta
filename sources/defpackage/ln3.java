package defpackage;
public final class ln3 implements Runnable {
    public final byte a = 1;
    public final String b;
    public final ngc c;

    public ln3(ngc ngcVar, String str) {
        this.c = ngcVar;
        this.b = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ngc ngcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                ngcVar.a(str);
                return;
            default:
                hl.d3(new c39(ngcVar, g29.c(str, hl.M(240.0f), d54.M, 0.75f, null), (byte) 5));
                return;
        }
    }

    public ln3(String str, ngc ngcVar) {
        this.b = str;
        this.c = ngcVar;
    }
}
