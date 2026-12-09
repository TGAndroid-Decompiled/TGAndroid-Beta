package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
public final class n9d implements cad {
    public final cz2 a;
    public final String b;
    public final y9d c;
    public final iwb d;
    public final Paint e = new Paint(1);
    private final Path f = new Path();
    public dad h;
    public int n;
    public boolean r;

    public n9d(cz2 cz2Var, int i, TLRPC.BotInlineResult botInlineResult, iwb iwbVar) {
        this.a = cz2Var;
        this.d = iwbVar;
        String w = s9d.w(i, botInlineResult);
        this.b = w;
        this.c = s9d.h(w);
    }

    public final void a(Canvas canvas, float f, float f2) {
        int i;
        y9d y9dVar = this.c;
        if (y9dVar != null && (i = this.n) > 0) {
            int min = Math.min(s9d.c(this.b, y9dVar, i), bm.M(320.0f));
            float M = bm.M(bna.T0);
            canvas.save();
            canvas.translate(f, f2);
            this.f.rewind();
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, this.n, min);
            this.f.addRoundRect(rectF, M, M, Path.Direction.CW);
            canvas.clipPath(this.f);
            Paint paint = this.e;
            paint.setColor(nwb.w0(nwb.rb, this.d) | (-16777216));
            canvas.drawRect(rectF, paint);
            dad dadVar = this.h;
            if (dadVar != null && dadVar.c(canvas, this.n)) {
                this.a.postInvalidateOnAnimation();
            }
            canvas.restore();
        }
    }

    public final void c(int i) {
        y9d y9dVar = this.c;
        if (y9dVar != null && i > 0) {
            this.n = i;
            y9dVar.m(i);
            if (!this.r) {
                this.r = true;
                y9dVar.k(jad.a(this.d, true));
                dad dadVar = this.h;
                if (dadVar == null) {
                    dadVar = new dad(this, bm.p);
                    this.h = dadVar;
                }
                dadVar.b(y9dVar);
                this.h.q(true);
                s9d.u(y9dVar);
            }
        }
    }

    @Override
    public final void i() {
        this.a.invalidate();
    }

    @Override
    public final void j() {
        cz2 cz2Var = this.a;
        cz2Var.requestLayout();
        cz2Var.invalidate();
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
