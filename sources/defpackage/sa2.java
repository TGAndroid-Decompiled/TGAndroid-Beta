package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class sa2 extends qz5 {
    public final Context x;
    public final wa2 y;

    public sa2(wa2 wa2Var, Context context, TLRPC.Chat chat, Context context2) {
        super(context, chat);
        this.y = wa2Var;
        this.x = context2;
    }

    @Override
    public final boolean a(final boolean z, oz5 oz5Var) {
        TLRPC.ChatFull chatFull;
        int i;
        String str;
        ysb ysbVar;
        wa2 wa2Var = this.y;
        if (!wa2Var.W || (chatFull = wa2Var.Z) == null || (i = chatFull.invitesCount) == 0) {
            return true;
        }
        if (wa2Var.b0) {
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
        ysbVar = ((e) wa2Var).resourceProvider;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ysbVar, context);
        String M0 = ve6.M0(2131754189, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = gl.T2(ve6.G(i, str, new Object[0]));
        alertDialog$Builder.j(ve6.M0(2131754191, null), new ed(this) {
            public final sa2 b;

            {
                this.b = this;
            }

            @Override
            public final void r(hd hdVar2, int i2) {
                byte b = r3;
                boolean z2 = z;
                sa2 sa2Var = this.b;
                switch (b) {
                    case 0:
                        sa2Var.setJoinRequest(z2);
                        sa2Var.y.X = true;
                        return;
                    default:
                        sa2Var.setJoinRequest(z2);
                        sa2Var.y.X = false;
                        return;
                }
            }
        });
        alertDialog$Builder.g(ve6.M0(2131754190, null), new ed(this) {
            public final sa2 b;

            {
                this.b = this;
            }

            @Override
            public final void r(hd hdVar2, int i2) {
                byte b = r3;
                boolean z2 = z;
                sa2 sa2Var = this.b;
                switch (b) {
                    case 0:
                        sa2Var.setJoinRequest(z2);
                        sa2Var.y.X = true;
                        return;
                    default:
                        sa2Var.setJoinRequest(z2);
                        sa2Var.y.X = false;
                        return;
                }
            }
        });
        wa2Var.showDialog(hdVar);
        return false;
    }
}
