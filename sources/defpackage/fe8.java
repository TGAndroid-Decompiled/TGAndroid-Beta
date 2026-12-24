package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class fe8 extends LinearLayout implements h0c {
    public final ud6 a;
    public final ud6 b;
    public final he8 c;

    public fe8(he8 he8Var, Context context) {
        super(context);
        k0c k0cVar;
        int i;
        k0c k0cVar2;
        this.c = he8Var;
        setOrientation(1);
        int i2 = p0c.X5;
        oe8 oe8Var = he8Var.q0;
        r1c.h(i2, oe8Var.getResourceProvider(), this);
        mf0 mf0Var = new mf0(getContext());
        mf0Var.setImageDrawable(new cd9(2131624318, bm.M(120.0f), bm.M(120.0f)));
        addView(mf0Var, n6f.t(120, 120, 1, 0, 6, 0, 0));
        Context context2 = getContext();
        int i3 = p0c.s6;
        k0cVar = ((e) oe8Var).resourceProvider;
        ud6 a = sef.a(context2, 14.0f, i3, false, k0cVar);
        this.a = a;
        a.setGravity(17);
        if (!he8Var.n0) {
            i = 2131749994;
        } else {
            i = 2131749993;
        }
        a.setText(wi6.M0(i, null));
        addView(a, n6f.t(-1, -2, 1, 64, 8, 64, 8));
        Context context3 = getContext();
        int i4 = p0c.Rc;
        k0cVar2 = ((e) oe8Var).resourceProvider;
        ud6 a2 = sef.a(context3, 14.0f, i4, false, k0cVar2);
        this.b = a2;
        a2.setGravity(17);
        a2.setText(bm.J2(bm.R2(wi6.M0(2131749995, null), -1, 0, new a58(this, (byte) 14), null), true, bm.M(2.6666667f), bm.M(1.33f), 1.0f, 2131232255));
        addView(a2, n6f.t(-1, -2, 1, 32, 4, 32, 24));
    }

    @Override
    public final void updateColors() {
        oe8 oe8Var = this.c.q0;
        setBackgroundColor(oe8Var.getThemedColor(p0c.X5));
        this.a.setTextColor(oe8Var.getThemedColor(p0c.s6));
        int i = p0c.Rc;
        int themedColor = oe8Var.getThemedColor(i);
        ud6 ud6Var = this.b;
        ud6Var.setTextColor(themedColor);
        ud6Var.setLinkTextColor(oe8Var.getThemedColor(i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
