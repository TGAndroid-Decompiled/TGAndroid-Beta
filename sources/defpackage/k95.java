package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.widget.FrameLayout;
import org.telegram.ui.LaunchActivity;
public final class k95 extends FrameLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final db5 e;

    public k95(db5 db5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.e = db5Var;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        db5 db5Var = this.e;
        l95 l95Var = db5Var.y1;
        float y = l95Var.getY() + l95Var.getMeasuredHeight();
        w94 w94Var = db5Var.q5;
        RectF rectF = this.a;
        rectF.set(0.0f, y - w94Var.f, getMeasuredWidth(), getMeasuredHeight());
        RectF rectF2 = this.b;
        rectF2.set(0.0f, l95Var.getY() + l95Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        float y2 = l95Var.getY() + l95Var.getMeasuredHeight();
        RectF rectF3 = this.c;
        rectF3.set(0.0f, (l95Var.getY() + l95Var.getMeasuredHeight()) - w94Var.f, getMeasuredWidth(), y2);
        int i = Build.VERSION.SDK_INT;
        Paint paint = this.d;
        if (i >= 29 && db5Var.G4 != null && canvas.isHardwareAccelerated()) {
            paint.setColor(-14933463);
            canvas.drawRect(rectF, paint);
            canvas.save();
            canvas.clipRect(rectF);
            canvas.translate(-getX(), -getY());
            float f = db5Var.H4;
            canvas.scale(f, f);
            canvas.drawRenderNode(db5Var.G4);
            canvas.restore();
            paint.setColor(234881023);
            canvas.drawRect(rectF2, paint);
        } else {
            paint.setColor(-14933463);
            canvas.drawRect(rectF3, paint);
            paint.setColor(co2.l(234881023, -14933463));
            canvas.drawRect(rectF2, paint);
        }
        super.dispatchDraw(canvas);
    }
}
