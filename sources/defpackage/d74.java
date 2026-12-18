package defpackage;

import android.content.Context;
import android.view.View;
public final class d74 extends qsc {
    public d74(Context context, int i, rvc rvcVar, wvc wvcVar, f6c f6cVar) {
        super(context, i, -1, false, rvcVar, wvcVar, null, f6cVar, -1, 0);
        this.C2 = true;
        setOverScrollMode(2);
    }

    public final void S1(View view) {
        int i;
        if (view != null) {
            float M = cm.M(92.0f);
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
                cm.K(this, new ir7(this, view, i, (byte) 28));
            }
        }
    }
}
