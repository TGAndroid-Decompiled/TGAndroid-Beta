package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
public final class gme extends gz {
    private final Path h;
    public final ime n;

    public gme(ime imeVar, Context context) {
        super(context);
        this.n = imeVar;
        this.h = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.h);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        RectF rectF = an.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        Path path = this.h;
        ime imeVar = this.n;
        ime.a(path, rectF, imeVar.U, 0.6f, imeVar.n);
    }
}
