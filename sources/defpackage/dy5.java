package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class dy5 implements View.OnClickListener {
    public final byte a;
    public final TLRPC.User b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final xe9 h;

    public dy5(xe9 xe9Var, TLRPC.User user, String str, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.h = xe9Var;
        this.b = user;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    @Override
    public final void onClick(View view) {
        int i;
        ewb ewbVar;
        byte b = this.a;
        xe9 xe9Var = this.h;
        switch (b) {
            case 0:
                ny5 ny5Var = ((iy5) xe9Var).c;
                asb.b(ny5Var.getContext(), ny5Var.a, -ny5Var.W1, this.b, this.c, this.d, this.e, this.f, ny5Var.H0);
                return;
            case 1:
                ProfileActivity profileActivity = ((uz8) xe9Var).f;
                Activity parentActivity = profileActivity.getParentActivity();
                i = ((e) profileActivity).currentAccount;
                long a = profileActivity.a();
                ewbVar = ((e) profileActivity).resourceProvider;
                asb.b(parentActivity, i, a, this.b, this.c, this.d, this.e, this.f, ewbVar);
                return;
            default:
                era eraVar = ((qpa) xe9Var).f;
                asb.b(eraVar.getContext(), eraVar.y1.getCurrentAccount(), eraVar.m1, this.b, this.c, this.d, this.e, this.f, eraVar.I1);
                return;
        }
    }
}
