package defpackage;
public final class jxa implements yvc {
    public final byte a;
    public final m0b b;

    public jxa(m0b m0bVar, byte b) {
        this.a = b;
        this.b = m0bVar;
    }

    @Override
    public final void a(Object obj) {
        gka gkaVar;
        byte b = this.a;
        m0b m0bVar = this.b;
        pnb pnbVar = (pnb) obj;
        switch (b) {
            case 0:
                m0bVar.getClass();
                gkaVar = new gka(m0bVar, pnbVar, (byte) 13);
                break;
            default:
                int[] iArr = m0b.h2;
                gkaVar = new gka(m0bVar, pnbVar, (byte) 13);
                break;
        }
        cm.g3(gkaVar, 100L);
    }
}
