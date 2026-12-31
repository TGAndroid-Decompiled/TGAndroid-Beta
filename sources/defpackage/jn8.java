package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
public final class jn8 extends vm8 {
    public final wo d;
    public final f79 e;
    public final zn0 f;
    public float h;

    public jn8(View view, wue wueVar) {
        super(wueVar);
        f79 f79Var = new f79(view);
        this.e = f79Var;
        f79Var.d(null, true, false);
        f79Var.t = 650.0f;
        f79Var.e(false, 0.69f);
        f79Var.p.setStrokeWidth(pm.M(1.5f));
        this.f = new zn0(260L, view, t43.h);
        wo woVar = new wo(true, false, false);
        this.d = woVar;
        woVar.x(pm.o());
        woVar.w(pm.M(13.0f));
        woVar.b = 17;
        int u0 = ave.u0(ave.c6, wueVar);
        if (this.b != u0) {
            ave.G1(this.a, u0, false);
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
            ct3.b(canvas, this.d, 1.0f - f);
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
        int M = pm.M(11.0f);
        int centerX = rect.centerX();
        int centerY = rect.centerY();
        this.e.f(centerX - M, centerY - M, centerX + M, centerY + M);
    }
}
