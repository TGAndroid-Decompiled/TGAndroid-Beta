package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
public final class bz8 extends my8 {
    public final jp d;
    public final ak9 e;
    public final fp0 f;
    public float h;

    public bz8(View view, h8c h8cVar) {
        super(h8cVar);
        ak9 ak9Var = new ak9(view);
        this.e = ak9Var;
        ak9Var.d(null, true, false);
        ak9Var.t = 650.0f;
        ak9Var.e(false, 0.69f);
        ak9Var.p.setStrokeWidth(cn.M(1.5f));
        this.f = new fp0(260L, view, m93.h);
        jp jpVar = new jp(true, false, false);
        this.d = jpVar;
        jpVar.x(cn.o());
        jpVar.w(cn.M(13.0f));
        jpVar.b = 17;
        int u0 = l8c.u0(l8c.c6, h8cVar);
        if (this.b != u0) {
            l8c.G1(this.a, u0, false);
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
            yx3.b(canvas, this.d, 1.0f - f);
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
