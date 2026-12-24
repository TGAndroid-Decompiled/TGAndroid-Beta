package defpackage;

import android.app.Activity;
import android.text.style.CharacterStyle;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
public final class lt1 extends UndoView {
    public final byte k0 = 1;
    public final Object l0;

    public lt1(zv1 zv1Var, Activity activity, zv1 zv1Var2, k0c k0cVar) {
        super(activity, zv1Var2, true, k0cVar);
        this.l0 = zv1Var;
    }

    @Override
    public final void b(CharacterStyle characterStyle) {
        switch (this.k0) {
            case 0:
                ((zv1) this.l0).l6(characterStyle, false, null, null);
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
                ((de5) this.l0).invalidate();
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
                js1 js1Var = ((zv1) this.l0).n2;
                if (js1Var != null && (((i2 = js1Var.U) == 1 || i2 == 3) && js1Var.T)) {
                    f = bm.M(js1Var.getStyleHeight());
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

    public lt1(de5 de5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.l0 = de5Var;
    }
}
