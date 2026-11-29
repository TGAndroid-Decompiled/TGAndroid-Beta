package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
public final class mk8 extends xj8 {
    public final io d;
    public final v49 e;
    public final fn0 f;
    public float h;

    public mk8(View view, wqb wqbVar) {
        super(wqbVar);
        v49 v49Var = new v49(view);
        this.e = v49Var;
        v49Var.d(null, true, false);
        v49Var.t = 650.0f;
        v49Var.e(false, 0.69f);
        v49Var.p.setStrokeWidth(hm.L(1.5f));
        this.f = new fn0(260L, view, r53.h);
        io ioVar = new io(true, false, false);
        this.d = ioVar;
        ioVar.x(hm.o());
        ioVar.w(hm.L(13.0f));
        ioVar.b = 17;
        int v0 = brb.v0(brb.i6, wqbVar);
        if (this.b != v0) {
            brb.F1(this.a, v0, false);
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
            is3.b(canvas, this.d, 1.0f - f);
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
        int L = hm.L(11.0f);
        int centerX = rect.centerX();
        int centerY = rect.centerY();
        this.e.f(centerX - L, centerY - L, centerX + L, centerY + L);
    }
}
