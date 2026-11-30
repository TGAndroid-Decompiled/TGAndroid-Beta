package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
public final class ucb extends LinearLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final vcb e;

    public ucb(vcb vcbVar, Activity activity) {
        super(activity);
        this.e = vcbVar;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    public final void a(RectF rectF, int i) {
        FrameLayout frameLayout;
        vcb vcbVar = this.e;
        if (i <= -1) {
            frameLayout = vcbVar.b;
        } else if (i >= 1) {
            frameLayout = vcbVar.f;
        } else {
            frameLayout = vcbVar.d;
        }
        rectF.set(frameLayout.getLeft(), frameLayout.getBottom() - hl.M(30.0f), frameLayout.getRight(), frameLayout.getBottom());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        vcb vcbVar = this.e;
        RectF rectF = this.a;
        a(rectF, (int) Math.floor(vcbVar.r));
        int ceil = (int) Math.ceil(vcbVar.r);
        RectF rectF2 = this.b;
        a(rectF2, ceil);
        float f = vcbVar.r;
        float floor = f - ((float) Math.floor(f));
        RectF rectF3 = this.c;
        hl.W1(floor, rectF, rectF2, rectF3);
        int p1 = xrb.p1(0.15f, fn2.f(vcbVar.n, -1, -16777216));
        Paint paint = this.d;
        paint.setColor(p1);
        canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint);
        super.dispatchDraw(canvas);
    }
}
