package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
public final class n7f implements f8f {
    public final l13 a;
    public final String b;
    public final b8f c;
    public final krd d;
    public final Paint e = new Paint(1);
    private final Path f = new Path();
    public g8f h;
    public int n;
    public boolean r;

    public n7f(l13 l13Var, int i, TLRPC.BotInlineResult botInlineResult, krd krdVar) {
        this.a = l13Var;
        this.d = krdVar;
        String w = v7f.w(i, botInlineResult);
        this.b = w;
        this.c = v7f.h(w);
    }

    public final void a(Canvas canvas, float f, float f2) {
        int i;
        b8f b8fVar = this.c;
        if (b8fVar != null && (i = this.n) > 0) {
            int min = Math.min(v7f.c(this.b, b8fVar, i), an.M(320.0f));
            float M = an.M(pxa.U0);
            canvas.save();
            canvas.translate(f, f2);
            this.f.rewind();
            RectF rectF = an.P;
            rectF.set(0.0f, 0.0f, this.n, min);
            this.f.addRoundRect(rectF, M, M, Path.Direction.CW);
            canvas.clipPath(this.f);
            Paint paint = this.e;
            paint.setColor(ord.u0(ord.lb, this.d) | (-16777216));
            canvas.drawRect(rectF, paint);
            g8f g8fVar = this.h;
            if (g8fVar != null && g8fVar.c(canvas, this.n)) {
                this.a.postInvalidateOnAnimation();
            }
            canvas.restore();
        }
    }

    public final void c(int i) {
        b8f b8fVar = this.c;
        if (b8fVar != null && i > 0) {
            this.n = i;
            b8fVar.m(i);
            if (!this.r) {
                this.r = true;
                b8fVar.k(m8f.a(this.d, true));
                g8f g8fVar = this.h;
                if (g8fVar == null) {
                    g8fVar = new g8f(this, an.p);
                    this.h = g8fVar;
                }
                g8fVar.b(b8fVar);
                this.h.q(true);
                v7f.u(b8fVar);
            }
        }
    }

    @Override
    public final void h() {
        this.a.invalidate();
    }

    @Override
    public final void k() {
        l13 l13Var = this.a;
        l13Var.requestLayout();
        l13Var.invalidate();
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
