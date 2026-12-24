package defpackage;
public final class egc implements Runnable {
    public final byte a;
    public final vpc b;
    public final String c;

    public egc(vpc vpcVar, String str, byte b) {
        this.a = b;
        this.b = vpcVar;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        vpc vpcVar = this.b;
        switch (b) {
            case 0:
                vpcVar.a(str, Boolean.FALSE);
                return;
            case 1:
                vpcVar.a(null, str);
                return;
            case 2:
                vpcVar.a(null, str);
                return;
            default:
                vpcVar.a(null, str);
                return;
        }
    }
}
