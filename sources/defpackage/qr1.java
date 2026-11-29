package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class qr1 extends i92 {
    public final zv1 B0;

    public qr1(zv1 zv1Var, Context context, zv1 zv1Var2, boolean z, wqb wqbVar) {
        super(context, zv1Var2, z, wqbVar);
        this.B0 = zv1Var;
    }

    @Override
    public final boolean a() {
        boolean z;
        zv1 zv1Var = this.B0;
        if (!zv1Var.nb && !zv1Var.isInPreviewMode()) {
            z = ((e) zv1Var).inBubbleMode;
            if (!z && zv1Var.k0 != null && !zv1Var.H3) {
                if (!zv1Var.k8() || zv1Var.x4) {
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
        zv1 zv1Var = this.B0;
        TLRPC.User user = zv1Var.f;
        if (user != null && user.linked_community_id != 0) {
            zv1Var.showDialog(new dq2(zv1Var, zv1Var.f.linked_community_id, null, null));
            return true;
        }
        TLRPC.Chat chat = zv1Var.e;
        if (chat != null && chat.linked_community_id != 0) {
            zv1Var.showDialog(new dq2(zv1Var, zv1Var.e.linked_community_id, null, null));
            return true;
        }
        return false;
    }

    @Override
    public final void f() {
        String str;
        zv1 zv1Var = this.B0;
        if (zv1Var.j8()) {
            str = "";
        } else {
            str = null;
        }
        zv1Var.Ca(str);
    }

    @Override
    public final boolean o() {
        if (this.B0.g4 == 3) {
            return true;
        }
        return false;
    }
}
