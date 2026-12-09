package defpackage;

import org.telegram.tgnet.TLRPC;
public final class qh3 extends efb {
    public final yh3 S;

    public qh3(yh3 yh3Var) {
        super(null, false);
        this.S = yh3Var;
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
        yh3 yh3Var = this.S;
        bm3 bm3Var = yh3Var.D4;
        if (bm3Var != null && !yh3Var.O0) {
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i2 = yh3Var.F0;
            if (i > 0) {
                TLRPC.User X1 = xi7.s1(i2).X1(Long.valueOf(j));
                if (X1 != null && X1.linked_community_id != 0) {
                    bm3Var.showDialog(new xq2(bm3Var, X1.linked_community_id));
                    return true;
                }
                return false;
            }
            TLRPC.Chat M0 = xi7.s1(i2).M0(Long.valueOf(-j));
            if (M0 != null && M0.linked_community_id != 0) {
                bm3Var.showDialog(new xq2(bm3Var, M0.linked_community_id));
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e() {
        yh3 yh3Var = this.S;
        uh3 uh3Var = yh3Var.d0;
        if (uh3Var == null) {
            return;
        }
        uh3Var.v(yh3Var);
    }

    @Override
    public final void f(long j) {
        yh3 yh3Var = this.S;
        uh3 uh3Var = yh3Var.d0;
        if (uh3Var == null) {
            return;
        }
        if (yh3Var.J0 != 0) {
            uh3Var.r();
        } else {
            uh3Var.k(yh3Var);
        }
    }
}
