package defpackage;

import org.telegram.tgnet.TLRPC;
public final class kh3 extends jeb {
    public final sh3 S;

    public kh3(sh3 sh3Var) {
        super(null, false);
        this.S = sh3Var;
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
        sh3 sh3Var = this.S;
        xl3 xl3Var = sh3Var.D4;
        if (xl3Var != null && !sh3Var.O0) {
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i2 = sh3Var.F0;
            if (i > 0) {
                TLRPC.User X1 = qh7.s1(i2).X1(Long.valueOf(j));
                if (X1 != null && X1.linked_community_id != 0) {
                    xl3Var.showDialog(new sq2(xl3Var, X1.linked_community_id));
                    return true;
                }
                return false;
            }
            TLRPC.Chat M0 = qh7.s1(i2).M0(Long.valueOf(-j));
            if (M0 != null && M0.linked_community_id != 0) {
                xl3Var.showDialog(new sq2(xl3Var, M0.linked_community_id));
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e() {
        sh3 sh3Var = this.S;
        oh3 oh3Var = sh3Var.d0;
        if (oh3Var == null) {
            return;
        }
        oh3Var.v(sh3Var);
    }

    @Override
    public final void f(long j) {
        sh3 sh3Var = this.S;
        oh3 oh3Var = sh3Var.d0;
        if (oh3Var == null) {
            return;
        }
        if (sh3Var.J0 != 0) {
            oh3Var.s();
        } else {
            oh3Var.k(sh3Var);
        }
    }
}
