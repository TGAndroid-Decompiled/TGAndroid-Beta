package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class er1 extends g92 {
    public final ov1 B0;

    public er1(ov1 ov1Var, Context context, ov1 ov1Var2, boolean z, ysb ysbVar) {
        super(context, ov1Var2, z, ysbVar);
        this.B0 = ov1Var;
    }

    @Override
    public final boolean a() {
        boolean z;
        ov1 ov1Var = this.B0;
        if (!ov1Var.ob && !ov1Var.isInPreviewMode()) {
            z = ((e) ov1Var).inBubbleMode;
            if (!z && ov1Var.k0 != null && !ov1Var.H3) {
                if (!ov1Var.i8() || ov1Var.x4) {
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
        ov1 ov1Var = this.B0;
        TLRPC.User user = ov1Var.f;
        if (user != null && user.linked_community_id != 0) {
            ov1Var.showDialog(new aq2(ov1Var, ov1Var.f.linked_community_id, null, null));
            return true;
        }
        TLRPC.Chat chat = ov1Var.e;
        if (chat != null && chat.linked_community_id != 0) {
            ov1Var.showDialog(new aq2(ov1Var, ov1Var.e.linked_community_id, null, null));
            return true;
        }
        return false;
    }

    @Override
    public final void f() {
        String str;
        ov1 ov1Var = this.B0;
        if (ov1Var.h8()) {
            str = "";
        } else {
            str = null;
        }
        ov1Var.Aa(str);
    }

    @Override
    public final boolean o() {
        if (this.B0.g4 == 3) {
            return true;
        }
        return false;
    }
}
