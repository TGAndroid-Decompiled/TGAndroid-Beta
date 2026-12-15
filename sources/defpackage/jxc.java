package defpackage;
public final class jxc implements Runnable {
    public final byte a;
    public final oxc b;
    public final int c;

    public jxc(oxc oxcVar, int i, byte b) {
        this.a = b;
        this.b = oxcVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        oxc oxcVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new jxc(oxcVar, i, (byte) 2));
                return;
            case 1:
                bm.f3(new jxc(oxcVar, i, (byte) 3));
                return;
            case 2:
                oxcVar.c(i);
                return;
            default:
                oxcVar.a(i);
                return;
        }
    }
}
