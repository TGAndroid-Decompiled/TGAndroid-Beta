package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class eq2 extends edc {
    static {
        edc.h(new edc());
    }

    public static fdc i(kf7 kf7Var, pg3 pg3Var) {
        long j;
        TLRPC.User user = kf7Var.c;
        if (user != null) {
            fdc L = fdc.L(eq2.class);
            long j2 = user.id;
            L.C = j2;
            L.d = (int) (j2 ^ (j2 >>> 32));
            L.H = user;
            L.I = pg3Var;
            return L;
        }
        TLRPC.Chat chat = kf7Var.b;
        fdc L2 = fdc.L(eq2.class);
        if (chat != null) {
            j = -chat.id;
        } else {
            j = 0;
        }
        L2.C = j;
        L2.d = (int) (j ^ (j >>> 32));
        L2.H = chat;
        L2.I = pg3Var;
        return L2;
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        tg3 tg3Var = (tg3) view;
        tg3Var.setDialogCellDelegate((pg3) fdcVar.I);
        Object obj = fdcVar.H;
        boolean z2 = true;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            tg3Var.R0 = ae2.e0(bgc.t0, chat);
            TLRPC.Dialog S0 = fg7.s1(bgc.t0).S0(-chat.id);
            if (S0 != null) {
                z2 = false;
            }
            tg3Var.Q0 = z2;
            if (S0 != null) {
                tg3Var.setCustomMessageWithoutRebuild(null);
                tg3Var.f0(S0, 0, 0);
                return;
            }
            tg3Var.setCustomMessageWithoutRebuild(ve6.G(chat.participants_count, "Members", new Object[0]));
            tg3Var.e0(-chat.id, null, 0, false, false);
        } else if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            tg3Var.R0 = ae2.f0(bgc.t0, user);
            TLRPC.Dialog S02 = fg7.s1(bgc.t0).S0(user.id);
            if (S02 != null) {
                z2 = false;
            }
            tg3Var.Q0 = z2;
            if (S02 != null) {
                tg3Var.setCustomMessageWithoutRebuild(null);
                tg3Var.f0(S02, 0, 0);
                return;
            }
            tg3Var.setCustomMessageWithoutRebuild(ve6.M0(2131753141, null));
            tg3Var.e0(user.id, null, 0, false, false);
        }
    }

    @Override
    public final boolean c(fdc fdcVar, fdc fdcVar2) {
        if (fdcVar.d == fdcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        tg3 tg3Var = new tg3(null, context, false, i, ysbVar);
        tg3Var.P0 = true;
        return tg3Var;
    }

    @Override
    public final boolean e(fdc fdcVar, fdc fdcVar2) {
        if (fdcVar.d == fdcVar2.d) {
            return true;
        }
        return false;
    }
}
