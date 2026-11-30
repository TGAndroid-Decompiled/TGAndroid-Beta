package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.widget.FrameLayout;
import org.telegram.ui.LaunchActivity;
public final class p85 extends FrameLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final ha5 e;

    public p85(ha5 ha5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.e = ha5Var;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ha5 ha5Var = this.e;
        q85 q85Var = ha5Var.y1;
        float y = q85Var.getY() + q85Var.getMeasuredHeight();
        c94 c94Var = ha5Var.q5;
        RectF rectF = this.a;
        rectF.set(0.0f, y - c94Var.f, getMeasuredWidth(), getMeasuredHeight());
        RectF rectF2 = this.b;
        rectF2.set(0.0f, q85Var.getY() + q85Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        float y2 = q85Var.getY() + q85Var.getMeasuredHeight();
        RectF rectF3 = this.c;
        rectF3.set(0.0f, (q85Var.getY() + q85Var.getMeasuredHeight()) - c94Var.f, getMeasuredWidth(), y2);
        int i = Build.VERSION.SDK_INT;
        Paint paint = this.d;
        if (i >= 29 && ha5Var.G4 != null && canvas.isHardwareAccelerated()) {
            paint.setColor(-14933463);
            canvas.drawRect(rectF, paint);
            canvas.save();
            canvas.clipRect(rectF);
            canvas.translate(-getX(), -getY());
            float f = ha5Var.H4;
            canvas.scale(f, f);
            canvas.drawRenderNode(ha5Var.G4);
            canvas.restore();
            paint.setColor(234881023);
            canvas.drawRect(rectF2, paint);
        } else {
            paint.setColor(-14933463);
            canvas.drawRect(rectF3, paint);
            paint.setColor(en2.k(234881023, -14933463));
            canvas.drawRect(rectF2, paint);
        }
        super.dispatchDraw(canvas);
    }
}
