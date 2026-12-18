package defpackage;

import org.telegram.tgnet.TLRPC;
public final class qk3 extends job {
    public final yk3 S;

    public qk3(yk3 yk3Var) {
        super(null, false);
        this.S = yk3Var;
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
        yk3 yk3Var = this.S;
        bp3 bp3Var = yk3Var.G4;
        if (bp3Var != null && !yk3Var.R0) {
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i2 = yk3Var.I0;
            if (i > 0) {
                TLRPC.User X1 = ep7.s1(i2).X1(Long.valueOf(j));
                if (X1 != null && X1.linked_community_id != 0) {
                    bp3Var.showDialog(new ns2(bp3Var, X1.linked_community_id));
                    return true;
                }
                return false;
            }
            TLRPC.Chat M0 = ep7.s1(i2).M0(Long.valueOf(-j));
            if (M0 != null && M0.linked_community_id != 0) {
                bp3Var.showDialog(new ns2(bp3Var, M0.linked_community_id));
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e() {
        yk3 yk3Var = this.S;
        uk3 uk3Var = yk3Var.g0;
        if (uk3Var == null) {
            return;
        }
        uk3Var.u(yk3Var);
    }

    @Override
    public final void f(long j) {
        yk3 yk3Var = this.S;
        uk3 uk3Var = yk3Var.g0;
        if (uk3Var == null) {
            return;
        }
        if (yk3Var.M0 != 0) {
            uk3Var.r();
        } else {
            uk3Var.k(yk3Var);
        }
    }
}
