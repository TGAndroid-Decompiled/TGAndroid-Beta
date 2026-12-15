package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.widget.FrameLayout;
import org.telegram.ui.LaunchActivity;
public final class ae5 extends FrameLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final sf5 e;

    public ae5(sf5 sf5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.e = sf5Var;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        sf5 sf5Var = this.e;
        be5 be5Var = sf5Var.u1;
        float y = be5Var.getY() + be5Var.getMeasuredHeight();
        ob4 ob4Var = sf5Var.m5;
        RectF rectF = this.a;
        rectF.set(0.0f, y - ob4Var.f, getMeasuredWidth(), getMeasuredHeight());
        RectF rectF2 = this.b;
        rectF2.set(0.0f, be5Var.getY() + be5Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        float y2 = be5Var.getY() + be5Var.getMeasuredHeight();
        RectF rectF3 = this.c;
        rectF3.set(0.0f, (be5Var.getY() + be5Var.getMeasuredHeight()) - ob4Var.f, getMeasuredWidth(), y2);
        int i = Build.VERSION.SDK_INT;
        Paint paint = this.d;
        if (i >= 29 && sf5Var.C4 != null && canvas.isHardwareAccelerated()) {
            paint.setColor(-14933463);
            canvas.drawRect(rectF, paint);
            canvas.save();
            canvas.clipRect(rectF);
            canvas.translate(-getX(), -getY());
            float f = sf5Var.D4;
            canvas.scale(f, f);
            canvas.drawRenderNode(sf5Var.C4);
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
