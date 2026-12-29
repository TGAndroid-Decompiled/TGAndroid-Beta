package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class tz5 implements View.OnClickListener {
    public final byte a;
    public final k2d b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final bh9 h;

    public tz5(bh9 bh9Var, k2d k2dVar, String str, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.h = bh9Var;
        this.b = k2dVar;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    @Override
    public final void onClick(View view) {
        int i;
        ule uleVar;
        byte b = this.a;
        bh9 bh9Var = this.h;
        switch (b) {
            case 0:
                c06 c06Var = ((xz5) bh9Var).c;
                phe.b(c06Var.getContext(), c06Var.a, -c06Var.Z1, this.b, this.c, this.d, this.e, this.f, c06Var.K0);
                return;
            case 1:
                ProfileActivity profileActivity = ((z19) bh9Var).e;
                Activity parentActivity = profileActivity.getParentActivity();
                i = ((e) profileActivity).currentAccount;
                long a = profileActivity.a();
                uleVar = ((e) profileActivity).resourceProvider;
                phe.b(parentActivity, i, a, this.b, this.c, this.d, this.e, this.f, uleVar);
                return;
            default:
                nsa nsaVar = ((cra) bh9Var).f;
                phe.b(nsaVar.getContext(), nsaVar.k1.getCurrentAccount(), nsaVar.c1, this.b, this.c, this.d, this.e, this.f, nsaVar.u1);
                return;
        }
    }
}
