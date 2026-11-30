package defpackage;

import android.content.Context;
import android.view.View;
public final class s14 extends hcc {
    public s14(Context context, int i, zec zecVar, efc efcVar, kqb kqbVar) {
        super(context, i, -1, false, zecVar, efcVar, null, kqbVar, -1, 0);
        this.z2 = true;
        setOverScrollMode(2);
    }

    public final void O1(View view) {
        int i;
        if (view != null) {
            float M = gl.M(92.0f);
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
                gl.K(this, new ig7(this, view, i, (byte) 28));
            }
        }
    }
}
