package defpackage;

import android.app.Activity;
import android.text.style.CharacterStyle;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
public final class gv1 extends UndoView {
    public final byte n0 = 1;
    public final Object o0;

    public gv1(wx1 wx1Var, Activity activity, wx1 wx1Var2, z6c z6cVar) {
        super(activity, wx1Var2, true, z6cVar);
        this.o0 = wx1Var;
    }

    @Override
    public final void b(CharacterStyle characterStyle) {
        switch (this.n0) {
            case 0:
                ((wx1) this.o0).s6(characterStyle, false, null, null);
                return;
            default:
                return;
        }
    }

    @Override
    public final void invalidate() {
        switch (this.n0) {
            case 1:
                super.invalidate();
                ((pj5) this.o0).invalidate();
                return;
            default:
                super.invalidate();
                return;
        }
    }

    @Override
    public final void k(long j, int i, Object obj, Object obj2, Runnable runnable, Runnable runnable2) {
        float f;
        int i2;
        switch (this.n0) {
            case 0:
                du1 du1Var = ((wx1) this.o0).q2;
                if (du1Var != null && (((i2 = du1Var.a0) == 1 || i2 == 3) && du1Var.W)) {
                    f = cn.M(du1Var.getStyleHeight());
                } else {
                    f = 0.0f;
                }
                setAdditionalTranslationY(f);
                super.k(j, i, obj, obj2, runnable, runnable2);
                return;
            default:
                super.k(j, i, obj, obj2, runnable, runnable2);
                return;
        }
    }

    public gv1(pj5 pj5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.o0 = pj5Var;
    }
}
