package defpackage;
public final class d9c implements Runnable {
    public final byte a;
    public final jic b;
    public final String c;

    public d9c(jic jicVar, String str, byte b) {
        this.a = b;
        this.b = jicVar;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        jic jicVar = this.b;
        switch (b) {
            case 0:
                jicVar.a(str, Boolean.FALSE);
                return;
            case 1:
                jicVar.a(null, str);
                return;
            case 2:
                jicVar.a(null, str);
                return;
            default:
                jicVar.a(null, str);
                return;
        }
    }
}
