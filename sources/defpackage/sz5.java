package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class sz5 implements View.OnClickListener {
    public final byte a;
    public final qzc b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final jf9 h;

    public sz5(jf9 jf9Var, qzc qzcVar, String str, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.h = jf9Var;
        this.b = qzcVar;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    @Override
    public final void onClick(View view) {
        int i;
        wie wieVar;
        byte b = this.a;
        jf9 jf9Var = this.h;
        switch (b) {
            case 0:
                b06 b06Var = ((wz5) jf9Var).c;
                tee.b(b06Var.getContext(), b06Var.a, -b06Var.Z1, this.b, this.c, this.d, this.e, this.f, b06Var.K0);
                return;
            case 1:
                ProfileActivity profileActivity = ((i09) jf9Var).e;
                Activity parentActivity = profileActivity.getParentActivity();
                i = ((e) profileActivity).currentAccount;
                long a = profileActivity.a();
                wieVar = ((e) profileActivity).resourceProvider;
                tee.b(parentActivity, i, a, this.b, this.c, this.d, this.e, this.f, wieVar);
                return;
            default:
                uqa uqaVar = ((jpa) jf9Var).f;
                tee.b(uqaVar.getContext(), uqaVar.k1.getCurrentAccount(), uqaVar.c1, this.b, this.c, this.d, this.e, this.f, uqaVar.u1);
                return;
        }
    }
}
