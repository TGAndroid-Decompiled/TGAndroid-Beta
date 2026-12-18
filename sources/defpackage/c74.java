package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class c74 extends x98 {
    public final i84 c;

    public c74(i84 i84Var) {
        this.c = i84Var;
    }

    @Override
    public final void a(z2d z2dVar, Object obj) {
        z2dVar.removeView((View) obj);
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
                return on6.M0(2131754751, null);
            }
            return on6.M0(2131754875, null);
        }
        return on6.M0(2131751155, null);
    }

    @Override
    public final Object e(z2d z2dVar, int i) {
        FrameLayout frameLayout = ((e84) this.c.e.get(i)).b;
        z2dVar.addView(frameLayout);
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
