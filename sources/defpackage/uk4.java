package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class uk4 extends mre {
    public final zk4 a;

    public uk4(zk4 zk4Var) {
        this.a = zk4Var;
    }

    @Override
    public final boolean b(int i, int i2) {
        zk4 zk4Var = this.a;
        xk4 xk4Var = (xk4) zk4Var.h3.get(i);
        xk4 xk4Var2 = (xk4) zk4Var.g3.get(i2);
        if (xk4Var.b(xk4Var2)) {
            byte b = xk4Var.d;
            if (b == 4) {
                TLObject tLObject = xk4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    TLObject tLObject2 = xk4Var2.f;
                    if (tLObject2 instanceof TLRPC.User) {
                        if (((TLRPC.User) tLObject).id == ((TLRPC.User) tLObject2).id) {
                            return true;
                        }
                        return false;
                    }
                }
                if (tLObject instanceof TLRPC.Chat) {
                    TLObject tLObject3 = xk4Var2.f;
                    if ((tLObject3 instanceof TLRPC.Chat) && ((TLRPC.Chat) tLObject).id == ((TLRPC.Chat) tLObject3).id) {
                        return true;
                    }
                    return false;
                }
                return false;
            } else if (b == 6) {
                return xk4Var.c.equals(xk4Var2.c);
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
        return this.a.g3.size();
    }

    @Override
    public final int d() {
        return this.a.h3.size();
    }
}
