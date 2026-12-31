package defpackage;
public final class daf implements Runnable {
    public final byte a;
    public final rjf b;
    public final String c;

    public daf(rjf rjfVar, String str, byte b) {
        this.a = b;
        this.b = rjfVar;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        rjf rjfVar = this.b;
        switch (b) {
            case 0:
                rjfVar.a(str, Boolean.FALSE);
                return;
            case 1:
                rjfVar.a(null, str);
                return;
            case 2:
                rjfVar.a(null, str);
                return;
            default:
                rjfVar.a(null, str);
                return;
        }
    }
}
