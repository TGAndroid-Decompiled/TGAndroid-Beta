package defpackage;
public final class fsc implements Runnable {
    public final byte a;
    public final ksc b;
    public final int c;

    public fsc(ksc kscVar, int i, byte b) {
        this.a = b;
        this.b = kscVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ksc kscVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new fsc(kscVar, i, (byte) 2));
                return;
            case 1:
                gl.d3(new fsc(kscVar, i, (byte) 3));
                return;
            case 2:
                kscVar.c(i);
                return;
            default:
                kscVar.a(i);
                return;
        }
    }
}
