package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class p44 extends i58 {
    public final u54 c;

    public p44(u54 u54Var) {
        this.c = u54Var;
    }

    @Override
    public final void a(ajf ajfVar, Object obj) {
        ajfVar.removeView((View) obj);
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
                return fj6.M0(2131754751, null);
            }
            return fj6.M0(2131754875, null);
        }
        return fj6.M0(2131751119, null);
    }

    @Override
    public final Object e(ajf ajfVar, int i) {
        FrameLayout frameLayout = ((q54) this.c.e.get(i)).b;
        ajfVar.addView(frameLayout);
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
