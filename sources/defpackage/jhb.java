package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
public final class jhb extends LinearLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final khb e;

    public jhb(khb khbVar, Activity activity) {
        super(activity);
        this.e = khbVar;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    public final void a(RectF rectF, int i) {
        FrameLayout frameLayout;
        khb khbVar = this.e;
        if (i <= -1) {
            frameLayout = khbVar.b;
        } else if (i >= 1) {
            frameLayout = khbVar.f;
        } else {
            frameLayout = khbVar.d;
        }
        rectF.set(frameLayout.getLeft(), frameLayout.getBottom() - bm.M(30.0f), frameLayout.getRight(), frameLayout.getBottom());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        khb khbVar = this.e;
        RectF rectF = this.a;
        a(rectF, (int) Math.floor(khbVar.r));
        int ceil = (int) Math.ceil(khbVar.r);
        RectF rectF2 = this.b;
        a(rectF2, ceil);
        float f = khbVar.r;
        float floor = f - ((float) Math.floor(f));
        RectF rectF3 = this.c;
        bm.Y1(floor, rectF, rectF2, rectF3);
        int r1 = nwb.r1(0.15f, vo2.f(khbVar.n, -1, -16777216));
        Paint paint = this.d;
        paint.setColor(r1);
        canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint);
        super.dispatchDraw(canvas);
    }
}
