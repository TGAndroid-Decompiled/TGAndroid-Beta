package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
public final class rxc extends qg6 {
    public final Paint M;
    public final txc N;

    public rxc(txc txcVar, iwb iwbVar) {
        super(iwbVar);
        this.N = txcVar;
        Paint paint = new Paint(1);
        this.M = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void b(Canvas canvas, Path path) {
        super.b(canvas, path);
        txc txcVar = this.N;
        RectF rectF = txcVar.f;
        if (txcVar.o0 != null) {
            canvas.saveLayer(rectF, null);
            txcVar.o0.c((bm.M(206.0f) - txcVar.o0.j()) / 2.0f, (rectF.bottom - bm.M(7.0f)) - txcVar.o0.h(), 1.0f, -1, canvas);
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
