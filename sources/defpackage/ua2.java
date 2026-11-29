package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class ua2 extends jy5 {
    public final Context x;
    public final ya2 y;

    public ua2(ya2 ya2Var, Context context, TLRPC.Chat chat, Context context2) {
        super(context, chat);
        this.y = ya2Var;
        this.x = context2;
    }

    @Override
    public final boolean a(final boolean z, hy5 hy5Var) {
        TLRPC.ChatFull chatFull;
        int i;
        String str;
        wqb wqbVar;
        ya2 ya2Var = this.y;
        if (!ya2Var.W || (chatFull = ya2Var.Z) == null || (i = chatFull.invitesCount) == 0) {
            return true;
        }
        if (ya2Var.b0) {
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
        wqbVar = ((e) ya2Var).resourceProvider;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
        String M0 = nd6.M0(2131754165, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = hm.S2(nd6.G(i, str, new Object[0]));
        alertDialog$Builder.j(nd6.M0(2131754167, null), new fe(this) {
            public final ua2 b;

            {
                this.b = this;
            }

            @Override
            public final void v(ie ieVar2, int i2) {
                byte b = r3;
                boolean z2 = z;
                ua2 ua2Var = this.b;
                switch (b) {
                    case 0:
                        ua2Var.setJoinRequest(z2);
                        ua2Var.y.X = true;
                        return;
                    default:
                        ua2Var.setJoinRequest(z2);
                        ua2Var.y.X = false;
                        return;
                }
            }
        });
        alertDialog$Builder.g(nd6.M0(2131754166, null), new fe(this) {
            public final ua2 b;

            {
                this.b = this;
            }

            @Override
            public final void v(ie ieVar2, int i2) {
                byte b = r3;
                boolean z2 = z;
                ua2 ua2Var = this.b;
                switch (b) {
                    case 0:
                        ua2Var.setJoinRequest(z2);
                        ua2Var.y.X = true;
                        return;
                    default:
                        ua2Var.setJoinRequest(z2);
                        ua2Var.y.X = false;
                        return;
                }
            }
        });
        ya2Var.showDialog(ieVar);
        return false;
    }
}
