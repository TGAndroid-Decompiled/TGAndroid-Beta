package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class rq2 extends aec {
    static {
        aec.h(new aec());
    }

    public static bec i(dg7 dg7Var, ih3 ih3Var) {
        long j;
        TLRPC.User user = dg7Var.c;
        if (user != null) {
            bec L = bec.L(rq2.class);
            long j2 = user.id;
            L.C = j2;
            L.d = (int) (j2 ^ (j2 >>> 32));
            L.H = user;
            L.I = ih3Var;
            return L;
        }
        TLRPC.Chat chat = dg7Var.b;
        bec L2 = bec.L(rq2.class);
        if (chat != null) {
            j = -chat.id;
        } else {
            j = 0;
        }
        L2.C = j;
        L2.d = (int) (j ^ (j >>> 32));
        L2.H = chat;
        L2.I = ih3Var;
        return L2;
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        mh3 mh3Var = (mh3) view;
        mh3Var.setDialogCellDelegate((ih3) becVar.I);
        Object obj = becVar.H;
        boolean z2 = true;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            mh3Var.R0 = ne2.e0(xgc.t0, chat);
            TLRPC.Dialog S0 = yg7.s1(xgc.t0).S0(-chat.id);
            if (S0 != null) {
                z2 = false;
            }
            mh3Var.Q0 = z2;
            if (S0 != null) {
                mh3Var.setCustomMessageWithoutRebuild(null);
                mh3Var.g0(S0, 0, 0);
                return;
            }
            mh3Var.setCustomMessageWithoutRebuild(of6.G(chat.participants_count, "Members", new Object[0]));
            mh3Var.f0(-chat.id, null, 0, false, false);
        } else if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            mh3Var.R0 = ne2.f0(xgc.t0, user);
            TLRPC.Dialog S02 = yg7.s1(xgc.t0).S0(user.id);
            if (S02 != null) {
                z2 = false;
            }
            mh3Var.Q0 = z2;
            if (S02 != null) {
                mh3Var.setCustomMessageWithoutRebuild(null);
                mh3Var.g0(S02, 0, 0);
                return;
            }
            mh3Var.setCustomMessageWithoutRebuild(of6.M0(2131753141, null));
            mh3Var.f0(user.id, null, 0, false, false);
        }
    }

    @Override
    public final boolean c(bec becVar, bec becVar2) {
        if (becVar.d == becVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        mh3 mh3Var = new mh3(null, context, false, i, rtbVar);
        mh3Var.P0 = true;
        return mh3Var;
    }

    @Override
    public final boolean e(bec becVar, bec becVar2) {
        if (becVar.d == becVar2.d) {
            return true;
        }
        return false;
    }
}
