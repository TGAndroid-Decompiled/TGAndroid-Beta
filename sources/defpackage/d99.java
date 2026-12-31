package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class d99 extends q5a {
    public final f99 i2;
    public final h5a[] j2;
    public final g99 k2;

    public d99(g99 g99Var, g99 g99Var2, Activity activity, Integer num, f99 f99Var, h5a[] h5aVarArr) {
        super(g99Var2, activity, false, num, 2, null);
        this.k2 = g99Var;
        this.i2 = f99Var;
        this.j2 = h5aVarArr;
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, nxc nxcVar, Integer num) {
        int i;
        if (l != null) {
            g99 g99Var = this.k2;
            i = ((e) g99Var).currentAccount;
            cw6 e0 = cw6.e0(i);
            e0.e2("animated_" + l);
            this.i2.a(true);
            h5a h5aVar = this.j2[0];
            if (h5aVar != null) {
                g99Var.n = null;
                h5aVar.dismiss();
            }
        }
    }

    @Override
    public final void p(z4a z4aVar, p99 p99Var) {
        int i;
        g99 g99Var = this.k2;
        i = ((e) g99Var).currentAccount;
        cw6.e0(i).e2(p99Var.f);
        this.i2.a(true);
        h5a h5aVar = this.j2[0];
        if (h5aVar != null) {
            g99Var.n = null;
            h5aVar.dismiss();
        }
    }
}
