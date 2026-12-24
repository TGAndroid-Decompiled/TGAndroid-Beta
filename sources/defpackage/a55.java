package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
public final class a55 extends j2f {
    public final RenderNode a = bw1.r();
    public final Paint b = new Paint(1);
    public final d55 c;

    public a55(d55 d55Var) {
        this.c = d55Var;
    }

    @Override
    public final void a(Rect rect, RectF rectF) {
        float f;
        d55 d55Var = this.c;
        if (!d55Var.x && this.a.hasDisplayList()) {
            return;
        }
        int width = rect.width();
        int height = rect.height();
        int i = d55Var.y;
        if (i != 1 && i != 4) {
            f = width;
        } else {
            f = height;
        }
        float f2 = f;
        e55 e55Var = d55Var.G;
        e55Var.getClass();
        LinearGradient l = d55Var.l(e55Var, f2, 0.0f, d55Var.K, 1);
        Paint paint = this.b;
        paint.setShader(l);
        this.a.setPosition(0, 0, width, height);
        this.a.beginRecording().drawRect(0.0f, 0.0f, width, height, paint);
        this.a.endRecording();
        paint.setShader(null);
        d55Var.x = false;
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
