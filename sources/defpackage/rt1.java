package defpackage;

import android.app.Activity;
import android.text.style.CharacterStyle;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
public final class rt1 extends UndoView {
    public final byte k0 = 0;
    public final Object l0;

    public rt1(gw1 gw1Var, Activity activity, gw1 gw1Var2, nvb nvbVar) {
        super(activity, gw1Var2, true, nvbVar);
        this.l0 = gw1Var;
    }

    @Override
    public final void b(CharacterStyle characterStyle) {
        switch (this.k0) {
            case 0:
                ((gw1) this.l0).m6(characterStyle, false, null, null);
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
                ((ob5) this.l0).invalidate();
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
                ns1 ns1Var = ((gw1) this.l0).m2;
                if (ns1Var != null && (((i2 = ns1Var.U) == 1 || i2 == 3) && ns1Var.T)) {
                    f = ul.M(ns1Var.getStyleHeight());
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

    public rt1(ob5 ob5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.l0 = ob5Var;
    }
}
