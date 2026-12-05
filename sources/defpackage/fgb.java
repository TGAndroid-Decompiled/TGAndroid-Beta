package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
public final class fgb extends LinearLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final ggb e;

    public fgb(ggb ggbVar, Activity activity) {
        super(activity);
        this.e = ggbVar;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    public final void a(RectF rectF, int i) {
        FrameLayout frameLayout;
        ggb ggbVar = this.e;
        if (i <= -1) {
            frameLayout = ggbVar.b;
        } else if (i >= 1) {
            frameLayout = ggbVar.f;
        } else {
            frameLayout = ggbVar.d;
        }
        rectF.set(frameLayout.getLeft(), frameLayout.getBottom() - pl.M(30.0f), frameLayout.getRight(), frameLayout.getBottom());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ggb ggbVar = this.e;
        RectF rectF = this.a;
        a(rectF, (int) Math.floor(ggbVar.r));
        int ceil = (int) Math.ceil(ggbVar.r);
        RectF rectF2 = this.b;
        a(rectF2, ceil);
        float f = ggbVar.r;
        float floor = f - ((float) Math.floor(f));
        RectF rectF3 = this.c;
        pl.X1(floor, rectF, rectF2, rectF3);
        int p1 = lvb.p1(0.15f, mo2.f(ggbVar.n, -1, -16777216));
        Paint paint = this.d;
        paint.setColor(p1);
        canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint);
        super.dispatchDraw(canvas);
    }
}
