package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class lp2 extends zbc {
    static {
        zbc.h(new zbc());
    }

    public static acc i(je7 je7Var, wf3 wf3Var) {
        long j;
        TLRPC.User user = je7Var.c;
        if (user != null) {
            acc K = acc.K(lp2.class);
            long j2 = user.id;
            K.C = j2;
            K.d = (int) (j2 ^ (j2 >>> 32));
            K.H = user;
            K.I = wf3Var;
            return K;
        }
        TLRPC.Chat chat = je7Var.b;
        acc K2 = acc.K(lp2.class);
        if (chat != null) {
            j = -chat.id;
        } else {
            j = 0;
        }
        K2.C = j;
        K2.d = (int) (j ^ (j >>> 32));
        K2.H = chat;
        K2.I = wf3Var;
        return K2;
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        ag3 ag3Var = (ag3) view;
        ag3Var.setDialogCellDelegate((wf3) accVar.I);
        Object obj = accVar.H;
        boolean z2 = true;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            ag3Var.R0 = gd2.e0(wec.t0, chat);
            TLRPC.Dialog S0 = ef7.s1(wec.t0).S0(-chat.id);
            if (S0 != null) {
                z2 = false;
            }
            ag3Var.Q0 = z2;
            if (S0 != null) {
                ag3Var.setCustomMessageWithoutRebuild(null);
                ag3Var.g0(S0, 0, 0);
                return;
            }
            ag3Var.setCustomMessageWithoutRebuild(xd6.G(chat.participants_count, "Members", new Object[0]));
            ag3Var.f0(-chat.id, null, 0, false, false);
        } else if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            ag3Var.R0 = gd2.f0(wec.t0, user);
            TLRPC.Dialog S02 = ef7.s1(wec.t0).S0(user.id);
            if (S02 != null) {
                z2 = false;
            }
            ag3Var.Q0 = z2;
            if (S02 != null) {
                ag3Var.setCustomMessageWithoutRebuild(null);
                ag3Var.g0(S02, 0, 0);
                return;
            }
            ag3Var.setCustomMessageWithoutRebuild(xd6.M0(2131753141, null));
            ag3Var.f0(user.id, null, 0, false, false);
        }
    }

    @Override
    public final boolean c(acc accVar, acc accVar2) {
        if (accVar.d == accVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        ag3 ag3Var = new ag3(null, context, false, i, trbVar);
        ag3Var.P0 = true;
        return ag3Var;
    }

    @Override
    public final boolean e(acc accVar, acc accVar2) {
        if (accVar.d == accVar2.d) {
            return true;
        }
        return false;
    }
}
