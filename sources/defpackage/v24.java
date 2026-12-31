package defpackage;

import android.content.Context;
import android.view.View;
public final class v24 extends pgf {
    public v24(Context context, int i, rjf rjfVar, wjf wjfVar, wue wueVar) {
        super(context, i, -1, false, rjfVar, wjfVar, null, wueVar, -1, 0);
        this.C2 = true;
        setOverScrollMode(2);
    }

    public final void U1(View view) {
        int i;
        if (view != null) {
            float M = pm.M(92.0f);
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
                pm.K(this, new rg7(this, view, i, (byte) 29));
            }
        }
    }
}
