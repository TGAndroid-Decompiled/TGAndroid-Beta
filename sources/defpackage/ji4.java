package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ji4 extends nle {
    public final oi4 a;

    public ji4(oi4 oi4Var) {
        this.a = oi4Var;
    }

    @Override
    public final boolean b(int i, int i2) {
        oi4 oi4Var = this.a;
        mi4 mi4Var = (mi4) oi4Var.g3.get(i);
        mi4 mi4Var2 = (mi4) oi4Var.f3.get(i2);
        if (mi4Var.b(mi4Var2)) {
            byte b = mi4Var.d;
            if (b == 4) {
                TLObject tLObject = mi4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    TLObject tLObject2 = mi4Var2.f;
                    if (tLObject2 instanceof TLRPC.User) {
                        if (((TLRPC.User) tLObject).id == ((TLRPC.User) tLObject2).id) {
                            return true;
                        }
                        return false;
                    }
                }
                if (tLObject instanceof TLRPC.Chat) {
                    TLObject tLObject3 = mi4Var2.f;
                    if ((tLObject3 instanceof TLRPC.Chat) && ((TLRPC.Chat) tLObject).id == ((TLRPC.Chat) tLObject3).id) {
                        return true;
                    }
                    return false;
                }
                return false;
            } else if (b == 6) {
                return mi4Var.c.equals(mi4Var2.c);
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
