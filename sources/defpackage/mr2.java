package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class mr2 extends hic {
    static {
        hic.h(new hic());
    }

    public static iic i(qi7 qi7Var, gi3 gi3Var) {
        long j;
        TLRPC.User user = qi7Var.c;
        if (user != null) {
            iic M = iic.M(mr2.class);
            long j2 = user.id;
            M.C = j2;
            M.d = (int) (j2 ^ (j2 >>> 32));
            M.H = user;
            M.I = gi3Var;
            return M;
        }
        TLRPC.Chat chat = qi7Var.b;
        iic M2 = iic.M(mr2.class);
        if (chat != null) {
            j = -chat.id;
        } else {
            j = 0;
        }
        M2.C = j;
        M2.d = (int) (j ^ (j >>> 32));
        M2.H = chat;
        M2.I = gi3Var;
        return M2;
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        ki3 ki3Var = (ki3) view;
        ki3Var.setDialogCellDelegate((gi3) iicVar.I);
        Object obj = iicVar.H;
        boolean z2 = true;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            ki3Var.Q0 = bf2.e0(glc.t0, chat);
            TLRPC.Dialog S0 = mj7.s1(glc.t0).S0(-chat.id);
            if (S0 != null) {
                z2 = false;
            }
            ki3Var.P0 = z2;
            if (S0 != null) {
                ki3Var.setCustomMessageWithoutRebuild(null);
                ki3Var.e0(S0, 0, 0);
                return;
            }
            ki3Var.setCustomMessageWithoutRebuild(ii6.G(chat.participants_count, "Members", new Object[0]));
            ki3Var.d0(-chat.id, null, 0, false, false);
        } else if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            ki3Var.Q0 = bf2.f0(glc.t0, user);
            TLRPC.Dialog S02 = mj7.s1(glc.t0).S0(user.id);
            if (S02 != null) {
                z2 = false;
            }
            ki3Var.P0 = z2;
            if (S02 != null) {
                ki3Var.setCustomMessageWithoutRebuild(null);
                ki3Var.e0(S02, 0, 0);
                return;
            }
            ki3Var.setCustomMessageWithoutRebuild(ii6.M0(2131753143, null));
            ki3Var.d0(user.id, null, 0, false, false);
        }
    }

    @Override
    public final boolean c(iic iicVar, iic iicVar2) {
        if (iicVar.d == iicVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        ki3 ki3Var = new ki3(null, context, false, i, aybVar);
        ki3Var.O0 = true;
        return ki3Var;
    }

    @Override
    public final boolean e(iic iicVar, iic iicVar2) {
        if (iicVar.d == iicVar2.d) {
            return true;
        }
        return false;
    }
}
