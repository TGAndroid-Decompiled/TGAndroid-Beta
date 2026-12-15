package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
public final class ozc extends qh6 {
    public final Paint M;
    public final qzc N;

    public ozc(qzc qzcVar, cyb cybVar) {
        super(cybVar);
        this.N = qzcVar;
        Paint paint = new Paint(1);
        this.M = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void b(Canvas canvas, Path path) {
        super.b(canvas, path);
        qzc qzcVar = this.N;
        RectF rectF = qzcVar.f;
        if (qzcVar.o0 != null) {
            canvas.saveLayer(rectF, null);
            qzcVar.o0.c((qzcVar.getWidth() - qzcVar.o0.j()) / 2.0f, (rectF.bottom - bm.M(7.0f)) - qzcVar.o0.h(), 1.0f, -1, canvas);
            Shader shader = this.x.getShader();
            Paint paint = this.M;
            paint.setShader(shader);
            canvas.drawRect(rectF, paint);
            canvas.restore();
        }
    }

    @Override
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.N.a.invalidate();
    }
}
