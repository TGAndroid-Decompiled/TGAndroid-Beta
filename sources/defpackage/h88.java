package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class h88 extends LinearLayout implements vsb {
    public final t96 a;
    public final t96 b;
    public final j88 c;

    public h88(j88 j88Var, Context context) {
        super(context);
        ysb ysbVar;
        int i;
        ysb ysbVar2;
        this.c = j88Var;
        setOrientation(1);
        int i2 = ctb.d6;
        q88 q88Var = j88Var.q0;
        aub.h(i2, q88Var.getResourceProvider(), this);
        ne0 ne0Var = new ne0(getContext());
        ne0Var.setImageDrawable(new r69(2131624316, gl.M(120.0f), gl.M(120.0f)));
        addView(ne0Var, uxe.t(120, 120, 1, 0, 6, 0, 0));
        Context context2 = getContext();
        int i3 = ctb.y6;
        ysbVar = ((e) q88Var).resourceProvider;
        t96 a = u5f.a(context2, 14.0f, i3, false, ysbVar);
        this.a = a;
        a.setGravity(17);
        if (!j88Var.n0) {
            i = 2131750033;
        } else {
            i = 2131750032;
        }
        a.setText(ve6.M0(i, null));
        addView(a, uxe.t(-1, -2, 1, 64, 8, 64, 8));
        Context context3 = getContext();
        int i4 = ctb.Xc;
        ysbVar2 = ((e) q88Var).resourceProvider;
        t96 a2 = u5f.a(context3, 14.0f, i4, false, ysbVar2);
        this.b = a2;
        a2.setGravity(17);
        a2.setText(gl.G2(gl.O2(ve6.M0(2131750034, null), -1, 0, new a78(this, (byte) 3), null), true, gl.M(2.6666667f), gl.M(1.33f), 1.0f, 2131232249));
        addView(a2, uxe.t(-1, -2, 1, 32, 4, 32, 24));
    }

    @Override
    public final void updateColors() {
        q88 q88Var = this.c.q0;
        setBackgroundColor(q88Var.getThemedColor(ctb.d6));
        this.a.setTextColor(q88Var.getThemedColor(ctb.y6));
        int i = ctb.Xc;
        int themedColor = q88Var.getThemedColor(i);
        t96 t96Var = this.b;
        t96Var.setTextColor(themedColor);
        t96Var.setLinkTextColor(q88Var.getThemedColor(i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
