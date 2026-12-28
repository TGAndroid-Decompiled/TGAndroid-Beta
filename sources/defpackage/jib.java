package defpackage;
public final class jib implements Runnable {
    public final byte a;
    public final xjb b;
    public final boolean c;

    public jib(xjb xjbVar, boolean z, byte b) {
        this.a = b;
        this.b = xjbVar;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        xjb xjbVar = this.b;
        switch (b) {
            case 0:
                xjbVar.V = null;
                xjbVar.e = false;
                xjbVar.p(z);
                return;
            case 1:
                xjbVar.d(z);
                return;
            default:
                if (!z) {
                    xjbVar.N0.b(false, false);
                    return;
                }
                return;
        }
    }
}
