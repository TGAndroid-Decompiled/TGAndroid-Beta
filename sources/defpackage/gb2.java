package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class gb2 extends l06 {
    public final Context x;
    public final kb2 y;

    public gb2(kb2 kb2Var, Context context, TLRPC.Chat chat, Context context2) {
        super(context, chat);
        this.y = kb2Var;
        this.x = context2;
    }

    @Override
    public final boolean a(final boolean z, j06 j06Var) {
        TLRPC.ChatFull chatFull;
        int i;
        String str;
        stb stbVar;
        kb2 kb2Var = this.y;
        if (!kb2Var.W || (chatFull = kb2Var.Z) == null || (i = chatFull.invitesCount) == 0) {
            return true;
        }
        if (kb2Var.b0) {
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
        stbVar = ((e) kb2Var).resourceProvider;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
        String M0 = qf6.M0(2131754189, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = pl.U2(qf6.G(i, str, new Object[0]));
        alertDialog$Builder.j(qf6.M0(2131754191, null), new nd(this) {
            public final gb2 b;

            {
                this.b = this;
            }

            @Override
            public final void n(qd qdVar2, int i2) {
                byte b = r3;
                boolean z2 = z;
                gb2 gb2Var = this.b;
                switch (b) {
                    case 0:
                        gb2Var.setJoinRequest(z2);
                        gb2Var.y.X = true;
                        return;
                    default:
                        gb2Var.setJoinRequest(z2);
                        gb2Var.y.X = false;
                        return;
                }
            }
        });
        alertDialog$Builder.g(qf6.M0(2131754190, null), new nd(this) {
            public final gb2 b;

            {
                this.b = this;
            }

            @Override
            public final void n(qd qdVar2, int i2) {
                byte b = r3;
                boolean z2 = z;
                gb2 gb2Var = this.b;
                switch (b) {
                    case 0:
                        gb2Var.setJoinRequest(z2);
                        gb2Var.y.X = true;
                        return;
                    default:
                        gb2Var.setJoinRequest(z2);
                        gb2Var.y.X = false;
                        return;
                }
            }
        });
        kb2Var.showDialog(qdVar);
        return false;
    }
}
