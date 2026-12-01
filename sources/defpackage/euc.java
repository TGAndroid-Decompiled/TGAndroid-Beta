package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
public final class euc extends be6 {
    public final Paint M;
    public final guc N;

    public euc(guc gucVar, ysb ysbVar) {
        super(ysbVar);
        this.N = gucVar;
        Paint paint = new Paint(1);
        this.M = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void b(Canvas canvas, Path path) {
        super.b(canvas, path);
        guc gucVar = this.N;
        RectF rectF = gucVar.f;
        if (gucVar.o0 != null) {
            canvas.saveLayer(rectF, null);
            gucVar.o0.c((gl.M(206.0f) - gucVar.o0.j()) / 2.0f, (rectF.bottom - gl.M(7.0f)) - gucVar.o0.h(), 1.0f, -1, canvas);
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
