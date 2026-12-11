package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class s34 extends b28 {
    public final y44 c;

    public s34(y44 y44Var) {
        this.c = y44Var;
    }

    @Override
    public final void a(mqc mqcVar, Object obj) {
        mqcVar.removeView((View) obj);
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
                return jh6.M0(2131754751, null);
            }
            return jh6.M0(2131754875, null);
        }
        return jh6.M0(2131751155, null);
    }

    @Override
    public final Object e(mqc mqcVar, int i) {
        FrameLayout frameLayout = ((u44) this.c.e.get(i)).b;
        mqcVar.addView(frameLayout);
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
