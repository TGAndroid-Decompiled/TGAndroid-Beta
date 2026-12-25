package defpackage;
public final class pt3 implements Runnable {
    public final byte a = 0;
    public final String b;
    public final cxc c;

    public pt3(cxc cxcVar, String str) {
        this.c = cxcVar;
        this.b = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cxc cxcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                cxcVar.a(str);
                return;
            default:
                cn.g3(new jg9(cxcVar, lf9.c(str, cn.M(240.0f), rb4.M, 0.75f, null), (byte) 4));
                return;
        }
    }

    public pt3(String str, cxc cxcVar) {
        this.b = str;
        this.c = cxcVar;
    }
}
