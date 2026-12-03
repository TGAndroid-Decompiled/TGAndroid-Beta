package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
public final class avc extends ue6 {
    public final Paint M;
    public final cvc N;

    public avc(cvc cvcVar, rtb rtbVar) {
        super(rtbVar);
        this.N = cvcVar;
        Paint paint = new Paint(1);
        this.M = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void b(Canvas canvas, Path path) {
        super.b(canvas, path);
        cvc cvcVar = this.N;
        RectF rectF = cvcVar.f;
        if (cvcVar.o0 != null) {
            canvas.saveLayer(rectF, null);
            cvcVar.o0.c((ol.M(206.0f) - cvcVar.o0.j()) / 2.0f, (rectF.bottom - ol.M(7.0f)) - cvcVar.o0.h(), 1.0f, -1, canvas);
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
