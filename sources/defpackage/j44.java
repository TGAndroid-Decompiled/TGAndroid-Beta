package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class j44 extends k38 {
    public final p54 c;

    public j44(p54 p54Var) {
        this.c = p54Var;
    }

    @Override
    public final void a(rsc rscVar, Object obj) {
        rscVar.removeView((View) obj);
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
        return ki6.M0(2131751155, null);
    }

    @Override
    public final Object e(rsc rscVar, int i) {
        FrameLayout frameLayout = ((l54) this.c.e.get(i)).b;
        rscVar.addView(frameLayout);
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
