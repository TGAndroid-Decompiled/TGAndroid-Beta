package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class r92 extends rre {
    public final byte e0 = 0;

    public r92(ww8 ww8Var, Context context, wue wueVar) {
        super(18, wueVar, context, false, false);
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
                if (rf6.a0) {
                    M = 0.0f;
                } else {
                    M = pm.M(20.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (rf6.a0) {
                    i = pm.M(20.0f);
                } else {
                    i = 0;
                }
                canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, ave.h0);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    public r92(Context context) {
        super(context);
    }
}
