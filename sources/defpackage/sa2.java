package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class sa2 extends qqb {
    public final byte a0 = 0;

    public sa2(gx8 gx8Var, Context context, stb stbVar) {
        super(18, stbVar, context, false, false);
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
                if (pf6.a0) {
                    M = 0.0f;
                } else {
                    M = ol.M(20.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (pf6.a0) {
                    i = ol.M(20.0f);
                } else {
                    i = 0;
                }
                canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, xtb.j0);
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
