package defpackage;
public final class n85 implements Runnable {
    public final byte a;
    public final vpc b;
    public final Exception c;

    public n85(vpc vpcVar, Exception exc, byte b) {
        this.a = b;
        this.b = vpcVar;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = "NULL_ERROR";
        Exception exc = this.c;
        vpc vpcVar = this.b;
        switch (b) {
            case 0:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                vpcVar.a(null, str);
                return;
            case 1:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                vpcVar.a(null, str);
                return;
            case 2:
                vpcVar.a(null, exc.getMessage());
                return;
            default:
                vpcVar.a(null, exc.getMessage());
                return;
        }
    }
}
