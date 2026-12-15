package defpackage;
public final class ln1 implements Runnable {
    public final byte a;
    public final g3a b;

    public ln1(g3a g3aVar, byte b) {
        this.a = b;
        this.b = g3aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g3a g3aVar = this.b;
        switch (b) {
            case 0:
                if (!g3aVar.N) {
                    g3aVar.N = true;
                    g3aVar.a(new ln1(g3aVar, (byte) 2), false);
                    g3aVar.s.invalidate();
                    return;
                }
                return;
            case 1:
                g3aVar.dismiss();
                return;
            case 2:
                g3aVar.getClass();
                bm.f3(new ln1(g3aVar, (byte) 4));
                return;
            case 3:
                bm.f3(new ln1(g3aVar, (byte) 5));
                return;
            case 4:
                g3aVar.c();
                return;
            default:
                g3aVar.b();
                return;
        }
    }
}
