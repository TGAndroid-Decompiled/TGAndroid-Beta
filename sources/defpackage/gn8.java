package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
public final class gn8 extends rm8 {
    public final un d;
    public final q79 e;
    public final dn0 f;
    public float h;

    public gn8(View view, stb stbVar) {
        super(stbVar);
        q79 q79Var = new q79(view);
        this.e = q79Var;
        q79Var.d(null, true, false);
        q79Var.t = 650.0f;
        q79Var.e(false, 0.69f);
        q79Var.p.setStrokeWidth(pl.M(1.5f));
        this.f = new dn0(260L, view, k63.h);
        un unVar = new un(true, false, false);
        this.d = unVar;
        unVar.x(pl.o());
        unVar.w(pl.M(13.0f));
        unVar.b = 17;
        int v0 = wtb.v0(wtb.i6, stbVar);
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
            dt3.b(canvas, this.d, 1.0f - f);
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
        int M = pl.M(11.0f);
        int centerX = rect.centerX();
        int centerY = rect.centerY();
        this.e.f(centerX - M, centerY - M, centerX + M, centerY + M);
    }
}
