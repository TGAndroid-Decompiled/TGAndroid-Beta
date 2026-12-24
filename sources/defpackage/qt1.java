package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class qt1 extends ec2 {
    public final yx1 E0;

    public qt1(yx1 yx1Var, Context context, yx1 yx1Var2, boolean z, h8c h8cVar) {
        super(context, yx1Var2, z, h8cVar);
        this.E0 = yx1Var;
    }

    @Override
    public final boolean a() {
        boolean z;
        yx1 yx1Var = this.E0;
        if (!yx1Var.xb && !yx1Var.isInPreviewMode()) {
            z = ((e) yx1Var).inBubbleMode;
            if (!z && yx1Var.o0 != null && !yx1Var.L3) {
                if ((!yx1Var.q8() || yx1Var.B4) && !uwc.B(yx1Var.f)) {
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
        yx1 yx1Var = this.E0;
        TLRPC.User user = yx1Var.f;
        if (user != null && user.linked_community_id != 0) {
            yx1Var.showDialog(new qt2(yx1Var, yx1Var.f.linked_community_id, null, null));
            return true;
        }
        TLRPC.Chat chat = yx1Var.e;
        if (chat != null && chat.linked_community_id != 0) {
            yx1Var.showDialog(new qt2(yx1Var, yx1Var.e.linked_community_id, null, null));
            return true;
        }
        return false;
    }

    @Override
    public final void f() {
        String str;
        yx1 yx1Var = this.E0;
        if (yx1Var.p8()) {
            str = "";
        } else {
            str = null;
        }
        yx1Var.Ia(str);
    }

    @Override
    public final boolean o() {
        if (this.E0.k4 == 3) {
            return true;
        }
        return false;
    }
}
