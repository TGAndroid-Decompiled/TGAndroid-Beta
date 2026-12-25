package defpackage;

import org.telegram.tgnet.TLRPC;
public final class sl3 extends ipb {
    public final am3 S;

    public sl3(am3 am3Var) {
        super(null, false);
        this.S = am3Var;
    }

    @Override
    public final boolean c(TLRPC.Chat chat, TLRPC.User user) {
        if (((chat != null && chat.linked_community_id != 0) || (user != null && user.linked_community_id != 0)) && !this.S.R0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean d(long j) {
        am3 am3Var = this.S;
        eq3 eq3Var = am3Var.G4;
        if (eq3Var != null && !am3Var.R0) {
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i2 = am3Var.I0;
            if (i > 0) {
                TLRPC.User b2 = cq7.w1(i2).b2(Long.valueOf(j));
                if (b2 != null && b2.linked_community_id != 0) {
                    eq3Var.showDialog(new ot2(eq3Var, b2.linked_community_id));
                    return true;
                }
                return false;
            }
            TLRPC.Chat O0 = cq7.w1(i2).O0(Long.valueOf(-j));
            if (O0 != null && O0.linked_community_id != 0) {
                eq3Var.showDialog(new ot2(eq3Var, O0.linked_community_id));
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e() {
        am3 am3Var = this.S;
        wl3 wl3Var = am3Var.g0;
        if (wl3Var == null) {
            return;
        }
        wl3Var.u(am3Var);
    }

    @Override
    public final void f(long j) {
        am3 am3Var = this.S;
        wl3 wl3Var = am3Var.g0;
        if (wl3Var == null) {
            return;
        }
        if (am3Var.M0 != 0) {
            wl3Var.r();
        } else {
            wl3Var.k(am3Var);
        }
    }
}
