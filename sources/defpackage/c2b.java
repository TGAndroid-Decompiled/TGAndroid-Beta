package defpackage;
public final class c2b implements Runnable {
    public final byte a;
    public final s2b b;

    public c2b(s2b s2bVar, byte b) {
        this.a = b;
        this.b = s2bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s2b s2bVar = this.b;
        switch (b) {
            case 0:
                s2bVar.N1 = true;
                s2bVar.F0(null);
                gl.e3(new c2b(s2bVar, (byte) 1), 240L);
                return;
            case 1:
                s2bVar.dismiss();
                return;
            default:
                h2b h2bVar = s2bVar.s1;
                h2bVar.G = false;
                h2bVar.invalidate();
                return;
        }
    }
}
