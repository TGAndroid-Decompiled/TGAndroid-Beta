package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class mw5 implements View.OnClickListener {
    public final byte a;
    public final TLRPC.User b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final lc9 h;

    public mw5(lc9 lc9Var, TLRPC.User user, String str, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.h = lc9Var;
        this.b = user;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    @Override
    public final void onClick(View view) {
        int i;
        stb stbVar;
        byte b = this.a;
        lc9 lc9Var = this.h;
        switch (b) {
            case 0:
                xw5 xw5Var = ((sw5) lc9Var).c;
                ppb.b(xw5Var.getContext(), xw5Var.a, -xw5Var.W1, this.b, this.c, this.d, this.e, this.f, xw5Var.H0);
                return;
            case 1:
                ProfileActivity profileActivity = ((gx8) lc9Var).e;
                Activity parentActivity = profileActivity.getParentActivity();
                i = ((e) profileActivity).currentAccount;
                long a = profileActivity.a();
                stbVar = ((e) profileActivity).resourceProvider;
                ppb.b(parentActivity, i, a, this.b, this.c, this.d, this.e, this.f, stbVar);
                return;
            default:
                uoa uoaVar = ((gna) lc9Var).f;
                ppb.b(uoaVar.getContext(), uoaVar.y1.getCurrentAccount(), uoaVar.m1, this.b, this.c, this.d, this.e, this.f, uoaVar.I1);
                return;
        }
    }
}
