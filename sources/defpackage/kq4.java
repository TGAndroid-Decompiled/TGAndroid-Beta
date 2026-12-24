package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class kq4 extends k7f {
    public final pq4 a;

    public kq4(pq4 pq4Var) {
        this.a = pq4Var;
    }

    @Override
    public final boolean b(int i, int i2) {
        pq4 pq4Var = this.a;
        nq4 nq4Var = (nq4) pq4Var.j3.get(i);
        nq4 nq4Var2 = (nq4) pq4Var.i3.get(i2);
        if (nq4Var.b(nq4Var2)) {
            byte b = nq4Var.d;
            if (b == 4) {
                TLObject tLObject = nq4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    TLObject tLObject2 = nq4Var2.f;
                    if (tLObject2 instanceof TLRPC.User) {
                        if (((TLRPC.User) tLObject).id == ((TLRPC.User) tLObject2).id) {
                            return true;
                        }
                        return false;
                    }
                }
                if (tLObject instanceof TLRPC.Chat) {
                    TLObject tLObject3 = nq4Var2.f;
                    if ((tLObject3 instanceof TLRPC.Chat) && ((TLRPC.Chat) tLObject).id == ((TLRPC.Chat) tLObject3).id) {
                        return true;
                    }
                    return false;
                }
                return false;
            } else if (b == 6) {
                return nq4Var.c.equals(nq4Var2.c);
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
        return this.a.i3.size();
    }

    @Override
    public final int d() {
        return this.a.j3.size();
    }
}
