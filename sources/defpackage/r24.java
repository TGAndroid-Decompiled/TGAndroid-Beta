package defpackage;

import android.content.Context;
import android.view.View;
public final class r24 extends qec {
    public r24(Context context, int i, ihc ihcVar, nhc nhcVar, vsb vsbVar) {
        super(context, i, -1, false, ihcVar, nhcVar, null, vsbVar, -1, 0);
        this.z2 = true;
        setOverScrollMode(2);
    }

    public final void R1(View view) {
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
                gl.K(this, new li7(this, view, i, (byte) 28));
            }
        }
    }
}
