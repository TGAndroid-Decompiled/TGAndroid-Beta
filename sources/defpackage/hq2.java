package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class hq2 extends dbc {
    static {
        dbc.h(new dbc());
    }

    public static ebc i(de7 de7Var, tg3 tg3Var) {
        long j;
        TLRPC.User user = de7Var.c;
        if (user != null) {
            ebc K = ebc.K(hq2.class);
            long j2 = user.id;
            K.C = j2;
            K.d = (int) (j2 ^ (j2 >>> 32));
            K.H = user;
            K.I = tg3Var;
            return K;
        }
        TLRPC.Chat chat = de7Var.b;
        ebc K2 = ebc.K(hq2.class);
        if (chat != null) {
            j = -chat.id;
        } else {
            j = 0;
        }
        K2.C = j;
        K2.d = (int) (j ^ (j >>> 32));
        K2.H = chat;
        K2.I = tg3Var;
        return K2;
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        xg3 xg3Var = (xg3) view;
        xg3Var.setDialogCellDelegate((tg3) ebcVar.I);
        Object obj = ebcVar.H;
        boolean z2 = true;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            xg3Var.R0 = de2.e0(aec.t0, chat);
            TLRPC.Dialog T0 = ye7.t1(aec.t0).T0(-chat.id);
            if (T0 != null) {
                z2 = false;
            }
            xg3Var.Q0 = z2;
            if (T0 != null) {
                xg3Var.setCustomMessageWithoutRebuild(null);
                xg3Var.g0(T0, 0, 0);
                return;
            }
            xg3Var.setCustomMessageWithoutRebuild(nd6.G(chat.participants_count, "Members", new Object[0]));
            xg3Var.f0(-chat.id, null, 0, false, false);
        } else if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            xg3Var.R0 = de2.f0(aec.t0, user);
            TLRPC.Dialog T02 = ye7.t1(aec.t0).T0(user.id);
            if (T02 != null) {
                z2 = false;
            }
            xg3Var.Q0 = z2;
            if (T02 != null) {
                xg3Var.setCustomMessageWithoutRebuild(null);
                xg3Var.g0(T02, 0, 0);
                return;
            }
            xg3Var.setCustomMessageWithoutRebuild(nd6.M0(2131753117, null));
            xg3Var.f0(user.id, null, 0, false, false);
        }
    }

    @Override
    public final boolean c(ebc ebcVar, ebc ebcVar2) {
        if (ebcVar.d == ebcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        xg3 xg3Var = new xg3(null, context, false, i, wqbVar);
        xg3Var.P0 = true;
        return xg3Var;
    }

    @Override
    public final boolean e(ebc ebcVar, ebc ebcVar2) {
        if (ebcVar.d == ebcVar2.d) {
            return true;
        }
        return false;
    }
}
