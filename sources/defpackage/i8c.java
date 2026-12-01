package defpackage;
public final class i8c implements Runnable {
    public final byte a;
    public final lhc b;
    public final String c;

    public i8c(lhc lhcVar, String str, byte b) {
        this.a = b;
        this.b = lhcVar;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        lhc lhcVar = this.b;
        switch (b) {
            case 0:
                lhcVar.a(str, Boolean.FALSE);
                return;
            case 1:
                lhcVar.a(null, str);
                return;
            case 2:
                lhcVar.a(null, str);
                return;
            default:
                lhcVar.a(null, str);
                return;
        }
    }
}
