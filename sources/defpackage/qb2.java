package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class qb2 extends z26 {
    public final Context x;
    public final ub2 y;

    public qb2(ub2 ub2Var, Context context, TLRPC.Chat chat, Context context2) {
        super(context, chat);
        this.y = ub2Var;
        this.x = context2;
    }

    @Override
    public final boolean a(final boolean z, x26 x26Var) {
        TLRPC.ChatFull chatFull;
        int i;
        String str;
        yxb yxbVar;
        ub2 ub2Var = this.y;
        if (!ub2Var.W || (chatFull = ub2Var.Z) == null || (i = chatFull.invitesCount) == 0) {
            return true;
        }
        if (ub2Var.b0) {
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
        yxbVar = ((e) ub2Var).resourceProvider;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yxbVar, context);
        String M0 = hi6.M0(2131754189, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = bm.V2(hi6.G(i, str, new Object[0]));
        alertDialog$Builder.j(hi6.M0(2131754191, null), new vd(this) {
            public final qb2 b;

            {
                this.b = this;
            }

            @Override
            public final void o(de deVar2, int i2) {
                byte b = r3;
                boolean z2 = z;
                qb2 qb2Var = this.b;
                switch (b) {
                    case 0:
                        qb2Var.setJoinRequest(z2);
                        qb2Var.y.X = true;
                        return;
                    default:
                        qb2Var.setJoinRequest(z2);
                        qb2Var.y.X = false;
                        return;
                }
            }
        });
        alertDialog$Builder.g(hi6.M0(2131754190, null), new vd(this) {
            public final qb2 b;

            {
                this.b = this;
            }

            @Override
            public final void o(de deVar2, int i2) {
                byte b = r3;
                boolean z2 = z;
                qb2 qb2Var = this.b;
                switch (b) {
                    case 0:
                        qb2Var.setJoinRequest(z2);
                        qb2Var.y.X = true;
                        return;
                    default:
                        qb2Var.setJoinRequest(z2);
                        qb2Var.y.X = false;
                        return;
                }
            }
        });
        ub2Var.showDialog(deVar);
        return false;
    }
}
