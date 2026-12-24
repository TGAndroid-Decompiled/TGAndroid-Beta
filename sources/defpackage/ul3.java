package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ul3 extends hqb {
    public final cm3 S;

    public ul3(cm3 cm3Var) {
        super(null, false);
        this.S = cm3Var;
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
        cm3 cm3Var = this.S;
        gq3 gq3Var = cm3Var.G4;
        if (gq3Var != null && !cm3Var.R0) {
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i2 = cm3Var.I0;
            if (i > 0) {
                TLRPC.User a2 = pq7.v1(i2).a2(Long.valueOf(j));
                if (a2 != null && a2.linked_community_id != 0) {
                    gq3Var.showDialog(new qt2(gq3Var, a2.linked_community_id));
                    return true;
                }
                return false;
            }
            TLRPC.Chat N0 = pq7.v1(i2).N0(Long.valueOf(-j));
            if (N0 != null && N0.linked_community_id != 0) {
                gq3Var.showDialog(new qt2(gq3Var, N0.linked_community_id));
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e() {
        cm3 cm3Var = this.S;
        yl3 yl3Var = cm3Var.g0;
        if (yl3Var == null) {
            return;
        }
        yl3Var.u(cm3Var);
    }

    @Override
    public final void f(long j) {
        cm3 cm3Var = this.S;
        yl3 yl3Var = cm3Var.g0;
        if (yl3Var == null) {
            return;
        }
        if (cm3Var.M0 != 0) {
            yl3Var.r();
        } else {
            yl3Var.k(cm3Var);
        }
    }
}
