package defpackage;

import android.app.Activity;
import android.text.style.CharacterStyle;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
public final class st1 extends UndoView {
    public final byte k0 = 0;
    public final Object l0;

    public st1(gw1 gw1Var, Activity activity, gw1 gw1Var2, ayb aybVar) {
        super(activity, gw1Var2, true, aybVar);
        this.l0 = gw1Var;
    }

    @Override
    public final void b(CharacterStyle characterStyle) {
        switch (this.k0) {
            case 0:
                ((gw1) this.l0).l6(characterStyle, false, null, null);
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
                ((rd5) this.l0).invalidate();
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
                qs1 qs1Var = ((gw1) this.l0).m2;
                if (qs1Var != null && (((i2 = qs1Var.U) == 1 || i2 == 3) && qs1Var.T)) {
                    f = bm.M(qs1Var.getStyleHeight());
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

    public st1(rd5 rd5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.l0 = rd5Var;
    }
}
