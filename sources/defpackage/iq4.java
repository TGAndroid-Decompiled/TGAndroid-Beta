package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class iq4 extends f6f {
    public final nq4 a;

    public iq4(nq4 nq4Var) {
        this.a = nq4Var;
    }

    @Override
    public final boolean b(int i, int i2) {
        nq4 nq4Var = this.a;
        lq4 lq4Var = (lq4) nq4Var.j3.get(i);
        lq4 lq4Var2 = (lq4) nq4Var.i3.get(i2);
        if (lq4Var.b(lq4Var2)) {
            byte b = lq4Var.d;
            if (b == 4) {
                TLObject tLObject = lq4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    TLObject tLObject2 = lq4Var2.f;
                    if (tLObject2 instanceof TLRPC.User) {
                        if (((TLRPC.User) tLObject).id == ((TLRPC.User) tLObject2).id) {
                            return true;
                        }
                        return false;
                    }
                }
                if (tLObject instanceof TLRPC.Chat) {
                    TLObject tLObject3 = lq4Var2.f;
                    if ((tLObject3 instanceof TLRPC.Chat) && ((TLRPC.Chat) tLObject).id == ((TLRPC.Chat) tLObject3).id) {
                        return true;
                    }
                    return false;
                }
                return false;
            } else if (b == 6) {
                return lq4Var.c.equals(lq4Var2.c);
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
