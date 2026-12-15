package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class rc8 extends LinearLayout implements zxb {
    public final id6 a;
    public final id6 b;
    public final tc8 c;

    public rc8(tc8 tc8Var, Context context) {
        super(context);
        cyb cybVar;
        int i;
        cyb cybVar2;
        this.c = tc8Var;
        setOrientation(1);
        int i2 = gyb.X5;
        ad8 ad8Var = tc8Var.q0;
        izb.h(i2, ad8Var.getResourceProvider(), this);
        mf0 mf0Var = new mf0(getContext());
        mf0Var.setImageDrawable(new gb9(2131624317, bm.M(120.0f), bm.M(120.0f)));
        addView(mf0Var, l3f.t(120, 120, 1, 0, 6, 0, 0));
        Context context2 = getContext();
        int i3 = gyb.s6;
        cybVar = ((e) ad8Var).resourceProvider;
        id6 a = obf.a(context2, 14.0f, i3, false, cybVar);
        this.a = a;
        a.setGravity(17);
        if (!tc8Var.n0) {
            i = 2131750031;
        } else {
            i = 2131750030;
        }
        a.setText(ki6.M0(i, null));
        addView(a, l3f.t(-1, -2, 1, 64, 8, 64, 8));
        Context context3 = getContext();
        int i4 = gyb.Rc;
        cybVar2 = ((e) ad8Var).resourceProvider;
        id6 a2 = obf.a(context3, 14.0f, i4, false, cybVar2);
        this.b = a2;
        a2.setGravity(17);
        a2.setText(bm.I2(bm.Q2(ki6.M0(2131750032, null), -1, 0, new j28(this, (byte) 15), null), true, bm.M(2.6666667f), bm.M(1.33f), 1.0f, 2131232251));
        addView(a2, l3f.t(-1, -2, 1, 32, 4, 32, 24));
    }

    @Override
    public final void updateColors() {
        ad8 ad8Var = this.c.q0;
        setBackgroundColor(ad8Var.getThemedColor(gyb.X5));
        this.a.setTextColor(ad8Var.getThemedColor(gyb.s6));
        int i = gyb.Rc;
        int themedColor = ad8Var.getThemedColor(i);
        id6 id6Var = this.b;
        id6Var.setTextColor(themedColor);
        id6Var.setLinkTextColor(ad8Var.getThemedColor(i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
