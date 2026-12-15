package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class g44 extends c38 {
    public final m54 c;

    public g44(m54 m54Var) {
        this.c = m54Var;
    }

    @Override
    public final void a(fsc fscVar, Object obj) {
        fscVar.removeView((View) obj);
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
                return fi6.M0(2131754751, null);
            }
            return fi6.M0(2131754875, null);
        }
        return fi6.M0(2131751155, null);
    }

    @Override
    public final Object e(fsc fscVar, int i) {
        FrameLayout frameLayout = ((i54) this.c.e.get(i)).b;
        fscVar.addView(frameLayout);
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
