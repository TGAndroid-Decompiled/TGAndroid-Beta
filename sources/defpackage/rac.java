package defpackage;
public final class rac implements Runnable {
    public final byte a;
    public final yjc b;
    public final String c;

    public rac(yjc yjcVar, String str, byte b) {
        this.a = b;
        this.b = yjcVar;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        yjc yjcVar = this.b;
        switch (b) {
            case 0:
                yjcVar.a(str, Boolean.FALSE);
                return;
            case 1:
                yjcVar.a(null, str);
                return;
            case 2:
                yjcVar.a(null, str);
                return;
            default:
                yjcVar.a(null, str);
                return;
        }
    }
}
