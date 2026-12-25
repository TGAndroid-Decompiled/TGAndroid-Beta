package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
public final class by8 extends mx8 {
    public final jp d;
    public final aj9 e;
    public final ep0 f;
    public float h;

    public by8(View view, z6c z6cVar) {
        super(z6cVar);
        aj9 aj9Var = new aj9(view);
        this.e = aj9Var;
        aj9Var.d(null, true, false);
        aj9Var.t = 650.0f;
        aj9Var.e(false, 0.69f);
        aj9Var.p.setStrokeWidth(cn.M(1.5f));
        this.f = new ep0(260L, view, k93.h);
        jp jpVar = new jp(true, false, false);
        this.d = jpVar;
        jpVar.x(cn.o());
        jpVar.w(cn.M(13.0f));
        jpVar.b = 17;
        int u0 = d7c.u0(d7c.c6, z6cVar);
        if (this.b != u0) {
            d7c.G1(this.a, u0, false);
            this.b = u0;
        }
    }

    @Override
    public final void a(int i) {
        this.a.setAlpha(i);
        this.d.C = i;
    }

    public final float b() {
        return this.f.e;
    }

    public final void c(int i) {
        this.d.u(i);
        this.e.o = i;
    }

    public final void d(float f) {
        if (this.h != f) {
            this.h = f;
            Rect bounds = getBounds();
            int i = (int) this.h;
            this.d.setBounds(bounds.left, bounds.top + i, bounds.right, bounds.bottom + i);
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        float f = this.f.e;
        if (f < 1.0f) {
            wx3.b(canvas, this.d, 1.0f - f);
        }
        if (f > 0.0f) {
            float exactCenterX = getBounds().exactCenterX();
            float exactCenterY = getBounds().exactCenterY();
            canvas.save();
            canvas.scale(f, f, exactCenterX, exactCenterY);
            this.e.a(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect bounds = getBounds();
        int i = (int) this.h;
        this.d.setBounds(bounds.left, bounds.top + i, bounds.right, bounds.bottom + i);
        int M = cn.M(11.0f);
        int centerX = rect.centerX();
        int centerY = rect.centerY();
        this.e.f(centerX - M, centerY - M, centerX + M, centerY + M);
    }
}
