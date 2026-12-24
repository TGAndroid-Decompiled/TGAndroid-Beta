package defpackage;

import android.content.Context;
import android.view.View;
public final class k84 extends yuc {
    public k84(Context context, int i, dyc dycVar, iyc iycVar, h8c h8cVar) {
        super(context, i, -1, false, dycVar, iycVar, null, h8cVar, -1, 0);
        this.C2 = true;
        setOverScrollMode(2);
    }

    public final void T1(View view) {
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
                cn.K(this, new us7(this, view, i, (byte) 29));
            }
        }
    }
}
