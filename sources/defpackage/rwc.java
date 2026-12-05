package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
public final class rwc extends gf6 {
    public final Paint M;
    public final twc N;

    public rwc(twc twcVar, hvb hvbVar) {
        super(hvbVar);
        this.N = twcVar;
        Paint paint = new Paint(1);
        this.M = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void b(Canvas canvas, Path path) {
        super.b(canvas, path);
        twc twcVar = this.N;
        RectF rectF = twcVar.f;
        if (twcVar.o0 != null) {
            canvas.saveLayer(rectF, null);
            twcVar.o0.c((pl.M(206.0f) - twcVar.o0.j()) / 2.0f, (rectF.bottom - pl.M(7.0f)) - twcVar.o0.h(), 1.0f, -1, canvas);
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
