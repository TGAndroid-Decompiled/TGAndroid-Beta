package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
public final class rve extends wn6 {
    public final Paint M;
    public final tve N;

    public rve(tve tveVar, krd krdVar) {
        super(krdVar);
        this.N = tveVar;
        Paint paint = new Paint(1);
        this.M = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void b(Canvas canvas, Path path) {
        super.b(canvas, path);
        tve tveVar = this.N;
        RectF rectF = tveVar.f;
        if (tveVar.o0 != null) {
            canvas.saveLayer(rectF, null);
            tveVar.o0.c((tveVar.getWidth() - tveVar.o0.j()) / 2.0f, (rectF.bottom - an.M(7.0f)) - tveVar.o0.h(), 1.0f, -1, canvas);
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
