package defpackage;

import org.telegram.tgnet.TLRPC;
public final class sf3 extends mab {
    public final ag3 S;

    public sf3(ag3 ag3Var) {
        super(null, false);
        this.S = ag3Var;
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
        ag3 ag3Var = this.S;
        gk3 gk3Var = ag3Var.E4;
        if (gk3Var != null && !ag3Var.P0) {
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i2 = ag3Var.G0;
            if (i > 0) {
                TLRPC.User X1 = ef7.s1(i2).X1(Long.valueOf(j));
                if (X1 != null && X1.linked_community_id != 0) {
                    gk3Var.showDialog(new hp2(gk3Var, X1.linked_community_id));
                    return true;
                }
                return false;
            }
            TLRPC.Chat M0 = ef7.s1(i2).M0(Long.valueOf(-j));
            if (M0 != null && M0.linked_community_id != 0) {
                gk3Var.showDialog(new hp2(gk3Var, M0.linked_community_id));
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e() {
        ag3 ag3Var = this.S;
        wf3 wf3Var = ag3Var.e0;
        if (wf3Var == null) {
            return;
        }
        wf3Var.u(ag3Var);
    }

    @Override
    public final void f(long j) {
        ag3 ag3Var = this.S;
        wf3 wf3Var = ag3Var.e0;
        if (wf3Var == null) {
            return;
        }
        if (ag3Var.K0 != 0) {
            wf3Var.r();
        } else {
            wf3Var.k(ag3Var);
        }
    }
}
