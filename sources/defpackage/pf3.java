package defpackage;

import org.telegram.tgnet.TLRPC;
public final class pf3 extends f9b {
    public final xf3 S;

    public pf3(xf3 xf3Var) {
        super(null, false);
        this.S = xf3Var;
    }

    @Override
    public final boolean c(TLRPC.Chat chat, TLRPC.User user) {
        if (((chat != null && chat.linked_community_id != 0) || (user != null && user.linked_community_id != 0)) && !this.S.P0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean d(long j) {
        xf3 xf3Var = this.S;
        dk3 dk3Var = xf3Var.E4;
        if (dk3Var != null && !xf3Var.P0) {
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i2 = xf3Var.G0;
            if (i > 0) {
                TLRPC.User X1 = ce7.s1(i2).X1(Long.valueOf(j));
                if (X1 != null && X1.linked_community_id != 0) {
                    dk3Var.showDialog(new gp2(dk3Var, X1.linked_community_id));
                    return true;
                }
                return false;
            }
            TLRPC.Chat M0 = ce7.s1(i2).M0(Long.valueOf(-j));
            if (M0 != null && M0.linked_community_id != 0) {
                dk3Var.showDialog(new gp2(dk3Var, M0.linked_community_id));
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e() {
        xf3 xf3Var = this.S;
        tf3 tf3Var = xf3Var.e0;
        if (tf3Var == null) {
            return;
        }
        tf3Var.v(xf3Var);
    }

    @Override
    public final void f(long j) {
        xf3 xf3Var = this.S;
        tf3 tf3Var = xf3Var.e0;
        if (tf3Var == null) {
            return;
        }
        if (xf3Var.K0 != 0) {
            tf3Var.r();
        } else {
            tf3Var.k(xf3Var);
        }
    }
}
