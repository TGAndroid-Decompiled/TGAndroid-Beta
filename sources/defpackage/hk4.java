package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hk4 extends rpe {
    public final mk4 a;

    public hk4(mk4 mk4Var) {
        this.a = mk4Var;
    }

    @Override
    public final boolean b(int i, int i2) {
        mk4 mk4Var = this.a;
        kk4 kk4Var = (kk4) mk4Var.g3.get(i);
        kk4 kk4Var2 = (kk4) mk4Var.f3.get(i2);
        if (kk4Var.b(kk4Var2)) {
            byte b = kk4Var.d;
            if (b == 4) {
                TLObject tLObject = kk4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    TLObject tLObject2 = kk4Var2.f;
                    if (tLObject2 instanceof TLRPC.User) {
                        if (((TLRPC.User) tLObject).id == ((TLRPC.User) tLObject2).id) {
                            return true;
                        }
                        return false;
                    }
                }
                if (tLObject instanceof TLRPC.Chat) {
                    TLObject tLObject3 = kk4Var2.f;
                    if ((tLObject3 instanceof TLRPC.Chat) && ((TLRPC.Chat) tLObject).id == ((TLRPC.Chat) tLObject3).id) {
                        return true;
                    }
                    return false;
                }
                return false;
            } else if (b == 6) {
                return kk4Var.c.equals(kk4Var2.c);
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
