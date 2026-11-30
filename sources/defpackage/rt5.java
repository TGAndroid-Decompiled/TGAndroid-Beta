package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class rt5 implements View.OnClickListener {
    public final byte a;
    public final TLRPC.User b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final k99 h;

    public rt5(k99 k99Var, TLRPC.User user, String str, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.h = k99Var;
        this.b = user;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    @Override
    public final void onClick(View view) {
        int i;
        kqb kqbVar;
        byte b = this.a;
        k99 k99Var = this.h;
        switch (b) {
            case 0:
                bu5 bu5Var = ((wt5) k99Var).c;
                hmb.b(bu5Var.getContext(), bu5Var.a, -bu5Var.a2, this.b, this.c, this.d, this.e, this.f, bu5Var.J0);
                return;
            case 1:
                ProfileActivity profileActivity = ((cu8) k99Var).e;
                Activity parentActivity = profileActivity.getParentActivity();
                i = ((e) profileActivity).currentAccount;
                long a = profileActivity.a();
                kqbVar = ((e) profileActivity).resourceProvider;
                hmb.b(parentActivity, i, a, this.b, this.c, this.d, this.e, this.f, kqbVar);
                return;
            default:
                sla slaVar = ((fka) k99Var).f;
                hmb.b(slaVar.getContext(), slaVar.y1.getCurrentAccount(), slaVar.m1, this.b, this.c, this.d, this.e, this.f, slaVar.I1);
                return;
        }
    }
}
