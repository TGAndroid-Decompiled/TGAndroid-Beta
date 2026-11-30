package defpackage;

import android.app.Activity;
import android.text.style.CharacterStyle;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
public final class ns1 extends UndoView {
    public final byte k0 = 0;
    public final Object l0;

    public ns1(cv1 cv1Var, Activity activity, cv1 cv1Var2, trb trbVar) {
        super(activity, cv1Var2, true, trbVar);
        this.l0 = cv1Var;
    }

    @Override
    public final void b(CharacterStyle characterStyle) {
        switch (this.k0) {
            case 0:
                ((cv1) this.l0).l6(characterStyle, false, null, null);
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
                ((h95) this.l0).invalidate();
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
                jr1 jr1Var = ((cv1) this.l0).m2;
                if (jr1Var != null && (((i2 = jr1Var.U) == 1 || i2 == 3) && jr1Var.T)) {
                    f = hl.M(jr1Var.getStyleHeight());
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

    public ns1(h95 h95Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.l0 = h95Var;
    }
}
