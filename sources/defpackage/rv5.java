package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class rv5 implements View.OnClickListener {
    public final byte a;
    public final TLRPC.User b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final pb9 h;

    public rv5(pb9 pb9Var, TLRPC.User user, String str, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.h = pb9Var;
        this.b = user;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    @Override
    public final void onClick(View view) {
        int i;
        vsb vsbVar;
        byte b = this.a;
        pb9 pb9Var = this.h;
        switch (b) {
            case 0:
                cw5 cw5Var = ((xv5) pb9Var).c;
                sob.b(cw5Var.getContext(), cw5Var.a, -cw5Var.W1, this.b, this.c, this.d, this.e, this.f, cw5Var.H0);
                return;
            case 1:
                ProfileActivity profileActivity = ((lw8) pb9Var).e;
                Activity parentActivity = profileActivity.getParentActivity();
                i = ((e) profileActivity).currentAccount;
                long a = profileActivity.a();
                vsbVar = ((e) profileActivity).resourceProvider;
                sob.b(parentActivity, i, a, this.b, this.c, this.d, this.e, this.f, vsbVar);
                return;
            default:
                coa coaVar = ((oma) pb9Var).f;
                sob.b(coaVar.getContext(), coaVar.y1.getCurrentAccount(), coaVar.m1, this.b, this.c, this.d, this.e, this.f, coaVar.I1);
                return;
        }
    }
}
