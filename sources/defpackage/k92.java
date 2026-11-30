package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class k92 extends hnb {
    public final byte a0 = 0;

    public k92(cu8 cu8Var, Context context, kqb kqbVar) {
        super(18, kqbVar, context, false, false);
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
                if (sc6.a0) {
                    M = 0.0f;
                } else {
                    M = gl.M(20.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (sc6.a0) {
                    i = gl.M(20.0f);
                } else {
                    i = 0;
                }
                canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, pqb.j0);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    public k92(Context context) {
        super(context);
    }
}
