package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class pk8 extends LinearLayout implements hrd {
    public final pj6 a;
    public final pj6 b;
    public final rk8 c;

    public pk8(rk8 rk8Var, Context context) {
        super(context);
        krd krdVar;
        int i;
        krd krdVar2;
        this.c = rk8Var;
        setOrientation(1);
        int i2 = ord.X5;
        yk8 yk8Var = rk8Var.t0;
        qsd.h(i2, yk8Var.getResourceProvider(), this);
        vg0 vg0Var = new vg0(getContext());
        vg0Var.setImageDrawable(new qj9(2131624331, an.M(120.0f), an.M(120.0f)));
        addView(vg0Var, tzg.t(120, 120, 1, 0, 6, 0, 0));
        Context context2 = getContext();
        int i3 = ord.s6;
        krdVar = ((e) yk8Var).resourceProvider;
        pj6 a = c9h.a(context2, 14.0f, i3, false, krdVar);
        this.a = a;
        a.setGravity(17);
        if (!rk8Var.q0) {
            i = 2131749960;
        } else {
            i = 2131749959;
        }
        a.setText(qo6.M0(i, null));
        addView(a, tzg.t(-1, -2, 1, 64, 8, 64, 8));
        Context context3 = getContext();
        int i4 = ord.Rc;
        krdVar2 = ((e) yk8Var).resourceProvider;
        pj6 a2 = c9h.a(context3, 14.0f, i4, false, krdVar2);
        this.b = a2;
        a2.setGravity(17);
        a2.setText(an.K2(an.S2(qo6.M0(2131749961, null), -1, 0, new s28(this, (byte) 22), null), true, an.M(2.6666667f), an.M(1.33f), 1.0f, 2131232256));
        addView(a2, tzg.t(-1, -2, 1, 32, 4, 32, 24));
    }

    @Override
    public final void updateColors() {
        yk8 yk8Var = this.c.t0;
        setBackgroundColor(yk8Var.getThemedColor(ord.X5));
        this.a.setTextColor(yk8Var.getThemedColor(ord.s6));
        int i = ord.Rc;
        int themedColor = yk8Var.getThemedColor(i);
        pj6 pj6Var = this.b;
        pj6Var.setTextColor(themedColor);
        pj6Var.setLinkTextColor(yk8Var.getThemedColor(i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
