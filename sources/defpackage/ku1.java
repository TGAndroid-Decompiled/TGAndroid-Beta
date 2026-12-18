package defpackage;

import android.app.Activity;
import android.text.style.CharacterStyle;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
public final class ku1 extends UndoView {
    public final byte n0 = 1;
    public final Object o0;

    public ku1(zw1 zw1Var, Activity activity, zw1 zw1Var2, f6c f6cVar) {
        super(activity, zw1Var2, true, f6cVar);
        this.o0 = zw1Var;
    }

    @Override
    public final void b(CharacterStyle characterStyle) {
        switch (this.n0) {
            case 0:
                ((zw1) this.o0).s6(characterStyle, false, null, null);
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
                ((mi5) this.o0).invalidate();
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
                it1 it1Var = ((zw1) this.o0).p2;
                if (it1Var != null && (((i2 = it1Var.a0) == 1 || i2 == 3) && it1Var.W)) {
                    f = cm.M(it1Var.getStyleHeight());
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

    public ku1(mi5 mi5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.o0 = mi5Var;
    }
}
