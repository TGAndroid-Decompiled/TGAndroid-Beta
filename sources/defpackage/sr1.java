package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class sr1 extends u92 {
    public final cw1 B0;

    public sr1(cw1 cw1Var, Context context, cw1 cw1Var2, boolean z, stb stbVar) {
        super(context, cw1Var2, z, stbVar);
        this.B0 = cw1Var;
    }

    @Override
    public final boolean a() {
        boolean z;
        cw1 cw1Var = this.B0;
        if (!cw1Var.ob && !cw1Var.isInPreviewMode()) {
            z = ((e) cw1Var).inBubbleMode;
            if (!z && cw1Var.k0 != null && !cw1Var.H3) {
                if (!cw1Var.j8() || cw1Var.x4) {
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
        cw1 cw1Var = this.B0;
        TLRPC.User user = cw1Var.f;
        if (user != null && user.linked_community_id != 0) {
            cw1Var.showDialog(new oq2(cw1Var, cw1Var.f.linked_community_id, null, null));
            return true;
        }
        TLRPC.Chat chat = cw1Var.e;
        if (chat != null && chat.linked_community_id != 0) {
            cw1Var.showDialog(new oq2(cw1Var, cw1Var.e.linked_community_id, null, null));
            return true;
        }
        return false;
    }

    @Override
    public final void f() {
        String str;
        cw1 cw1Var = this.B0;
        if (cw1Var.i8()) {
            str = "";
        } else {
            str = null;
        }
        cw1Var.Ba(str);
    }

    @Override
    public final boolean o() {
        if (this.B0.g4 == 3) {
            return true;
        }
        return false;
    }
}
