package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class oc8 extends LinearLayout implements vxb {
    public final fd6 a;
    public final fd6 b;
    public final qc8 c;

    public oc8(qc8 qc8Var, Context context) {
        super(context);
        yxb yxbVar;
        int i;
        yxb yxbVar2;
        this.c = qc8Var;
        setOrientation(1);
        int i2 = cyb.X5;
        xc8 xc8Var = qc8Var.q0;
        ezb.h(i2, xc8Var.getResourceProvider(), this);
        mf0 mf0Var = new mf0(getContext());
        mf0Var.setImageDrawable(new db9(2131624317, bm.M(120.0f), bm.M(120.0f)));
        addView(mf0Var, h3f.t(120, 120, 1, 0, 6, 0, 0));
        Context context2 = getContext();
        int i3 = cyb.s6;
        yxbVar = ((e) xc8Var).resourceProvider;
        fd6 a = kbf.a(context2, 14.0f, i3, false, yxbVar);
        this.a = a;
        a.setGravity(17);
        if (!qc8Var.n0) {
            i = 2131750031;
        } else {
            i = 2131750030;
        }
        a.setText(hi6.M0(i, null));
        addView(a, h3f.t(-1, -2, 1, 64, 8, 64, 8));
        Context context3 = getContext();
        int i4 = cyb.Rc;
        yxbVar2 = ((e) xc8Var).resourceProvider;
        fd6 a2 = kbf.a(context3, 14.0f, i4, false, yxbVar2);
        this.b = a2;
        a2.setGravity(17);
        a2.setText(bm.I2(bm.Q2(hi6.M0(2131750032, null), -1, 0, new i38(this, (byte) 14), null), true, bm.M(2.6666667f), bm.M(1.33f), 1.0f, 2131232251));
        addView(a2, h3f.t(-1, -2, 1, 32, 4, 32, 24));
    }

    @Override
    public final void updateColors() {
        xc8 xc8Var = this.c.q0;
        setBackgroundColor(xc8Var.getThemedColor(cyb.X5));
        this.a.setTextColor(xc8Var.getThemedColor(cyb.s6));
        int i = cyb.Rc;
        int themedColor = xc8Var.getThemedColor(i);
        fd6 fd6Var = this.b;
        fd6Var.setTextColor(themedColor);
        fd6Var.setLinkTextColor(xc8Var.getThemedColor(i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
