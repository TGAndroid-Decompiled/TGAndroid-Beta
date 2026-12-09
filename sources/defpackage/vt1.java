package defpackage;

import android.app.Activity;
import android.text.style.CharacterStyle;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
public final class vt1 extends UndoView {
    public final byte k0 = 0;
    public final Object l0;

    public vt1(kw1 kw1Var, Activity activity, kw1 kw1Var2, iwb iwbVar) {
        super(activity, kw1Var2, true, iwbVar);
        this.l0 = kw1Var;
    }

    @Override
    public final void b(CharacterStyle characterStyle) {
        switch (this.k0) {
            case 0:
                ((kw1) this.l0).m6(characterStyle, false, null, null);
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
                ((tc5) this.l0).invalidate();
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
                ss1 ss1Var = ((kw1) this.l0).m2;
                if (ss1Var != null && (((i2 = ss1Var.U) == 1 || i2 == 3) && ss1Var.T)) {
                    f = bm.M(ss1Var.getStyleHeight());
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

    public vt1(tc5 tc5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.l0 = tc5Var;
    }
}
