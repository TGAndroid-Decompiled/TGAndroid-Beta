package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class h46 implements View.OnClickListener {
    public final byte a;
    public final TLRPC.User b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final an9 h;

    public h46(an9 an9Var, TLRPC.User user, String str, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.h = an9Var;
        this.b = user;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    @Override
    public final void onClick(View view) {
        int i;
        f6c f6cVar;
        byte b = this.a;
        an9 an9Var = this.h;
        switch (b) {
            case 0:
                r46 r46Var = ((m46) an9Var).c;
                a2c.b(r46Var.getContext(), r46Var.a, -r46Var.Z1, this.b, this.c, this.d, this.e, this.f, r46Var.K0);
                return;
            case 1:
                ProfileActivity profileActivity = ((s79) an9Var).f;
                Activity parentActivity = profileActivity.getParentActivity();
                i = ((e) profileActivity).currentAccount;
                long a = profileActivity.a();
                f6cVar = ((e) profileActivity).resourceProvider;
                a2c.b(parentActivity, i, a, this.b, this.c, this.d, this.e, this.f, f6cVar);
                return;
            default:
                m0b m0bVar = ((yya) an9Var).f;
                a2c.b(m0bVar.getContext(), m0bVar.i1.getCurrentAccount(), m0bVar.a1, this.b, this.c, this.d, this.e, this.f, m0bVar.s1);
                return;
        }
    }
}
