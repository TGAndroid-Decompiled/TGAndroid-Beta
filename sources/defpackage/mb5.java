package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.widget.FrameLayout;
import org.telegram.ui.LaunchActivity;
public final class mb5 extends FrameLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final fd5 e;

    public mb5(fd5 fd5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.e = fd5Var;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        fd5 fd5Var = this.e;
        nb5 nb5Var = fd5Var.u1;
        float y = nb5Var.getY() + nb5Var.getMeasuredHeight();
        ua4 ua4Var = fd5Var.m5;
        RectF rectF = this.a;
        rectF.set(0.0f, y - ua4Var.f, getMeasuredWidth(), getMeasuredHeight());
        RectF rectF2 = this.b;
        rectF2.set(0.0f, nb5Var.getY() + nb5Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        float y2 = nb5Var.getY() + nb5Var.getMeasuredHeight();
        RectF rectF3 = this.c;
        rectF3.set(0.0f, (nb5Var.getY() + nb5Var.getMeasuredHeight()) - ua4Var.f, getMeasuredWidth(), y2);
        int i = Build.VERSION.SDK_INT;
        Paint paint = this.d;
        if (i >= 29 && fd5Var.C4 != null && canvas.isHardwareAccelerated()) {
            paint.setColor(-14933463);
            canvas.drawRect(rectF, paint);
            canvas.save();
            canvas.clipRect(rectF);
            canvas.translate(-getX(), -getY());
            float f = fd5Var.D4;
            canvas.scale(f, f);
            canvas.drawRenderNode(fd5Var.C4);
            canvas.restore();
            paint.setColor(234881023);
            canvas.drawRect(rectF2, paint);
        } else {
            paint.setColor(-14933463);
            canvas.drawRect(rectF3, paint);
            paint.setColor(mo2.k(234881023, -14933463));
            canvas.drawRect(rectF2, paint);
        }
        super.dispatchDraw(canvas);
    }
}
