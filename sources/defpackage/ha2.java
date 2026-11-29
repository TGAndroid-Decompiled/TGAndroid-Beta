package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class ha2 extends tnb {
    public final byte a0 = 0;

    public ha2(lu8 lu8Var, Context context, wqb wqbVar) {
        super(18, wqbVar, context, false, false);
    }

    @Override
    public final int e(int i) {
        switch (this.a0) {
            case 1:
                RectF rectF = ProfileActivity.e7;
                return i;
            default:
                return i;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float L;
        int i;
        switch (this.a0) {
            case 0:
                if (nd6.a0) {
                    L = 0.0f;
                } else {
                    L = hm.L(20.0f);
                }
                float f = L;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (nd6.a0) {
                    i = hm.L(20.0f);
                } else {
                    i = 0;
                }
                canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, brb.j0);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    public ha2(Context context) {
        super(context);
    }
}
