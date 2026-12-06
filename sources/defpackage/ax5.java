package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class ax5 implements View.OnClickListener {
    public final byte a;
    public final TLRPC.User b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final be9 h;

    public ax5(be9 be9Var, TLRPC.User user, String str, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.h = be9Var;
        this.b = user;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    @Override
    public final void onClick(View view) {
        int i;
        nvb nvbVar;
        byte b = this.a;
        be9 be9Var = this.h;
        switch (b) {
            case 0:
                lx5 lx5Var = ((gx5) be9Var).c;
                jrb.b(lx5Var.getContext(), lx5Var.a, -lx5Var.W1, this.b, this.c, this.d, this.e, this.f, lx5Var.H0);
                return;
            case 1:
                ProfileActivity profileActivity = ((vy8) be9Var).f;
                Activity parentActivity = profileActivity.getParentActivity();
                i = ((e) profileActivity).currentAccount;
                long a = profileActivity.a();
                nvbVar = ((e) profileActivity).resourceProvider;
                jrb.b(parentActivity, i, a, this.b, this.c, this.d, this.e, this.f, nvbVar);
                return;
            default:
                oqa oqaVar = ((bpa) be9Var).f;
                jrb.b(oqaVar.getContext(), oqaVar.y1.getCurrentAccount(), oqaVar.m1, this.b, this.c, this.d, this.e, this.f, oqaVar.I1);
                return;
        }
    }
}
