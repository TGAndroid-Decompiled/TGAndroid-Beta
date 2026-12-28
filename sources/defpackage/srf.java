package defpackage;
public final class srf implements d8f {
    public final byte a;
    public final wrf b;

    public srf(wrf wrfVar, byte b) {
        this.a = b;
        this.b = wrfVar;
    }

    @Override
    public final void a(Object obj) {
        l7 l7Var;
        byte b = this.a;
        wrf wrfVar = this.b;
        switch (b) {
            case 0:
                wrfVar.n0((String) obj);
                return;
            default:
                qzc qzcVar = (qzc) obj;
                if (!wrfVar.isFinished && (l7Var = wrfVar.R) != null) {
                    if (qzcVar == null) {
                        nm.h3(new trf(wrfVar, (byte) 1));
                        return;
                    }
                    nm.x1(l7Var);
                    wrfVar.u0(qzcVar, null);
                    return;
                }
                return;
        }
    }
}
