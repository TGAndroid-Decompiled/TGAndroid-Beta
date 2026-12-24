package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ai3 extends lib {
    public final ii3 S;

    public ai3(ii3 ii3Var) {
        super(null, false);
        this.S = ii3Var;
    }

    @Override
    public final boolean c(TLRPC.Chat chat, TLRPC.User user) {
        if (((chat != null && chat.linked_community_id != 0) || (user != null && user.linked_community_id != 0)) && !this.S.O0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean d(long j) {
        ii3 ii3Var = this.S;
        om3 om3Var = ii3Var.D4;
        if (om3Var != null && !ii3Var.O0) {
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i2 = ii3Var.F0;
            if (i > 0) {
                TLRPC.User Z1 = pk7.u1(i2).Z1(Long.valueOf(j));
                if (Z1 != null && Z1.linked_community_id != 0) {
                    om3Var.showDialog(new gr2(om3Var, Z1.linked_community_id));
                    return true;
                }
                return false;
            }
            TLRPC.Chat M0 = pk7.u1(i2).M0(Long.valueOf(-j));
            if (M0 != null && M0.linked_community_id != 0) {
                om3Var.showDialog(new gr2(om3Var, M0.linked_community_id));
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e() {
        ii3 ii3Var = this.S;
        ei3 ei3Var = ii3Var.d0;
        if (ei3Var == null) {
            return;
        }
        ei3Var.u(ii3Var);
    }

    @Override
    public final void f(long j) {
        ii3 ii3Var = this.S;
        ei3 ei3Var = ii3Var.d0;
        if (ei3Var == null) {
            return;
        }
        if (ii3Var.J0 != 0) {
            ei3Var.r();
        } else {
            ei3Var.k(ii3Var);
        }
    }
}
