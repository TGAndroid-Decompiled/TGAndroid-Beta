package defpackage;
public final class fub implements Runnable {
    public final byte a;
    public final lvb b;

    public fub(lvb lvbVar, byte b) {
        this.a = b;
        this.b = lvbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lvb lvbVar = this.b;
        switch (b) {
            case 0:
                lvbVar.j0(false);
                lvbVar.i2 = null;
                return;
            default:
                lvbVar.T();
                return;
        }
    }
}
