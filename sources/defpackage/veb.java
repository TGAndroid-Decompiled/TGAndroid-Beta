package defpackage;

import android.content.Context;
public final class veb extends m9b {
    public final efb V0;

    public veb(efb efbVar, int i, Context context, efb efbVar2, j63 j63Var) {
        super(i, context, efbVar2, j63Var);
        this.V0 = efbVar;
    }

    @Override
    public final void invalidate() {
        if (dm5.c) {
            dm5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (dm5.c) {
            dm5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
