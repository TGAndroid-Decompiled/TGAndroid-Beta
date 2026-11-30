package defpackage;

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class l56 extends LimitPreviewView {
    public final m56 q0;

    public l56(m56 m56Var, Context context, int i, int i2, int i3, float f, kqb kqbVar) {
        super(context, i, i2, i3, f, kqbVar);
        this.q0 = m56Var;
    }

    @Override
    public final void invalidate() {
        if (this.q0.e.a2) {
            return;
        }
        super.invalidate();
    }
}
