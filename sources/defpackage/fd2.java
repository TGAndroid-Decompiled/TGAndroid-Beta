package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class fd2 extends w3c {
    public final byte e0 = 0;

    public fd2(h89 h89Var, Context context, z6c z6cVar) {
        super(18, z6cVar, context, false, false);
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
                if (uo6.a0) {
                    M = 0.0f;
                } else {
                    M = cn.M(20.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (uo6.a0) {
                    i = cn.M(20.0f);
                } else {
                    i = 0;
                }
                canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, d7c.h0);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    public fd2(Context context) {
        super(context);
    }
}
