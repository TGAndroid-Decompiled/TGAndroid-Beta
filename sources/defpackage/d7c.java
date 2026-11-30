package defpackage;
public final class d7c implements Runnable {
    public final byte a;
    public final ggc b;
    public final String c;

    public d7c(ggc ggcVar, String str, byte b) {
        this.a = b;
        this.b = ggcVar;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        ggc ggcVar = this.b;
        switch (b) {
            case 0:
                ggcVar.a(str, Boolean.FALSE);
                return;
            case 1:
                ggcVar.a(null, str);
                return;
            case 2:
                ggcVar.a(null, str);
                return;
            default:
                ggcVar.a(null, str);
                return;
        }
    }
}
