package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class sk4 extends hre {
    public final xk4 a;

    public sk4(xk4 xk4Var) {
        this.a = xk4Var;
    }

    @Override
    public final boolean b(int i, int i2) {
        xk4 xk4Var = this.a;
        vk4 vk4Var = (vk4) xk4Var.g3.get(i);
        vk4 vk4Var2 = (vk4) xk4Var.f3.get(i2);
        if (vk4Var.b(vk4Var2)) {
            byte b = vk4Var.d;
            if (b == 4) {
                TLObject tLObject = vk4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    TLObject tLObject2 = vk4Var2.f;
                    if (tLObject2 instanceof TLRPC.User) {
                        if (((TLRPC.User) tLObject).id == ((TLRPC.User) tLObject2).id) {
                            return true;
                        }
                        return false;
                    }
                }
                if (tLObject instanceof TLRPC.Chat) {
                    TLObject tLObject3 = vk4Var2.f;
                    if ((tLObject3 instanceof TLRPC.Chat) && ((TLRPC.Chat) tLObject).id == ((TLRPC.Chat) tLObject3).id) {
                        return true;
                    }
                    return false;
                }
                return false;
            } else if (b == 6) {
                return vk4Var.c.equals(vk4Var2.c);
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
