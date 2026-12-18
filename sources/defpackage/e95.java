package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
public final class e95 extends aaf {
    public final RenderNode a = bx1.o();
    public final Paint b = new Paint(1);
    public final h95 c;

    public e95(h95 h95Var) {
        this.c = h95Var;
    }

    @Override
    public final void a(Rect rect, RectF rectF) {
        float f;
        h95 h95Var = this.c;
        if (!h95Var.x && this.a.hasDisplayList()) {
            return;
        }
        int width = rect.width();
        int height = rect.height();
        int i = h95Var.y;
        if (i != 1 && i != 4) {
            f = width;
        } else {
            f = height;
        }
        float f2 = f;
        i95 i95Var = h95Var.J;
        i95Var.getClass();
        LinearGradient l = h95Var.l(i95Var, f2, 0.0f, h95Var.N, 1);
        Paint paint = this.b;
        paint.setShader(l);
        this.a.setPosition(0, 0, width, height);
        this.a.beginRecording().drawRect(0.0f, 0.0f, width, height, paint);
        this.a.endRecording();
        paint.setShader(null);
        h95Var.x = false;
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
