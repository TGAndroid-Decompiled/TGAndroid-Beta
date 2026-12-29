package defpackage;
public final class t1f implements Runnable {
    public final byte a;
    public final nbf b;
    public final String c;

    public t1f(nbf nbfVar, String str, byte b) {
        this.a = b;
        this.b = nbfVar;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        nbf nbfVar = this.b;
        switch (b) {
            case 0:
                nbfVar.a(str, Boolean.FALSE);
                return;
            case 1:
                nbfVar.a(null, str);
                return;
            case 2:
                nbfVar.a(null, str);
                return;
            default:
                nbfVar.a(null, str);
                return;
        }
    }
}
