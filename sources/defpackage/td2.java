package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class td2 extends m96 {
    public final Context x;
    public final xd2 y;

    public td2(xd2 xd2Var, Context context, TLRPC.Chat chat, Context context2) {
        super(context, chat);
        this.y = xd2Var;
        this.x = context2;
    }

    @Override
    public final boolean a(final boolean z, k96 k96Var) {
        TLRPC.ChatFull chatFull;
        int i;
        String str;
        z6c z6cVar;
        xd2 xd2Var = this.y;
        if (!xd2Var.Z || (chatFull = xd2Var.c0) == null || (i = chatFull.invitesCount) == 0) {
            return true;
        }
        if (xd2Var.e0) {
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
        z6cVar = ((e) xd2Var).resourceProvider;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
        String M0 = uo6.M0(2131754157, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = cn.W2(uo6.G(i, str, new Object[0]));
        alertDialog$Builder.j(uo6.M0(2131754159, null), new we(this) {
            public final td2 b;

            {
                this.b = this;
            }

            @Override
            public final void y(ef efVar2, int i2) {
                byte b = r3;
                boolean z2 = z;
                td2 td2Var = this.b;
                switch (b) {
                    case 0:
                        td2Var.setJoinRequest(z2);
                        td2Var.y.a0 = true;
                        return;
                    default:
                        td2Var.setJoinRequest(z2);
                        td2Var.y.a0 = false;
                        return;
                }
            }
        });
        alertDialog$Builder.g(uo6.M0(2131754158, null), new we(this) {
            public final td2 b;

            {
                this.b = this;
            }

            @Override
            public final void y(ef efVar2, int i2) {
                byte b = r3;
                boolean z2 = z;
                td2 td2Var = this.b;
                switch (b) {
                    case 0:
                        td2Var.setJoinRequest(z2);
                        td2Var.y.a0 = true;
                        return;
                    default:
                        td2Var.setJoinRequest(z2);
                        td2Var.y.a0 = false;
                        return;
                }
            }
        });
        xd2Var.showDialog(efVar);
        return false;
    }
}
