package defpackage;
public final class lbc implements Runnable {
    public final byte a;
    public final qkc b;
    public final String c;

    public lbc(qkc qkcVar, String str, byte b) {
        this.a = b;
        this.b = qkcVar;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        qkc qkcVar = this.b;
        switch (b) {
            case 0:
                qkcVar.a(str, Boolean.FALSE);
                return;
            case 1:
                qkcVar.a(null, str);
                return;
            case 2:
                qkcVar.a(null, str);
                return;
            default:
                qkcVar.a(null, str);
                return;
        }
    }
}
