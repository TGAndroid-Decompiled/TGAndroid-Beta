package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class q56 implements View.OnClickListener {
    public final byte a;
    public final TLRPC.User b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final to9 h;

    public q56(to9 to9Var, TLRPC.User user, String str, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.h = to9Var;
        this.b = user;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    @Override
    public final void onClick(View view) {
        int i;
        h8c h8cVar;
        byte b = this.a;
        to9 to9Var = this.h;
        switch (b) {
            case 0:
                a66 a66Var = ((v56) to9Var).c;
                b4c.b(a66Var.getContext(), a66Var.a, -a66Var.Z1, this.b, this.c, this.d, this.e, this.f, a66Var.K0);
                return;
            case 1:
                ProfileActivity profileActivity = ((e99) to9Var).e;
                Activity parentActivity = profileActivity.getParentActivity();
                i = ((e) profileActivity).currentAccount;
                long a = profileActivity.a();
                h8cVar = ((e) profileActivity).resourceProvider;
                b4c.b(parentActivity, i, a, this.b, this.c, this.d, this.e, this.f, h8cVar);
                return;
            default:
                a2b a2bVar = ((o0b) to9Var).f;
                b4c.b(a2bVar.getContext(), a2bVar.k1.getCurrentAccount(), a2bVar.c1, this.b, this.c, this.d, this.e, this.f, a2bVar.u1);
                return;
        }
    }
}
