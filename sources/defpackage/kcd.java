package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
public final class kcd extends do6 {
    public final Paint M;
    public final mcd N;

    public kcd(mcd mcdVar, h8c h8cVar) {
        super(h8cVar);
        this.N = mcdVar;
        Paint paint = new Paint(1);
        this.M = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void b(Canvas canvas, Path path) {
        super.b(canvas, path);
        mcd mcdVar = this.N;
        RectF rectF = mcdVar.f;
        if (mcdVar.o0 != null) {
            canvas.saveLayer(rectF, null);
            mcdVar.o0.c((mcdVar.getWidth() - mcdVar.o0.j()) / 2.0f, (rectF.bottom - cn.M(7.0f)) - mcdVar.o0.h(), 1.0f, -1, canvas);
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
