package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
public final class p45 extends ize {
    public final RenderNode a = iw1.o();
    public final Paint b = new Paint(1);
    public final s45 c;

    public p45(s45 s45Var) {
        this.c = s45Var;
    }

    @Override
    public final void a(Rect rect, RectF rectF) {
        float f;
        s45 s45Var = this.c;
        if (!s45Var.x && this.a.hasDisplayList()) {
            return;
        }
        int width = rect.width();
        int height = rect.height();
        int i = s45Var.y;
        if (i != 1 && i != 4) {
            f = width;
        } else {
            f = height;
        }
        float f2 = f;
        t45 t45Var = s45Var.G;
        t45Var.getClass();
        LinearGradient l = s45Var.l(t45Var, f2, 0.0f, s45Var.K, 1);
        Paint paint = this.b;
        paint.setShader(l);
        this.a.setPosition(0, 0, width, height);
        this.a.beginRecording().drawRect(0.0f, 0.0f, width, height, paint);
        this.a.endRecording();
        paint.setShader(null);
        s45Var.x = false;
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
