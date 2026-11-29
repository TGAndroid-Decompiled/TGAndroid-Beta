package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class n24 extends bx7 {
    public final t34 c;

    public n24(t34 t34Var) {
        this.c = t34Var;
    }

    @Override
    public final void a(hlc hlcVar, Object obj) {
        hlcVar.removeView((View) obj);
    }

    @Override
    public final int b() {
        return this.c.e.size();
    }

    @Override
    public final CharSequence d(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                return nd6.M0(2131754751, null);
            }
            return nd6.M0(2131754875, null);
        }
        return nd6.M0(2131751129, null);
    }

    @Override
    public final Object e(hlc hlcVar, int i) {
        FrameLayout frameLayout = ((p34) this.c.e.get(i)).b;
        hlcVar.addView(frameLayout);
        return frameLayout;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
