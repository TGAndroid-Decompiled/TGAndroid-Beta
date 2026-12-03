package defpackage;

import android.app.Activity;
import android.text.style.CharacterStyle;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
public final class nt1 extends UndoView {
    public final byte k0 = 1;
    public final Object l0;

    public nt1(cw1 cw1Var, Activity activity, cw1 cw1Var2, stb stbVar) {
        super(activity, cw1Var2, true, stbVar);
        this.l0 = cw1Var;
    }

    @Override
    public final void b(CharacterStyle characterStyle) {
        switch (this.k0) {
            case 0:
                ((cw1) this.l0).m6(characterStyle, false, null, null);
                return;
            default:
                return;
        }
    }

    @Override
    public final void invalidate() {
        switch (this.k0) {
            case 1:
                super.invalidate();
                ((ab5) this.l0).invalidate();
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
        switch (this.k0) {
            case 0:
                is1 is1Var = ((cw1) this.l0).m2;
                if (is1Var != null && (((i2 = is1Var.U) == 1 || i2 == 3) && is1Var.T)) {
                    f = pl.M(is1Var.getStyleHeight());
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

    public nt1(ab5 ab5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.l0 = ab5Var;
    }
}
