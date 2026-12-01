package defpackage;
public final class k8c implements Runnable {
    public final byte a;
    public final ohc b;
    public final String c;

    public k8c(ohc ohcVar, String str, byte b) {
        this.a = b;
        this.b = ohcVar;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        ohc ohcVar = this.b;
        switch (b) {
            case 0:
                ohcVar.a(str, Boolean.FALSE);
                return;
            case 1:
                ohcVar.a(null, str);
                return;
            case 2:
                ohcVar.a(null, str);
                return;
            default:
                ohcVar.a(null, str);
                return;
        }
    }
}
