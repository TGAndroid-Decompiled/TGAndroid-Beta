package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class m98 extends LinearLayout implements tue {
    public final aa6 a;
    public final aa6 b;
    public final o98 c;

    public m98(o98 o98Var, Context context) {
        super(context);
        wue wueVar;
        int i;
        wue wueVar2;
        this.c = o98Var;
        setOrientation(1);
        int i2 = ave.X5;
        w98 w98Var = o98Var.t0;
        bwe.h(i2, w98Var.getResourceProvider(), this);
        wf0 wf0Var = new wf0(getContext());
        wf0Var.setImageDrawable(new a79(2131624331, pm.M(120.0f), pm.M(120.0f)));
        addView(wf0Var, g2i.t(120, 120, 1, 0, 6, 0, 0));
        Context context2 = getContext();
        int i3 = ave.s6;
        wueVar = ((e) w98Var).resourceProvider;
        aa6 a = nci.a(context2, 14.0f, i3, false, wueVar);
        this.a = a;
        a.setGravity(17);
        if (!o98Var.q0) {
            i = 2131749960;
        } else {
            i = 2131749959;
        }
        a.setText(rf6.M0(i, null));
        addView(a, g2i.t(-1, -2, 1, 64, 8, 64, 8));
        Context context3 = getContext();
        int i4 = ave.Rc;
        wueVar2 = ((e) w98Var).resourceProvider;
        aa6 a2 = nci.a(context3, 14.0f, i4, false, wueVar2);
        this.b = a2;
        a2.setGravity(17);
        a2.setText(pm.K2(pm.S2(rf6.M0(2131749961, null), -1, 0, new sr7(this, (byte) 23), null), true, pm.M(2.6666667f), pm.M(1.33f), 1.0f, 2131232256));
        addView(a2, g2i.t(-1, -2, 1, 32, 4, 32, 24));
    }

    @Override
    public final void updateColors() {
        w98 w98Var = this.c.t0;
        setBackgroundColor(w98Var.getThemedColor(ave.X5));
        this.a.setTextColor(w98Var.getThemedColor(ave.s6));
        int i = ave.Rc;
        int themedColor = w98Var.getThemedColor(i);
        aa6 aa6Var = this.b;
        aa6Var.setTextColor(themedColor);
        aa6Var.setLinkTextColor(w98Var.getThemedColor(i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
