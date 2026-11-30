package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class uu5 implements View.OnClickListener {
    public final byte a;
    public final TLRPC.User b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final qa9 h;

    public uu5(qa9 qa9Var, TLRPC.User user, String str, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.h = qa9Var;
        this.b = user;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    @Override
    public final void onClick(View view) {
        int i;
        trb trbVar;
        byte b = this.a;
        qa9 qa9Var = this.h;
        switch (b) {
            case 0:
                ev5 ev5Var = ((zu5) qa9Var).c;
                pnb.b(ev5Var.getContext(), ev5Var.a, -ev5Var.a2, this.b, this.c, this.d, this.e, this.f, ev5Var.J0);
                return;
            case 1:
                ProfileActivity profileActivity = ((lv8) qa9Var).e;
                Activity parentActivity = profileActivity.getParentActivity();
                i = ((e) profileActivity).currentAccount;
                long a = profileActivity.a();
                trbVar = ((e) profileActivity).resourceProvider;
                pnb.b(parentActivity, i, a, this.b, this.c, this.d, this.e, this.f, trbVar);
                return;
            default:
                yma ymaVar = ((lla) qa9Var).f;
                pnb.b(ymaVar.getContext(), ymaVar.y1.getCurrentAccount(), ymaVar.m1, this.b, this.c, this.d, this.e, this.f, ymaVar.I1);
                return;
        }
    }
}
