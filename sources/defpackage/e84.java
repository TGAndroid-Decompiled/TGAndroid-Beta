package defpackage;

import android.content.Context;
import android.view.View;
public final class e84 extends cee {
    public e84(Context context, int i, jhe jheVar, ohe oheVar, krd krdVar) {
        super(context, i, -1, false, jheVar, oheVar, null, krdVar, -1, 0);
        this.C2 = true;
        setOverScrollMode(2);
    }

    public final void U1(View view) {
        int i;
        if (view != null) {
            float M = an.M(92.0f);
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
                an.K(this, new ps7(this, view, i, (byte) 29));
            }
        }
    }
}
