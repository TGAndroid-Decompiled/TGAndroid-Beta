package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class lc8 extends LinearLayout implements oxb {
    public final dd6 a;
    public final dd6 b;
    public final nc8 c;

    public lc8(nc8 nc8Var, Context context) {
        super(context);
        rxb rxbVar;
        int i;
        rxb rxbVar2;
        this.c = nc8Var;
        setOrientation(1);
        int i2 = vxb.X5;
        uc8 uc8Var = nc8Var.q0;
        xyb.h(i2, uc8Var.getResourceProvider(), this);
        mf0 mf0Var = new mf0(getContext());
        mf0Var.setImageDrawable(new ab9(2131624317, bm.M(120.0f), bm.M(120.0f)));
        addView(mf0Var, x2f.t(120, 120, 1, 0, 6, 0, 0));
        Context context2 = getContext();
        int i3 = vxb.s6;
        rxbVar = ((e) uc8Var).resourceProvider;
        dd6 a = abf.a(context2, 14.0f, i3, false, rxbVar);
        this.a = a;
        a.setGravity(17);
        if (!nc8Var.n0) {
            i = 2131750031;
        } else {
            i = 2131750030;
        }
        a.setText(fi6.M0(i, null));
        addView(a, x2f.t(-1, -2, 1, 64, 8, 64, 8));
        Context context3 = getContext();
        int i4 = vxb.Rc;
        rxbVar2 = ((e) uc8Var).resourceProvider;
        dd6 a2 = abf.a(context3, 14.0f, i4, false, rxbVar2);
        this.b = a2;
        a2.setGravity(17);
        a2.setText(bm.I2(bm.Q2(fi6.M0(2131750032, null), -1, 0, new e38(this, (byte) 14), null), true, bm.M(2.6666667f), bm.M(1.33f), 1.0f, 2131232251));
        addView(a2, x2f.t(-1, -2, 1, 32, 4, 32, 24));
    }

    @Override
    public final void updateColors() {
        uc8 uc8Var = this.c.q0;
        setBackgroundColor(uc8Var.getThemedColor(vxb.X5));
        this.a.setTextColor(uc8Var.getThemedColor(vxb.s6));
        int i = vxb.Rc;
        int themedColor = uc8Var.getThemedColor(i);
        dd6 dd6Var = this.b;
        dd6Var.setTextColor(themedColor);
        dd6Var.setLinkTextColor(uc8Var.getThemedColor(i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
