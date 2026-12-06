package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
public final class t8d implements j9d {
    public final xy2 a;
    public final String b;
    public final f9d c;
    public final nvb d;
    public final Paint e = new Paint(1);
    private final Path f = new Path();
    public k9d h;
    public int n;
    public boolean r;

    public t8d(xy2 xy2Var, int i, TLRPC.BotInlineResult botInlineResult, nvb nvbVar) {
        this.a = xy2Var;
        this.d = nvbVar;
        String w = z8d.w(i, botInlineResult);
        this.b = w;
        this.c = z8d.h(w);
    }

    public final void a(Canvas canvas, float f, float f2) {
        int i;
        f9d f9dVar = this.c;
        if (f9dVar != null && (i = this.n) > 0) {
            int min = Math.min(z8d.c(this.b, f9dVar, i), ul.M(320.0f));
            float M = ul.M(fma.T0);
            canvas.save();
            canvas.translate(f, f2);
            this.f.rewind();
            RectF rectF = ul.P;
            rectF.set(0.0f, 0.0f, this.n, min);
            this.f.addRoundRect(rectF, M, M, Path.Direction.CW);
            canvas.clipPath(this.f);
            Paint paint = this.e;
            paint.setColor(svb.w0(svb.rb, this.d) | (-16777216));
            canvas.drawRect(rectF, paint);
            k9d k9dVar = this.h;
            if (k9dVar != null && k9dVar.c(canvas, this.n)) {
                this.a.postInvalidateOnAnimation();
            }
            canvas.restore();
        }
    }

    public final void c(int i) {
        f9d f9dVar = this.c;
        if (f9dVar != null && i > 0) {
            this.n = i;
            f9dVar.m(i);
            if (!this.r) {
                this.r = true;
                f9dVar.k(q9d.a(this.d, true));
                k9d k9dVar = this.h;
                if (k9dVar == null) {
                    k9dVar = new k9d(this, ul.p);
                    this.h = k9dVar;
                }
                k9dVar.b(f9dVar);
                this.h.q(true);
                z8d.u(f9dVar);
            }
        }
    }

    @Override
    public final void i() {
        this.a.invalidate();
    }

    @Override
    public final void j() {
        xy2 xy2Var = this.a;
        xy2Var.requestLayout();
        xy2Var.invalidate();
    }

    @Override
    public final void b(boolean z) {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void setCursor(String str) {
    }
}
