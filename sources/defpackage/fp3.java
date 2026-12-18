package defpackage;
public final class fp3 implements Runnable {
    public final byte a;
    public final mp3 b;

    public fp3(mp3 mp3Var, byte b) {
        this.a = b;
        this.b = mp3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mp3 mp3Var = this.b;
        switch (b) {
            case 0:
                for (ap3 ap3Var : mp3Var.V.i0) {
                    ((ug6) ap3Var.a.getLayoutManager()).u = false;
                }
                return;
            default:
                mp3Var.K();
                return;
        }
    }
}
