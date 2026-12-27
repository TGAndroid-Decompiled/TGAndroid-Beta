package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
public final class q29 extends no9 {
    public final Context c;
    public final r29 d;

    public q29(r29 r29Var, Context context) {
        this.d = r29Var;
        this.c = context;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        return !((t29) this.d.n.d.get(pp9Var.b())).a.current;
    }

    @Override
    public final int b() {
        return this.d.n.d.size();
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        boolean z;
        e39 e39Var = (e39) pp9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.d.n;
        t29 t29Var = (t29) premiumPreviewFragment.d.get(i);
        boolean z2 = true;
        if (i != b() - 1) {
            z = true;
        } else {
            z = false;
        }
        e39Var.a(t29Var, z);
        if (premiumPreviewFragment.e != i) {
            z2 = false;
        }
        e39Var.c(z2, false);
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        p29 p29Var = new p29(this, this.c);
        p29Var.setCirclePaintProvider(new il8(this, p29Var, (byte) 13));
        return new pp9(p29Var);
    }
}
