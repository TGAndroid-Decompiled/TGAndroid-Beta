package defpackage;
public final class led implements Runnable {
    public final byte a;
    public final oed b;

    public led(oed oedVar, byte b) {
        this.a = b;
        this.b = oedVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oed oedVar = this.b;
        switch (b) {
            case 0:
                oedVar.performClick();
                return;
            default:
                oedVar.h.invalidate();
                oedVar.n.invalidate();
                oedVar.e.invalidate();
                return;
        }
    }
}
