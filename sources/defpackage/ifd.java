package defpackage;
public final class ifd implements cxc {
    public final byte a;
    public final pfd b;

    public ifd(pfd pfdVar, byte b) {
        this.a = b;
        this.b = pfdVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        pfd pfdVar = this.b;
        switch (b) {
            case 0:
                pfdVar.o0((cxc) obj);
                return;
            case 1:
                String str = (String) obj;
                if (str != null) {
                    b61.b0(pfdVar).f0(str, false);
                    return;
                }
                u51 I = b61.b0(pfdVar).I(2131623990, uo6.M0(2131742632, null), uo6.M0(2131742630, null));
                I.j = 5000;
                I.j();
                pfdVar.a.j3.O(true);
                return;
            default:
                pfdVar.l0((Boolean) obj);
                return;
        }
    }
}
