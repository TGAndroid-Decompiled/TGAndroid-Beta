package defpackage;
public final class lke implements d8f {
    public final byte a;
    public final ple b;

    public lke(ple pleVar, byte b) {
        this.a = b;
        this.b = pleVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ple pleVar = this.b;
        switch (b) {
            case 0:
                pleVar.s1 = ((Float) obj).floatValue();
                pleVar.C0.invalidate();
                pleVar.f1();
                return;
            case 1:
                pleVar.a2 = (ahd) obj;
                pleVar.Z1 = true;
                pleVar.u1(true);
                pleVar.Y1 = false;
                return;
            default:
                pleVar.g1((ji1) obj);
                return;
        }
    }
}
