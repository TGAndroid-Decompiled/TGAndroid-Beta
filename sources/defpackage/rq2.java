package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class rq2 extends bec {
    static {
        bec.h(new bec());
    }

    public static cec i(eg7 eg7Var, ih3 ih3Var) {
        long j;
        TLRPC.User user = eg7Var.c;
        if (user != null) {
            cec L = cec.L(rq2.class);
            long j2 = user.id;
            L.C = j2;
            L.d = (int) (j2 ^ (j2 >>> 32));
            L.H = user;
            L.I = ih3Var;
            return L;
        }
        TLRPC.Chat chat = eg7Var.b;
        cec L2 = cec.L(rq2.class);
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
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        mh3 mh3Var = (mh3) view;
        mh3Var.setDialogCellDelegate((ih3) cecVar.I);
        Object obj = cecVar.H;
        boolean z2 = true;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            mh3Var.R0 = ne2.e0(ygc.t0, chat);
            TLRPC.Dialog S0 = zg7.s1(ygc.t0).S0(-chat.id);
            if (S0 != null) {
                z2 = false;
            }
            mh3Var.Q0 = z2;
            if (S0 != null) {
                mh3Var.setCustomMessageWithoutRebuild(null);
                mh3Var.g0(S0, 0, 0);
                return;
            }
            mh3Var.setCustomMessageWithoutRebuild(pf6.G(chat.participants_count, "Members", new Object[0]));
            mh3Var.f0(-chat.id, null, 0, false, false);
        } else if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            mh3Var.R0 = ne2.f0(ygc.t0, user);
            TLRPC.Dialog S02 = zg7.s1(ygc.t0).S0(user.id);
            if (S02 != null) {
                z2 = false;
            }
            mh3Var.Q0 = z2;
            if (S02 != null) {
                mh3Var.setCustomMessageWithoutRebuild(null);
                mh3Var.g0(S02, 0, 0);
                return;
            }
            mh3Var.setCustomMessageWithoutRebuild(pf6.M0(2131753141, null));
            mh3Var.f0(user.id, null, 0, false, false);
        }
    }

    @Override
    public final boolean c(cec cecVar, cec cecVar2) {
        if (cecVar.d == cecVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        mh3 mh3Var = new mh3(null, context, false, i, stbVar);
        mh3Var.P0 = true;
        return mh3Var;
    }

    @Override
    public final boolean e(cec cecVar, cec cecVar2) {
        if (cecVar.d == cecVar2.d) {
            return true;
        }
        return false;
    }
}
