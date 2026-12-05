package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
public final class m8d implements d9d {
    public final sy2 a;
    public final String b;
    public final z8d c;
    public final hvb d;
    public final Paint e = new Paint(1);
    private final Path f = new Path();
    public e9d h;
    public int n;
    public boolean r;

    public m8d(sy2 sy2Var, int i, TLRPC.BotInlineResult botInlineResult, hvb hvbVar) {
        this.a = sy2Var;
        this.d = hvbVar;
        String w = t8d.w(i, botInlineResult);
        this.b = w;
        this.c = t8d.h(w);
    }

    public final void a(Canvas canvas, float f, float f2) {
        int i;
        z8d z8dVar = this.c;
        if (z8dVar != null && (i = this.n) > 0) {
            int min = Math.min(t8d.c(this.b, z8dVar, i), pl.M(320.0f));
            float M = pl.M(tla.T0);
            canvas.save();
            canvas.translate(f, f2);
            this.f.rewind();
            RectF rectF = pl.P;
            rectF.set(0.0f, 0.0f, this.n, min);
            this.f.addRoundRect(rectF, M, M, Path.Direction.CW);
            canvas.clipPath(this.f);
            Paint paint = this.e;
            paint.setColor(lvb.v0(lvb.rb, this.d) | (-16777216));
            canvas.drawRect(rectF, paint);
            e9d e9dVar = this.h;
            if (e9dVar != null && e9dVar.c(canvas, this.n)) {
                this.a.postInvalidateOnAnimation();
            }
            canvas.restore();
        }
    }

    public final void c(int i) {
        z8d z8dVar = this.c;
        if (z8dVar != null && i > 0) {
            this.n = i;
            z8dVar.m(i);
            if (!this.r) {
                this.r = true;
                z8dVar.k(k9d.a(this.d, true));
                e9d e9dVar = this.h;
                if (e9dVar == null) {
                    e9dVar = new e9d(this, pl.p);
                    this.h = e9dVar;
                }
                e9dVar.b(z8dVar);
                this.h.q(true);
                t8d.u(z8dVar);
            }
        }
    }

    @Override
    public final void h() {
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
