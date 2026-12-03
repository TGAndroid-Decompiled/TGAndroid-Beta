package defpackage;

import org.telegram.tgnet.TLRPC;
public final class eh3 extends jcb {
    public final mh3 S;

    public eh3(mh3 mh3Var) {
        super(null, false);
        this.S = mh3Var;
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
        mh3 mh3Var = this.S;
        rl3 rl3Var = mh3Var.E4;
        if (rl3Var != null && !mh3Var.P0) {
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i2 = mh3Var.G0;
            if (i > 0) {
                TLRPC.User X1 = yg7.s1(i2).X1(Long.valueOf(j));
                if (X1 != null && X1.linked_community_id != 0) {
                    rl3Var.showDialog(new nq2(rl3Var, X1.linked_community_id));
                    return true;
                }
                return false;
            }
            TLRPC.Chat M0 = yg7.s1(i2).M0(Long.valueOf(-j));
            if (M0 != null && M0.linked_community_id != 0) {
                rl3Var.showDialog(new nq2(rl3Var, M0.linked_community_id));
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e() {
        mh3 mh3Var = this.S;
        ih3 ih3Var = mh3Var.e0;
        if (ih3Var == null) {
            return;
        }
        ih3Var.u(mh3Var);
    }

    @Override
    public final void f(long j) {
        mh3 mh3Var = this.S;
        ih3 ih3Var = mh3Var.e0;
        if (ih3Var == null) {
            return;
        }
        if (mh3Var.K0 != 0) {
            ih3Var.r();
        } else {
            ih3Var.k(mh3Var);
        }
    }
}
