package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class mr2 extends jic {
    static {
        jic.h(new jic());
    }

    public static kic i(si7 si7Var, gi3 gi3Var) {
        long j;
        TLRPC.User user = si7Var.c;
        if (user != null) {
            kic M = kic.M(mr2.class);
            long j2 = user.id;
            M.C = j2;
            M.d = (int) (j2 ^ (j2 >>> 32));
            M.H = user;
            M.I = gi3Var;
            return M;
        }
        TLRPC.Chat chat = si7Var.b;
        kic M2 = kic.M(mr2.class);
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
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        ki3 ki3Var = (ki3) view;
        ki3Var.setDialogCellDelegate((gi3) kicVar.I);
        Object obj = kicVar.H;
        boolean z2 = true;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            ki3Var.Q0 = bf2.e0(ilc.t0, chat);
            TLRPC.Dialog S0 = oj7.s1(ilc.t0).S0(-chat.id);
            if (S0 != null) {
                z2 = false;
            }
            ki3Var.P0 = z2;
            if (S0 != null) {
                ki3Var.setCustomMessageWithoutRebuild(null);
                ki3Var.e0(S0, 0, 0);
                return;
            }
            ki3Var.setCustomMessageWithoutRebuild(ki6.G(chat.participants_count, "Members", new Object[0]));
            ki3Var.d0(-chat.id, null, 0, false, false);
        } else if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            ki3Var.Q0 = bf2.f0(ilc.t0, user);
            TLRPC.Dialog S02 = oj7.s1(ilc.t0).S0(user.id);
            if (S02 != null) {
                z2 = false;
            }
            ki3Var.P0 = z2;
            if (S02 != null) {
                ki3Var.setCustomMessageWithoutRebuild(null);
                ki3Var.e0(S02, 0, 0);
                return;
            }
            ki3Var.setCustomMessageWithoutRebuild(ki6.M0(2131753143, null));
            ki3Var.d0(user.id, null, 0, false, false);
        }
    }

    @Override
    public final boolean c(kic kicVar, kic kicVar2) {
        if (kicVar.d == kicVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        ki3 ki3Var = new ki3(null, context, false, i, cybVar);
        ki3Var.O0 = true;
        return ki3Var;
    }

    @Override
    public final boolean e(kic kicVar, kic kicVar2) {
        if (kicVar.d == kicVar2.d) {
            return true;
        }
        return false;
    }
}
