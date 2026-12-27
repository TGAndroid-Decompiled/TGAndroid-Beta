package defpackage;

import org.telegram.tgnet.TLRPC;
public final class nl3 extends aqb {
    public final vl3 S;

    public nl3(vl3 vl3Var) {
        super(null, false);
        this.S = vl3Var;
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
        vl3 vl3Var = this.S;
        zp3 zp3Var = vl3Var.H4;
        if (zp3Var != null && !vl3Var.R0) {
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i2 = vl3Var.I0;
            if (i > 0) {
                TLRPC.User b2 = kq7.w1(i2).b2(Long.valueOf(j));
                if (b2 != null && b2.linked_community_id != 0) {
                    zp3Var.showDialog(new it2(zp3Var, b2.linked_community_id));
                    return true;
                }
                return false;
            }
            TLRPC.Chat O0 = kq7.w1(i2).O0(Long.valueOf(-j));
            if (O0 != null && O0.linked_community_id != 0) {
                zp3Var.showDialog(new it2(zp3Var, O0.linked_community_id));
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e() {
        vl3 vl3Var = this.S;
        rl3 rl3Var = vl3Var.g0;
        if (rl3Var == null) {
            return;
        }
        rl3Var.u(vl3Var);
    }

    @Override
    public final void f(long j) {
        vl3 vl3Var = this.S;
        rl3 rl3Var = vl3Var.g0;
        if (rl3Var == null) {
            return;
        }
        if (vl3Var.M0 != 0) {
            rl3Var.r();
        } else {
            rl3Var.k(vl3Var);
        }
    }
}
