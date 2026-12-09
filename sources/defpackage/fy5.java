package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class fy5 implements View.OnClickListener {
    public final byte a;
    public final TLRPC.User b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final gf9 h;

    public fy5(gf9 gf9Var, TLRPC.User user, String str, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.h = gf9Var;
        this.b = user;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    @Override
    public final void onClick(View view) {
        int i;
        iwb iwbVar;
        byte b = this.a;
        gf9 gf9Var = this.h;
        switch (b) {
            case 0:
                py5 py5Var = ((ky5) gf9Var).c;
                esb.b(py5Var.getContext(), py5Var.a, -py5Var.W1, this.b, this.c, this.d, this.e, this.f, py5Var.H0);
                return;
            case 1:
                ProfileActivity profileActivity = ((d09) gf9Var).f;
                Activity parentActivity = profileActivity.getParentActivity();
                i = ((e) profileActivity).currentAccount;
                long a = profileActivity.a();
                iwbVar = ((e) profileActivity).resourceProvider;
                esb.b(parentActivity, i, a, this.b, this.c, this.d, this.e, this.f, iwbVar);
                return;
            default:
                kra kraVar = ((wpa) gf9Var).f;
                esb.b(kraVar.getContext(), kraVar.y1.getCurrentAccount(), kraVar.m1, this.b, this.c, this.d, this.e, this.f, kraVar.I1);
                return;
        }
    }
}
