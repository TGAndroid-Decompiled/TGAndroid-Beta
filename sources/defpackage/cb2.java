package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class cb2 extends gtb {
    public final byte a0 = 0;

    public cb2(d09 d09Var, Context context, nz8 nz8Var) {
        super(18, nz8Var, context, false, false);
    }

    @Override
    public final int e(int i) {
        switch (this.a0) {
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
        switch (this.a0) {
            case 0:
                if (kh6.a0) {
                    M = 0.0f;
                } else {
                    M = bm.M(20.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (kh6.a0) {
                    i = bm.M(20.0f);
                } else {
                    i = 0;
                }
                canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, nwb.j0);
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
