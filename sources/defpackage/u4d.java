package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
public final class u4d implements j5d {
    public final gx2 a;
    public final String b;
    public final f5d c;
    public final trb d;
    public final Paint e = new Paint(1);
    private final Path f = new Path();
    public k5d h;
    public int n;
    public boolean r;

    public u4d(gx2 gx2Var, int i, TLRPC.BotInlineResult botInlineResult, trb trbVar) {
        this.a = gx2Var;
        this.d = trbVar;
        String w = z4d.w(i, botInlineResult);
        this.b = w;
        this.c = z4d.h(w);
    }

    public final void a(Canvas canvas, float f, float f2) {
        int i;
        f5d f5dVar = this.c;
        if (f5dVar != null && (i = this.n) > 0) {
            int min = Math.min(z4d.c(this.b, f5dVar, i), hl.M(320.0f));
            float M = hl.M(qia.U0);
            canvas.save();
            canvas.translate(f, f2);
            this.f.rewind();
            RectF rectF = hl.P;
            rectF.set(0.0f, 0.0f, this.n, min);
            this.f.addRoundRect(rectF, M, M, Path.Direction.CW);
            canvas.clipPath(this.f);
            Paint paint = this.e;
            paint.setColor(xrb.v0(xrb.rb, this.d) | (-16777216));
            canvas.drawRect(rectF, paint);
            k5d k5dVar = this.h;
            if (k5dVar != null && k5dVar.c(canvas, this.n)) {
                this.a.postInvalidateOnAnimation();
            }
            canvas.restore();
        }
    }

    public final void c(int i) {
        f5d f5dVar = this.c;
        if (f5dVar != null && i > 0) {
            this.n = i;
            f5dVar.m(i);
            if (!this.r) {
                this.r = true;
                f5dVar.k(r5d.a(this.d, true));
                k5d k5dVar = this.h;
                if (k5dVar == null) {
                    k5dVar = new k5d(this, hl.p);
                    this.h = k5dVar;
                }
                k5dVar.b(f5dVar);
                this.h.q(true);
                z4d.u(f5dVar);
            }
        }
    }

    @Override
    public final void i() {
        this.a.invalidate();
    }

    @Override
    public final void k() {
        gx2 gx2Var = this.a;
        gx2Var.requestLayout();
        gx2Var.invalidate();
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
