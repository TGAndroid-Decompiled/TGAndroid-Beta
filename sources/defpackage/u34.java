package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class u34 extends m28 {
    public final a54 c;

    public u34(a54 a54Var) {
        this.c = a54Var;
    }

    @Override
    public final void a(wqc wqcVar, Object obj) {
        wqcVar.removeView((View) obj);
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
                return kh6.M0(2131754751, null);
            }
            return kh6.M0(2131754875, null);
        }
        return kh6.M0(2131751154, null);
    }

    @Override
    public final Object e(wqc wqcVar, int i) {
        FrameLayout frameLayout = ((w44) this.c.e.get(i)).b;
        wqcVar.addView(frameLayout);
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
