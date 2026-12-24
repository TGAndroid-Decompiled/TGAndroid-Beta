package defpackage;
public final class in1 implements Runnable {
    public final byte a;
    public final g5a b;

    public in1(g5a g5aVar, byte b) {
        this.a = b;
        this.b = g5aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g5a g5aVar = this.b;
        switch (b) {
            case 0:
                if (!g5aVar.N) {
                    g5aVar.N = true;
                    g5aVar.a(new in1(g5aVar, (byte) 2), false);
                    g5aVar.s.invalidate();
                    return;
                }
                return;
            case 1:
                g5aVar.dismiss();
                return;
            case 2:
                g5aVar.getClass();
                bm.g3(new in1(g5aVar, (byte) 4));
                return;
            case 3:
                bm.g3(new in1(g5aVar, (byte) 5));
                return;
            case 4:
                g5aVar.c();
                return;
            default:
                g5aVar.b();
                return;
        }
    }
}
