package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
public final class bq8 extends mp8 {
    public final ho d;
    public final na9 e;
    public final nn0 f;
    public float h;

    public bq8(View view, iwb iwbVar) {
        super(iwbVar);
        na9 na9Var = new na9(view);
        this.e = na9Var;
        na9Var.d(null, true, false);
        na9Var.t = 650.0f;
        na9Var.e(false, 0.69f);
        na9Var.p.setStrokeWidth(bm.M(1.5f));
        this.f = new nn0(260L, view, t63.h);
        ho hoVar = new ho(true, false, false);
        this.d = hoVar;
        hoVar.x(bm.o());
        hoVar.w(bm.M(13.0f));
        hoVar.b = 17;
        int w0 = nwb.w0(nwb.i6, iwbVar);
        if (this.b != w0) {
            nwb.H1(this.a, w0, false);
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
            mt3.b(canvas, this.d, 1.0f - f);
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
        int M = bm.M(11.0f);
        int centerX = rect.centerX();
        int centerY = rect.centerY();
        this.e.f(centerX - M, centerY - M, centerX + M, centerY + M);
    }
}
