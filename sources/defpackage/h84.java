package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class h84 extends na8 {
    public final n94 c;

    public h84(n94 n94Var) {
        this.c = n94Var;
    }

    @Override
    public final void a(y3d y3dVar, Object obj) {
        y3dVar.removeView((View) obj);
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
                return uo6.M0(2131754751, null);
            }
            return uo6.M0(2131754875, null);
        }
        return uo6.M0(2131751119, null);
    }

    @Override
    public final Object e(y3d y3dVar, int i) {
        FrameLayout frameLayout = ((j94) this.c.e.get(i)).b;
        y3dVar.addView(frameLayout);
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
