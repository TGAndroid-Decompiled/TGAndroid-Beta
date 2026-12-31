package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
public final class k9g implements aag {
    public final dx2 a;
    public final String b;
    public final w9g c;
    public final wue d;
    public final Paint e = new Paint(1);
    private final Path f = new Path();
    public bag h;
    public int n;
    public boolean r;

    public k9g(dx2 dx2Var, int i, pmb pmbVar, wue wueVar) {
        this.a = dx2Var;
        this.d = wueVar;
        String w = q9g.w(i, pmbVar);
        this.b = w;
        this.c = q9g.h(w);
    }

    public final void a(Canvas canvas, float f, float f2) {
        int i;
        w9g w9gVar = this.c;
        if (w9gVar != null && (i = this.n) > 0) {
            int min = Math.min(q9g.c(this.b, w9gVar, i), pm.M(320.0f));
            float M = pm.M(oia.U0);
            canvas.save();
            canvas.translate(f, f2);
            this.f.rewind();
            RectF rectF = pm.P;
            rectF.set(0.0f, 0.0f, this.n, min);
            this.f.addRoundRect(rectF, M, M, Path.Direction.CW);
            canvas.clipPath(this.f);
            Paint paint = this.e;
            paint.setColor(ave.u0(ave.lb, this.d) | (-16777216));
            canvas.drawRect(rectF, paint);
            bag bagVar = this.h;
            if (bagVar != null && bagVar.c(canvas, this.n)) {
                this.a.postInvalidateOnAnimation();
            }
            canvas.restore();
        }
    }

    @Override
    public final void d() {
        this.a.invalidate();
    }

    public final void e(int i) {
        w9g w9gVar = this.c;
        if (w9gVar != null && i > 0) {
            this.n = i;
            w9gVar.m(i);
            if (!this.r) {
                this.r = true;
                w9gVar.k(hag.a(this.d, true));
                bag bagVar = this.h;
                if (bagVar == null) {
                    bagVar = new bag(this, pm.p);
                    this.h = bagVar;
                }
                bagVar.b(w9gVar);
                this.h.q(true);
                q9g.u(w9gVar);
            }
        }
    }

    @Override
    public final void k() {
        dx2 dx2Var = this.a;
        dx2Var.requestLayout();
        dx2Var.invalidate();
    }

    @Override
    public final void c() {
    }

    @Override
    public final void b(boolean z) {
    }

    @Override
    public final void setCursor(String str) {
    }
}
