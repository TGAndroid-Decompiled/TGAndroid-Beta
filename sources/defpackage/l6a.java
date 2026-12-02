package defpackage;
public final class l6a implements Runnable {
    public final byte a;
    public final oz b;

    public l6a(oz ozVar, byte b) {
        this.a = b;
        this.b = ozVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oz ozVar = this.b;
        switch (b) {
            case 0:
                ol.F3(((p5a) ozVar.g2).h);
                return;
            default:
                ozVar.requestFocus();
                return;
        }
    }
}
