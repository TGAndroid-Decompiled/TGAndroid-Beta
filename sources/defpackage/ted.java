package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
public final class ted implements jfd {
    public final jz2 a;
    public final String b;
    public final ffd c;
    public final k0c d;
    public final Paint e = new Paint(1);
    private final Path f = new Path();
    public kfd h;
    public int n;
    public boolean r;

    public ted(jz2 jz2Var, int i, TLRPC.BotInlineResult botInlineResult, k0c k0cVar) {
        this.a = jz2Var;
        this.d = k0cVar;
        String w = zed.w(i, botInlineResult);
        this.b = w;
        this.c = zed.h(w);
    }

    public final void a(Canvas canvas, float f, float f2) {
        int i;
        ffd ffdVar = this.c;
        if (ffdVar != null && (i = this.n) > 0) {
            int min = Math.min(zed.c(this.b, ffdVar, i), bm.M(320.0f));
            float M = bm.M(hqa.V0);
            canvas.save();
            canvas.translate(f, f2);
            this.f.rewind();
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, this.n, min);
            this.f.addRoundRect(rectF, M, M, Path.Direction.CW);
            canvas.clipPath(this.f);
            Paint paint = this.e;
            paint.setColor(p0c.u0(p0c.lb, this.d) | (-16777216));
            canvas.drawRect(rectF, paint);
            kfd kfdVar = this.h;
            if (kfdVar != null && kfdVar.c(canvas, this.n)) {
                this.a.postInvalidateOnAnimation();
            }
            canvas.restore();
        }
    }

    public final void c(int i) {
        ffd ffdVar = this.c;
        if (ffdVar != null && i > 0) {
            this.n = i;
            ffdVar.m(i);
            if (!this.r) {
                this.r = true;
                ffdVar.k(rfd.a(this.d, true));
                kfd kfdVar = this.h;
                if (kfdVar == null) {
                    kfdVar = new kfd(this, bm.p);
                    this.h = kfdVar;
                }
                kfdVar.b(ffdVar);
                this.h.q(true);
                zed.u(ffdVar);
            }
        }
    }

    @Override
    public final void i() {
        this.a.invalidate();
    }

    @Override
    public final void j() {
        jz2 jz2Var = this.a;
        jz2Var.requestLayout();
        jz2Var.invalidate();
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
