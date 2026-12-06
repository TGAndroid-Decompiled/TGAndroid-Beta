package defpackage;
public final class fp3 implements Runnable {
    public final byte a = 1;
    public final String b;
    public final mkc c;

    public fp3(mkc mkcVar, String str) {
        this.c = mkcVar;
        this.b = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mkc mkcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                mkcVar.a(str);
                return;
            default:
                ul.e3(new zy8(mkcVar, u59.c(str, ul.M(240.0f), x64.M, 0.75f, null), (byte) 16));
                return;
        }
    }

    public fp3(String str, mkc mkcVar) {
        this.b = str;
        this.c = mkcVar;
    }
}
