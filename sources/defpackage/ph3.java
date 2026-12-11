package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ph3 extends zeb {
    public final xh3 S;

    public ph3(xh3 xh3Var) {
        super(null, false);
        this.S = xh3Var;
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
        xh3 xh3Var = this.S;
        am3 am3Var = xh3Var.D4;
        if (am3Var != null && !xh3Var.O0) {
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i2 = xh3Var.F0;
            if (i > 0) {
                TLRPC.User X1 = li7.s1(i2).X1(Long.valueOf(j));
                if (X1 != null && X1.linked_community_id != 0) {
                    am3Var.showDialog(new wq2(am3Var, X1.linked_community_id));
                    return true;
                }
                return false;
            }
            TLRPC.Chat M0 = li7.s1(i2).M0(Long.valueOf(-j));
            if (M0 != null && M0.linked_community_id != 0) {
                am3Var.showDialog(new wq2(am3Var, M0.linked_community_id));
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e() {
        xh3 xh3Var = this.S;
        th3 th3Var = xh3Var.d0;
        if (th3Var == null) {
            return;
        }
        th3Var.v(xh3Var);
    }

    @Override
    public final void f(long j) {
        xh3 xh3Var = this.S;
        th3 th3Var = xh3Var.d0;
        if (th3Var == null) {
            return;
        }
        if (xh3Var.J0 != 0) {
            th3Var.s();
        } else {
            th3Var.k(xh3Var);
        }
    }
}
