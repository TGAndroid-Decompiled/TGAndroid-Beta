package defpackage;
public final class kwe implements yjf {
    public final byte a;
    public final kxe b;

    public kwe(kxe kxeVar, byte b) {
        this.a = b;
        this.b = kxeVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        kxe kxeVar = this.b;
        switch (b) {
            case 0:
                kxeVar.s1 = ((Float) obj).floatValue();
                kxeVar.C0.invalidate();
                kxeVar.f1();
                return;
            case 1:
                kxeVar.a2 = (osd) obj;
                kxeVar.Z1 = true;
                kxeVar.v1(true);
                kxeVar.Y1 = false;
                return;
            default:
                kxeVar.g1((vh1) obj);
                return;
        }
    }
}
