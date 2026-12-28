package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class kc8 extends LinearLayout implements tie {
    public final kd6 a;
    public final kd6 b;
    public final mc8 c;

    public kc8(mc8 mc8Var, Context context) {
        super(context);
        wie wieVar;
        int i;
        wie wieVar2;
        this.c = mc8Var;
        setOrientation(1);
        int i2 = aje.X5;
        uc8 uc8Var = mc8Var.t0;
        cke.h(i2, uc8Var.getResourceProvider(), this);
        cg0 cg0Var = new cg0(getContext());
        cg0Var.setImageDrawable(new pa9(2131624331, nm.M(120.0f), nm.M(120.0f)));
        addView(cg0Var, nqh.t(120, 120, 1, 0, 6, 0, 0));
        Context context2 = getContext();
        int i3 = aje.s6;
        wieVar = ((e) uc8Var).resourceProvider;
        kd6 a = c0i.a(context2, 14.0f, i3, false, wieVar);
        this.a = a;
        a.setGravity(17);
        if (!mc8Var.q0) {
            i = 2131749960;
        } else {
            i = 2131749959;
        }
        a.setText(ki6.M0(i, null));
        addView(a, nqh.t(-1, -2, 1, 64, 8, 64, 8));
        Context context3 = getContext();
        int i4 = aje.Rc;
        wieVar2 = ((e) uc8Var).resourceProvider;
        kd6 a2 = c0i.a(context3, 14.0f, i4, false, wieVar2);
        this.b = a2;
        a2.setGravity(17);
        a2.setText(nm.K2(nm.S2(ki6.M0(2131749961, null), -1, 0, new su7(this, (byte) 24), null), true, nm.M(2.6666667f), nm.M(1.33f), 1.0f, 2131232256));
        addView(a2, nqh.t(-1, -2, 1, 32, 4, 32, 24));
    }

    @Override
    public final void updateColors() {
        uc8 uc8Var = this.c.t0;
        setBackgroundColor(uc8Var.getThemedColor(aje.X5));
        this.a.setTextColor(uc8Var.getThemedColor(aje.s6));
        int i = aje.Rc;
        int themedColor = uc8Var.getThemedColor(i);
        kd6 kd6Var = this.b;
        kd6Var.setTextColor(themedColor);
        kd6Var.setLinkTextColor(uc8Var.getThemedColor(i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
