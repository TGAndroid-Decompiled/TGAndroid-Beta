package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class h44 extends y48 {
    public final n54 c;

    public h44(n54 n54Var) {
        this.c = n54Var;
    }

    @Override
    public final void a(yvc yvcVar, Object obj) {
        yvcVar.removeView((View) obj);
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
                return wi6.M0(2131754751, null);
            }
            return wi6.M0(2131754875, null);
        }
        return wi6.M0(2131751152, null);
    }

    @Override
    public final Object e(yvc yvcVar, int i) {
        FrameLayout frameLayout = ((j54) this.c.e.get(i)).b;
        yvcVar.addView(frameLayout);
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
