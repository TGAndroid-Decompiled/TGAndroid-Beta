package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class si4 extends eme {
    public final xi4 a;

    public si4(xi4 xi4Var) {
        this.a = xi4Var;
    }

    @Override
    public final boolean b(int i, int i2) {
        xi4 xi4Var = this.a;
        vi4 vi4Var = (vi4) xi4Var.g3.get(i);
        vi4 vi4Var2 = (vi4) xi4Var.f3.get(i2);
        if (vi4Var.b(vi4Var2)) {
            byte b = vi4Var.d;
            if (b == 4) {
                TLObject tLObject = vi4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    TLObject tLObject2 = vi4Var2.f;
                    if (tLObject2 instanceof TLRPC.User) {
                        if (((TLRPC.User) tLObject).id == ((TLRPC.User) tLObject2).id) {
                            return true;
                        }
                        return false;
                    }
                }
                if (tLObject instanceof TLRPC.Chat) {
                    TLObject tLObject3 = vi4Var2.f;
                    if ((tLObject3 instanceof TLRPC.Chat) && ((TLRPC.Chat) tLObject).id == ((TLRPC.Chat) tLObject3).id) {
                        return true;
                    }
                    return false;
                }
                return false;
            } else if (b == 6) {
                return vi4Var.c.equals(vi4Var2.c);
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
