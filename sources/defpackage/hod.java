package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
public final class hod implements apd {
    public final t13 a;
    public final String b;
    public final wod c;
    public final h8c d;
    public final Paint e = new Paint(1);
    private final Path f = new Path();
    public bpd h;
    public int n;
    public boolean r;

    public hod(t13 t13Var, int i, TLRPC.BotInlineResult botInlineResult, h8c h8cVar) {
        this.a = t13Var;
        this.d = h8cVar;
        String w = ood.w(i, botInlineResult);
        this.b = w;
        this.c = ood.h(w);
    }

    public final void a(Canvas canvas, float f, float f2) {
        int i;
        wod wodVar = this.c;
        if (wodVar != null && (i = this.n) > 0) {
            int min = Math.min(ood.c(this.b, wodVar, i), cn.M(320.0f));
            float M = cn.M(yxa.U0);
            canvas.save();
            canvas.translate(f, f2);
            this.f.rewind();
            RectF rectF = cn.P;
            rectF.set(0.0f, 0.0f, this.n, min);
            this.f.addRoundRect(rectF, M, M, Path.Direction.CW);
            canvas.clipPath(this.f);
            Paint paint = this.e;
            paint.setColor(l8c.u0(l8c.lb, this.d) | (-16777216));
            canvas.drawRect(rectF, paint);
            bpd bpdVar = this.h;
            if (bpdVar != null && bpdVar.c(canvas, this.n)) {
                this.a.postInvalidateOnAnimation();
            }
            canvas.restore();
        }
    }

    public final void c(int i) {
        wod wodVar = this.c;
        if (wodVar != null && i > 0) {
            this.n = i;
            wodVar.m(i);
            if (!this.r) {
                this.r = true;
                wodVar.k(hpd.a(this.d, true));
                bpd bpdVar = this.h;
                if (bpdVar == null) {
                    bpdVar = new bpd(this, cn.p);
                    this.h = bpdVar;
                }
                bpdVar.b(wodVar);
                this.h.q(true);
                ood.u(wodVar);
            }
        }
    }

    @Override
    public final void h() {
        this.a.invalidate();
    }

    @Override
    public final void k() {
        t13 t13Var = this.a;
        t13Var.requestLayout();
        t13Var.invalidate();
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
