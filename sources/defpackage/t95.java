package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.widget.FrameLayout;
import org.telegram.ui.LaunchActivity;
public final class t95 extends FrameLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final lb5 e;

    public t95(lb5 lb5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.e = lb5Var;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        lb5 lb5Var = this.e;
        u95 u95Var = lb5Var.y1;
        float y = u95Var.getY() + u95Var.getMeasuredHeight();
        e94 e94Var = lb5Var.q5;
        RectF rectF = this.a;
        rectF.set(0.0f, y - e94Var.f, getMeasuredWidth(), getMeasuredHeight());
        RectF rectF2 = this.b;
        rectF2.set(0.0f, u95Var.getY() + u95Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        float y2 = u95Var.getY() + u95Var.getMeasuredHeight();
        RectF rectF3 = this.c;
        rectF3.set(0.0f, (u95Var.getY() + u95Var.getMeasuredHeight()) - e94Var.f, getMeasuredWidth(), y2);
        int i = Build.VERSION.SDK_INT;
        Paint paint = this.d;
        if (i >= 29 && lb5Var.G4 != null && canvas.isHardwareAccelerated()) {
            paint.setColor(-14933463);
            canvas.drawRect(rectF, paint);
            canvas.save();
            canvas.clipRect(rectF);
            canvas.translate(-getX(), -getY());
            float f = lb5Var.H4;
            canvas.scale(f, f);
            canvas.drawRenderNode(lb5Var.G4);
            canvas.restore();
            paint.setColor(234881023);
            canvas.drawRect(rectF2, paint);
        } else {
            paint.setColor(-14933463);
            canvas.drawRect(rectF3, paint);
            paint.setColor(fn2.k(234881023, -14933463));
            canvas.drawRect(rectF2, paint);
        }
        super.dispatchDraw(canvas);
    }
}
