package defpackage;
public final class ln1 implements Runnable {
    public final byte a;
    public final m3a b;

    public ln1(m3a m3aVar, byte b) {
        this.a = b;
        this.b = m3aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m3a m3aVar = this.b;
        switch (b) {
            case 0:
                if (!m3aVar.N) {
                    m3aVar.N = true;
                    m3aVar.a(new ln1(m3aVar, (byte) 2), false);
                    m3aVar.s.invalidate();
                    return;
                }
                return;
            case 1:
                m3aVar.dismiss();
                return;
            case 2:
                m3aVar.getClass();
                bm.f3(new ln1(m3aVar, (byte) 4));
                return;
            case 3:
                bm.f3(new ln1(m3aVar, (byte) 5));
                return;
            case 4:
                m3aVar.c();
                return;
            default:
                m3aVar.b();
                return;
        }
    }
}
