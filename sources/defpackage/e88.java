package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class e88 extends LinearLayout implements ssb {
    public final t96 a;
    public final t96 b;
    public final g88 c;

    public e88(g88 g88Var, Context context) {
        super(context);
        vsb vsbVar;
        int i;
        vsb vsbVar2;
        this.c = g88Var;
        setOrientation(1);
        int i2 = zsb.d6;
        n88 n88Var = g88Var.q0;
        xtb.h(i2, n88Var.getResourceProvider(), this);
        ne0 ne0Var = new ne0(getContext());
        ne0Var.setImageDrawable(new o69(2131624316, gl.M(120.0f), gl.M(120.0f)));
        addView(ne0Var, rxe.t(120, 120, 1, 0, 6, 0, 0));
        Context context2 = getContext();
        int i3 = zsb.y6;
        vsbVar = ((e) n88Var).resourceProvider;
        t96 a = r5f.a(context2, 14.0f, i3, false, vsbVar);
        this.a = a;
        a.setGravity(17);
        if (!g88Var.n0) {
            i = 2131750033;
        } else {
            i = 2131750032;
        }
        a.setText(ue6.M0(i, null));
        addView(a, rxe.t(-1, -2, 1, 64, 8, 64, 8));
        Context context3 = getContext();
        int i4 = zsb.Xc;
        vsbVar2 = ((e) n88Var).resourceProvider;
        t96 a2 = r5f.a(context3, 14.0f, i4, false, vsbVar2);
        this.b = a2;
        a2.setGravity(17);
        a2.setText(gl.G2(gl.O2(ue6.M0(2131750034, null), -1, 0, new b58(this, (byte) 5), null), true, gl.M(2.6666667f), gl.M(1.33f), 1.0f, 2131232249));
        addView(a2, rxe.t(-1, -2, 1, 32, 4, 32, 24));
    }

    @Override
    public final void updateColors() {
        n88 n88Var = this.c.q0;
        setBackgroundColor(n88Var.getThemedColor(zsb.d6));
        this.a.setTextColor(n88Var.getThemedColor(zsb.y6));
        int i = zsb.Xc;
        int themedColor = n88Var.getThemedColor(i);
        t96 t96Var = this.b;
        t96Var.setTextColor(themedColor);
        t96Var.setLinkTextColor(n88Var.getThemedColor(i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
