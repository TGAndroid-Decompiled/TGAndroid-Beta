package defpackage;

import android.app.Activity;
import android.text.style.CharacterStyle;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
public final class mt1 extends UndoView {
    public final byte k0 = 0;
    public final Object l0;

    public mt1(bw1 bw1Var, Activity activity, bw1 bw1Var2, stb stbVar) {
        super(activity, bw1Var2, true, stbVar);
        this.l0 = bw1Var;
    }

    @Override
    public final void b(CharacterStyle characterStyle) {
        switch (this.k0) {
            case 0:
                ((bw1) this.l0).m6(characterStyle, false, null, null);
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
                ((za5) this.l0).invalidate();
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
                hs1 hs1Var = ((bw1) this.l0).m2;
                if (hs1Var != null && (((i2 = hs1Var.U) == 1 || i2 == 3) && hs1Var.T)) {
                    f = ol.M(hs1Var.getStyleHeight());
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

    public mt1(za5 za5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.l0 = za5Var;
    }
}
