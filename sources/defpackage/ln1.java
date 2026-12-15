package defpackage;
public final class ln1 implements Runnable {
    public final byte a;
    public final j3a b;

    public ln1(j3a j3aVar, byte b) {
        this.a = b;
        this.b = j3aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j3a j3aVar = this.b;
        switch (b) {
            case 0:
                if (!j3aVar.N) {
                    j3aVar.N = true;
                    j3aVar.a(new ln1(j3aVar, (byte) 2), false);
                    j3aVar.s.invalidate();
                    return;
                }
                return;
            case 1:
                j3aVar.dismiss();
                return;
            case 2:
                j3aVar.getClass();
                bm.f3(new ln1(j3aVar, (byte) 4));
                return;
            case 3:
                bm.f3(new ln1(j3aVar, (byte) 5));
                return;
            case 4:
                j3aVar.c();
                return;
            default:
                j3aVar.b();
                return;
        }
    }
}
