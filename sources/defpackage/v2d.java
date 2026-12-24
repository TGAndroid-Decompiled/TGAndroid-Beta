package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
public final class v2d extends ci6 {
    public final Paint M;
    public final x2d N;

    public v2d(x2d x2dVar, k0c k0cVar) {
        super(k0cVar);
        this.N = x2dVar;
        Paint paint = new Paint(1);
        this.M = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void b(Canvas canvas, Path path) {
        super.b(canvas, path);
        x2d x2dVar = this.N;
        RectF rectF = x2dVar.f;
        if (x2dVar.o0 != null) {
            canvas.saveLayer(rectF, null);
            x2dVar.o0.c((x2dVar.getWidth() - x2dVar.o0.j()) / 2.0f, (rectF.bottom - bm.M(7.0f)) - x2dVar.o0.h(), 1.0f, -1, canvas);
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
