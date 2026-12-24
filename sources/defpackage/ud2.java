package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class ud2 extends p96 {
    public final Context x;
    public final yd2 y;

    public ud2(yd2 yd2Var, Context context, TLRPC.Chat chat, Context context2) {
        super(context, chat);
        this.y = yd2Var;
        this.x = context2;
    }

    @Override
    public final boolean a(final boolean z, n96 n96Var) {
        TLRPC.ChatFull chatFull;
        int i;
        String str;
        h8c h8cVar;
        yd2 yd2Var = this.y;
        if (!yd2Var.Z || (chatFull = yd2Var.c0) == null || (i = chatFull.invitesCount) == 0) {
            return true;
        }
        if (yd2Var.e0) {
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
        h8cVar = ((e) yd2Var).resourceProvider;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
        String M0 = xo6.M0(2131754157, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = cn.W2(xo6.G(i, str, new Object[0]));
        alertDialog$Builder.j(xo6.M0(2131754159, null), new we(this) {
            public final ud2 b;

            {
                this.b = this;
            }

            @Override
            public final void y(ef efVar2, int i2) {
                byte b = r3;
                boolean z2 = z;
                ud2 ud2Var = this.b;
                switch (b) {
                    case 0:
                        ud2Var.setJoinRequest(z2);
                        ud2Var.y.a0 = true;
                        return;
                    default:
                        ud2Var.setJoinRequest(z2);
                        ud2Var.y.a0 = false;
                        return;
                }
            }
        });
        alertDialog$Builder.g(xo6.M0(2131754158, null), new we(this) {
            public final ud2 b;

            {
                this.b = this;
            }

            @Override
            public final void y(ef efVar2, int i2) {
                byte b = r3;
                boolean z2 = z;
                ud2 ud2Var = this.b;
                switch (b) {
                    case 0:
                        ud2Var.setJoinRequest(z2);
                        ud2Var.y.a0 = true;
                        return;
                    default:
                        ud2Var.setJoinRequest(z2);
                        ud2Var.y.a0 = false;
                        return;
                }
            }
        });
        yd2Var.showDialog(efVar);
        return false;
    }
}
