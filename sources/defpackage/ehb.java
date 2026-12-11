package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
public final class ehb extends LinearLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final fhb e;

    public ehb(fhb fhbVar, Activity activity) {
        super(activity);
        this.e = fhbVar;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    public final void a(RectF rectF, int i) {
        FrameLayout frameLayout;
        fhb fhbVar = this.e;
        if (i <= -1) {
            frameLayout = fhbVar.b;
        } else if (i >= 1) {
            frameLayout = fhbVar.f;
        } else {
            frameLayout = fhbVar.d;
        }
        rectF.set(frameLayout.getLeft(), frameLayout.getBottom() - am.M(30.0f), frameLayout.getRight(), frameLayout.getBottom());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        fhb fhbVar = this.e;
        RectF rectF = this.a;
        a(rectF, (int) Math.floor(fhbVar.r));
        int ceil = (int) Math.ceil(fhbVar.r);
        RectF rectF2 = this.b;
        a(rectF2, ceil);
        float f = fhbVar.r;
        float floor = f - ((float) Math.floor(f));
        RectF rectF3 = this.c;
        am.Y1(floor, rectF, rectF2, rectF3);
        int r1 = jwb.r1(0.15f, vo2.f(fhbVar.n, -1, -16777216));
        Paint paint = this.d;
        paint.setColor(r1);
        canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint);
        super.dispatchDraw(canvas);
    }
}
