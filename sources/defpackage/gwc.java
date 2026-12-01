package defpackage;
public final class gwc implements Runnable {
    public final byte a;
    public final jwc b;

    public gwc(jwc jwcVar, byte b) {
        this.a = b;
        this.b = jwcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jwc jwcVar = this.b;
        switch (b) {
            case 0:
                jwcVar.performClick();
                return;
            default:
                jwcVar.h.invalidate();
                jwcVar.n.invalidate();
                jwcVar.e.invalidate();
                return;
        }
    }
}
