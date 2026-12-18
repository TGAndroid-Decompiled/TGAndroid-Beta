package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class rs2 extends yqc {
    static {
        yqc.h(new yqc());
    }

    public static zqc i(jo7 jo7Var, uk3 uk3Var) {
        long j;
        TLRPC.User user = jo7Var.c;
        if (user != null) {
            zqc M = zqc.M(rs2.class);
            long j2 = user.id;
            M.C = j2;
            M.d = (int) (j2 ^ (j2 >>> 32));
            M.H = user;
            M.I = uk3Var;
            return M;
        }
        TLRPC.Chat chat = jo7Var.b;
        zqc M2 = zqc.M(rs2.class);
        if (chat != null) {
            j = -chat.id;
        } else {
            j = 0;
        }
        M2.C = j;
        M2.d = (int) (j ^ (j >>> 32));
        M2.H = chat;
        M2.I = uk3Var;
        return M2;
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        yk3 yk3Var = (yk3) view;
        yk3Var.setDialogCellDelegate((uk3) zqcVar.I);
        Object obj = zqcVar.H;
        boolean z2 = true;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            yk3Var.T0 = dg2.e0(ztc.w0, chat);
            TLRPC.Dialog S0 = ep7.s1(ztc.w0).S0(-chat.id);
            if (S0 != null) {
                z2 = false;
            }
            yk3Var.S0 = z2;
            if (S0 != null) {
                yk3Var.setCustomMessageWithoutRebuild(null);
                yk3Var.d0(S0, 0, 0);
                return;
            }
            yk3Var.setCustomMessageWithoutRebuild(on6.G(chat.participants_count, "Members", new Object[0]));
            yk3Var.c0(-chat.id, null, 0, false, false);
        } else if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            yk3Var.T0 = dg2.f0(ztc.w0, user);
            TLRPC.Dialog S02 = ep7.s1(ztc.w0).S0(user.id);
            if (S02 != null) {
                z2 = false;
            }
            yk3Var.S0 = z2;
            if (S02 != null) {
                yk3Var.setCustomMessageWithoutRebuild(null);
                yk3Var.d0(S02, 0, 0);
                return;
            }
            yk3Var.setCustomMessageWithoutRebuild(on6.M0(2131753143, null));
            yk3Var.c0(user.id, null, 0, false, false);
        }
    }

    @Override
    public final boolean c(zqc zqcVar, zqc zqcVar2) {
        if (zqcVar.d == zqcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        yk3 yk3Var = new yk3(null, context, false, i, f6cVar);
        yk3Var.R0 = true;
        return yk3Var;
    }

    @Override
    public final boolean e(zqc zqcVar, zqc zqcVar2) {
        if (zqcVar.d == zqcVar2.d) {
            return true;
        }
        return false;
    }
}
