package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class uk8 extends LinearLayout implements e8c {
    public final vj6 a;
    public final vj6 b;
    public final wk8 c;

    public uk8(wk8 wk8Var, Context context) {
        super(context);
        h8c h8cVar;
        int i;
        h8c h8cVar2;
        this.c = wk8Var;
        setOrientation(1);
        int i2 = l8c.X5;
        dl8 dl8Var = wk8Var.t0;
        n9c.h(i2, dl8Var.getResourceProvider(), this);
        yg0 yg0Var = new yg0(getContext());
        yg0Var.setImageDrawable(new vj9(2131624331, cn.M(120.0f), cn.M(120.0f)));
        addView(yg0Var, mgf.t(120, 120, 1, 0, 6, 0, 0));
        Context context2 = getContext();
        int i3 = l8c.s6;
        h8cVar = ((e) dl8Var).resourceProvider;
        vj6 a = lpf.a(context2, 14.0f, i3, false, h8cVar);
        this.a = a;
        a.setGravity(17);
        if (!wk8Var.q0) {
            i = 2131749961;
        } else {
            i = 2131749960;
        }
        a.setText(xo6.M0(i, null));
        addView(a, mgf.t(-1, -2, 1, 64, 8, 64, 8));
        Context context3 = getContext();
        int i4 = l8c.Rc;
        h8cVar2 = ((e) dl8Var).resourceProvider;
        vj6 a2 = lpf.a(context3, 14.0f, i4, false, h8cVar2);
        this.b = a2;
        a2.setGravity(17);
        a2.setText(cn.J2(cn.R2(xo6.M0(2131749962, null), -1, 0, new x28(this, (byte) 22), null), true, cn.M(2.6666667f), cn.M(1.33f), 1.0f, 2131232256));
        addView(a2, mgf.t(-1, -2, 1, 32, 4, 32, 24));
    }

    @Override
    public final void updateColors() {
        dl8 dl8Var = this.c.t0;
        setBackgroundColor(dl8Var.getThemedColor(l8c.X5));
        this.a.setTextColor(dl8Var.getThemedColor(l8c.s6));
        int i = l8c.Rc;
        int themedColor = dl8Var.getThemedColor(i);
        vj6 vj6Var = this.b;
        vj6Var.setTextColor(themedColor);
        vj6Var.setLinkTextColor(dl8Var.getThemedColor(i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
