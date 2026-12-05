package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
public final class q25 extends ewe {
    public final RenderNode a = wl1.o();
    public final Paint b = new Paint(1);
    public final t25 c;

    public q25(t25 t25Var) {
        this.c = t25Var;
    }

    @Override
    public final void a(Rect rect, RectF rectF) {
        float f;
        t25 t25Var = this.c;
        if (!t25Var.x && this.a.hasDisplayList()) {
            return;
        }
        int width = rect.width();
        int height = rect.height();
        int i = t25Var.y;
        if (i != 1 && i != 4) {
            f = width;
        } else {
            f = height;
        }
        float f2 = f;
        u25 u25Var = t25Var.G;
        u25Var.getClass();
        LinearGradient l = t25Var.l(u25Var, f2, 0.0f, t25Var.K, 1);
        Paint paint = this.b;
        paint.setShader(l);
        this.a.setPosition(0, 0, width, height);
        this.a.beginRecording().drawRect(0.0f, 0.0f, width, height, paint);
        this.a.endRecording();
        paint.setShader(null);
        t25Var.x = false;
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
