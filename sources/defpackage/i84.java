package defpackage;

import android.content.Context;
import android.view.View;
public final class i84 extends ptc {
    public i84(Context context, int i, vwc vwcVar, axc axcVar, z6c z6cVar) {
        super(context, i, -1, false, vwcVar, axcVar, null, z6cVar, -1, 0);
        this.C2 = true;
        setOverScrollMode(2);
    }

    public final void U1(View view) {
        int i;
        if (view != null) {
            float M = cn.M(92.0f);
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
                cn.K(this, new gs7(this, view, i, (byte) 29));
            }
        }
    }
}
