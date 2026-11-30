package defpackage;
public final class itc implements Runnable {
    public final byte a;
    public final jtc b;

    public itc(jtc jtcVar, byte b) {
        this.a = b;
        this.b = jtcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jtc jtcVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new itc(jtcVar, (byte) 1));
                return;
            default:
                jtcVar.a();
                return;
        }
    }
}
