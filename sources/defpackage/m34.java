package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class m34 extends a18 {
    public final s44 c;

    public m34(s44 s44Var) {
        this.c = s44Var;
    }

    @Override
    public final void a(vpc vpcVar, Object obj) {
        vpcVar.removeView((View) obj);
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
                return ag6.M0(2131754751, null);
            }
            return ag6.M0(2131754875, null);
        }
        return ag6.M0(2131751153, null);
    }

    @Override
    public final Object e(vpc vpcVar, int i) {
        FrameLayout frameLayout = ((o44) this.c.e.get(i)).b;
        vpcVar.addView(frameLayout);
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
