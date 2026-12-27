package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
public final class ha5 extends uvg {
    public final RenderNode a = tx1.r();
    public final Paint b = new Paint(1);
    public final ka5 c;

    public ha5(ka5 ka5Var) {
        this.c = ka5Var;
    }

    @Override
    public final void a(Rect rect, RectF rectF) {
        float f;
        ka5 ka5Var = this.c;
        if (!ka5Var.x && this.a.hasDisplayList()) {
            return;
        }
        int width = rect.width();
        int height = rect.height();
        int i = ka5Var.y;
        if (i != 1 && i != 4) {
            f = width;
        } else {
            f = height;
        }
        float f2 = f;
        la5 la5Var = ka5Var.J;
        la5Var.getClass();
        LinearGradient l = ka5Var.l(la5Var, f2, 0.0f, ka5Var.N, 1);
        Paint paint = this.b;
        paint.setShader(l);
        this.a.setPosition(0, 0, width, height);
        this.a.beginRecording().drawRect(0.0f, 0.0f, width, height, paint);
        this.a.endRecording();
        paint.setShader(null);
        ka5Var.x = false;
    }

    @Override
    public final void b() {
        this.a.discardDisplayList();
    }

    @Override
    public final void c(Canvas canvas) {
        canvas.drawRenderNode(this.a);
    }

    @Override
    public final boolean d() {
        return this.a.hasDisplayList();
    }

    @Override
    public final void e(float f) {
        this.a.setAlpha(f);
    }
}
