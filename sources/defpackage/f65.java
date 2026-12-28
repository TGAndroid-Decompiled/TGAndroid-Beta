package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
public final class f65 extends tmh {
    public final RenderNode a = aw1.r();
    public final Paint b = new Paint(1);
    public final i65 c;

    public f65(i65 i65Var) {
        this.c = i65Var;
    }

    @Override
    public final void a(Rect rect, RectF rectF) {
        float f;
        i65 i65Var = this.c;
        if (!i65Var.x && this.a.hasDisplayList()) {
            return;
        }
        int width = rect.width();
        int height = rect.height();
        int i = i65Var.y;
        if (i != 1 && i != 4) {
            f = width;
        } else {
            f = height;
        }
        float f2 = f;
        j65 j65Var = i65Var.J;
        j65Var.getClass();
        LinearGradient l = i65Var.l(j65Var, f2, 0.0f, i65Var.N, 1);
        Paint paint = this.b;
        paint.setShader(l);
        this.a.setPosition(0, 0, width, height);
        this.a.beginRecording().drawRect(0.0f, 0.0f, width, height, paint);
        this.a.endRecording();
        paint.setShader(null);
        i65Var.x = false;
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
