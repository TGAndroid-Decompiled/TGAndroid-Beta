package defpackage;
public final class ava implements Runnable {
    public final byte a;
    public final wva b;

    public ava(wva wvaVar, byte b) {
        this.a = b;
        this.b = wvaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wva wvaVar = this.b;
        switch (b) {
            case 0:
                wvaVar.setVisibility(8);
                return;
            default:
                wvaVar.setVisibility(8);
                return;
        }
    }
}
