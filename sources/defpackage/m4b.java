package defpackage;
public final class m4b implements Runnable {
    public final byte a;
    public final c5b b;

    public m4b(c5b c5bVar, byte b) {
        this.a = b;
        this.b = c5bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c5b c5bVar = this.b;
        switch (b) {
            case 0:
                c5bVar.J1 = true;
                c5bVar.z0(null);
                gl.e3(new m4b(c5bVar, (byte) 1), 240L);
                return;
            case 1:
                c5bVar.dismiss();
                return;
            default:
                r4b r4bVar = c5bVar.o1;
                r4bVar.G = false;
                r4bVar.invalidate();
                return;
        }
    }
}
