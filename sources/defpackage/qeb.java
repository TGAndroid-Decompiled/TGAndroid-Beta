package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
public final class qeb extends LinearLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final reb e;

    public qeb(reb rebVar, Activity activity) {
        super(activity);
        this.e = rebVar;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    public final void a(RectF rectF, int i) {
        FrameLayout frameLayout;
        reb rebVar = this.e;
        if (i <= -1) {
            frameLayout = rebVar.b;
        } else if (i >= 1) {
            frameLayout = rebVar.f;
        } else {
            frameLayout = rebVar.d;
        }
        rectF.set(frameLayout.getLeft(), frameLayout.getBottom() - ol.M(30.0f), frameLayout.getRight(), frameLayout.getBottom());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        reb rebVar = this.e;
        RectF rectF = this.a;
        a(rectF, (int) Math.floor(rebVar.r));
        int ceil = (int) Math.ceil(rebVar.r);
        RectF rectF2 = this.b;
        a(rectF2, ceil);
        float f = rebVar.r;
        float floor = f - ((float) Math.floor(f));
        RectF rectF3 = this.c;
        ol.W1(floor, rectF, rectF2, rectF3);
        int p1 = wtb.p1(0.15f, lo2.f(rebVar.n, -1, -16777216));
        Paint paint = this.d;
        paint.setColor(p1);
        canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint);
        super.dispatchDraw(canvas);
    }
}
