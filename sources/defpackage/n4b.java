package defpackage;
public final class n4b implements Runnable {
    public final byte a;
    public final d5b b;

    public n4b(d5b d5bVar, byte b) {
        this.a = b;
        this.b = d5bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d5b d5bVar = this.b;
        switch (b) {
            case 0:
                d5bVar.J1 = true;
                d5bVar.z0(null);
                gl.e3(new n4b(d5bVar, (byte) 1), 240L);
                return;
            case 1:
                d5bVar.dismiss();
                return;
            default:
                s4b s4bVar = d5bVar.o1;
                s4bVar.G = false;
                s4bVar.invalidate();
                return;
        }
    }
}
