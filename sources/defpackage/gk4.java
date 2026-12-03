package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gk4 extends rpe {
    public final lk4 a;

    public gk4(lk4 lk4Var) {
        this.a = lk4Var;
    }

    @Override
    public final boolean b(int i, int i2) {
        lk4 lk4Var = this.a;
        jk4 jk4Var = (jk4) lk4Var.g3.get(i);
        jk4 jk4Var2 = (jk4) lk4Var.f3.get(i2);
        if (jk4Var.b(jk4Var2)) {
            byte b = jk4Var.d;
            if (b == 4) {
                TLObject tLObject = jk4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    TLObject tLObject2 = jk4Var2.f;
                    if (tLObject2 instanceof TLRPC.User) {
                        if (((TLRPC.User) tLObject).id == ((TLRPC.User) tLObject2).id) {
                            return true;
                        }
                        return false;
                    }
                }
                if (tLObject instanceof TLRPC.Chat) {
                    TLObject tLObject3 = jk4Var2.f;
                    if ((tLObject3 instanceof TLRPC.Chat) && ((TLRPC.Chat) tLObject).id == ((TLRPC.Chat) tLObject3).id) {
                        return true;
                    }
                    return false;
                }
                return false;
            } else if (b == 6) {
                return jk4Var.c.equals(jk4Var2.c);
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
