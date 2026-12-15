package defpackage;
public final class ln1 implements Runnable {
    public final byte a;
    public final k3a b;

    public ln1(k3a k3aVar, byte b) {
        this.a = b;
        this.b = k3aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k3a k3aVar = this.b;
        switch (b) {
            case 0:
                if (!k3aVar.N) {
                    k3aVar.N = true;
                    k3aVar.a(new ln1(k3aVar, (byte) 2), false);
                    k3aVar.s.invalidate();
                    return;
                }
                return;
            case 1:
                k3aVar.dismiss();
                return;
            case 2:
                k3aVar.getClass();
                bm.f3(new ln1(k3aVar, (byte) 4));
                return;
            case 3:
                bm.f3(new ln1(k3aVar, (byte) 5));
                return;
            case 4:
                k3aVar.c();
                return;
            default:
                k3aVar.b();
                return;
        }
    }
}
