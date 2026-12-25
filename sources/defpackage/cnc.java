package defpackage;
public final class cnc implements Runnable {
    public final byte a;
    public final vwc b;
    public final String c;

    public cnc(vwc vwcVar, String str, byte b) {
        this.a = b;
        this.b = vwcVar;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        vwc vwcVar = this.b;
        switch (b) {
            case 0:
                vwcVar.a(str, Boolean.FALSE);
                return;
            case 1:
                vwcVar.a(null, str);
                return;
            case 2:
                vwcVar.a(null, str);
                return;
            default:
                vwcVar.a(null, str);
                return;
        }
    }
}
