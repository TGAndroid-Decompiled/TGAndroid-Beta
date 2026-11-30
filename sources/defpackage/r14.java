package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class r14 extends rw7 {
    public final x24 c;

    public r14(x24 x24Var) {
        this.c = x24Var;
    }

    @Override
    public final void a(wkc wkcVar, Object obj) {
        wkcVar.removeView((View) obj);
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
                return sc6.M0(2131754751, null);
            }
            return sc6.M0(2131754875, null);
        }
        return sc6.M0(2131751153, null);
    }

    @Override
    public final Object e(wkc wkcVar, int i) {
        FrameLayout frameLayout = ((t24) this.c.e.get(i)).b;
        wkcVar.addView(frameLayout);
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
