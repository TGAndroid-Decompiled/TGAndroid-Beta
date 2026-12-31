package defpackage;
public final class nja implements yjf {
    public final byte a;
    public final tla b;

    public nja(tla tlaVar, byte b) {
        this.a = b;
        this.b = tlaVar;
    }

    @Override
    public final void a(Object obj) {
        s2a s2aVar;
        byte b = this.a;
        tla tlaVar = this.b;
        m8b m8bVar = (m8b) obj;
        switch (b) {
            case 0:
                tlaVar.getClass();
                s2aVar = new s2a(tlaVar, m8bVar, (byte) 17);
                break;
            default:
                int[] iArr = tla.i2;
                s2aVar = new s2a(tlaVar, m8bVar, (byte) 17);
                break;
        }
        pm.i3(s2aVar, 100L);
    }
}
