package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class l92 extends pob {
    public final byte a0 = 0;

    public l92(lv8 lv8Var, Context context, trb trbVar) {
        super(18, trbVar, context, false, false);
    }

    @Override
    public final int e(int i) {
        switch (this.a0) {
            case 1:
                RectF rectF = ProfileActivity.Z6;
                return i;
            default:
                return i;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        switch (this.a0) {
            case 0:
                if (xd6.a0) {
                    M = 0.0f;
                } else {
                    M = hl.M(20.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (xd6.a0) {
                    i = hl.M(20.0f);
                } else {
                    i = 0;
                }
                canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, xrb.j0);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    public l92(Context context) {
        super(context);
    }
}
