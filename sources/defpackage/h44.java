package defpackage;

import android.content.Context;
import android.view.View;
public final class h44 extends pjc {
    public h44(Context context, int i, jmc jmcVar, omc omcVar, rxb rxbVar) {
        super(context, i, -1, false, jmcVar, omcVar, null, rxbVar, -1, 0);
        this.z2 = true;
        setOverScrollMode(2);
    }

    public final void S1(View view) {
        int i;
        if (view != null) {
            float M = bm.M(92.0f);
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
                bm.K(this, new ml7(this, view, i, (byte) 28));
            }
        }
    }
}
