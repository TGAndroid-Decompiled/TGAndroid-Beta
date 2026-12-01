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
    public final tb9 h;

    public rv5(tb9 tb9Var, TLRPC.User user, String str, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.h = tb9Var;
        this.b = user;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    @Override
    public final void onClick(View view) {
        int i;
        atb atbVar;
        byte b = this.a;
        tb9 tb9Var = this.h;
        switch (b) {
            case 0:
                cw5 cw5Var = ((xv5) tb9Var).c;
                wob.b(cw5Var.getContext(), cw5Var.a, -cw5Var.W1, this.b, this.c, this.d, this.e, this.f, cw5Var.H0);
                return;
            case 1:
                ProfileActivity profileActivity = ((pw8) tb9Var).e;
                Activity parentActivity = profileActivity.getParentActivity();
                i = ((e) profileActivity).currentAccount;
                long a = profileActivity.a();
                atbVar = ((e) profileActivity).resourceProvider;
                wob.b(parentActivity, i, a, this.b, this.c, this.d, this.e, this.f, atbVar);
                return;
            default:
                foa foaVar = ((rma) tb9Var).f;
                wob.b(foaVar.getContext(), foaVar.y1.getCurrentAccount(), foaVar.m1, this.b, this.c, this.d, this.e, this.f, foaVar.I1);
                return;
        }
    }
}
