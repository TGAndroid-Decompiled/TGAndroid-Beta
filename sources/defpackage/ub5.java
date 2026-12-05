package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.widget.FrameLayout;
import org.telegram.ui.LaunchActivity;
public final class ub5 extends FrameLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final nd5 e;

    public ub5(nd5 nd5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.e = nd5Var;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        nd5 nd5Var = this.e;
        vb5 vb5Var = nd5Var.u1;
        float y = vb5Var.getY() + vb5Var.getMeasuredHeight();
        ta4 ta4Var = nd5Var.m5;
        RectF rectF = this.a;
        rectF.set(0.0f, y - ta4Var.f, getMeasuredWidth(), getMeasuredHeight());
        RectF rectF2 = this.b;
        rectF2.set(0.0f, vb5Var.getY() + vb5Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        float y2 = vb5Var.getY() + vb5Var.getMeasuredHeight();
        RectF rectF3 = this.c;
        rectF3.set(0.0f, (vb5Var.getY() + vb5Var.getMeasuredHeight()) - ta4Var.f, getMeasuredWidth(), y2);
        int i = Build.VERSION.SDK_INT;
        Paint paint = this.d;
        if (i >= 29 && nd5Var.C4 != null && canvas.isHardwareAccelerated()) {
            paint.setColor(-14933463);
            canvas.drawRect(rectF, paint);
            canvas.save();
            canvas.clipRect(rectF);
            canvas.translate(-getX(), -getY());
            float f = nd5Var.D4;
            canvas.scale(f, f);
            canvas.drawRenderNode(nd5Var.C4);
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
