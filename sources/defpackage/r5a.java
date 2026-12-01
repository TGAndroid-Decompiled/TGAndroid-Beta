package defpackage;
public final class r5a implements Runnable {
    public final byte a;
    public final bz b;

    public r5a(bz bzVar, byte b) {
        this.a = b;
        this.b = bzVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bz bzVar = this.b;
        switch (b) {
            case 0:
                gl.F3(((v4a) bzVar.g2).h);
                return;
            default:
                bzVar.requestFocus();
                return;
        }
    }
}
