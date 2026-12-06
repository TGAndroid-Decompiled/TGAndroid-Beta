package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.widget.FrameLayout;
import org.telegram.ui.LaunchActivity;
public final class ac5 extends FrameLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final td5 e;

    public ac5(td5 td5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.e = td5Var;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        td5 td5Var = this.e;
        bc5 bc5Var = td5Var.u1;
        float y = bc5Var.getY() + bc5Var.getMeasuredHeight();
        xa4 xa4Var = td5Var.m5;
        RectF rectF = this.a;
        rectF.set(0.0f, y - xa4Var.f, getMeasuredWidth(), getMeasuredHeight());
        RectF rectF2 = this.b;
        rectF2.set(0.0f, bc5Var.getY() + bc5Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        float y2 = bc5Var.getY() + bc5Var.getMeasuredHeight();
        RectF rectF3 = this.c;
        rectF3.set(0.0f, (bc5Var.getY() + bc5Var.getMeasuredHeight()) - xa4Var.f, getMeasuredWidth(), y2);
        int i = Build.VERSION.SDK_INT;
        Paint paint = this.d;
        if (i >= 29 && td5Var.C4 != null && canvas.isHardwareAccelerated()) {
            paint.setColor(-14933463);
            canvas.drawRect(rectF, paint);
            canvas.save();
            canvas.clipRect(rectF);
            canvas.translate(-getX(), -getY());
            float f = td5Var.D4;
            canvas.scale(f, f);
            canvas.drawRenderNode(td5Var.C4);
            canvas.restore();
            paint.setColor(234881023);
            canvas.drawRect(rectF2, paint);
        } else {
            paint.setColor(-14933463);
            canvas.drawRect(rectF3, paint);
            paint.setColor(qo2.k(234881023, -14933463));
            canvas.drawRect(rectF2, paint);
        }
        super.dispatchDraw(canvas);
    }
}
