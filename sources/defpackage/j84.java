package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class j84 extends mb8 {
    public final p94 c;

    public j84(p94 p94Var) {
        this.c = p94Var;
    }

    @Override
    public final void a(j5d j5dVar, Object obj) {
        j5dVar.removeView((View) obj);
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
                return xo6.M0(2131754751, null);
            }
            return xo6.M0(2131754875, null);
        }
        return xo6.M0(2131751119, null);
    }

    @Override
    public final Object e(j5d j5dVar, int i) {
        FrameLayout frameLayout = ((l94) this.c.e.get(i)).b;
        j5dVar.addView(frameLayout);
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
