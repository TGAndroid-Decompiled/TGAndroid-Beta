package defpackage;

import android.content.Context;
import android.view.View;
public final class q44 extends l8f {
    public q44(Context context, int i, nbf nbfVar, sbf sbfVar, ule uleVar) {
        super(context, i, -1, false, nbfVar, sbfVar, null, uleVar, -1, 0);
        this.C2 = true;
        setOverScrollMode(2);
    }

    public final void U1(View view) {
        int i;
        if (view != null) {
            float M = nm.M(92.0f);
            float width = getWidth() - M;
            float x = view.getX();
            float width2 = view.getWidth() + x;
            if (x < M) {
                i = (int) (x - M);
            } else if (width2 > width) {
                i = (int) (width2 - width);
            } else {
                i = 0;
            }
            if (i != 0) {
                nm.K(this, new qm7(this, view, i, (byte) 29));
            }
        }
    }
}
