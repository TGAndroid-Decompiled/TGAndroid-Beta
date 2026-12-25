package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class st2 extends xrc {
    static {
        xrc.h(new xrc());
    }

    public static yrc i(hp7 hp7Var, wl3 wl3Var) {
        long j;
        TLRPC.User user = hp7Var.c;
        if (user != null) {
            yrc M = yrc.M(st2.class);
            long j2 = user.id;
            M.C = j2;
            M.d = (int) (j2 ^ (j2 >>> 32));
            M.H = user;
            M.I = wl3Var;
            return M;
        }
        TLRPC.Chat chat = hp7Var.b;
        yrc M2 = yrc.M(st2.class);
        if (chat != null) {
            j = -chat.id;
        } else {
            j = 0;
        }
        M2.C = j;
        M2.d = (int) (j ^ (j >>> 32));
        M2.H = chat;
        M2.I = wl3Var;
        return M2;
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        am3 am3Var = (am3) view;
        am3Var.setDialogCellDelegate((wl3) yrcVar.I);
        Object obj = yrcVar.H;
        boolean z2 = true;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            am3Var.T0 = fh2.e0(yuc.w0, chat);
            TLRPC.Dialog U0 = cq7.w1(yuc.w0).U0(-chat.id);
            if (U0 != null) {
                z2 = false;
            }
            am3Var.S0 = z2;
            if (U0 != null) {
                am3Var.setCustomMessageWithoutRebuild(null);
                am3Var.c0(U0, 0, 0);
                return;
            }
            am3Var.setCustomMessageWithoutRebuild(uo6.G(chat.participants_count, "Members", new Object[0]));
            am3Var.b0(-chat.id, null, 0, false, false);
        } else if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            am3Var.T0 = fh2.f0(yuc.w0, user);
            TLRPC.Dialog U02 = cq7.w1(yuc.w0).U0(user.id);
            if (U02 != null) {
                z2 = false;
            }
            am3Var.S0 = z2;
            if (U02 != null) {
                am3Var.setCustomMessageWithoutRebuild(null);
                am3Var.c0(U02, 0, 0);
                return;
            }
            am3Var.setCustomMessageWithoutRebuild(uo6.M0(2131753111, null));
            am3Var.b0(user.id, null, 0, false, false);
        }
    }

    @Override
    public final boolean c(yrc yrcVar, yrc yrcVar2) {
        if (yrcVar.d == yrcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        am3 am3Var = new am3(null, context, false, i, z6cVar);
        am3Var.R0 = true;
        return am3Var;
    }

    @Override
    public final boolean e(yrc yrcVar, yrc yrcVar2) {
        if (yrcVar.d == yrcVar2.d) {
            return true;
        }
        return false;
    }
}
