package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
import org.telegram.ui.Components.s;
public final class tx5 extends cg0 {
    public final byte K;
    public final Object L;
    public final FrameLayout M;

    public tx5(FrameLayout frameLayout, Context context, Object obj, byte b) {
        super(context);
        this.K = b;
        this.M = frameLayout;
        this.L = obj;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float min;
        int M;
        switch (this.K) {
            case 0:
                super.onDraw(canvas);
                s sVar = (s) this.M;
                if (sVar.r0) {
                    if (sVar.Y1 != null) {
                        min = 0.0f;
                    } else {
                        min = Math.min(getWidth(), getHeight()) * 0.5f;
                    }
                    RectF rectF = nm.P;
                    rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    canvas.drawRoundRect(rectF, min, min, (Paint) this.L);
                    return;
                }
                return;
            default:
                aab aabVar = (aab) this.M;
                qeb qebVar = aabVar.r;
                x9b x9bVar = aabVar.w;
                if (x9bVar != null && (x9bVar.a instanceof bkc)) {
                    float M2 = nm.M(1.0f);
                    qebVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
                    qebVar.a = false;
                    qebVar.b = false;
                    qebVar.v = true;
                    qebVar.o = false;
                    qebVar.z = 1;
                    qebVar.J = (wie) this.L;
                    teb.h(0L, canvas, this.a, qebVar);
                    return;
                }
                super.onDraw(canvas);
                return;
        }
    }
}
