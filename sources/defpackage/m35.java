package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
public final class m35 extends qyh {
    public final RenderNode a = yu1.r();
    public final Paint b = new Paint(1);
    public final p35 c;

    public m35(p35 p35Var) {
        this.c = p35Var;
    }

    @Override
    public final void a(Rect rect, RectF rectF) {
        float f;
        p35 p35Var = this.c;
        if (!p35Var.x && this.a.hasDisplayList()) {
            return;
        }
        int width = rect.width();
        int height = rect.height();
        int i = p35Var.y;
        if (i != 1 && i != 4) {
            f = width;
        } else {
            f = height;
        }
        float f2 = f;
        q35 q35Var = p35Var.J;
        q35Var.getClass();
        LinearGradient l = p35Var.l(q35Var, f2, 0.0f, p35Var.N, 1);
        Paint paint = this.b;
        paint.setShader(l);
        this.a.setPosition(0, 0, width, height);
        this.a.beginRecording().drawRect(0.0f, 0.0f, width, height, paint);
        this.a.endRecording();
        paint.setShader(null);
        p35Var.x = false;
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
