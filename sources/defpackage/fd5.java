package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.widget.FrameLayout;
import org.telegram.ui.LaunchActivity;
public final class fd5 extends FrameLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final xe5 e;

    public fd5(xe5 xe5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.e = xe5Var;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        xe5 xe5Var = this.e;
        gd5 gd5Var = xe5Var.u1;
        float y = gd5Var.getY() + gd5Var.getMeasuredHeight();
        bb4 bb4Var = xe5Var.m5;
        RectF rectF = this.a;
        rectF.set(0.0f, y - bb4Var.f, getMeasuredWidth(), getMeasuredHeight());
        RectF rectF2 = this.b;
        rectF2.set(0.0f, gd5Var.getY() + gd5Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        float y2 = gd5Var.getY() + gd5Var.getMeasuredHeight();
        RectF rectF3 = this.c;
        rectF3.set(0.0f, (gd5Var.getY() + gd5Var.getMeasuredHeight()) - bb4Var.f, getMeasuredWidth(), y2);
        int i = Build.VERSION.SDK_INT;
        Paint paint = this.d;
        if (i >= 29 && xe5Var.C4 != null && canvas.isHardwareAccelerated()) {
            paint.setColor(-14933463);
            canvas.drawRect(rectF, paint);
            canvas.save();
            canvas.clipRect(rectF);
            canvas.translate(-getX(), -getY());
            float f = xe5Var.D4;
            canvas.scale(f, f);
            canvas.drawRenderNode(xe5Var.C4);
            canvas.restore();
            paint.setColor(234881023);
            canvas.drawRect(rectF2, paint);
        } else {
            paint.setColor(-14933463);
            canvas.drawRect(rectF3, paint);
            paint.setColor(vo2.k(234881023, -14933463));
            canvas.drawRect(rectF2, paint);
        }
        super.dispatchDraw(canvas);
    }
}
