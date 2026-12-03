package defpackage;

import org.telegram.tgnet.TLRPC;
public final class fh3 extends lcb {
    public final nh3 S;

    public fh3(nh3 nh3Var) {
        super(null, false);
        this.S = nh3Var;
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
        nh3 nh3Var = this.S;
        sl3 sl3Var = nh3Var.E4;
        if (sl3Var != null && !nh3Var.P0) {
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i2 = nh3Var.G0;
            if (i > 0) {
                TLRPC.User X1 = ah7.s1(i2).X1(Long.valueOf(j));
                if (X1 != null && X1.linked_community_id != 0) {
                    sl3Var.showDialog(new oq2(sl3Var, X1.linked_community_id));
                    return true;
                }
                return false;
            }
            TLRPC.Chat M0 = ah7.s1(i2).M0(Long.valueOf(-j));
            if (M0 != null && M0.linked_community_id != 0) {
                sl3Var.showDialog(new oq2(sl3Var, M0.linked_community_id));
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e() {
        nh3 nh3Var = this.S;
        jh3 jh3Var = nh3Var.e0;
        if (jh3Var == null) {
            return;
        }
        jh3Var.u(nh3Var);
    }

    @Override
    public final void f(long j) {
        nh3 nh3Var = this.S;
        jh3 jh3Var = nh3Var.e0;
        if (jh3Var == null) {
            return;
        }
        if (nh3Var.K0 != 0) {
            jh3Var.r();
        } else {
            jh3Var.k(nh3Var);
        }
    }
}
