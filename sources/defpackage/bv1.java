package defpackage;

import android.app.Activity;
import android.text.style.CharacterStyle;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
public final class bv1 extends UndoView {
    public final byte n0 = 1;
    public final Object o0;

    public bv1(rx1 rx1Var, Activity activity, rx1 rx1Var2, krd krdVar) {
        super(activity, rx1Var2, true, krdVar);
        this.o0 = rx1Var;
    }

    @Override
    public final void b(CharacterStyle characterStyle) {
        switch (this.n0) {
            case 0:
                ((rx1) this.o0).t6(characterStyle, false, null, null);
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
                ((kj5) this.o0).invalidate();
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
                yt1 yt1Var = ((rx1) this.o0).q2;
                if (yt1Var != null && (((i2 = yt1Var.a0) == 1 || i2 == 3) && yt1Var.W)) {
                    f = an.M(yt1Var.getStyleHeight());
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

    public bv1(kj5 kj5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.o0 = kj5Var;
    }
}
