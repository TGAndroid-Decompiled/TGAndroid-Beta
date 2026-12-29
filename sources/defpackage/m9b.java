package defpackage;
public final class m9b implements Runnable {
    public final byte a;
    public final cab b;

    public m9b(cab cabVar, byte b) {
        this.a = b;
        this.b = cabVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cab cabVar = this.b;
        switch (b) {
            case 0:
                cabVar.M1 = true;
                cabVar.A0(null);
                nm.i3(new m9b(cabVar, (byte) 1), 240L);
                return;
            case 1:
                cabVar.dismiss();
                return;
            default:
                r9b r9bVar = cabVar.r1;
                r9bVar.J = false;
                r9bVar.invalidate();
                return;
        }
    }
}
