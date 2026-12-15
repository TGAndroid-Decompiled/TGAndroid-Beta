package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.widget.FrameLayout;
import org.telegram.ui.LaunchActivity;
public final class fe5 extends FrameLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final xf5 e;

    public fe5(xf5 xf5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.e = xf5Var;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        xf5 xf5Var = this.e;
        ge5 ge5Var = xf5Var.u1;
        float y = ge5Var.getY() + ge5Var.getMeasuredHeight();
        rb4 rb4Var = xf5Var.m5;
        RectF rectF = this.a;
        rectF.set(0.0f, y - rb4Var.f, getMeasuredWidth(), getMeasuredHeight());
        RectF rectF2 = this.b;
        rectF2.set(0.0f, ge5Var.getY() + ge5Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        float y2 = ge5Var.getY() + ge5Var.getMeasuredHeight();
        RectF rectF3 = this.c;
        rectF3.set(0.0f, (ge5Var.getY() + ge5Var.getMeasuredHeight()) - rb4Var.f, getMeasuredWidth(), y2);
        int i = Build.VERSION.SDK_INT;
        Paint paint = this.d;
        if (i >= 29 && xf5Var.C4 != null && canvas.isHardwareAccelerated()) {
            paint.setColor(-14933463);
            canvas.drawRect(rectF, paint);
            canvas.save();
            canvas.clipRect(rectF);
            canvas.translate(-getX(), -getY());
            float f = xf5Var.D4;
            canvas.scale(f, f);
            canvas.drawRenderNode(xf5Var.C4);
            canvas.restore();
            paint.setColor(234881023);
            canvas.drawRect(rectF2, paint);
        } else {
            paint.setColor(-14933463);
            canvas.drawRect(rectF3, paint);
            paint.setColor(hp2.k(234881023, -14933463));
            canvas.drawRect(rectF2, paint);
        }
        super.dispatchDraw(canvas);
    }
}
