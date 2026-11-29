package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
public final class bsc extends uc6 {
    public final Paint M;
    public final dsc N;

    public bsc(dsc dscVar, wqb wqbVar) {
        super(wqbVar);
        this.N = dscVar;
        Paint paint = new Paint(1);
        this.M = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void b(Canvas canvas, Path path) {
        super.b(canvas, path);
        dsc dscVar = this.N;
        RectF rectF = dscVar.f;
        if (dscVar.o0 != null) {
            canvas.saveLayer(rectF, null);
            dscVar.o0.c((hm.L(206.0f) - dscVar.o0.j()) / 2.0f, (rectF.bottom - hm.L(7.0f)) - dscVar.o0.h(), 1.0f, -1, canvas);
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
