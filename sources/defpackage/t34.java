package defpackage;

import android.content.Context;
import android.view.View;
public final class t34 extends whc {
    public t34(Context context, int i, qkc qkcVar, vkc vkcVar, ewb ewbVar) {
        super(context, i, -1, false, qkcVar, vkcVar, null, ewbVar, -1, 0);
        this.z2 = true;
        setOverScrollMode(2);
    }

    public final void S1(View view) {
        int i;
        if (view != null) {
            float M = am.M(92.0f);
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
                am.K(this, new pk7(this, view, i, (byte) 28));
            }
        }
    }
}
