package defpackage;

import org.telegram.tgnet.TLRPC;
public final class bi3 extends lgb {
    public final ji3 S;

    public bi3(ji3 ji3Var) {
        super(null, false);
        this.S = ji3Var;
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
        ji3 ji3Var = this.S;
        nm3 nm3Var = ji3Var.D4;
        if (nm3Var != null && !ji3Var.O0) {
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i2 = ji3Var.F0;
            if (i > 0) {
                TLRPC.User X1 = ij7.s1(i2).X1(Long.valueOf(j));
                if (X1 != null && X1.linked_community_id != 0) {
                    nm3Var.showDialog(new ir2(nm3Var, X1.linked_community_id));
                    return true;
                }
                return false;
            }
            TLRPC.Chat M0 = ij7.s1(i2).M0(Long.valueOf(-j));
            if (M0 != null && M0.linked_community_id != 0) {
                nm3Var.showDialog(new ir2(nm3Var, M0.linked_community_id));
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e() {
        ji3 ji3Var = this.S;
        fi3 fi3Var = ji3Var.d0;
        if (fi3Var == null) {
            return;
        }
        fi3Var.u(ji3Var);
    }

    @Override
    public final void f(long j) {
        ji3 ji3Var = this.S;
        fi3 fi3Var = ji3Var.d0;
        if (fi3Var == null) {
            return;
        }
        if (ji3Var.J0 != 0) {
            fi3Var.r();
        } else {
            fi3Var.k(ji3Var);
        }
    }
}
