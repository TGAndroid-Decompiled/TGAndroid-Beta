package defpackage;
public final class c9c implements Runnable {
    public final byte a;
    public final iic b;
    public final String c;

    public c9c(iic iicVar, String str, byte b) {
        this.a = b;
        this.b = iicVar;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        iic iicVar = this.b;
        switch (b) {
            case 0:
                iicVar.a(str, Boolean.FALSE);
                return;
            case 1:
                iicVar.a(null, str);
                return;
            case 2:
                iicVar.a(null, str);
                return;
            default:
                iicVar.a(null, str);
                return;
        }
    }
}
