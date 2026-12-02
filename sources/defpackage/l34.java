package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class l34 extends tz7 {
    public final r44 c;

    public l34(r44 r44Var) {
        this.c = r44Var;
    }

    @Override
    public final void a(goc gocVar, Object obj) {
        gocVar.removeView((View) obj);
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
                return pf6.M0(2131754751, null);
            }
            return pf6.M0(2131754875, null);
        }
        return pf6.M0(2131751153, null);
    }

    @Override
    public final Object e(goc gocVar, int i) {
        FrameLayout frameLayout = ((n44) this.c.e.get(i)).b;
        gocVar.addView(frameLayout);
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
