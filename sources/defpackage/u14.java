package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class u14 extends yx7 {
    public final a34 c;

    public u14(a34 a34Var) {
        this.c = a34Var;
    }

    @Override
    public final void a(emc emcVar, Object obj) {
        emcVar.removeView((View) obj);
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
                return xd6.M0(2131754751, null);
            }
            return xd6.M0(2131754875, null);
        }
        return xd6.M0(2131751153, null);
    }

    @Override
    public final Object e(emc emcVar, int i) {
        FrameLayout frameLayout = ((w24) this.c.e.get(i)).b;
        emcVar.addView(frameLayout);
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
