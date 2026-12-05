package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class fb2 extends u06 {
    public final Context x;
    public final jb2 y;

    public fb2(jb2 jb2Var, Context context, TLRPC.Chat chat, Context context2) {
        super(context, chat);
        this.y = jb2Var;
        this.x = context2;
    }

    @Override
    public final boolean a(final boolean z, s06 s06Var) {
        TLRPC.ChatFull chatFull;
        int i;
        String str;
        hvb hvbVar;
        jb2 jb2Var = this.y;
        if (!jb2Var.W || (chatFull = jb2Var.Z) == null || (i = chatFull.invitesCount) == 0) {
            return true;
        }
        if (jb2Var.b0) {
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
        hvbVar = ((e) jb2Var).resourceProvider;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar, context);
        String M0 = ag6.M0(2131754189, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = pl.U2(ag6.G(i, str, new Object[0]));
        alertDialog$Builder.j(ag6.M0(2131754191, null), new nd(this) {
            public final fb2 b;

            {
                this.b = this;
            }

            @Override
            public final void n(qd qdVar2, int i2) {
                byte b = r3;
                boolean z2 = z;
                fb2 fb2Var = this.b;
                switch (b) {
                    case 0:
                        fb2Var.setJoinRequest(z2);
                        fb2Var.y.X = true;
                        return;
                    default:
                        fb2Var.setJoinRequest(z2);
                        fb2Var.y.X = false;
                        return;
                }
            }
        });
        alertDialog$Builder.g(ag6.M0(2131754190, null), new nd(this) {
            public final fb2 b;

            {
                this.b = this;
            }

            @Override
            public final void n(qd qdVar2, int i2) {
                byte b = r3;
                boolean z2 = z;
                fb2 fb2Var = this.b;
                switch (b) {
                    case 0:
                        fb2Var.setJoinRequest(z2);
                        fb2Var.y.X = true;
                        return;
                    default:
                        fb2Var.setJoinRequest(z2);
                        fb2Var.y.X = false;
                        return;
                }
            }
        });
        jb2Var.showDialog(qdVar);
        return false;
    }
}
