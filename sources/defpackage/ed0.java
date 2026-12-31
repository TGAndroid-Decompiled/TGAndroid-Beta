package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ed0 extends q5a {
    public boolean i2;
    public final ld0 j2;

    public ed0(ld0 ld0Var, ld0 ld0Var2, Activity activity, int i) {
        super(ld0Var2, activity, false, null, 4, true, null, 16, i);
        this.j2 = ld0Var;
        this.i2 = true;
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, nxc nxcVar, Integer num) {
        int i;
        pwb pwbVar;
        boolean z;
        long j;
        int i2;
        boolean z2 = this.V;
        ld0 ld0Var = this.j2;
        if (z2) {
            i2 = ((e) ld0Var).currentAccount;
            pwbVar = cw6.e0(i2).P1;
        } else {
            i = ((e) ld0Var).currentAccount;
            pwbVar = cw6.e0(i).Q1;
        }
        long j2 = 0;
        if (pwbVar != null) {
            if (document != null) {
                j = document.id;
            } else if (l != null) {
                j = l.longValue();
            } else {
                j = 0;
            }
            z = pwbVar.document_id.contains(Long.valueOf(j));
        } else {
            z = false;
        }
        if (l != null) {
            j2 = l.longValue();
        }
        ld0Var.v0(z, j2, document);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.i2) {
            this.i2 = false;
            this.j2.b.q(null);
        }
    }
}
