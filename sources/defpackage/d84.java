package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class d84 extends ib8 {
    public final j94 c;

    public d84(j94 j94Var) {
        this.c = j94Var;
    }

    @Override
    public final void a(poe poeVar, Object obj) {
        poeVar.removeView((View) obj);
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
                return qo6.M0(2131754751, null);
            }
            return qo6.M0(2131754875, null);
        }
        return qo6.M0(2131751119, null);
    }

    @Override
    public final Object e(poe poeVar, int i) {
        FrameLayout frameLayout = ((f94) this.c.e.get(i)).b;
        poeVar.addView(frameLayout);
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
