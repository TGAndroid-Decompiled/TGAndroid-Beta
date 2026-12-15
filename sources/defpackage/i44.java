package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class i44 extends g38 {
    public final o54 c;

    public i44(o54 o54Var) {
        this.c = o54Var;
    }

    @Override
    public final void a(nsc nscVar, Object obj) {
        nscVar.removeView((View) obj);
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
                return hi6.M0(2131754751, null);
            }
            return hi6.M0(2131754875, null);
        }
        return hi6.M0(2131751155, null);
    }

    @Override
    public final Object e(nsc nscVar, int i) {
        FrameLayout frameLayout = ((k54) this.c.e.get(i)).b;
        nscVar.addView(frameLayout);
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
