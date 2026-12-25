package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class tj8 extends LinearLayout implements w6c {
    public final tj6 a;
    public final tj6 b;
    public final vj8 c;

    public tj8(vj8 vj8Var, Context context) {
        super(context);
        z6c z6cVar;
        int i;
        z6c z6cVar2;
        this.c = vj8Var;
        setOrientation(1);
        int i2 = d7c.X5;
        ck8 ck8Var = vj8Var.t0;
        f8c.h(i2, ck8Var.getResourceProvider(), this);
        yg0 yg0Var = new yg0(getContext());
        yg0Var.setImageDrawable(new vi9(2131624331, cn.M(120.0f), cn.M(120.0f)));
        addView(yg0Var, eff.t(120, 120, 1, 0, 6, 0, 0));
        Context context2 = getContext();
        int i3 = d7c.s6;
        z6cVar = ((e) ck8Var).resourceProvider;
        tj6 a = eof.a(context2, 14.0f, i3, false, z6cVar);
        this.a = a;
        a.setGravity(17);
        if (!vj8Var.q0) {
            i = 2131749960;
        } else {
            i = 2131749959;
        }
        a.setText(uo6.M0(i, null));
        addView(a, eff.t(-1, -2, 1, 64, 8, 64, 8));
        Context context3 = getContext();
        int i4 = d7c.Rc;
        z6cVar2 = ((e) ck8Var).resourceProvider;
        tj6 a2 = eof.a(context3, 14.0f, i4, false, z6cVar2);
        this.b = a2;
        a2.setGravity(17);
        a2.setText(cn.J2(cn.R2(uo6.M0(2131749961, null), -1, 0, new p18(this, (byte) 24), null), true, cn.M(2.6666667f), cn.M(1.33f), 1.0f, 2131232256));
        addView(a2, eff.t(-1, -2, 1, 32, 4, 32, 24));
    }

    @Override
    public final void updateColors() {
        ck8 ck8Var = this.c.t0;
        setBackgroundColor(ck8Var.getThemedColor(d7c.X5));
        this.a.setTextColor(ck8Var.getThemedColor(d7c.s6));
        int i = d7c.Rc;
        int themedColor = ck8Var.getThemedColor(i);
        tj6 tj6Var = this.b;
        tj6Var.setTextColor(themedColor);
        tj6Var.setLinkTextColor(ck8Var.getThemedColor(i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
