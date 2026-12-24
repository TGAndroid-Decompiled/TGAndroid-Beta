package defpackage;
public final class ced implements Runnable {
    public final byte a;
    public final ded b;

    public ced(ded dedVar, byte b) {
        this.a = b;
        this.b = dedVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ded dedVar = this.b;
        switch (b) {
            case 0:
                cn.g3(new ced(dedVar, (byte) 1));
                return;
            default:
                dedVar.a();
                return;
        }
    }
}
