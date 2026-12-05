package defpackage;
public final class syc implements Runnable {
    public final byte a;
    public final wyc b;

    public syc(wyc wycVar, byte b) {
        this.a = b;
        this.b = wycVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wyc wycVar = this.b;
        switch (b) {
            case 0:
                wycVar.performClick();
                return;
            default:
                wycVar.h.invalidate();
                wycVar.n.invalidate();
                wycVar.e.invalidate();
                return;
        }
    }
}
