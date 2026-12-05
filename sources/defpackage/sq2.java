package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class sq2 extends qfc {
    static {
        qfc.h(new qfc());
    }

    public static rfc i(pg7 pg7Var, ih3 ih3Var) {
        long j;
        TLRPC.User user = pg7Var.c;
        if (user != null) {
            rfc L = rfc.L(sq2.class);
            long j2 = user.id;
            L.C = j2;
            L.d = (int) (j2 ^ (j2 >>> 32));
            L.H = user;
            L.I = ih3Var;
            return L;
        }
        TLRPC.Chat chat = pg7Var.b;
        rfc L2 = rfc.L(sq2.class);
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
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        mh3 mh3Var = (mh3) view;
        mh3Var.setDialogCellDelegate((ih3) rfcVar.I);
        Object obj = rfcVar.H;
        boolean z2 = true;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            mh3Var.R0 = ne2.e0(nic.t0, chat);
            TLRPC.Dialog S0 = kh7.s1(nic.t0).S0(-chat.id);
            if (S0 != null) {
                z2 = false;
            }
            mh3Var.Q0 = z2;
            if (S0 != null) {
                mh3Var.setCustomMessageWithoutRebuild(null);
                mh3Var.f0(S0, 0, 0);
                return;
            }
            mh3Var.setCustomMessageWithoutRebuild(ag6.G(chat.participants_count, "Members", new Object[0]));
            mh3Var.e0(-chat.id, null, 0, false, false);
        } else if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            mh3Var.R0 = ne2.f0(nic.t0, user);
            TLRPC.Dialog S02 = kh7.s1(nic.t0).S0(user.id);
            if (S02 != null) {
                z2 = false;
            }
            mh3Var.Q0 = z2;
            if (S02 != null) {
                mh3Var.setCustomMessageWithoutRebuild(null);
                mh3Var.f0(S02, 0, 0);
                return;
            }
            mh3Var.setCustomMessageWithoutRebuild(ag6.M0(2131753141, null));
            mh3Var.e0(user.id, null, 0, false, false);
        }
    }

    @Override
    public final boolean c(rfc rfcVar, rfc rfcVar2) {
        if (rfcVar.d == rfcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        mh3 mh3Var = new mh3(null, context, false, i, hvbVar);
        mh3Var.P0 = true;
        return mh3Var;
    }

    @Override
    public final boolean e(rfc rfcVar, rfc rfcVar2) {
        if (rfcVar.d == rfcVar2.d) {
            return true;
        }
        return false;
    }
}
