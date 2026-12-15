package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class pc8 extends LinearLayout implements xxb {
    public final gd6 a;
    public final gd6 b;
    public final rc8 c;

    public pc8(rc8 rc8Var, Context context) {
        super(context);
        ayb aybVar;
        int i;
        ayb aybVar2;
        this.c = rc8Var;
        setOrientation(1);
        int i2 = eyb.X5;
        yc8 yc8Var = rc8Var.q0;
        gzb.h(i2, yc8Var.getResourceProvider(), this);
        mf0 mf0Var = new mf0(getContext());
        mf0Var.setImageDrawable(new eb9(2131624317, bm.M(120.0f), bm.M(120.0f)));
        addView(mf0Var, j3f.t(120, 120, 1, 0, 6, 0, 0));
        Context context2 = getContext();
        int i3 = eyb.s6;
        aybVar = ((e) yc8Var).resourceProvider;
        gd6 a = mbf.a(context2, 14.0f, i3, false, aybVar);
        this.a = a;
        a.setGravity(17);
        if (!rc8Var.n0) {
            i = 2131750031;
        } else {
            i = 2131750030;
        }
        a.setText(ii6.M0(i, null));
        addView(a, j3f.t(-1, -2, 1, 64, 8, 64, 8));
        Context context3 = getContext();
        int i4 = eyb.Rc;
        aybVar2 = ((e) yc8Var).resourceProvider;
        gd6 a2 = mbf.a(context3, 14.0f, i4, false, aybVar2);
        this.b = a2;
        a2.setGravity(17);
        a2.setText(bm.I2(bm.Q2(ii6.M0(2131750032, null), -1, 0, new j38(this, (byte) 14), null), true, bm.M(2.6666667f), bm.M(1.33f), 1.0f, 2131232251));
        addView(a2, j3f.t(-1, -2, 1, 32, 4, 32, 24));
    }

    @Override
    public final void updateColors() {
        yc8 yc8Var = this.c.q0;
        setBackgroundColor(yc8Var.getThemedColor(eyb.X5));
        this.a.setTextColor(yc8Var.getThemedColor(eyb.s6));
        int i = eyb.Rc;
        int themedColor = yc8Var.getThemedColor(i);
        gd6 gd6Var = this.b;
        gd6Var.setTextColor(themedColor);
        gd6Var.setLinkTextColor(yc8Var.getThemedColor(i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
