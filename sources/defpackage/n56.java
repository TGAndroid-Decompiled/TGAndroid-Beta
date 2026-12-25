package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class n56 implements View.OnClickListener {
    public final byte a;
    public final TLRPC.User b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final tn9 h;

    public n56(tn9 tn9Var, TLRPC.User user, String str, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.h = tn9Var;
        this.b = user;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    @Override
    public final void onClick(View view) {
        int i;
        z6c z6cVar;
        byte b = this.a;
        tn9 tn9Var = this.h;
        switch (b) {
            case 0:
                x56 x56Var = ((s56) tn9Var).c;
                v2c.b(x56Var.getContext(), x56Var.a, -x56Var.Z1, this.b, this.c, this.d, this.e, this.f, x56Var.K0);
                return;
            case 1:
                ProfileActivity profileActivity = ((h89) tn9Var).e;
                Activity parentActivity = profileActivity.getParentActivity();
                i = ((e) profileActivity).currentAccount;
                long a = profileActivity.a();
                z6cVar = ((e) profileActivity).resourceProvider;
                v2c.b(parentActivity, i, a, this.b, this.c, this.d, this.e, this.f, z6cVar);
                return;
            default:
                a1b a1bVar = ((oza) tn9Var).f;
                v2c.b(a1bVar.getContext(), a1bVar.k1.getCurrentAccount(), a1bVar.c1, this.b, this.c, this.d, this.e, this.f, a1bVar.u1);
                return;
        }
    }
}
