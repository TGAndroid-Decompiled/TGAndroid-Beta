package defpackage;
public final class f85 implements Runnable {
    public final byte a;
    public final vmc b;
    public final Exception c;

    public f85(vmc vmcVar, Exception exc, byte b) {
        this.a = b;
        this.b = vmcVar;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = "NULL_ERROR";
        Exception exc = this.c;
        vmc vmcVar = this.b;
        switch (b) {
            case 0:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                vmcVar.a(null, str);
                return;
            case 1:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                vmcVar.a(null, str);
                return;
            case 2:
                vmcVar.a(null, exc.getMessage());
                return;
            default:
                vmcVar.a(null, exc.getMessage());
                return;
        }
    }
}
