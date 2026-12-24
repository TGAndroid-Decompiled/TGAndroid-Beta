package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ut2 extends gtc {
    static {
        gtc.h(new gtc());
    }

    public static htc i(up7 up7Var, yl3 yl3Var) {
        long j;
        TLRPC.User user = up7Var.c;
        if (user != null) {
            htc M = htc.M(ut2.class);
            long j2 = user.id;
            M.C = j2;
            M.d = (int) (j2 ^ (j2 >>> 32));
            M.H = user;
            M.I = yl3Var;
            return M;
        }
        TLRPC.Chat chat = up7Var.b;
        htc M2 = htc.M(ut2.class);
        if (chat != null) {
            j = -chat.id;
        } else {
            j = 0;
        }
        M2.C = j;
        M2.d = (int) (j ^ (j >>> 32));
        M2.H = chat;
        M2.I = yl3Var;
        return M2;
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        cm3 cm3Var = (cm3) view;
        cm3Var.setDialogCellDelegate((yl3) htcVar.I);
        Object obj = htcVar.H;
        boolean z2 = true;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            cm3Var.T0 = hh2.e0(hwc.w0, chat);
            TLRPC.Dialog T0 = pq7.v1(hwc.w0).T0(-chat.id);
            if (T0 != null) {
                z2 = false;
            }
            cm3Var.S0 = z2;
            if (T0 != null) {
                cm3Var.setCustomMessageWithoutRebuild(null);
                cm3Var.c0(T0, 0, 0);
                return;
            }
            cm3Var.setCustomMessageWithoutRebuild(xo6.G(chat.participants_count, "Members", new Object[0]));
            cm3Var.b0(-chat.id, null, 0, false, false);
        } else if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            cm3Var.T0 = hh2.f0(hwc.w0, user);
            TLRPC.Dialog T02 = pq7.v1(hwc.w0).T0(user.id);
            if (T02 != null) {
                z2 = false;
            }
            cm3Var.S0 = z2;
            if (T02 != null) {
                cm3Var.setCustomMessageWithoutRebuild(null);
                cm3Var.c0(T02, 0, 0);
                return;
            }
            cm3Var.setCustomMessageWithoutRebuild(xo6.M0(2131753111, null));
            cm3Var.b0(user.id, null, 0, false, false);
        }
    }

    @Override
    public final boolean c(htc htcVar, htc htcVar2) {
        if (htcVar.d == htcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        cm3 cm3Var = new cm3(null, context, false, i, h8cVar);
        cm3Var.R0 = true;
        return cm3Var;
    }

    @Override
    public final boolean e(htc htcVar, htc htcVar2) {
        if (htcVar.d == htcVar2.d) {
            return true;
        }
        return false;
    }
}
