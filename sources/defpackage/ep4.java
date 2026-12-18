package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ep4 extends x4f {
    public final jp4 a;

    public ep4(jp4 jp4Var) {
        this.a = jp4Var;
    }

    @Override
    public final boolean b(int i, int i2) {
        jp4 jp4Var = this.a;
        hp4 hp4Var = (hp4) jp4Var.k3.get(i);
        hp4 hp4Var2 = (hp4) jp4Var.j3.get(i2);
        if (hp4Var.b(hp4Var2)) {
            byte b = hp4Var.d;
            if (b == 4) {
                TLObject tLObject = hp4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    TLObject tLObject2 = hp4Var2.f;
                    if (tLObject2 instanceof TLRPC.User) {
                        if (((TLRPC.User) tLObject).id == ((TLRPC.User) tLObject2).id) {
                            return true;
                        }
                        return false;
                    }
                }
                if (tLObject instanceof TLRPC.Chat) {
                    TLObject tLObject3 = hp4Var2.f;
                    if ((tLObject3 instanceof TLRPC.Chat) && ((TLRPC.Chat) tLObject).id == ((TLRPC.Chat) tLObject3).id) {
                        return true;
                    }
                    return false;
                }
                return false;
            } else if (b == 6) {
                return hp4Var.c.equals(hp4Var2.c);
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
        return this.a.j3.size();
    }

    @Override
    public final int d() {
        return this.a.k3.size();
    }
}
