package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class eq2 extends bdc {
    static {
        bdc.h(new bdc());
    }

    public static cdc i(kf7 kf7Var, pg3 pg3Var) {
        long j;
        TLRPC.User user = kf7Var.c;
        if (user != null) {
            cdc K = cdc.K(eq2.class);
            long j2 = user.id;
            K.C = j2;
            K.d = (int) (j2 ^ (j2 >>> 32));
            K.H = user;
            K.I = pg3Var;
            return K;
        }
        TLRPC.Chat chat = kf7Var.b;
        cdc K2 = cdc.K(eq2.class);
        if (chat != null) {
            j = -chat.id;
        } else {
            j = 0;
        }
        K2.C = j;
        K2.d = (int) (j ^ (j >>> 32));
        K2.H = chat;
        K2.I = pg3Var;
        return K2;
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        tg3 tg3Var = (tg3) view;
        tg3Var.setDialogCellDelegate((pg3) cdcVar.I);
        Object obj = cdcVar.H;
        boolean z2 = true;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            tg3Var.R0 = ae2.e0(yfc.t0, chat);
            TLRPC.Dialog S0 = fg7.s1(yfc.t0).S0(-chat.id);
            if (S0 != null) {
                z2 = false;
            }
            tg3Var.Q0 = z2;
            if (S0 != null) {
                tg3Var.setCustomMessageWithoutRebuild(null);
                tg3Var.f0(S0, 0, 0);
                return;
            }
            tg3Var.setCustomMessageWithoutRebuild(ue6.G(chat.participants_count, "Members", new Object[0]));
            tg3Var.e0(-chat.id, null, 0, false, false);
        } else if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            tg3Var.R0 = ae2.f0(yfc.t0, user);
            TLRPC.Dialog S02 = fg7.s1(yfc.t0).S0(user.id);
            if (S02 != null) {
                z2 = false;
            }
            tg3Var.Q0 = z2;
            if (S02 != null) {
                tg3Var.setCustomMessageWithoutRebuild(null);
                tg3Var.f0(S02, 0, 0);
                return;
            }
            tg3Var.setCustomMessageWithoutRebuild(ue6.M0(2131753141, null));
            tg3Var.e0(user.id, null, 0, false, false);
        }
    }

    @Override
    public final boolean c(cdc cdcVar, cdc cdcVar2) {
        if (cdcVar.d == cdcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        tg3 tg3Var = new tg3(null, context, false, i, vsbVar);
        tg3Var.P0 = true;
        return tg3Var;
    }

    @Override
    public final boolean e(cdc cdcVar, cdc cdcVar2) {
        if (cdcVar.d == cdcVar2.d) {
            return true;
        }
        return false;
    }
}
