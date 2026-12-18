package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import org.telegram.ui.Components.s;
public final class j26 extends xf0 {
    public final Paint K;
    public final s L;

    public j26(s sVar, Context context, Paint paint) {
        super(context);
        this.L = sVar;
        this.K = paint;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float min;
        super.onDraw(canvas);
        s sVar = this.L;
        if (!sVar.r0) {
            return;
        }
        if (sVar.V1 != null) {
            min = 0.0f;
        } else {
            min = Math.min(getWidth(), getHeight()) * 0.5f;
        }
        RectF rectF = cm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, min, min, this.K);
    }
}
