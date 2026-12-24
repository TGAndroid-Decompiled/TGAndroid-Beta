package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jl4 extends hxe {
    public final ol4 a;

    public jl4(ol4 ol4Var) {
        this.a = ol4Var;
    }

    @Override
    public final boolean b(int i, int i2) {
        ol4 ol4Var = this.a;
        ml4 ml4Var = (ml4) ol4Var.g3.get(i);
        ml4 ml4Var2 = (ml4) ol4Var.f3.get(i2);
        if (ml4Var.b(ml4Var2)) {
            byte b = ml4Var.d;
            if (b == 4) {
                TLObject tLObject = ml4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    TLObject tLObject2 = ml4Var2.f;
                    if (tLObject2 instanceof TLRPC.User) {
                        if (((TLRPC.User) tLObject).id == ((TLRPC.User) tLObject2).id) {
                            return true;
                        }
                        return false;
                    }
                }
                if (tLObject instanceof TLRPC.Chat) {
                    TLObject tLObject3 = ml4Var2.f;
                    if ((tLObject3 instanceof TLRPC.Chat) && ((TLRPC.Chat) tLObject).id == ((TLRPC.Chat) tLObject3).id) {
                        return true;
                    }
                    return false;
                }
                return false;
            } else if (b == 6) {
                return ml4Var.c.equals(ml4Var2.c);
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
