package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class cb2 extends yub {
    public final byte b0 = 0;

    public cb2(z09 z09Var, Context context, l09 l09Var) {
        super(18, l09Var, context, false, false);
    }

    @Override
    public final int e(int i) {
        switch (this.b0) {
            case 1:
                RectF rectF = ProfileActivity.s7;
                return i;
            default:
                return i;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        switch (this.b0) {
            case 0:
                if (ii6.a0) {
                    M = 0.0f;
                } else {
                    M = bm.M(20.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (ii6.a0) {
                    i = bm.M(20.0f);
                } else {
                    i = 0;
                }
                canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, eyb.h0);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    public cb2(Context context) {
        super(context);
    }
}
