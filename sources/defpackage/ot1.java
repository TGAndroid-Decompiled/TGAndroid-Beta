package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ot1 extends cc2 {
    public final wx1 E0;

    public ot1(wx1 wx1Var, Context context, wx1 wx1Var2, boolean z, z6c z6cVar) {
        super(context, wx1Var2, z, z6cVar);
        this.E0 = wx1Var;
    }

    @Override
    public final boolean a() {
        boolean z;
        wx1 wx1Var = this.E0;
        if (!wx1Var.xb && !wx1Var.isInPreviewMode()) {
            z = ((e) wx1Var).inBubbleMode;
            if (!z && wx1Var.o0 != null && !wx1Var.L3) {
                if ((!wx1Var.r8() || wx1Var.B4) && !lvc.B(wx1Var.f)) {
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
        wx1 wx1Var = this.E0;
        TLRPC.User user = wx1Var.f;
        if (user != null && user.linked_community_id != 0) {
            wx1Var.showDialog(new ot2(wx1Var, wx1Var.f.linked_community_id, null, null));
            return true;
        }
        TLRPC.Chat chat = wx1Var.e;
        if (chat != null && chat.linked_community_id != 0) {
            wx1Var.showDialog(new ot2(wx1Var, wx1Var.e.linked_community_id, null, null));
            return true;
        }
        return false;
    }

    @Override
    public final void f() {
        String str;
        wx1 wx1Var = this.E0;
        if (wx1Var.q8()) {
            str = "";
        } else {
            str = null;
        }
        wx1Var.Ja(str);
    }

    @Override
    public final boolean o() {
        if (this.E0.k4 == 3) {
            return true;
        }
        return false;
    }
}
