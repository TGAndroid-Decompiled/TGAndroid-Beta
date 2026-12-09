package defpackage;
public final class rbc implements Runnable {
    public final byte a;
    public final zkc b;
    public final String c;

    public rbc(zkc zkcVar, String str, byte b) {
        this.a = b;
        this.b = zkcVar;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        zkc zkcVar = this.b;
        switch (b) {
            case 0:
                zkcVar.a(str, Boolean.FALSE);
                return;
            case 1:
                zkcVar.a(null, str);
                return;
            case 2:
                zkcVar.a(null, str);
                return;
            default:
                zkcVar.a(null, str);
                return;
        }
    }
}
