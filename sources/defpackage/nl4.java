package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class nl4 extends due {
    public final sl4 a;

    public nl4(sl4 sl4Var) {
        this.a = sl4Var;
    }

    @Override
    public final boolean b(int i, int i2) {
        sl4 sl4Var = this.a;
        ql4 ql4Var = (ql4) sl4Var.h3.get(i);
        ql4 ql4Var2 = (ql4) sl4Var.g3.get(i2);
        if (ql4Var.b(ql4Var2)) {
            byte b = ql4Var.d;
            if (b == 4) {
                TLObject tLObject = ql4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    TLObject tLObject2 = ql4Var2.f;
                    if (tLObject2 instanceof TLRPC.User) {
                        if (((TLRPC.User) tLObject).id == ((TLRPC.User) tLObject2).id) {
                            return true;
                        }
                        return false;
                    }
                }
                if (tLObject instanceof TLRPC.Chat) {
                    TLObject tLObject3 = ql4Var2.f;
                    if ((tLObject3 instanceof TLRPC.Chat) && ((TLRPC.Chat) tLObject).id == ((TLRPC.Chat) tLObject3).id) {
                        return true;
                    }
                    return false;
                }
                return false;
            } else if (b == 6) {
                return ql4Var.c.equals(ql4Var2.c);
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
