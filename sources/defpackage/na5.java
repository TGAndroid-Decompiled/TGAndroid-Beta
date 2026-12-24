package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
public final class na5 extends ncf {
    public final RenderNode a = ay1.r();
    public final Paint b = new Paint(1);
    public final qa5 c;

    public na5(qa5 qa5Var) {
        this.c = qa5Var;
    }

    @Override
    public final void a(Rect rect, RectF rectF) {
        float f;
        qa5 qa5Var = this.c;
        if (!qa5Var.x && this.a.hasDisplayList()) {
            return;
        }
        int width = rect.width();
        int height = rect.height();
        int i = qa5Var.y;
        if (i != 1 && i != 4) {
            f = width;
        } else {
            f = height;
        }
        float f2 = f;
        ra5 ra5Var = qa5Var.J;
        ra5Var.getClass();
        LinearGradient l = qa5Var.l(ra5Var, f2, 0.0f, qa5Var.N, 1);
        Paint paint = this.b;
        paint.setShader(l);
        this.a.setPosition(0, 0, width, height);
        this.a.beginRecording().drawRect(0.0f, 0.0f, width, height, paint);
        this.a.endRecording();
        paint.setShader(null);
        qa5Var.x = false;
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
