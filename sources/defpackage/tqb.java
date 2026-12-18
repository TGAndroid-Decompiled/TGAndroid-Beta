package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
public final class tqb extends LinearLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final uqb e;

    public tqb(uqb uqbVar, Activity activity) {
        super(activity);
        this.e = uqbVar;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    public final void a(RectF rectF, int i) {
        FrameLayout frameLayout;
        uqb uqbVar = this.e;
        if (i <= -1) {
            frameLayout = uqbVar.b;
        } else if (i >= 1) {
            frameLayout = uqbVar.f;
        } else {
            frameLayout = uqbVar.d;
        }
        rectF.set(frameLayout.getLeft(), frameLayout.getBottom() - cm.M(30.0f), frameLayout.getRight(), frameLayout.getBottom());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        uqb uqbVar = this.e;
        RectF rectF = this.a;
        a(rectF, (int) Math.floor(uqbVar.r));
        int ceil = (int) Math.ceil(uqbVar.r);
        RectF rectF2 = this.b;
        a(rectF2, ceil);
        float f = uqbVar.r;
        float floor = f - ((float) Math.floor(f));
        RectF rectF3 = this.c;
        cm.Y1(floor, rectF, rectF2, rectF3);
        int p1 = j6c.p1(0.15f, lq2.f(uqbVar.n, -1, -16777216));
        Paint paint = this.d;
        paint.setColor(p1);
        canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint);
        super.dispatchDraw(canvas);
    }
}
