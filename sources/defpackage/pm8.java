package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
public final class pm8 extends am8 {
    public final gn d;
    public final w69 e;
    public final qm0 f;
    public float h;

    public pm8(View view, ysb ysbVar) {
        super(ysbVar);
        w69 w69Var = new w69(view);
        this.e = w69Var;
        w69Var.d(null, true, false);
        w69Var.t = 650.0f;
        w69Var.e(false, 0.69f);
        w69Var.p.setStrokeWidth(gl.M(1.5f));
        this.f = new qm0(260L, view, q53.h);
        gn gnVar = new gn(true, false, false);
        this.d = gnVar;
        gnVar.x(gl.o());
        gnVar.w(gl.M(13.0f));
        gnVar.b = 17;
        int v0 = ctb.v0(ctb.i6, ysbVar);
        if (this.b != v0) {
            ctb.F1(this.a, v0, false);
            this.b = v0;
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
            js3.b(canvas, this.d, 1.0f - f);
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
        int M = gl.M(11.0f);
        int centerX = rect.centerX();
        int centerY = rect.centerY();
        this.e.f(centerX - M, centerY - M, centerX + M, centerY + M);
    }
}
