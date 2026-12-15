package defpackage;
public final class edc implements Runnable {
    public final byte a;
    public final jmc b;
    public final String c;

    public edc(jmc jmcVar, String str, byte b) {
        this.a = b;
        this.b = jmcVar;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        jmc jmcVar = this.b;
        switch (b) {
            case 0:
                jmcVar.a(str, Boolean.FALSE);
                return;
            case 1:
                jmcVar.a(null, str);
                return;
            case 2:
                jmcVar.a(null, str);
                return;
            default:
                jmcVar.a(null, str);
                return;
        }
    }
}
