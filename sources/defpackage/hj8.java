package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class hj8 extends LinearLayout implements c6c {
    public final mi6 a;
    public final mi6 b;
    public final jj8 c;

    public hj8(jj8 jj8Var, Context context) {
        super(context);
        f6c f6cVar;
        int i;
        f6c f6cVar2;
        this.c = jj8Var;
        setOrientation(1);
        int i2 = j6c.X5;
        qj8 qj8Var = jj8Var.t0;
        m7c.h(i2, qj8Var.getResourceProvider(), this);
        xf0 xf0Var = new xf0(getContext());
        xf0Var.setImageDrawable(new bi9(2131624330, cm.M(120.0f), cm.M(120.0f)));
        addView(xf0Var, zdf.t(120, 120, 1, 0, 6, 0, 0));
        Context context2 = getContext();
        int i3 = j6c.s6;
        f6cVar = ((e) qj8Var).resourceProvider;
        mi6 a = ymf.a(context2, 14.0f, i3, false, f6cVar);
        this.a = a;
        a.setGravity(17);
        if (!jj8Var.q0) {
            i = 2131750007;
        } else {
            i = 2131750006;
        }
        a.setText(on6.M0(i, null));
        addView(a, zdf.t(-1, -2, 1, 64, 8, 64, 8));
        Context context3 = getContext();
        int i4 = j6c.Rc;
        f6cVar2 = ((e) qj8Var).resourceProvider;
        mi6 a2 = ymf.a(context3, 14.0f, i4, false, f6cVar2);
        this.b = a2;
        a2.setGravity(17);
        a2.setText(cm.I2(cm.Q2(on6.M0(2131750008, null), -1, 0, new p88(this, (byte) 16), null), true, cm.M(2.6666667f), cm.M(1.33f), 1.0f, 2131232255));
        addView(a2, zdf.t(-1, -2, 1, 32, 4, 32, 24));
    }

    @Override
    public final void updateColors() {
        qj8 qj8Var = this.c.t0;
        setBackgroundColor(qj8Var.getThemedColor(j6c.X5));
        this.a.setTextColor(qj8Var.getThemedColor(j6c.s6));
        int i = j6c.Rc;
        int themedColor = qj8Var.getThemedColor(i);
        mi6 mi6Var = this.b;
        mi6Var.setTextColor(themedColor);
        mi6Var.setLinkTextColor(qj8Var.getThemedColor(i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
