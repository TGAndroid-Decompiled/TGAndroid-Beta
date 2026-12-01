package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
public final class u5d implements k6d {
    public final zx2 a;
    public final String b;
    public final g6d c;
    public final vsb d;
    public final Paint e = new Paint(1);
    private final Path f = new Path();
    public l6d h;
    public int n;
    public boolean r;

    public u5d(zx2 zx2Var, int i, TLRPC.BotInlineResult botInlineResult, vsb vsbVar) {
        this.a = zx2Var;
        this.d = vsbVar;
        String w = a6d.w(i, botInlineResult);
        this.b = w;
        this.c = a6d.h(w);
    }

    public final void a(Canvas canvas, float f, float f2) {
        int i;
        g6d g6dVar = this.c;
        if (g6dVar != null && (i = this.n) > 0) {
            int min = Math.min(a6d.c(this.b, g6dVar, i), gl.M(320.0f));
            float M = gl.M(sja.U0);
            canvas.save();
            canvas.translate(f, f2);
            this.f.rewind();
            RectF rectF = gl.P;
            rectF.set(0.0f, 0.0f, this.n, min);
            this.f.addRoundRect(rectF, M, M, Path.Direction.CW);
            canvas.clipPath(this.f);
            Paint paint = this.e;
            paint.setColor(zsb.v0(zsb.rb, this.d) | (-16777216));
            canvas.drawRect(rectF, paint);
            l6d l6dVar = this.h;
            if (l6dVar != null && l6dVar.c(canvas, this.n)) {
                this.a.postInvalidateOnAnimation();
            }
            canvas.restore();
        }
    }

    public final void c(int i) {
        g6d g6dVar = this.c;
        if (g6dVar != null && i > 0) {
            this.n = i;
            g6dVar.m(i);
            if (!this.r) {
                this.r = true;
                g6dVar.k(s6d.a(this.d, true));
                l6d l6dVar = this.h;
                if (l6dVar == null) {
                    l6dVar = new l6d(this, gl.p);
                    this.h = l6dVar;
                }
                l6dVar.b(g6dVar);
                this.h.q(true);
                a6d.u(g6dVar);
            }
        }
    }

    @Override
    public final void i() {
        this.a.invalidate();
    }

    @Override
    public final void k() {
        zx2 zx2Var = this.a;
        zx2Var.requestLayout();
        zx2Var.invalidate();
    }

    @Override
    public final void d() {
    }

    @Override
    public final void b(boolean z) {
    }

    @Override
    public final void setCursor(String str) {
    }
}
