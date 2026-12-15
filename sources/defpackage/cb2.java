package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class cb2 extends avb {
    public final byte b0 = 0;

    public cb2(b19 b19Var, Context context, n09 n09Var) {
        super(18, n09Var, context, false, false);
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
                if (ki6.a0) {
                    M = 0.0f;
                } else {
                    M = bm.M(20.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (ki6.a0) {
                    i = bm.M(20.0f);
                } else {
                    i = 0;
                }
                canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, gyb.h0);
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
