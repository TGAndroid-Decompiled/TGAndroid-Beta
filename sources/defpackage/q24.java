package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class q24 extends zy7 {
    public final w34 c;

    public q24(w34 w34Var) {
        this.c = w34Var;
    }

    @Override
    public final void a(enc encVar, Object obj) {
        encVar.removeView((View) obj);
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
                return ue6.M0(2131754751, null);
            }
            return ue6.M0(2131754875, null);
        }
        return ue6.M0(2131751153, null);
    }

    @Override
    public final Object e(enc encVar, int i) {
        FrameLayout frameLayout = ((s34) this.c.e.get(i)).b;
        encVar.addView(frameLayout);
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
