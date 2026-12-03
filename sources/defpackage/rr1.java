package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class rr1 extends t92 {
    public final bw1 B0;

    public rr1(bw1 bw1Var, Context context, bw1 bw1Var2, boolean z, rtb rtbVar) {
        super(context, bw1Var2, z, rtbVar);
        this.B0 = bw1Var;
    }

    @Override
    public final boolean a() {
        boolean z;
        bw1 bw1Var = this.B0;
        if (!bw1Var.ob && !bw1Var.isInPreviewMode()) {
            z = ((e) bw1Var).inBubbleMode;
            if (!z && bw1Var.k0 != null && !bw1Var.H3) {
                if (!bw1Var.j8() || bw1Var.x4) {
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
        bw1 bw1Var = this.B0;
        TLRPC.User user = bw1Var.f;
        if (user != null && user.linked_community_id != 0) {
            bw1Var.showDialog(new nq2(bw1Var, bw1Var.f.linked_community_id, null, null));
            return true;
        }
        TLRPC.Chat chat = bw1Var.e;
        if (chat != null && chat.linked_community_id != 0) {
            bw1Var.showDialog(new nq2(bw1Var, bw1Var.e.linked_community_id, null, null));
            return true;
        }
        return false;
    }

    @Override
    public final void f() {
        String str;
        bw1 bw1Var = this.B0;
        if (bw1Var.i8()) {
            str = "";
        } else {
            str = null;
        }
        bw1Var.Ba(str);
    }

    @Override
    public final boolean o() {
        if (this.B0.g4 == 3) {
            return true;
        }
        return false;
    }
}
