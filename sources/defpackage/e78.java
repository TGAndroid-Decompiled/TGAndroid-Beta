package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class e78 extends LinearLayout implements qrb {
    public final v86 a;
    public final v86 b;
    public final g78 c;

    public e78(g78 g78Var, Context context) {
        super(context);
        trb trbVar;
        int i;
        trb trbVar2;
        this.c = g78Var;
        setOrientation(1);
        int i2 = xrb.d6;
        n78 n78Var = g78Var.q0;
        vsb.h(i2, n78Var.getResourceProvider(), this);
        de0 de0Var = new de0(getContext());
        de0Var.setImageDrawable(new p59(2131624316, hl.M(120.0f), hl.M(120.0f)));
        addView(de0Var, rwe.t(120, 120, 1, 0, 6, 0, 0));
        Context context2 = getContext();
        int i3 = xrb.y6;
        trbVar = ((e) n78Var).resourceProvider;
        v86 a = r4f.a(context2, 14.0f, i3, false, trbVar);
        this.a = a;
        a.setGravity(17);
        if (!g78Var.n0) {
            i = 2131750033;
        } else {
            i = 2131750032;
        }
        a.setText(xd6.M0(i, null));
        addView(a, rwe.t(-1, -2, 1, 64, 8, 64, 8));
        Context context3 = getContext();
        int i4 = xrb.Xc;
        trbVar2 = ((e) n78Var).resourceProvider;
        v86 a2 = r4f.a(context3, 14.0f, i4, false, trbVar2);
        this.b = a2;
        a2.setGravity(17);
        a2.setText(hl.G2(hl.O2(xd6.M0(2131750034, null), -1, 0, new a68(this, (byte) 2), null), true, hl.M(2.6666667f), hl.M(1.33f), 1.0f, 2131232249));
        addView(a2, rwe.t(-1, -2, 1, 32, 4, 32, 24));
    }

    @Override
    public final void updateColors() {
        n78 n78Var = this.c.q0;
        setBackgroundColor(n78Var.getThemedColor(xrb.d6));
        this.a.setTextColor(n78Var.getThemedColor(xrb.y6));
        int i = xrb.Xc;
        int themedColor = n78Var.getThemedColor(i);
        v86 v86Var = this.b;
        v86Var.setTextColor(themedColor);
        v86Var.setLinkTextColor(n78Var.getThemedColor(i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
