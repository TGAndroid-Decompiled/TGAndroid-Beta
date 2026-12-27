package defpackage;
public final class o7e implements Runnable {
    public final byte a;
    public final jhe b;
    public final String c;

    public o7e(jhe jheVar, String str, byte b) {
        this.a = b;
        this.b = jheVar;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        jhe jheVar = this.b;
        switch (b) {
            case 0:
                jheVar.a(str, Boolean.FALSE);
                return;
            case 1:
                jheVar.a(null, str);
                return;
            case 2:
                jheVar.a(null, str);
                return;
            default:
                jheVar.a(null, str);
                return;
        }
    }
}
