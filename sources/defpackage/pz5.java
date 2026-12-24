package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class pz5 implements View.OnClickListener {
    public final byte a;
    public final TLRPC.User b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final ai9 h;

    public pz5(ai9 ai9Var, TLRPC.User user, String str, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.h = ai9Var;
        this.b = user;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    @Override
    public final void onClick(View view) {
        int i;
        k0c k0cVar;
        byte b = this.a;
        ai9 ai9Var = this.h;
        switch (b) {
            case 0:
                a06 a06Var = ((vz5) ai9Var).c;
                gwb.b(a06Var.getContext(), a06Var.a, -a06Var.W1, this.b, this.c, this.d, this.e, this.f, a06Var.H0);
                return;
            case 1:
                ProfileActivity profileActivity = ((n29) ai9Var).e;
                Activity parentActivity = profileActivity.getParentActivity();
                i = ((e) profileActivity).currentAccount;
                long a = profileActivity.a();
                k0cVar = ((e) profileActivity).resourceProvider;
                gwb.b(parentActivity, i, a, this.b, this.c, this.d, this.e, this.f, k0cVar);
                return;
            default:
                kua kuaVar = ((ysa) ai9Var).f;
                gwb.b(kuaVar.getContext(), kuaVar.h1.getCurrentAccount(), kuaVar.Z0, this.b, this.c, this.d, this.e, this.f, kuaVar.r1);
                return;
        }
    }
}
