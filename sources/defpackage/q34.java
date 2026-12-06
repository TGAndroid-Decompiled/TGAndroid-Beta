package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class q34 extends h18 {
    public final w44 c;

    public q34(w44 w44Var) {
        this.c = w44Var;
    }

    @Override
    public final void a(cqc cqcVar, Object obj) {
        cqcVar.removeView((View) obj);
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
                return fg6.M0(2131754751, null);
            }
            return fg6.M0(2131754875, null);
        }
        return fg6.M0(2131751154, null);
    }

    @Override
    public final Object e(cqc cqcVar, int i) {
        FrameLayout frameLayout = ((s44) this.c.e.get(i)).b;
        cqcVar.addView(frameLayout);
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
