package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class kp2 extends sac {
    static {
        sac.h(new sac());
    }

    public static tac i(hd7 hd7Var, tf3 tf3Var) {
        long j;
        TLRPC.User user = hd7Var.c;
        if (user != null) {
            tac K = tac.K(kp2.class);
            long j2 = user.id;
            K.C = j2;
            K.d = (int) (j2 ^ (j2 >>> 32));
            K.H = user;
            K.I = tf3Var;
            return K;
        }
        TLRPC.Chat chat = hd7Var.b;
        tac K2 = tac.K(kp2.class);
        if (chat != null) {
            j = -chat.id;
        } else {
            j = 0;
        }
        K2.C = j;
        K2.d = (int) (j ^ (j >>> 32));
        K2.H = chat;
        K2.I = tf3Var;
        return K2;
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        xf3 xf3Var = (xf3) view;
        xf3Var.setDialogCellDelegate((tf3) tacVar.I);
        Object obj = tacVar.H;
        boolean z2 = true;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            xf3Var.R0 = fd2.e0(pdc.t0, chat);
            TLRPC.Dialog S0 = ce7.s1(pdc.t0).S0(-chat.id);
            if (S0 != null) {
                z2 = false;
            }
            xf3Var.Q0 = z2;
            if (S0 != null) {
                xf3Var.setCustomMessageWithoutRebuild(null);
                xf3Var.f0(S0, 0, 0);
                return;
            }
            xf3Var.setCustomMessageWithoutRebuild(sc6.G(chat.participants_count, "Members", new Object[0]));
            xf3Var.e0(-chat.id, null, 0, false, false);
        } else if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            xf3Var.R0 = fd2.f0(pdc.t0, user);
            TLRPC.Dialog S02 = ce7.s1(pdc.t0).S0(user.id);
            if (S02 != null) {
                z2 = false;
            }
            xf3Var.Q0 = z2;
            if (S02 != null) {
                xf3Var.setCustomMessageWithoutRebuild(null);
                xf3Var.f0(S02, 0, 0);
                return;
            }
            xf3Var.setCustomMessageWithoutRebuild(sc6.M0(2131753141, null));
            xf3Var.e0(user.id, null, 0, false, false);
        }
    }

    @Override
    public final boolean c(tac tacVar, tac tacVar2) {
        if (tacVar.d == tacVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        xf3 xf3Var = new xf3(null, context, false, i, kqbVar);
        xf3Var.P0 = true;
        return xf3Var;
    }

    @Override
    public final boolean e(tac tacVar, tac tacVar2) {
        if (tacVar.d == tacVar2.d) {
            return true;
        }
        return false;
    }
}
