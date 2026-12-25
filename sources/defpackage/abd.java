package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
public final class abd extends ao6 {
    public final Paint M;
    public final cbd N;

    public abd(cbd cbdVar, z6c z6cVar) {
        super(z6cVar);
        this.N = cbdVar;
        Paint paint = new Paint(1);
        this.M = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void b(Canvas canvas, Path path) {
        super.b(canvas, path);
        cbd cbdVar = this.N;
        RectF rectF = cbdVar.f;
        if (cbdVar.o0 != null) {
            canvas.saveLayer(rectF, null);
            cbdVar.o0.c((cbdVar.getWidth() - cbdVar.o0.j()) / 2.0f, (rectF.bottom - cn.M(7.0f)) - cbdVar.o0.h(), 1.0f, -1, canvas);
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
