package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class bq4 extends uqg {
    public final gq4 a;

    public bq4(gq4 gq4Var) {
        this.a = gq4Var;
    }

    @Override
    public final boolean b(int i, int i2) {
        gq4 gq4Var = this.a;
        eq4 eq4Var = (eq4) gq4Var.j3.get(i);
        eq4 eq4Var2 = (eq4) gq4Var.i3.get(i2);
        if (eq4Var.b(eq4Var2)) {
            byte b = eq4Var.d;
            if (b == 4) {
                TLObject tLObject = eq4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    TLObject tLObject2 = eq4Var2.f;
                    if (tLObject2 instanceof TLRPC.User) {
                        if (((TLRPC.User) tLObject).id == ((TLRPC.User) tLObject2).id) {
                            return true;
                        }
                        return false;
                    }
                }
                if (tLObject instanceof TLRPC.Chat) {
                    TLObject tLObject3 = eq4Var2.f;
                    if ((tLObject3 instanceof TLRPC.Chat) && ((TLRPC.Chat) tLObject).id == ((TLRPC.Chat) tLObject3).id) {
                        return true;
                    }
                    return false;
                }
                return false;
            } else if (b == 6) {
                return eq4Var.c.equals(eq4Var2.c);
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
        return this.a.i3.size();
    }

    @Override
    public final int d() {
        return this.a.j3.size();
    }
}
