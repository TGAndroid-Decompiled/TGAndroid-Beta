package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class kt1 extends wb2 {
    public final rx1 E0;

    public kt1(rx1 rx1Var, Context context, rx1 rx1Var2, boolean z, krd krdVar) {
        super(context, rx1Var2, z, krdVar);
        this.E0 = rx1Var;
    }

    @Override
    public final boolean a() {
        boolean z;
        rx1 rx1Var = this.E0;
        if (!rx1Var.yb && !rx1Var.isInPreviewMode()) {
            z = ((e) rx1Var).inBubbleMode;
            if (!z && rx1Var.o0 != null && !rx1Var.L3) {
                if ((!rx1Var.u8() || rx1Var.B4) && !zfe.B(rx1Var.f)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean d() {
        rx1 rx1Var = this.E0;
        TLRPC.User user = rx1Var.f;
        if (user != null && user.linked_community_id != 0) {
            rx1Var.showDialog(new it2(rx1Var, rx1Var.f.linked_community_id, null, null));
            return true;
        }
        TLRPC.Chat chat = rx1Var.e;
        if (chat != null && chat.linked_community_id != 0) {
            rx1Var.showDialog(new it2(rx1Var, rx1Var.e.linked_community_id, null, null));
            return true;
        }
        return false;
    }

    @Override
    public final void f() {
        String str;
        rx1 rx1Var = this.E0;
        if (rx1Var.t8()) {
            str = "";
        } else {
            str = null;
        }
        rx1Var.Ma(str);
    }

    @Override
    public final boolean o() {
        if (this.E0.k4 == 3) {
            return true;
        }
        return false;
    }
}
