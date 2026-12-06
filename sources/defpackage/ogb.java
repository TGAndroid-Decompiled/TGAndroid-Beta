package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
public final class ogb extends LinearLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final pgb e;

    public ogb(pgb pgbVar, Activity activity) {
        super(activity);
        this.e = pgbVar;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    public final void a(RectF rectF, int i) {
        FrameLayout frameLayout;
        pgb pgbVar = this.e;
        if (i <= -1) {
            frameLayout = pgbVar.b;
        } else if (i >= 1) {
            frameLayout = pgbVar.f;
        } else {
            frameLayout = pgbVar.d;
        }
        rectF.set(frameLayout.getLeft(), frameLayout.getBottom() - ul.M(30.0f), frameLayout.getRight(), frameLayout.getBottom());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        pgb pgbVar = this.e;
        RectF rectF = this.a;
        a(rectF, (int) Math.floor(pgbVar.r));
        int ceil = (int) Math.ceil(pgbVar.r);
        RectF rectF2 = this.b;
        a(rectF2, ceil);
        float f = pgbVar.r;
        float floor = f - ((float) Math.floor(f));
        RectF rectF3 = this.c;
        ul.X1(floor, rectF, rectF2, rectF3);
        int r1 = svb.r1(0.15f, qo2.f(pgbVar.n, -1, -16777216));
        Paint paint = this.d;
        paint.setColor(r1);
        canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint);
        super.dispatchDraw(canvas);
    }
}
