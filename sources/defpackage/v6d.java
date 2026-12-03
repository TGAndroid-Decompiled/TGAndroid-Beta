package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
public final class v6d implements m7d {
    public final sy2 a;
    public final String b;
    public final i7d c;
    public final rtb d;
    public final Paint e = new Paint(1);
    private final Path f = new Path();
    public n7d h;
    public int n;
    public boolean r;

    public v6d(sy2 sy2Var, int i, TLRPC.BotInlineResult botInlineResult, rtb rtbVar) {
        this.a = sy2Var;
        this.d = rtbVar;
        String w = b7d.w(i, botInlineResult);
        this.b = w;
        this.c = b7d.h(w);
    }

    public final void a(Canvas canvas, float f, float f2) {
        int i;
        i7d i7dVar = this.c;
        if (i7dVar != null && (i = this.n) > 0) {
            int min = Math.min(b7d.c(this.b, i7dVar, i), ol.M(320.0f));
            float M = ol.M(lka.T0);
            canvas.save();
            canvas.translate(f, f2);
            this.f.rewind();
            RectF rectF = ol.P;
            rectF.set(0.0f, 0.0f, this.n, min);
            this.f.addRoundRect(rectF, M, M, Path.Direction.CW);
            canvas.clipPath(this.f);
            Paint paint = this.e;
            paint.setColor(wtb.v0(wtb.rb, this.d) | (-16777216));
            canvas.drawRect(rectF, paint);
            n7d n7dVar = this.h;
            if (n7dVar != null && n7dVar.c(canvas, this.n)) {
                this.a.postInvalidateOnAnimation();
            }
            canvas.restore();
        }
    }

    public final void c(int i) {
        i7d i7dVar = this.c;
        if (i7dVar != null && i > 0) {
            this.n = i;
            i7dVar.m(i);
            if (!this.r) {
                this.r = true;
                i7dVar.k(u7d.a(this.d, true));
                n7d n7dVar = this.h;
                if (n7dVar == null) {
                    n7dVar = new n7d(this, ol.p);
                    this.h = n7dVar;
                }
                n7dVar.b(i7dVar);
                this.h.q(true);
                b7d.u(i7dVar);
            }
        }
    }

    @Override
    public final void i() {
        this.a.invalidate();
    }

    @Override
    public final void k() {
        sy2 sy2Var = this.a;
        sy2Var.requestLayout();
        sy2Var.invalidate();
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
