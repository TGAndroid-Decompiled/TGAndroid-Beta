package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class bb2 extends gxb {
    public final byte b0 = 0;

    public bb2(n29 n29Var, Context context, k0c k0cVar) {
        super(18, k0cVar, context, false, false);
    }

    @Override
    public final int e(int i) {
        switch (this.b0) {
            case 1:
                RectF rectF = ProfileActivity.g7;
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
                if (wi6.a0) {
                    M = 0.0f;
                } else {
                    M = bm.M(20.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (wi6.a0) {
                    i = bm.M(20.0f);
                } else {
                    i = 0;
                }
                canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, p0c.h0);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    public bb2(Context context) {
        super(context);
    }
}
