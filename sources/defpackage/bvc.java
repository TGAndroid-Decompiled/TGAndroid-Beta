package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
public final class bvc extends we6 {
    public final Paint M;
    public final dvc N;

    public bvc(dvc dvcVar, stb stbVar) {
        super(stbVar);
        this.N = dvcVar;
        Paint paint = new Paint(1);
        this.M = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void b(Canvas canvas, Path path) {
        super.b(canvas, path);
        dvc dvcVar = this.N;
        RectF rectF = dvcVar.f;
        if (dvcVar.o0 != null) {
            canvas.saveLayer(rectF, null);
            dvcVar.o0.c((pl.M(206.0f) - dvcVar.o0.j()) / 2.0f, (rectF.bottom - pl.M(7.0f)) - dvcVar.o0.h(), 1.0f, -1, canvas);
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
