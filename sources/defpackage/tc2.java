package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class tc2 extends h86 {
    public final Context x;
    public final xc2 y;

    public tc2(xc2 xc2Var, Context context, TLRPC.Chat chat, Context context2) {
        super(context, chat);
        this.y = xc2Var;
        this.x = context2;
    }

    @Override
    public final boolean a(final boolean z, f86 f86Var) {
        TLRPC.ChatFull chatFull;
        int i;
        String str;
        f6c f6cVar;
        xc2 xc2Var = this.y;
        if (!xc2Var.Z || (chatFull = xc2Var.c0) == null || (i = chatFull.invitesCount) == 0) {
            return true;
        }
        if (xc2Var.e0) {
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
        f6cVar = ((e) xc2Var).resourceProvider;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
        String M0 = on6.M0(2131754189, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = cm.V2(on6.G(i, str, new Object[0]));
        alertDialog$Builder.j(on6.M0(2131754191, null), new wd(this) {
            public final tc2 b;

            {
                this.b = this;
            }

            @Override
            public final void p(ee eeVar2, int i2) {
                byte b = r3;
                boolean z2 = z;
                tc2 tc2Var = this.b;
                switch (b) {
                    case 0:
                        tc2Var.setJoinRequest(z2);
                        tc2Var.y.a0 = true;
                        return;
                    default:
                        tc2Var.setJoinRequest(z2);
                        tc2Var.y.a0 = false;
                        return;
                }
            }
        });
        alertDialog$Builder.g(on6.M0(2131754190, null), new wd(this) {
            public final tc2 b;

            {
                this.b = this;
            }

            @Override
            public final void p(ee eeVar2, int i2) {
                byte b = r3;
                boolean z2 = z;
                tc2 tc2Var = this.b;
                switch (b) {
                    case 0:
                        tc2Var.setJoinRequest(z2);
                        tc2Var.y.a0 = true;
                        return;
                    default:
                        tc2Var.setJoinRequest(z2);
                        tc2Var.y.a0 = false;
                        return;
                }
            }
        });
        xc2Var.showDialog(eeVar);
        return false;
    }
}
