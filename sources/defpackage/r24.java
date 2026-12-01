package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class r24 extends cz7 {
    public final x34 c;

    public r24(x34 x34Var) {
        this.c = x34Var;
    }

    @Override
    public final void a(hnc hncVar, Object obj) {
        hncVar.removeView((View) obj);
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
                return ve6.M0(2131754751, null);
            }
            return ve6.M0(2131754875, null);
        }
        return ve6.M0(2131751153, null);
    }

    @Override
    public final Object e(hnc hncVar, int i) {
        FrameLayout frameLayout = ((t34) this.c.e.get(i)).b;
        hncVar.addView(frameLayout);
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
