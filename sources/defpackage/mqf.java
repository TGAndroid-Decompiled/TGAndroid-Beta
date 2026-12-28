package defpackage;
public final class mqf implements d8f {
    public final byte a;
    public final sqf b;

    public mqf(sqf sqfVar, byte b) {
        this.a = b;
        this.b = sqfVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        sqf sqfVar = this.b;
        switch (b) {
            case 0:
                sqfVar.p0((d8f) obj);
                return;
            case 1:
                String str = (String) obj;
                if (str != null) {
                    u41.b0(sqfVar).f0(str, false);
                    return;
                }
                n41 I = u41.b0(sqfVar).I(2131623990, ki6.M0(2131742632, null), ki6.M0(2131742630, null));
                I.j = 5000;
                I.j();
                sqfVar.a.j3.O(true);
                return;
            default:
                sqfVar.m0((Boolean) obj);
                return;
        }
    }
}
