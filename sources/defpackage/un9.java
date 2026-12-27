package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class un9 extends Drawable {
    public final Paint a = new Paint(1);
    public final View b;
    final Path c;
    public final RectF d;
    public final oo9 e;

    public un9(oo9 oo9Var, View view, Path path, RectF rectF) {
        this.e = oo9Var;
        this.b = view;
        this.c = path;
        this.d = rectF;
    }

    @Override
    public final void draw(Canvas canvas) {
        canvas.save();
        View view = this.b;
        canvas.translate(-view.getX(), -view.getY());
        canvas.clipPath(this.c);
        int u0 = ord.u0(ord.X5, this.e.r2);
        Paint paint = this.a;
        paint.setColor(gr2.p(u0, paint.getAlpha()));
        canvas.drawRect(this.d, paint);
        canvas.restore();
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final void setAlpha(int i) {
        this.a.setAlpha(i);
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
