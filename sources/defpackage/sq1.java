package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class sq1 extends l82 {
    public final cv1 B0;

    public sq1(cv1 cv1Var, Context context, cv1 cv1Var2, boolean z, kqb kqbVar) {
        super(context, cv1Var2, z, kqbVar);
        this.B0 = cv1Var;
    }

    @Override
    public final boolean a() {
        boolean z;
        cv1 cv1Var = this.B0;
        if (!cv1Var.nb && !cv1Var.isInPreviewMode()) {
            z = ((e) cv1Var).inBubbleMode;
            if (!z && cv1Var.k0 != null && !cv1Var.H3) {
                if (!cv1Var.j8() || cv1Var.x4) {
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
        cv1 cv1Var = this.B0;
        TLRPC.User user = cv1Var.f;
        if (user != null && user.linked_community_id != 0) {
            cv1Var.showDialog(new gp2(cv1Var, cv1Var.f.linked_community_id, null, null));
            return true;
        }
        TLRPC.Chat chat = cv1Var.e;
        if (chat != null && chat.linked_community_id != 0) {
            cv1Var.showDialog(new gp2(cv1Var, cv1Var.e.linked_community_id, null, null));
            return true;
        }
        return false;
    }

    @Override
    public final void f() {
        String str;
        cv1 cv1Var = this.B0;
        if (cv1Var.i8()) {
            str = "";
        } else {
            str = null;
        }
        cv1Var.Ba(str);
    }

    @Override
    public final boolean o() {
        if (this.B0.g4 == 3) {
            return true;
        }
        return false;
    }
}
