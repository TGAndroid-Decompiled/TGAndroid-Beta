package defpackage;

import android.app.Activity;
import android.text.style.CharacterStyle;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
public final class iv1 extends UndoView {
    public final byte n0 = 1;
    public final Object o0;

    public iv1(yx1 yx1Var, Activity activity, yx1 yx1Var2, h8c h8cVar) {
        super(activity, yx1Var2, true, h8cVar);
        this.o0 = yx1Var;
    }

    @Override
    public final void b(CharacterStyle characterStyle) {
        switch (this.n0) {
            case 0:
                ((yx1) this.o0).s6(characterStyle, false, null, null);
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
                ((tj5) this.o0).invalidate();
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
                fu1 fu1Var = ((yx1) this.o0).q2;
                if (fu1Var != null && (((i2 = fu1Var.a0) == 1 || i2 == 3) && fu1Var.W)) {
                    f = cn.M(fu1Var.getStyleHeight());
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

    public iv1(tj5 tj5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.o0 = tj5Var;
    }
}
