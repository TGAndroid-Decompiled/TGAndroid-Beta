package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.widget.FrameLayout;
import org.telegram.ui.LaunchActivity;
public final class kc5 extends FrameLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final rd5 e;

    public kc5(rd5 rd5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.e = rd5Var;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        rd5 rd5Var = this.e;
        c6 c6Var = rd5Var.x1;
        float y = c6Var.getY() + c6Var.getMeasuredHeight();
        la4 la4Var = rd5Var.p5;
        RectF rectF = this.a;
        rectF.set(0.0f, y - la4Var.f, getMeasuredWidth(), getMeasuredHeight());
        RectF rectF2 = this.b;
        rectF2.set(0.0f, c6Var.getY() + c6Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        float y2 = c6Var.getY() + c6Var.getMeasuredHeight();
        RectF rectF3 = this.c;
        rectF3.set(0.0f, (c6Var.getY() + c6Var.getMeasuredHeight()) - la4Var.f, getMeasuredWidth(), y2);
        int i = Build.VERSION.SDK_INT;
        Paint paint = this.d;
        if (i >= 29 && rd5Var.F4 != null && canvas.isHardwareAccelerated()) {
            paint.setColor(-14933463);
            canvas.drawRect(rectF, paint);
            canvas.save();
            canvas.clipRect(rectF);
            canvas.translate(-getX(), -getY());
            float f = rd5Var.G4;
            canvas.scale(f, f);
            canvas.drawRenderNode(rd5Var.F4);
            canvas.restore();
            paint.setColor(234881023);
            canvas.drawRect(rectF2, paint);
        } else {
            paint.setColor(-14933463);
            canvas.drawRect(rectF3, paint);
            paint.setColor(en2.l(234881023, -14933463));
            canvas.drawRect(rectF2, paint);
        }
        super.dispatchDraw(canvas);
    }
}
