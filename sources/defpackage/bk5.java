package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.widget.FrameLayout;
import org.telegram.ui.LaunchActivity;
public final class bk5 extends FrameLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final ul5 e;

    public bk5(ul5 ul5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.e = ul5Var;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ul5 ul5Var = this.e;
        ck5 ck5Var = ul5Var.x1;
        float y = ck5Var.getY() + ck5Var.getMeasuredHeight();
        gg4 gg4Var = ul5Var.p5;
        RectF rectF = this.a;
        rectF.set(0.0f, y - gg4Var.f, getMeasuredWidth(), getMeasuredHeight());
        RectF rectF2 = this.b;
        rectF2.set(0.0f, ck5Var.getY() + ck5Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        float y2 = ck5Var.getY() + ck5Var.getMeasuredHeight();
        RectF rectF3 = this.c;
        rectF3.set(0.0f, (ck5Var.getY() + ck5Var.getMeasuredHeight()) - gg4Var.f, getMeasuredWidth(), y2);
        int i = Build.VERSION.SDK_INT;
        Paint paint = this.d;
        if (i >= 29 && ul5Var.F4 != null && canvas.isHardwareAccelerated()) {
            paint.setColor(-14933463);
            canvas.drawRect(rectF, paint);
            canvas.save();
            canvas.clipRect(rectF);
            canvas.translate(-getX(), -getY());
            float f = ul5Var.G4;
            canvas.scale(f, f);
            canvas.drawRenderNode(ul5Var.F4);
            canvas.restore();
            paint.setColor(234881023);
            canvas.drawRect(rectF2, paint);
        } else {
            paint.setColor(-14933463);
            canvas.drawRect(rectF3, paint);
            paint.setColor(mr2.l(234881023, -14933463));
            canvas.drawRect(rectF2, paint);
        }
        super.dispatchDraw(canvas);
    }
}
