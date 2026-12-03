package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class sa2 extends pqb {
    public final byte a0 = 0;

    public sa2(fx8 fx8Var, Context context, rtb rtbVar) {
        super(18, rtbVar, context, false, false);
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
                if (of6.a0) {
                    M = 0.0f;
                } else {
                    M = ol.M(20.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (of6.a0) {
                    i = ol.M(20.0f);
                } else {
                    i = 0;
                }
                canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, wtb.j0);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    public sa2(Context context) {
        super(context);
    }
}
