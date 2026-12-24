package defpackage;

import android.content.Context;
import android.view.View;
public final class i44 extends pmc {
    public i44(Context context, int i, vpc vpcVar, aqc aqcVar, k0c k0cVar) {
        super(context, i, -1, false, vpcVar, aqcVar, null, k0cVar, -1, 0);
        this.z2 = true;
        setOverScrollMode(2);
    }

    public final void T1(View view) {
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
                bm.K(this, new um7(this, view, i, (byte) 29));
            }
        }
    }
}
