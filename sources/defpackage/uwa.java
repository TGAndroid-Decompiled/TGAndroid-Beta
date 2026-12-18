package defpackage;
public final class uwa implements Runnable {
    public final byte a;
    public final m0b b;
    public final int c;

    public uwa(m0b m0bVar, int i, byte b) {
        this.a = b;
        this.b = m0bVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        m0b m0bVar = this.b;
        switch (b) {
            case 0:
                m0bVar.Z0(i, m0bVar.a1, m0bVar.i1);
                return;
            case 1:
                m0bVar.s1(i, false);
                return;
            case 2:
                m0bVar.t1(i);
                return;
            case 3:
                m0bVar.a1(i, m0bVar.a1, m0bVar.i1);
                return;
            default:
                m0bVar.t1(i);
                return;
        }
    }
}
