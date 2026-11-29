package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class g68 extends LinearLayout implements tqb {
    public final n86 a;
    public final n86 b;
    public final i68 c;

    public g68(i68 i68Var, Context context) {
        super(context);
        wqb wqbVar;
        int i;
        wqb wqbVar2;
        this.c = i68Var;
        setOrientation(1);
        int i2 = brb.d6;
        p68 p68Var = i68Var.q0;
        asb.h(i2, p68Var.getResourceProvider(), this);
        df0 df0Var = new df0(getContext());
        df0Var.setImageDrawable(new q49(2131624314, hm.L(120.0f), hm.L(120.0f)));
        addView(df0Var, dve.t(120, 120, 1, 0, 6, 0, 0));
        Context context2 = getContext();
        int i3 = brb.y6;
        wqbVar = ((e) p68Var).resourceProvider;
        n86 a = k3f.a(context2, 14.0f, i3, false, wqbVar);
        this.a = a;
        a.setGravity(17);
        if (!i68Var.n0) {
            i = 2131750009;
        } else {
            i = 2131750008;
        }
        a.setText(nd6.M0(i, null));
        addView(a, dve.t(-1, -2, 1, 64, 8, 64, 8));
        Context context3 = getContext();
        int i4 = brb.Xc;
        wqbVar2 = ((e) p68Var).resourceProvider;
        n86 a2 = k3f.a(context3, 14.0f, i4, false, wqbVar2);
        this.b = a2;
        a2.setGravity(17);
        a2.setText(hm.F2(hm.N2(nd6.M0(2131750010, null), -1, 0, new z48(this, (byte) 3), null), true, hm.L(2.6666667f), hm.L(1.33f), 1.0f, 2131232247));
        addView(a2, dve.t(-1, -2, 1, 32, 4, 32, 24));
    }

    @Override
    public final void updateColors() {
        p68 p68Var = this.c.q0;
        setBackgroundColor(p68Var.getThemedColor(brb.d6));
        this.a.setTextColor(p68Var.getThemedColor(brb.y6));
        int i = brb.Xc;
        int themedColor = p68Var.getThemedColor(i);
        n86 n86Var = this.b;
        n86Var.setTextColor(themedColor);
        n86Var.setLinkTextColor(p68Var.getThemedColor(i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
