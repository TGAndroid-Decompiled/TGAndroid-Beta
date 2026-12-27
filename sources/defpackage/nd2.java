package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class nd2 extends h96 {
    public final Context x;
    public final qd2 y;

    public nd2(qd2 qd2Var, Context context, TLRPC.Chat chat, Context context2) {
        super(context, chat);
        this.y = qd2Var;
        this.x = context2;
    }

    @Override
    public final boolean a(final boolean z, f96 f96Var) {
        TLRPC.ChatFull chatFull;
        int i;
        String str;
        krd krdVar;
        qd2 qd2Var = this.y;
        if (!qd2Var.Z || (chatFull = qd2Var.c0) == null || (i = chatFull.invitesCount) == 0) {
            return true;
        }
        if (qd2Var.e0) {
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
        krdVar = ((e) qd2Var).resourceProvider;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
        String M0 = qo6.M0(2131754157, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = an.X2(qo6.G(i, str, new Object[0]));
        alertDialog$Builder.j(qo6.M0(2131754159, null), new ve(this) {
            public final nd2 b;

            {
                this.b = this;
            }

            @Override
            public final void o(df dfVar2, int i2) {
                byte b = r3;
                boolean z2 = z;
                nd2 nd2Var = this.b;
                switch (b) {
                    case 0:
                        nd2Var.setJoinRequest(z2);
                        nd2Var.y.a0 = true;
                        return;
                    default:
                        nd2Var.setJoinRequest(z2);
                        nd2Var.y.a0 = false;
                        return;
                }
            }
        });
        alertDialog$Builder.g(qo6.M0(2131754158, null), new ve(this) {
            public final nd2 b;

            {
                this.b = this;
            }

            @Override
            public final void o(df dfVar2, int i2) {
                byte b = r3;
                boolean z2 = z;
                nd2 nd2Var = this.b;
                switch (b) {
                    case 0:
                        nd2Var.setJoinRequest(z2);
                        nd2Var.y.a0 = true;
                        return;
                    default:
                        nd2Var.setJoinRequest(z2);
                        nd2Var.y.a0 = false;
                        return;
                }
            }
        });
        qd2Var.showDialog(dfVar);
        return false;
    }
}
