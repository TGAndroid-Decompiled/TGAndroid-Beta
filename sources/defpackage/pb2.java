package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class pb2 extends n36 {
    public final Context x;
    public final tb2 y;

    public pb2(tb2 tb2Var, Context context, TLRPC.Chat chat, Context context2) {
        super(context, chat);
        this.y = tb2Var;
        this.x = context2;
    }

    @Override
    public final boolean a(final boolean z, l36 l36Var) {
        TLRPC.ChatFull chatFull;
        int i;
        String str;
        k0c k0cVar;
        tb2 tb2Var = this.y;
        if (!tb2Var.W || (chatFull = tb2Var.Z) == null || (i = chatFull.invitesCount) == 0) {
            return true;
        }
        if (tb2Var.b0) {
            if (z) {
                str = "ApproveNewMembersEnableForLinksChannel";
            } else {
                str = "ApproveNewMembersDisableForLinksChannel";
            }
        } else if (z) {
            str = "ApproveNewMembersEnableForLinks";
        } else {
            str = "ApproveNewMembersDisableForLinks";
        }
        Context context = this.x;
        k0cVar = ((e) tb2Var).resourceProvider;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, context);
        String M0 = wi6.M0(2131754189, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = bm.W2(wi6.G(i, str, new Object[0]));
        alertDialog$Builder.j(wi6.M0(2131754191, null), new vd(this) {
            public final pb2 b;

            {
                this.b = this;
            }

            @Override
            public final void u(de deVar2, int i2) {
                byte b = r3;
                boolean z2 = z;
                pb2 pb2Var = this.b;
                switch (b) {
                    case 0:
                        pb2Var.setJoinRequest(z2);
                        pb2Var.y.X = true;
                        return;
                    default:
                        pb2Var.setJoinRequest(z2);
                        pb2Var.y.X = false;
                        return;
                }
            }
        });
        alertDialog$Builder.g(wi6.M0(2131754190, null), new vd(this) {
            public final pb2 b;

            {
                this.b = this;
            }

            @Override
            public final void u(de deVar2, int i2) {
                byte b = r3;
                boolean z2 = z;
                pb2 pb2Var = this.b;
                switch (b) {
                    case 0:
                        pb2Var.setJoinRequest(z2);
                        pb2Var.y.X = true;
                        return;
                    default:
                        pb2Var.setJoinRequest(z2);
                        pb2Var.y.X = false;
                        return;
                }
            }
        });
        tb2Var.showDialog(deVar);
        return false;
    }
}
