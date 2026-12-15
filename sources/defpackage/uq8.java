package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
public final class uq8 extends fq8 {
    public final io d;
    public final ib9 e;
    public final on0 f;
    public float h;

    public uq8(View view, yxb yxbVar) {
        super(yxbVar);
        ib9 ib9Var = new ib9(view);
        this.e = ib9Var;
        ib9Var.d(null, true, false);
        ib9Var.t = 650.0f;
        ib9Var.e(false, 0.69f);
        ib9Var.p.setStrokeWidth(bm.M(1.5f));
        this.f = new on0(260L, view, f73.h);
        io ioVar = new io(true, false, false);
        this.d = ioVar;
        ioVar.x(bm.o());
        ioVar.w(bm.M(13.0f));
        ioVar.b = 17;
        int u0 = cyb.u0(cyb.c6, yxbVar);
        if (this.b != u0) {
            cyb.F1(this.a, u0, false);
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
            au3.b(canvas, this.d, 1.0f - f);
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
