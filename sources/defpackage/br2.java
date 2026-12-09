package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class br2 extends rgc {
    static {
        rgc.h(new rgc());
    }

    public static sgc i(ci7 ci7Var, uh3 uh3Var) {
        long j;
        TLRPC.User user = ci7Var.c;
        if (user != null) {
            sgc L = sgc.L(br2.class);
            long j2 = user.id;
            L.C = j2;
            L.d = (int) (j2 ^ (j2 >>> 32));
            L.H = user;
            L.I = uh3Var;
            return L;
        }
        TLRPC.Chat chat = ci7Var.b;
        sgc L2 = sgc.L(br2.class);
        if (chat != null) {
            j = -chat.id;
        } else {
            j = 0;
        }
        L2.C = j;
        L2.d = (int) (j ^ (j >>> 32));
        L2.H = chat;
        L2.I = uh3Var;
        return L2;
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        yh3 yh3Var = (yh3) view;
        yh3Var.setDialogCellDelegate((uh3) sgcVar.I);
        Object obj = sgcVar.H;
        boolean z2 = true;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            yh3Var.Q0 = we2.e0(njc.t0, chat);
            TLRPC.Dialog S0 = xi7.s1(njc.t0).S0(-chat.id);
            if (S0 != null) {
                z2 = false;
            }
            yh3Var.P0 = z2;
            if (S0 != null) {
                yh3Var.setCustomMessageWithoutRebuild(null);
                yh3Var.e0(S0, 0, 0);
                return;
            }
            yh3Var.setCustomMessageWithoutRebuild(kh6.G(chat.participants_count, "Members", new Object[0]));
            yh3Var.d0(-chat.id, null, 0, false, false);
        } else if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            yh3Var.Q0 = we2.f0(njc.t0, user);
            TLRPC.Dialog S02 = xi7.s1(njc.t0).S0(user.id);
            if (S02 != null) {
                z2 = false;
            }
            yh3Var.P0 = z2;
            if (S02 != null) {
                yh3Var.setCustomMessageWithoutRebuild(null);
                yh3Var.e0(S02, 0, 0);
                return;
            }
            yh3Var.setCustomMessageWithoutRebuild(kh6.M0(2131753142, null));
            yh3Var.d0(user.id, null, 0, false, false);
        }
    }

    @Override
    public final boolean c(sgc sgcVar, sgc sgcVar2) {
        if (sgcVar.d == sgcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        yh3 yh3Var = new yh3(null, context, false, i, iwbVar);
        yh3Var.O0 = true;
        return yh3Var;
    }

    @Override
    public final boolean e(sgc sgcVar, sgc sgcVar2) {
        if (sgcVar.d == sgcVar2.d) {
            return true;
        }
        return false;
    }
}
