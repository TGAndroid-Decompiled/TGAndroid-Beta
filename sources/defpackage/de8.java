package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class de8 extends LinearLayout implements rle {
    public final od6 a;
    public final od6 b;
    public final fe8 c;

    public de8(fe8 fe8Var, Context context) {
        super(context);
        ule uleVar;
        int i;
        ule uleVar2;
        this.c = fe8Var;
        setOrientation(1);
        int i2 = yle.X5;
        ne8 ne8Var = fe8Var.t0;
        ane.h(i2, ne8Var.getResourceProvider(), this);
        cg0 cg0Var = new cg0(getContext());
        cg0Var.setImageDrawable(new ic9(2131624331, nm.M(120.0f), nm.M(120.0f)));
        addView(cg0Var, euh.t(120, 120, 1, 0, 6, 0, 0));
        Context context2 = getContext();
        int i3 = yle.s6;
        uleVar = ((e) ne8Var).resourceProvider;
        od6 a = s3i.a(context2, 14.0f, i3, false, uleVar);
        this.a = a;
        a.setGravity(17);
        if (!fe8Var.q0) {
            i = 2131749960;
        } else {
            i = 2131749959;
        }
        a.setText(fj6.M0(i, null));
        addView(a, euh.t(-1, -2, 1, 64, 8, 64, 8));
        Context context3 = getContext();
        int i4 = yle.Rc;
        uleVar2 = ((e) ne8Var).resourceProvider;
        od6 a2 = s3i.a(context3, 14.0f, i4, false, uleVar2);
        this.b = a2;
        a2.setGravity(17);
        a2.setText(nm.K2(nm.S2(fj6.M0(2131749961, null), -1, 0, new kv7(this, (byte) 26), null), true, nm.M(2.6666667f), nm.M(1.33f), 1.0f, 2131232256));
        addView(a2, euh.t(-1, -2, 1, 32, 4, 32, 24));
    }

    @Override
    public final void updateColors() {
        ne8 ne8Var = this.c.t0;
        setBackgroundColor(ne8Var.getThemedColor(yle.X5));
        this.a.setTextColor(ne8Var.getThemedColor(yle.s6));
        int i = yle.Rc;
        int themedColor = ne8Var.getThemedColor(i);
        od6 od6Var = this.b;
        od6Var.setTextColor(themedColor);
        od6Var.setLinkTextColor(ne8Var.getThemedColor(i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
