package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
public final class kt9 extends jl0 {
    public final RectF j0;

    public kt9(lt9 lt9Var) {
        super(lt9Var, lt9Var, lt9Var);
        this.j0 = new RectF();
    }

    @Override
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        Rect rect = this.S.m;
        if (!rect.isEmpty() && this.c != 0) {
            RectF rectF = this.j0;
            rectF.set(rect);
            canvas.save();
            canvas.clipPath(m());
            m19.c(canvas, rectF, 0.0f, this.c / 255.0f);
            canvas.restore();
        }
    }
}
