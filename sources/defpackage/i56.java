package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class i56 implements View.OnClickListener {
    public final byte a;
    public final TLRPC.User b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final no9 h;

    public i56(no9 no9Var, TLRPC.User user, String str, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.h = no9Var;
        this.b = user;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    @Override
    public final void onClick(View view) {
        int i;
        krd krdVar;
        byte b = this.a;
        no9 no9Var = this.h;
        switch (b) {
            case 0:
                s56 s56Var = ((n56) no9Var).c;
                gnd.b(s56Var.getContext(), s56Var.a, -s56Var.Z1, this.b, this.c, this.d, this.e, this.f, s56Var.K0);
                return;
            case 1:
                ProfileActivity profileActivity = ((b99) no9Var).e;
                Activity parentActivity = profileActivity.getParentActivity();
                i = ((e) profileActivity).currentAccount;
                long a = profileActivity.a();
                krdVar = ((e) profileActivity).resourceProvider;
                gnd.b(parentActivity, i, a, this.b, this.c, this.d, this.e, this.f, krdVar);
                return;
            default:
                s1b s1bVar = ((g0b) no9Var).f;
                gnd.b(s1bVar.getContext(), s1bVar.k1.getCurrentAccount(), s1bVar.c1, this.b, this.c, this.d, this.e, this.f, s1bVar.u1);
                return;
        }
    }
}
