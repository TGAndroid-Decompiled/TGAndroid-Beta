package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class nj4 extends toe {
    public final sj4 a;

    public nj4(sj4 sj4Var) {
        this.a = sj4Var;
    }

    @Override
    public final boolean b(int i, int i2) {
        sj4 sj4Var = this.a;
        qj4 qj4Var = (qj4) sj4Var.g3.get(i);
        qj4 qj4Var2 = (qj4) sj4Var.f3.get(i2);
        if (qj4Var.b(qj4Var2)) {
            byte b = qj4Var.d;
            if (b == 4) {
                TLObject tLObject = qj4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    TLObject tLObject2 = qj4Var2.f;
                    if (tLObject2 instanceof TLRPC.User) {
                        if (((TLRPC.User) tLObject).id == ((TLRPC.User) tLObject2).id) {
                            return true;
                        }
                        return false;
                    }
                }
                if (tLObject instanceof TLRPC.Chat) {
                    TLObject tLObject3 = qj4Var2.f;
                    if ((tLObject3 instanceof TLRPC.Chat) && ((TLRPC.Chat) tLObject).id == ((TLRPC.Chat) tLObject3).id) {
                        return true;
                    }
                    return false;
                }
                return false;
            } else if (b == 6) {
                return qj4Var.c.equals(qj4Var2.c);
            } else {
                if (b == 7) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    @Override
    public final int c() {
        return this.a.f3.size();
    }

    @Override
    public final int d() {
        return this.a.g3.size();
    }
}
