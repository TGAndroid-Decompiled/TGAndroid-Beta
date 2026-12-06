package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class kb2 extends z06 {
    public final Context x;
    public final ob2 y;

    public kb2(ob2 ob2Var, Context context, TLRPC.Chat chat, Context context2) {
        super(context, chat);
        this.y = ob2Var;
        this.x = context2;
    }

    @Override
    public final boolean a(final boolean z, x06 x06Var) {
        TLRPC.ChatFull chatFull;
        int i;
        String str;
        nvb nvbVar;
        ob2 ob2Var = this.y;
        if (!ob2Var.W || (chatFull = ob2Var.Z) == null || (i = chatFull.invitesCount) == 0) {
            return true;
        }
        if (ob2Var.b0) {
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
        nvbVar = ((e) ob2Var).resourceProvider;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
        String M0 = fg6.M0(2131754189, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = ul.U2(fg6.G(i, str, new Object[0]));
        alertDialog$Builder.j(fg6.M0(2131754191, null), new td(this) {
            public final kb2 b;

            {
                this.b = this;
            }

            @Override
            public final void r(wd wdVar2, int i2) {
                byte b = r3;
                boolean z2 = z;
                kb2 kb2Var = this.b;
                switch (b) {
                    case 0:
                        kb2Var.setJoinRequest(z2);
                        kb2Var.y.X = true;
                        return;
                    default:
                        kb2Var.setJoinRequest(z2);
                        kb2Var.y.X = false;
                        return;
                }
            }
        });
        alertDialog$Builder.g(fg6.M0(2131754190, null), new td(this) {
            public final kb2 b;

            {
                this.b = this;
            }

            @Override
            public final void r(wd wdVar2, int i2) {
                byte b = r3;
                boolean z2 = z;
                kb2 kb2Var = this.b;
                switch (b) {
                    case 0:
                        kb2Var.setJoinRequest(z2);
                        kb2Var.y.X = true;
                        return;
                    default:
                        kb2Var.setJoinRequest(z2);
                        kb2Var.y.X = false;
                        return;
                }
            }
        });
        ob2Var.showDialog(wdVar);
        return false;
    }
}
