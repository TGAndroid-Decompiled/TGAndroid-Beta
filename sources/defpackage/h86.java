package defpackage;

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class h86 extends LimitPreviewView {
    public final i86 q0;

    public h86(i86 i86Var, Context context, int i, int i2, int i3, float f, stb stbVar) {
        super(context, i, i2, i3, f, stbVar);
        this.q0 = i86Var;
    }

    @Override
    public final void invalidate() {
        if (this.q0.e.W1) {
            return;
        }
        super.invalidate();
    }
}
