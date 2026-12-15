package defpackage;

import android.content.Context;
import android.view.View;
public final class k44 extends akc {
    public k44(Context context, int i, vmc vmcVar, anc ancVar, cyb cybVar) {
        super(context, i, -1, false, vmcVar, ancVar, null, cybVar, -1, 0);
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
                bm.K(this, new sl7(this, view, i, (byte) 28));
            }
        }
    }
}
