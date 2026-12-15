package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class cz5 implements View.OnClickListener {
    public final byte a;
    public final TLRPC.User b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final dg9 h;

    public cz5(dg9 dg9Var, TLRPC.User user, String str, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.h = dg9Var;
        this.b = user;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    @Override
    public final void onClick(View view) {
        int i;
        ayb aybVar;
        byte b = this.a;
        dg9 dg9Var = this.h;
        switch (b) {
            case 0:
                mz5 mz5Var = ((hz5) dg9Var).c;
                wtb.b(mz5Var.getContext(), mz5Var.a, -mz5Var.W1, this.b, this.c, this.d, this.e, this.f, mz5Var.H0);
                return;
            case 1:
                ProfileActivity profileActivity = ((z09) dg9Var).f;
                Activity parentActivity = profileActivity.getParentActivity();
                i = ((e) profileActivity).currentAccount;
                long a = profileActivity.a();
                aybVar = ((e) profileActivity).resourceProvider;
                wtb.b(parentActivity, i, a, this.b, this.c, this.d, this.e, this.f, aybVar);
                return;
            default:
                rsa rsaVar = ((dra) dg9Var).f;
                wtb.b(rsaVar.getContext(), rsaVar.y1.getCurrentAccount(), rsaVar.m1, this.b, this.c, this.d, this.e, this.f, rsaVar.I1);
                return;
        }
    }
}
