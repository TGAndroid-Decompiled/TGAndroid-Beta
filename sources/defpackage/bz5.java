package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class bz5 implements View.OnClickListener {
    public final byte a;
    public final TLRPC.User b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final cg9 h;

    public bz5(cg9 cg9Var, TLRPC.User user, String str, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.h = cg9Var;
        this.b = user;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    @Override
    public final void onClick(View view) {
        int i;
        yxb yxbVar;
        byte b = this.a;
        cg9 cg9Var = this.h;
        switch (b) {
            case 0:
                lz5 lz5Var = ((gz5) cg9Var).c;
                ttb.b(lz5Var.getContext(), lz5Var.a, -lz5Var.W1, this.b, this.c, this.d, this.e, this.f, lz5Var.H0);
                return;
            case 1:
                ProfileActivity profileActivity = ((y09) cg9Var).f;
                Activity parentActivity = profileActivity.getParentActivity();
                i = ((e) profileActivity).currentAccount;
                long a = profileActivity.a();
                yxbVar = ((e) profileActivity).resourceProvider;
                ttb.b(parentActivity, i, a, this.b, this.c, this.d, this.e, this.f, yxbVar);
                return;
            default:
                qsa qsaVar = ((cra) cg9Var).f;
                ttb.b(qsaVar.getContext(), qsaVar.y1.getCurrentAccount(), qsaVar.m1, this.b, this.c, this.d, this.e, this.f, qsaVar.I1);
                return;
        }
    }
}
