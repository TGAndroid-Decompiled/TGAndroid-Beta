package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class gd2 extends c5c {
    public final byte e0 = 0;

    public gd2(e99 e99Var, Context context, h8c h8cVar) {
        super(18, h8cVar, context, false, false);
    }

    @Override
    public final int e(int i) {
        switch (this.e0) {
            case 1:
                RectF rectF = ProfileActivity.o7;
                return i;
            default:
                return i;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        switch (this.e0) {
            case 0:
                if (xo6.a0) {
                    M = 0.0f;
                } else {
                    M = cn.M(20.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (xo6.a0) {
                    i = cn.M(20.0f);
                } else {
                    i = 0;
                }
                canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, l8c.h0);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    public gd2(Context context) {
        super(context);
    }
}
