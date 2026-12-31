package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class u24 extends y08 {
    public final w34 c;

    public u24(w34 w34Var) {
        this.c = w34Var;
    }

    @Override
    public final void a(erf erfVar, Object obj) {
        erfVar.removeView((View) obj);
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
                return rf6.M0(2131754751, null);
            }
            return rf6.M0(2131754875, null);
        }
        return rf6.M0(2131751119, null);
    }

    @Override
    public final Object e(erf erfVar, int i) {
        FrameLayout frameLayout = ((t34) this.c.e.get(i)).b;
        erfVar.addView(frameLayout);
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
