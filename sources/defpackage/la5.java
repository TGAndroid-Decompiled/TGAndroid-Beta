package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
public final class la5 extends fbf {
    public final RenderNode a = yx1.r();
    public final Paint b = new Paint(1);
    public final oa5 c;

    public la5(oa5 oa5Var) {
        this.c = oa5Var;
    }

    @Override
    public final void a(Rect rect, RectF rectF) {
        float f;
        oa5 oa5Var = this.c;
        if (!oa5Var.x && this.a.hasDisplayList()) {
            return;
        }
        int width = rect.width();
        int height = rect.height();
        int i = oa5Var.y;
        if (i != 1 && i != 4) {
            f = width;
        } else {
            f = height;
        }
        float f2 = f;
        pa5 pa5Var = oa5Var.J;
        pa5Var.getClass();
        LinearGradient l = oa5Var.l(pa5Var, f2, 0.0f, oa5Var.N, 1);
        Paint paint = this.b;
        paint.setShader(l);
        this.a.setPosition(0, 0, width, height);
        this.a.beginRecording().drawRect(0.0f, 0.0f, width, height, paint);
        this.a.endRecording();
        paint.setShader(null);
        oa5Var.x = false;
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
