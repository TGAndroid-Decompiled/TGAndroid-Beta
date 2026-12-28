package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class o44 extends p38 {
    public final t54 c;

    public o44(t54 t54Var) {
        this.c = t54Var;
    }

    @Override
    public final void a(dff dffVar, Object obj) {
        dffVar.removeView((View) obj);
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
                return ki6.M0(2131754751, null);
            }
            return ki6.M0(2131754875, null);
        }
        return ki6.M0(2131751119, null);
    }

    @Override
    public final Object e(dff dffVar, int i) {
        FrameLayout frameLayout = ((p54) this.c.e.get(i)).b;
        dffVar.addView(frameLayout);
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
