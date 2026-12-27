package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
public final class psb extends LinearLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final qsb e;

    public psb(qsb qsbVar, Activity activity) {
        super(activity);
        this.e = qsbVar;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    public final void a(RectF rectF, int i) {
        FrameLayout frameLayout;
        qsb qsbVar = this.e;
        if (i <= -1) {
            frameLayout = qsbVar.b;
        } else if (i >= 1) {
            frameLayout = qsbVar.f;
        } else {
            frameLayout = qsbVar.d;
        }
        rectF.set(frameLayout.getLeft(), frameLayout.getBottom() - an.M(30.0f), frameLayout.getRight(), frameLayout.getBottom());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        qsb qsbVar = this.e;
        RectF rectF = this.a;
        a(rectF, (int) Math.floor(qsbVar.r));
        int ceil = (int) Math.ceil(qsbVar.r);
        RectF rectF2 = this.b;
        a(rectF2, ceil);
        float f = qsbVar.r;
        float floor = f - ((float) Math.floor(f));
        RectF rectF3 = this.c;
        an.Z1(floor, rectF, rectF2, rectF3);
        int q1 = ord.q1(0.15f, gr2.f(qsbVar.n, -1, -16777216));
        Paint paint = this.d;
        paint.setColor(q1);
        canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint);
        super.dispatchDraw(canvas);
    }
}
