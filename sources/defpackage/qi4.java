package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qi4 extends lne {
    public final vi4 a;

    public qi4(vi4 vi4Var) {
        this.a = vi4Var;
    }

    @Override
    public final boolean b(int i, int i2) {
        vi4 vi4Var = this.a;
        ti4 ti4Var = (ti4) vi4Var.g3.get(i);
        ti4 ti4Var2 = (ti4) vi4Var.f3.get(i2);
        if (ti4Var.b(ti4Var2)) {
            byte b = ti4Var.d;
            if (b == 4) {
                TLObject tLObject = ti4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    TLObject tLObject2 = ti4Var2.f;
                    if (tLObject2 instanceof TLRPC.User) {
                        if (((TLRPC.User) tLObject).id == ((TLRPC.User) tLObject2).id) {
                            return true;
                        }
                        return false;
                    }
                }
                if (tLObject instanceof TLRPC.Chat) {
                    TLObject tLObject3 = ti4Var2.f;
                    if ((tLObject3 instanceof TLRPC.Chat) && ((TLRPC.Chat) tLObject).id == ((TLRPC.Chat) tLObject3).id) {
                        return true;
                    }
                    return false;
                }
                return false;
            } else if (b == 6) {
                return ti4Var.c.equals(ti4Var2.c);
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
