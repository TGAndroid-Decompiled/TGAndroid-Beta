package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
public final class ox8 extends zw8 {
    public final jo d;
    public final gi9 e;
    public final fo0 f;
    public float h;

    public ox8(View view, f6c f6cVar) {
        super(f6cVar);
        gi9 gi9Var = new gi9(view);
        this.e = gi9Var;
        gi9Var.d(null, true, false);
        gi9Var.t = 650.0f;
        gi9Var.e(false, 0.69f);
        gi9Var.p.setStrokeWidth(cm.M(1.5f));
        this.f = new fo0(260L, view, i83.h);
        jo joVar = new jo(true, false, false);
        this.d = joVar;
        joVar.x(cm.o());
        joVar.w(cm.M(13.0f));
        joVar.b = 17;
        int u0 = j6c.u0(j6c.c6, f6cVar);
        if (this.b != u0) {
            j6c.F1(this.a, u0, false);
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
            rw3.b(canvas, this.d, 1.0f - f);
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
        int M = cm.M(11.0f);
        int centerX = rect.centerX();
        int centerY = rect.centerY();
        this.e.f(centerX - M, centerY - M, centerX + M, centerY + M);
    }
}
