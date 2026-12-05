package defpackage;
public final class t7a implements Runnable {
    public final byte a;
    public final pz b;

    public t7a(pz pzVar, byte b) {
        this.a = b;
        this.b = pzVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pz pzVar = this.b;
        switch (b) {
            case 0:
                pl.G3(((x6a) pzVar.g2).h);
                return;
            default:
                pzVar.requestFocus();
                return;
        }
    }
}
