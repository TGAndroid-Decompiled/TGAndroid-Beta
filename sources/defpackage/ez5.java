package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class ez5 implements View.OnClickListener {
    public final byte a;
    public final TLRPC.User b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final fg9 h;

    public ez5(fg9 fg9Var, TLRPC.User user, String str, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.h = fg9Var;
        this.b = user;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    @Override
    public final void onClick(View view) {
        int i;
        cyb cybVar;
        byte b = this.a;
        fg9 fg9Var = this.h;
        switch (b) {
            case 0:
                oz5 oz5Var = ((jz5) fg9Var).c;
                ztb.b(oz5Var.getContext(), oz5Var.a, -oz5Var.W1, this.b, this.c, this.d, this.e, this.f, oz5Var.H0);
                return;
            case 1:
                ProfileActivity profileActivity = ((b19) fg9Var).f;
                Activity parentActivity = profileActivity.getParentActivity();
                i = ((e) profileActivity).currentAccount;
                long a = profileActivity.a();
                cybVar = ((e) profileActivity).resourceProvider;
                ztb.b(parentActivity, i, a, this.b, this.c, this.d, this.e, this.f, cybVar);
                return;
            default:
                tsa tsaVar = ((fra) fg9Var).f;
                ztb.b(tsaVar.getContext(), tsaVar.y1.getCurrentAccount(), tsaVar.m1, this.b, this.c, this.d, this.e, this.f, tsaVar.I1);
                return;
        }
    }
}
