package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class cs1 extends ca2 {
    public final kw1 B0;

    public cs1(kw1 kw1Var, Context context, kw1 kw1Var2, boolean z, iwb iwbVar) {
        super(context, kw1Var2, z, iwbVar);
        this.B0 = kw1Var;
    }

    @Override
    public final boolean a() {
        boolean z;
        kw1 kw1Var = this.B0;
        if (!kw1Var.ob && !kw1Var.isInPreviewMode()) {
            z = ((e) kw1Var).inBubbleMode;
            if (!z && kw1Var.k0 != null && !kw1Var.H3) {
                if (!kw1Var.j8() || kw1Var.x4) {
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
        kw1 kw1Var = this.B0;
        TLRPC.User user = kw1Var.f;
        if (user != null && user.linked_community_id != 0) {
            kw1Var.showDialog(new xq2(kw1Var, kw1Var.f.linked_community_id, null, null));
            return true;
        }
        TLRPC.Chat chat = kw1Var.e;
        if (chat != null && chat.linked_community_id != 0) {
            kw1Var.showDialog(new xq2(kw1Var, kw1Var.e.linked_community_id, null, null));
            return true;
        }
        return false;
    }

    @Override
    public final void f() {
        String str;
        kw1 kw1Var = this.B0;
        if (kw1Var.i8()) {
            str = "";
        } else {
            str = null;
        }
        kw1Var.Ba(str);
    }

    @Override
    public final boolean o() {
        if (this.B0.g4 == 3) {
            return true;
        }
        return false;
    }
}
