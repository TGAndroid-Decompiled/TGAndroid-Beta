package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class as1 extends aa2 {
    public final hw1 B0;

    public as1(hw1 hw1Var, Context context, hw1 hw1Var2, boolean z, ewb ewbVar) {
        super(context, hw1Var2, z, ewbVar);
        this.B0 = hw1Var;
    }

    @Override
    public final boolean a() {
        boolean z;
        hw1 hw1Var = this.B0;
        if (!hw1Var.sb && !hw1Var.isInPreviewMode()) {
            z = ((e) hw1Var).inBubbleMode;
            if (!z && hw1Var.k0 != null && !hw1Var.H3) {
                if ((!hw1Var.k8() || hw1Var.x4) && !rjc.B(hw1Var.f)) {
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
        hw1 hw1Var = this.B0;
        TLRPC.User user = hw1Var.f;
        if (user != null && user.linked_community_id != 0) {
            hw1Var.showDialog(new wq2(hw1Var, hw1Var.f.linked_community_id, null, null));
            return true;
        }
        TLRPC.Chat chat = hw1Var.e;
        if (chat != null && chat.linked_community_id != 0) {
            hw1Var.showDialog(new wq2(hw1Var, hw1Var.e.linked_community_id, null, null));
            return true;
        }
        return false;
    }

    @Override
    public final void f() {
        String str;
        hw1 hw1Var = this.B0;
        if (hw1Var.j8()) {
            str = "";
        } else {
            str = null;
        }
        hw1Var.Ca(str);
    }

    @Override
    public final boolean o() {
        if (this.B0.g4 == 3) {
            return true;
        }
        return false;
    }
}
