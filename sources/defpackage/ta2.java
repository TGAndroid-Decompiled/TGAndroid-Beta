package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class ta2 extends qqb {
    public final byte a0 = 0;

    public ta2(gx8 gx8Var, Context context, stb stbVar) {
        super(18, stbVar, context, false, false);
    }

    @Override
    public final int e(int i) {
        switch (this.a0) {
            case 1:
                RectF rectF = ProfileActivity.a7;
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
                if (qf6.a0) {
                    M = 0.0f;
                } else {
                    M = pl.M(20.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (qf6.a0) {
                    i = pl.M(20.0f);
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

    public ta2(Context context) {
        super(context);
    }
}
