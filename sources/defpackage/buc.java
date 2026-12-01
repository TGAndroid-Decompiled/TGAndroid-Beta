package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
public final class buc extends ae6 {
    public final Paint M;
    public final duc N;

    public buc(duc ducVar, vsb vsbVar) {
        super(vsbVar);
        this.N = ducVar;
        Paint paint = new Paint(1);
        this.M = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void b(Canvas canvas, Path path) {
        super.b(canvas, path);
        duc ducVar = this.N;
        RectF rectF = ducVar.f;
        if (ducVar.o0 != null) {
            canvas.saveLayer(rectF, null);
            ducVar.o0.c((gl.M(206.0f) - ducVar.o0.j()) / 2.0f, (rectF.bottom - gl.M(7.0f)) - ducVar.o0.h(), 1.0f, -1, canvas);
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
