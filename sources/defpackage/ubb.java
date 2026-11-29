package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
public final class ubb extends LinearLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final vbb e;

    public ubb(vbb vbbVar, Activity activity) {
        super(activity);
        this.e = vbbVar;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    public final void a(RectF rectF, int i) {
        FrameLayout frameLayout;
        vbb vbbVar = this.e;
        if (i <= -1) {
            frameLayout = vbbVar.b;
        } else if (i >= 1) {
            frameLayout = vbbVar.f;
        } else {
            frameLayout = vbbVar.d;
        }
        rectF.set(frameLayout.getLeft(), frameLayout.getBottom() - hm.L(30.0f), frameLayout.getRight(), frameLayout.getBottom());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        vbb vbbVar = this.e;
        RectF rectF = this.a;
        a(rectF, (int) Math.floor(vbbVar.r));
        int ceil = (int) Math.ceil(vbbVar.r);
        RectF rectF2 = this.b;
        a(rectF2, ceil);
        float f = vbbVar.r;
        float floor = f - ((float) Math.floor(f));
        RectF rectF3 = this.c;
        hm.X1(rectF, rectF2, floor, rectF3);
        int p1 = brb.p1(0.15f, co2.f(vbbVar.n, -1, -16777216));
        Paint paint = this.d;
        paint.setColor(p1);
        canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint);
        super.dispatchDraw(canvas);
    }
}
