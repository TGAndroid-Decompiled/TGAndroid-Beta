package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ss1 extends db2 {
    public final zw1 E0;

    public ss1(zw1 zw1Var, Context context, zw1 zw1Var2, boolean z, f6c f6cVar) {
        super(context, zw1Var2, z, f6cVar);
        this.E0 = zw1Var;
    }

    @Override
    public final boolean a() {
        boolean z;
        zw1 zw1Var = this.E0;
        if (!zw1Var.vb && !zw1Var.isInPreviewMode()) {
            z = ((e) zw1Var).inBubbleMode;
            if (!z && zw1Var.n0 != null && !zw1Var.K3) {
                if ((!zw1Var.n8() || zw1Var.A4) && !muc.B(zw1Var.f)) {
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
        zw1 zw1Var = this.E0;
        TLRPC.User user = zw1Var.f;
        if (user != null && user.linked_community_id != 0) {
            zw1Var.showDialog(new ns2(zw1Var, zw1Var.f.linked_community_id, null, null));
            return true;
        }
        TLRPC.Chat chat = zw1Var.e;
        if (chat != null && chat.linked_community_id != 0) {
            zw1Var.showDialog(new ns2(zw1Var, zw1Var.e.linked_community_id, null, null));
            return true;
        }
        return false;
    }

    @Override
    public final void f() {
        String str;
        zw1 zw1Var = this.E0;
        if (zw1Var.m8()) {
            str = "";
        } else {
            str = null;
        }
        zw1Var.Fa(str);
    }

    @Override
    public final boolean o() {
        if (this.E0.j4 == 3) {
            return true;
        }
        return false;
    }
}
