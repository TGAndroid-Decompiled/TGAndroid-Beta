package defpackage;
public final class lvf implements ubf {
    public final byte a;
    public final pvf b;

    public lvf(pvf pvfVar, byte b) {
        this.a = b;
        this.b = pvfVar;
    }

    @Override
    public final void a(Object obj) {
        l7 l7Var;
        byte b = this.a;
        pvf pvfVar = this.b;
        switch (b) {
            case 0:
                pvfVar.n0((String) obj);
                return;
            default:
                k2d k2dVar = (k2d) obj;
                if (!pvfVar.isFinished && (l7Var = pvfVar.R) != null) {
                    if (k2dVar == null) {
                        nm.h3(new mvf(pvfVar, (byte) 1));
                        return;
                    }
                    nm.x1(l7Var);
                    pvfVar.u0(k2dVar, null);
                    return;
                }
                return;
        }
    }
}
