package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
public final class fn8 extends qm8 {
    public final tn d;
    public final p79 e;
    public final cn0 f;
    public float h;

    public fn8(View view, rtb rtbVar) {
        super(rtbVar);
        p79 p79Var = new p79(view);
        this.e = p79Var;
        p79Var.d(null, true, false);
        p79Var.t = 650.0f;
        p79Var.e(false, 0.69f);
        p79Var.p.setStrokeWidth(ol.M(1.5f));
        this.f = new cn0(260L, view, j63.h);
        tn tnVar = new tn(true, false, false);
        this.d = tnVar;
        tnVar.x(ol.o());
        tnVar.w(ol.M(13.0f));
        tnVar.b = 17;
        int v0 = wtb.v0(wtb.i6, rtbVar);
        if (this.b != v0) {
            wtb.F1(this.a, v0, false);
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
        int M = ol.M(11.0f);
        int centerX = rect.centerX();
        int centerY = rect.centerY();
        this.e.f(centerX - M, centerY - M, centerX + M, centerY + M);
    }
}
