package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.widget.FrameLayout;
import org.telegram.ui.LaunchActivity;
public final class fk5 extends FrameLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final yl5 e;

    public fk5(yl5 yl5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.e = yl5Var;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        yl5 yl5Var = this.e;
        gk5 gk5Var = yl5Var.x1;
        float y = gk5Var.getY() + gk5Var.getMeasuredHeight();
        ig4 ig4Var = yl5Var.p5;
        RectF rectF = this.a;
        rectF.set(0.0f, y - ig4Var.f, getMeasuredWidth(), getMeasuredHeight());
        RectF rectF2 = this.b;
        rectF2.set(0.0f, gk5Var.getY() + gk5Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        float y2 = gk5Var.getY() + gk5Var.getMeasuredHeight();
        RectF rectF3 = this.c;
        rectF3.set(0.0f, (gk5Var.getY() + gk5Var.getMeasuredHeight()) - ig4Var.f, getMeasuredWidth(), y2);
        int i = Build.VERSION.SDK_INT;
        Paint paint = this.d;
        if (i >= 29 && yl5Var.F4 != null && canvas.isHardwareAccelerated()) {
            paint.setColor(-14933463);
            canvas.drawRect(rectF, paint);
            canvas.save();
            canvas.clipRect(rectF);
            canvas.translate(-getX(), -getY());
            float f = yl5Var.G4;
            canvas.scale(f, f);
            canvas.drawRenderNode(yl5Var.F4);
            canvas.restore();
            paint.setColor(234881023);
            canvas.drawRect(rectF2, paint);
        } else {
            paint.setColor(-14933463);
            canvas.drawRect(rectF3, paint);
            paint.setColor(or2.l(234881023, -14933463));
            canvas.drawRect(rectF2, paint);
        }
        super.dispatchDraw(canvas);
    }
}
