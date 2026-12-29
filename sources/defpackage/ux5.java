package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
import org.telegram.ui.Components.s;
public final class ux5 extends cg0 {
    public final byte K;
    public final Object L;
    public final FrameLayout M;

    public ux5(FrameLayout frameLayout, Context context, Object obj, byte b) {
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
                if (sVar.s0) {
                    if (sVar.Z1 != null) {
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
                tbb tbbVar = (tbb) this.M;
                jgb jgbVar = tbbVar.r;
                qbb qbbVar = tbbVar.w;
                if (qbbVar != null && (qbbVar.a instanceof tmc)) {
                    float M2 = nm.M(1.0f);
                    jgbVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
                    jgbVar.a = false;
                    jgbVar.b = false;
                    jgbVar.v = true;
                    jgbVar.o = false;
                    jgbVar.z = 1;
                    jgbVar.J = (ule) this.L;
                    mgb.h(0L, canvas, this.a, jgbVar);
                    return;
                }
                super.onDraw(canvas);
                return;
        }
    }
}
