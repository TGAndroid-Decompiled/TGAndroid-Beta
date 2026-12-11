package defpackage;
public final class kzc implements Runnable {
    public final byte a;
    public final nzc b;

    public kzc(nzc nzcVar, byte b) {
        this.a = b;
        this.b = nzcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nzc nzcVar = this.b;
        switch (b) {
            case 0:
                nzcVar.performClick();
                return;
            default:
                nzcVar.h.invalidate();
                nzcVar.n.invalidate();
                nzcVar.e.invalidate();
                return;
        }
    }
}
