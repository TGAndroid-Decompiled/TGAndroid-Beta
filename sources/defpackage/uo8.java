package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
public final class uo8 extends fo8 {
    public final zn d;
    public final i99 e;
    public final in0 f;
    public float h;

    public uo8(View view, nvb nvbVar) {
        super(nvbVar);
        i99 i99Var = new i99(view);
        this.e = i99Var;
        i99Var.d(null, true, false);
        i99Var.t = 650.0f;
        i99Var.e(false, 0.69f);
        i99Var.p.setStrokeWidth(ul.M(1.5f));
        this.f = new in0(260L, view, n63.h);
        zn znVar = new zn(true, false, false);
        this.d = znVar;
        znVar.x(ul.o());
        znVar.w(ul.M(13.0f));
        znVar.b = 17;
        int w0 = svb.w0(svb.i6, nvbVar);
        if (this.b != w0) {
            svb.H1(this.a, w0, false);
            this.b = w0;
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
            it3.b(canvas, this.d, 1.0f - f);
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
        int M = ul.M(11.0f);
        int centerX = rect.centerX();
        int centerY = rect.centerY();
        this.e.f(centerX - M, centerY - M, centerX + M, centerY + M);
    }
}
