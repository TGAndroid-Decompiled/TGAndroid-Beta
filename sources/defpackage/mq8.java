package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
public final class mq8 extends xp8 {
    public final uo d;
    public final ua9 e;
    public final fo0 f;
    public float h;

    public mq8(View view, wie wieVar) {
        super(wieVar);
        ua9 ua9Var = new ua9(view);
        this.e = ua9Var;
        ua9Var.d(null, true, false);
        ua9Var.t = 650.0f;
        ua9Var.e(false, 0.69f);
        ua9Var.p.setStrokeWidth(nm.M(1.5f));
        this.f = new fo0(260L, view, h63.h);
        uo uoVar = new uo(true, false, false);
        this.d = uoVar;
        uoVar.x(nm.o());
        uoVar.w(nm.M(13.0f));
        uoVar.b = 17;
        int u0 = aje.u0(aje.c6, wieVar);
        if (this.b != u0) {
            aje.G1(this.a, u0, false);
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
            ru3.b(canvas, this.d, 1.0f - f);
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
        int M = nm.M(11.0f);
        int centerX = rect.centerX();
        int centerY = rect.centerY();
        this.e.f(centerX - M, centerY - M, centerX + M, centerY + M);
    }
}
