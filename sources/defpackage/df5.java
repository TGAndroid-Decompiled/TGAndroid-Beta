package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.widget.FrameLayout;
import org.telegram.ui.LaunchActivity;
public final class df5 extends FrameLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final mg5 e;

    public df5(mg5 mg5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.e = mg5Var;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        mg5 mg5Var = this.e;
        a6 a6Var = mg5Var.x1;
        float y = a6Var.getY() + a6Var.getMeasuredHeight();
        lc4 lc4Var = mg5Var.p5;
        RectF rectF = this.a;
        rectF.set(0.0f, y - lc4Var.f, getMeasuredWidth(), getMeasuredHeight());
        RectF rectF2 = this.b;
        rectF2.set(0.0f, a6Var.getY() + a6Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        float y2 = a6Var.getY() + a6Var.getMeasuredHeight();
        RectF rectF3 = this.c;
        rectF3.set(0.0f, (a6Var.getY() + a6Var.getMeasuredHeight()) - lc4Var.f, getMeasuredWidth(), y2);
        int i = Build.VERSION.SDK_INT;
        Paint paint = this.d;
        if (i >= 29 && mg5Var.F4 != null && canvas.isHardwareAccelerated()) {
            paint.setColor(-14933463);
            canvas.drawRect(rectF, paint);
            canvas.save();
            canvas.clipRect(rectF);
            canvas.translate(-getX(), -getY());
            float f = mg5Var.G4;
            canvas.scale(f, f);
            canvas.drawRenderNode(mg5Var.F4);
            canvas.restore();
            paint.setColor(234881023);
            canvas.drawRect(rectF2, paint);
        } else {
            paint.setColor(-14933463);
            canvas.drawRect(rectF3, paint);
            paint.setColor(ro2.l(234881023, -14933463));
            canvas.drawRect(rectF2, paint);
        }
        super.dispatchDraw(canvas);
    }
}
