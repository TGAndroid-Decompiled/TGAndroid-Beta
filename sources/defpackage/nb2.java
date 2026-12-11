package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class nb2 extends b26 {
    public final Context x;
    public final rb2 y;

    public nb2(rb2 rb2Var, Context context, TLRPC.Chat chat, Context context2) {
        super(context, chat);
        this.y = rb2Var;
        this.x = context2;
    }

    @Override
    public final boolean a(final boolean z, z16 z16Var) {
        TLRPC.ChatFull chatFull;
        int i;
        String str;
        ewb ewbVar;
        rb2 rb2Var = this.y;
        if (!rb2Var.W || (chatFull = rb2Var.Z) == null || (i = chatFull.invitesCount) == 0) {
            return true;
        }
        if (rb2Var.b0) {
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
        ewbVar = ((e) rb2Var).resourceProvider;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
        String M0 = jh6.M0(2131754189, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = am.V2(jh6.G(i, str, new Object[0]));
        alertDialog$Builder.j(jh6.M0(2131754191, null), new ud(this) {
            public final nb2 b;

            {
                this.b = this;
            }

            @Override
            public final void p(ce ceVar2, int i2) {
                byte b = r3;
                boolean z2 = z;
                nb2 nb2Var = this.b;
                switch (b) {
                    case 0:
                        nb2Var.setJoinRequest(z2);
                        nb2Var.y.X = true;
                        return;
                    default:
                        nb2Var.setJoinRequest(z2);
                        nb2Var.y.X = false;
                        return;
                }
            }
        });
        alertDialog$Builder.g(jh6.M0(2131754190, null), new ud(this) {
            public final nb2 b;

            {
                this.b = this;
            }

            @Override
            public final void p(ce ceVar2, int i2) {
                byte b = r3;
                boolean z2 = z;
                nb2 nb2Var = this.b;
                switch (b) {
                    case 0:
                        nb2Var.setJoinRequest(z2);
                        nb2Var.y.X = true;
                        return;
                    default:
                        nb2Var.setJoinRequest(z2);
                        nb2Var.y.X = false;
                        return;
                }
            }
        });
        rb2Var.showDialog(ceVar);
        return false;
    }
}
