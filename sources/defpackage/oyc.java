package defpackage;

import org.telegram.tgnet.TLRPC;
public final class oyc implements ngc {
    public final byte a;
    public final syc b;

    public oyc(syc sycVar, byte b) {
        this.a = b;
        this.b = sycVar;
    }

    @Override
    public final void a(Object obj) {
        l7 l7Var;
        byte b = this.a;
        syc sycVar = this.b;
        switch (b) {
            case 0:
                sycVar.e0((String) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!sycVar.isFinished && (l7Var = sycVar.O) != null) {
                    if (user == null) {
                        hl.d3(new pyc(sycVar, (byte) 1));
                        return;
                    }
                    hl.u1(l7Var);
                    sycVar.l0(null, user);
                    return;
                }
                return;
        }
    }
}
