package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
public final class mbd implements bcd {
    public final mz2 a;
    public final String b;
    public final xbd c;
    public final cyb d;
    public final Paint e = new Paint(1);
    private final Path f = new Path();
    public ccd h;
    public int n;
    public boolean r;

    public mbd(mz2 mz2Var, int i, TLRPC.BotInlineResult botInlineResult, cyb cybVar) {
        this.a = mz2Var;
        this.d = cybVar;
        String w = rbd.w(i, botInlineResult);
        this.b = w;
        this.c = rbd.h(w);
    }

    public final void a(Canvas canvas, float f, float f2) {
        int i;
        xbd xbdVar = this.c;
        if (xbdVar != null && (i = this.n) > 0) {
            int min = Math.min(rbd.c(this.b, xbdVar, i), bm.M(320.0f));
            float M = bm.M(joa.U0);
            canvas.save();
            canvas.translate(f, f2);
            this.f.rewind();
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, this.n, min);
            this.f.addRoundRect(rectF, M, M, Path.Direction.CW);
            canvas.clipPath(this.f);
            Paint paint = this.e;
            paint.setColor(gyb.u0(gyb.lb, this.d) | (-16777216));
            canvas.drawRect(rectF, paint);
            ccd ccdVar = this.h;
            if (ccdVar != null && ccdVar.c(canvas, this.n)) {
                this.a.postInvalidateOnAnimation();
            }
            canvas.restore();
        }
    }

    public final void c(int i) {
        xbd xbdVar = this.c;
        if (xbdVar != null && i > 0) {
            this.n = i;
            xbdVar.m(i);
            if (!this.r) {
                this.r = true;
                xbdVar.k(icd.a(this.d, true));
                ccd ccdVar = this.h;
                if (ccdVar == null) {
                    ccdVar = new ccd(this, bm.p);
                    this.h = ccdVar;
                }
                ccdVar.b(xbdVar);
                this.h.q(true);
                rbd.u(xbdVar);
            }
        }
    }

    @Override
    public final void h() {
        this.a.invalidate();
    }

    @Override
    public final void j() {
        mz2 mz2Var = this.a;
        mz2Var.requestLayout();
        mz2Var.invalidate();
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
