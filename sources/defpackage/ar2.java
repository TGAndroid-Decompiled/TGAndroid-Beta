package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ar2 extends fgc {
    static {
        fgc.h(new fgc());
    }

    public static ggc i(ph7 ph7Var, th3 th3Var) {
        long j;
        TLRPC.User user = ph7Var.c;
        if (user != null) {
            ggc L = ggc.L(ar2.class);
            long j2 = user.id;
            L.C = j2;
            L.d = (int) (j2 ^ (j2 >>> 32));
            L.H = user;
            L.I = th3Var;
            return L;
        }
        TLRPC.Chat chat = ph7Var.b;
        ggc L2 = ggc.L(ar2.class);
        if (chat != null) {
            j = -chat.id;
        } else {
            j = 0;
        }
        L2.C = j;
        L2.d = (int) (j ^ (j >>> 32));
        L2.H = chat;
        L2.I = th3Var;
        return L2;
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        xh3 xh3Var = (xh3) view;
        xh3Var.setDialogCellDelegate((th3) ggcVar.I);
        Object obj = ggcVar.H;
        boolean z2 = true;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            xh3Var.Q0 = ve2.e0(djc.t0, chat);
            TLRPC.Dialog S0 = li7.s1(djc.t0).S0(-chat.id);
            if (S0 != null) {
                z2 = false;
            }
            xh3Var.P0 = z2;
            if (S0 != null) {
                xh3Var.setCustomMessageWithoutRebuild(null);
                xh3Var.e0(S0, 0, 0);
                return;
            }
            xh3Var.setCustomMessageWithoutRebuild(jh6.G(chat.participants_count, "Members", new Object[0]));
            xh3Var.d0(-chat.id, null, 0, false, false);
        } else if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            xh3Var.Q0 = ve2.f0(djc.t0, user);
            TLRPC.Dialog S02 = li7.s1(djc.t0).S0(user.id);
            if (S02 != null) {
                z2 = false;
            }
            xh3Var.P0 = z2;
            if (S02 != null) {
                xh3Var.setCustomMessageWithoutRebuild(null);
                xh3Var.e0(S02, 0, 0);
                return;
            }
            xh3Var.setCustomMessageWithoutRebuild(jh6.M0(2131753143, null));
            xh3Var.d0(user.id, null, 0, false, false);
        }
    }

    @Override
    public final boolean c(ggc ggcVar, ggc ggcVar2) {
        if (ggcVar.d == ggcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        xh3 xh3Var = new xh3(null, context, false, i, ewbVar);
        xh3Var.O0 = true;
        return xh3Var;
    }

    @Override
    public final boolean e(ggc ggcVar, ggc ggcVar2) {
        if (ggcVar.d == ggcVar2.d) {
            return true;
        }
        return false;
    }
}
