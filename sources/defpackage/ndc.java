package defpackage;
public final class ndc implements Runnable {
    public final byte a;
    public final smc b;
    public final String c;

    public ndc(smc smcVar, String str, byte b) {
        this.a = b;
        this.b = smcVar;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        smc smcVar = this.b;
        switch (b) {
            case 0:
                smcVar.a(str, Boolean.FALSE);
                return;
            case 1:
                smcVar.a(null, str);
                return;
            case 2:
                smcVar.a(null, str);
                return;
            default:
                smcVar.a(null, str);
                return;
        }
    }
}
