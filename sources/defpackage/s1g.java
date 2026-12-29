package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
public final class s1g implements j2g {
    public final sy2 a;
    public final String b;
    public final f2g c;
    public final ule d;
    public final Paint e = new Paint(1);
    private final Path f = new Path();
    public k2g h;
    public int n;
    public boolean r;

    public s1g(sy2 sy2Var, int i, ntb ntbVar, ule uleVar) {
        this.a = sy2Var;
        this.d = uleVar;
        String w = z1g.w(i, ntbVar);
        this.b = w;
        this.c = z1g.h(w);
    }

    public final void a(Canvas canvas, float f, float f2) {
        int i;
        f2g f2gVar = this.c;
        if (f2gVar != null && (i = this.n) > 0) {
            int min = Math.min(z1g.c(this.b, f2gVar, i), nm.M(320.0f));
            float M = nm.M(apa.U0);
            canvas.save();
            canvas.translate(f, f2);
            this.f.rewind();
            RectF rectF = nm.P;
            rectF.set(0.0f, 0.0f, this.n, min);
            this.f.addRoundRect(rectF, M, M, Path.Direction.CW);
            canvas.clipPath(this.f);
            Paint paint = this.e;
            paint.setColor(yle.u0(yle.lb, this.d) | (-16777216));
            canvas.drawRect(rectF, paint);
            k2g k2gVar = this.h;
            if (k2gVar != null && k2gVar.c(canvas, this.n)) {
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
        f2g f2gVar = this.c;
        if (f2gVar != null && i > 0) {
            this.n = i;
            f2gVar.m(i);
            if (!this.r) {
                this.r = true;
                f2gVar.k(q2g.a(this.d, true));
                k2g k2gVar = this.h;
                if (k2gVar == null) {
                    k2gVar = new k2g(this, nm.p);
                    this.h = k2gVar;
                }
                k2gVar.b(f2gVar);
                this.h.q(true);
                z1g.u(f2gVar);
            }
        }
    }

    @Override
    public final void h() {
        sy2 sy2Var = this.a;
        sy2Var.requestLayout();
        sy2Var.invalidate();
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
