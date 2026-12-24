package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
public final class alb extends LinearLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final blb e;

    public alb(blb blbVar, Activity activity) {
        super(activity);
        this.e = blbVar;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    public final void a(RectF rectF, int i) {
        FrameLayout frameLayout;
        blb blbVar = this.e;
        if (i <= -1) {
            frameLayout = blbVar.b;
        } else if (i >= 1) {
            frameLayout = blbVar.f;
        } else {
            frameLayout = blbVar.d;
        }
        rectF.set(frameLayout.getLeft(), frameLayout.getBottom() - bm.M(30.0f), frameLayout.getRight(), frameLayout.getBottom());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        blb blbVar = this.e;
        RectF rectF = this.a;
        a(rectF, (int) Math.floor(blbVar.r));
        int ceil = (int) Math.ceil(blbVar.r);
        RectF rectF2 = this.b;
        a(rectF2, ceil);
        float f = blbVar.r;
        float floor = f - ((float) Math.floor(f));
        RectF rectF3 = this.c;
        bm.Z1(floor, rectF, rectF2, rectF3);
        int p1 = p0c.p1(0.15f, fp2.f(blbVar.n, -1, -16777216));
        Paint paint = this.d;
        paint.setColor(p1);
        canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint);
        super.dispatchDraw(canvas);
    }
}
