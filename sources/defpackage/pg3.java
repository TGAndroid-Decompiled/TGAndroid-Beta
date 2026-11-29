package defpackage;

import org.telegram.tgnet.TLRPC;
public final class pg3 extends n9b {
    public final xg3 S;

    public pg3(xg3 xg3Var) {
        super(null, false);
        this.S = xg3Var;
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
        xg3 xg3Var = this.S;
        bl3 bl3Var = xg3Var.E4;
        if (bl3Var != null && !xg3Var.P0) {
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i2 = xg3Var.G0;
            if (i > 0) {
                TLRPC.User Y1 = ye7.t1(i2).Y1(Long.valueOf(j));
                if (Y1 != null && Y1.linked_community_id != 0) {
                    bl3Var.showDialog(new dq2(bl3Var, Y1.linked_community_id));
                    return true;
                }
                return false;
            }
            TLRPC.Chat N0 = ye7.t1(i2).N0(Long.valueOf(-j));
            if (N0 != null && N0.linked_community_id != 0) {
                bl3Var.showDialog(new dq2(bl3Var, N0.linked_community_id));
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e() {
        xg3 xg3Var = this.S;
        tg3 tg3Var = xg3Var.e0;
        if (tg3Var == null) {
            return;
        }
        tg3Var.u(xg3Var);
    }

    @Override
    public final void f(long j) {
        xg3 xg3Var = this.S;
        tg3 tg3Var = xg3Var.e0;
        if (tg3Var == null) {
            return;
        }
        if (xg3Var.K0 != 0) {
            tg3Var.r();
        } else {
            tg3Var.k(xg3Var);
        }
    }
}
