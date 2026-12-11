package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
public final class rp8 extends cp8 {
    public final ho d;
    public final ea9 e;
    public final on0 f;
    public float h;

    public rp8(View view, ewb ewbVar) {
        super(ewbVar);
        ea9 ea9Var = new ea9(view);
        this.e = ea9Var;
        ea9Var.d(null, true, false);
        ea9Var.t = 650.0f;
        ea9Var.e(false, 0.69f);
        ea9Var.p.setStrokeWidth(am.M(1.5f));
        this.f = new on0(260L, view, r63.h);
        ho hoVar = new ho(true, false, false);
        this.d = hoVar;
        hoVar.x(am.o());
        hoVar.w(am.M(13.0f));
        hoVar.b = 17;
        int w0 = jwb.w0(jwb.i6, ewbVar);
        if (this.b != w0) {
            jwb.H1(this.a, w0, false);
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
            kt3.b(canvas, this.d, 1.0f - f);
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
        int M = am.M(11.0f);
        int centerX = rect.centerX();
        int centerY = rect.centerY();
        this.e.f(centerX - M, centerY - M, centerX + M, centerY + M);
    }
}
