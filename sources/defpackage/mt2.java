package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class mt2 extends kce {
    static {
        kce.h(new kce());
    }

    public static lce i(pp7 pp7Var, rl3 rl3Var) {
        long j;
        TLRPC.User user = pp7Var.c;
        if (user != null) {
            lce M = lce.M(mt2.class);
            long j2 = user.id;
            M.C = j2;
            M.d = (int) (j2 ^ (j2 >>> 32));
            M.H = user;
            M.I = rl3Var;
            return M;
        }
        TLRPC.Chat chat = pp7Var.b;
        lce M2 = lce.M(mt2.class);
        if (chat != null) {
            j = -chat.id;
        } else {
            j = 0;
        }
        M2.C = j;
        M2.d = (int) (j ^ (j >>> 32));
        M2.H = chat;
        M2.I = rl3Var;
        return M2;
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        vl3 vl3Var = (vl3) view;
        vl3Var.setDialogCellDelegate((rl3) lceVar.I);
        Object obj = lceVar.H;
        boolean z2 = true;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            vl3Var.T0 = yg2.e0(mfe.w0, chat);
            TLRPC.Dialog U0 = kq7.w1(mfe.w0).U0(-chat.id);
            if (U0 != null) {
                z2 = false;
            }
            vl3Var.S0 = z2;
            if (U0 != null) {
                vl3Var.setCustomMessageWithoutRebuild(null);
                vl3Var.c0(U0, 0, 0);
                return;
            }
            vl3Var.setCustomMessageWithoutRebuild(qo6.G(chat.participants_count, "Members", new Object[0]));
            vl3Var.b0(-chat.id, null, 0, false, false);
        } else if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            vl3Var.T0 = yg2.f0(mfe.w0, user);
            TLRPC.Dialog U02 = kq7.w1(mfe.w0).U0(user.id);
            if (U02 != null) {
                z2 = false;
            }
            vl3Var.S0 = z2;
            if (U02 != null) {
                vl3Var.setCustomMessageWithoutRebuild(null);
                vl3Var.c0(U02, 0, 0);
                return;
            }
            vl3Var.setCustomMessageWithoutRebuild(qo6.M0(2131753111, null));
            vl3Var.b0(user.id, null, 0, false, false);
        }
    }

    @Override
    public final boolean c(lce lceVar, lce lceVar2) {
        if (lceVar.d == lceVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        vl3 vl3Var = new vl3(null, context, false, i, krdVar);
        vl3Var.R0 = true;
        return vl3Var;
    }

    @Override
    public final boolean e(lce lceVar, lce lceVar2) {
        if (lceVar.d == lceVar2.d) {
            return true;
        }
        return false;
    }
}
