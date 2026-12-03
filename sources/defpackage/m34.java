package defpackage;

import android.content.Context;
import android.view.View;
public final class m34 extends pfc {
    public m34(Context context, int i, iic iicVar, nic nicVar, rtb rtbVar) {
        super(context, i, -1, false, iicVar, nicVar, null, rtbVar, -1, 0);
        this.z2 = true;
        setOverScrollMode(2);
    }

    public final void S1(View view) {
        int i;
        if (view != null) {
            float M = ol.M(92.0f);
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
                ol.K(this, new ej7(this, view, i, (byte) 28));
            }
        }
    }
}
