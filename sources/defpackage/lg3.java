package defpackage;

import org.telegram.tgnet.TLRPC;
public final class lg3 extends qbb {
    public final tg3 S;

    public lg3(tg3 tg3Var) {
        super(null, false);
        this.S = tg3Var;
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
        tg3 tg3Var = this.S;
        yk3 yk3Var = tg3Var.E4;
        if (yk3Var != null && !tg3Var.P0) {
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i2 = tg3Var.G0;
            if (i > 0) {
                TLRPC.User X1 = fg7.s1(i2).X1(Long.valueOf(j));
                if (X1 != null && X1.linked_community_id != 0) {
                    yk3Var.showDialog(new aq2(yk3Var, X1.linked_community_id));
                    return true;
                }
                return false;
            }
            TLRPC.Chat M0 = fg7.s1(i2).M0(Long.valueOf(-j));
            if (M0 != null && M0.linked_community_id != 0) {
                yk3Var.showDialog(new aq2(yk3Var, M0.linked_community_id));
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e() {
        tg3 tg3Var = this.S;
        pg3 pg3Var = tg3Var.e0;
        if (pg3Var == null) {
            return;
        }
        pg3Var.u(tg3Var);
    }

    @Override
    public final void f(long j) {
        tg3 tg3Var = this.S;
        pg3 pg3Var = tg3Var.e0;
        if (pg3Var == null) {
            return;
        }
        if (tg3Var.K0 != 0) {
            pg3Var.r();
        } else {
            pg3Var.k(tg3Var);
        }
    }
}
