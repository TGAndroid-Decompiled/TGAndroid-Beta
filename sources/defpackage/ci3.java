package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ci3 extends rgb {
    public final ki3 S;

    public ci3(ki3 ki3Var) {
        super(null, false);
        this.S = ki3Var;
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
        ki3 ki3Var = this.S;
        om3 om3Var = ki3Var.D4;
        if (om3Var != null && !ki3Var.O0) {
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i2 = ki3Var.F0;
            if (i > 0) {
                TLRPC.User X1 = oj7.s1(i2).X1(Long.valueOf(j));
                if (X1 != null && X1.linked_community_id != 0) {
                    om3Var.showDialog(new ir2(om3Var, X1.linked_community_id));
                    return true;
                }
                return false;
            }
            TLRPC.Chat M0 = oj7.s1(i2).M0(Long.valueOf(-j));
            if (M0 != null && M0.linked_community_id != 0) {
                om3Var.showDialog(new ir2(om3Var, M0.linked_community_id));
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e() {
        ki3 ki3Var = this.S;
        gi3 gi3Var = ki3Var.d0;
        if (gi3Var == null) {
            return;
        }
        gi3Var.v(ki3Var);
    }

    @Override
    public final void f(long j) {
        ki3 ki3Var = this.S;
        gi3 gi3Var = ki3Var.d0;
        if (gi3Var == null) {
            return;
        }
        if (ki3Var.J0 != 0) {
            gi3Var.r();
        } else {
            gi3Var.k(ki3Var);
        }
    }
}
