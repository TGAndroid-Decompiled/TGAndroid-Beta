package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class mu5 implements View.OnClickListener {
    public final byte a;
    public final TLRPC.User b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final t99 h;

    public mu5(t99 t99Var, TLRPC.User user, String str, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.h = t99Var;
        this.b = user;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    @Override
    public final void onClick(View view) {
        int i;
        wqb wqbVar;
        byte b = this.a;
        t99 t99Var = this.h;
        switch (b) {
            case 0:
                wu5 wu5Var = ((ru5) t99Var).c;
                tmb.b(wu5Var.getContext(), wu5Var.a, -wu5Var.a2, this.b, this.c, this.d, this.e, this.f, wu5Var.J0);
                return;
            case 1:
                ProfileActivity profileActivity = ((lu8) t99Var).e;
                Activity parentActivity = profileActivity.getParentActivity();
                i = ((e) profileActivity).currentAccount;
                long a = profileActivity.a();
                wqbVar = ((e) profileActivity).resourceProvider;
                tmb.b(parentActivity, i, a, this.b, this.c, this.d, this.e, this.f, wqbVar);
                return;
            default:
                zla zlaVar = ((mka) t99Var).f;
                tmb.b(zlaVar.getContext(), zlaVar.y1.getCurrentAccount(), zlaVar.m1, this.b, this.c, this.d, this.e, this.f, zlaVar.I1);
                return;
        }
    }
}
