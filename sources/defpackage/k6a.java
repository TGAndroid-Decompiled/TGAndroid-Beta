package defpackage;
public final class k6a implements Runnable {
    public final byte a;
    public final oz b;

    public k6a(oz ozVar, byte b) {
        this.a = b;
        this.b = ozVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oz ozVar = this.b;
        switch (b) {
            case 0:
                ol.F3(((o5a) ozVar.g2).h);
                return;
            default:
                ozVar.requestFocus();
                return;
        }
    }
}
