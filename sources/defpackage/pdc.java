package defpackage;
public final class pdc implements Runnable {
    public final byte a;
    public final vmc b;
    public final String c;

    public pdc(vmc vmcVar, String str, byte b) {
        this.a = b;
        this.b = vmcVar;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        vmc vmcVar = this.b;
        switch (b) {
            case 0:
                vmcVar.a(str, Boolean.FALSE);
                return;
            case 1:
                vmcVar.a(null, str);
                return;
            case 2:
                vmcVar.a(null, str);
                return;
            default:
                vmcVar.a(null, str);
                return;
        }
    }
}
