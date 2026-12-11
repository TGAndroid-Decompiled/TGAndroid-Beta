package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
public final class e9d implements u9d {
    public final zy2 a;
    public final String b;
    public final q9d c;
    public final ewb d;
    public final Paint e = new Paint(1);
    private final Path f = new Path();
    public v9d h;
    public int n;
    public boolean r;

    public e9d(zy2 zy2Var, int i, TLRPC.BotInlineResult botInlineResult, ewb ewbVar) {
        this.a = zy2Var;
        this.d = ewbVar;
        String w = j9d.w(i, botInlineResult);
        this.b = w;
        this.c = j9d.h(w);
    }

    public final void a(Canvas canvas, float f, float f2) {
        int i;
        q9d q9dVar = this.c;
        if (q9dVar != null && (i = this.n) > 0) {
            int min = Math.min(j9d.c(this.b, q9dVar, i), am.M(320.0f));
            float M = am.M(uma.T0);
            canvas.save();
            canvas.translate(f, f2);
            this.f.rewind();
            RectF rectF = am.P;
            rectF.set(0.0f, 0.0f, this.n, min);
            this.f.addRoundRect(rectF, M, M, Path.Direction.CW);
            canvas.clipPath(this.f);
            Paint paint = this.e;
            paint.setColor(jwb.w0(jwb.rb, this.d) | (-16777216));
            canvas.drawRect(rectF, paint);
            v9d v9dVar = this.h;
            if (v9dVar != null && v9dVar.c(canvas, this.n)) {
                this.a.postInvalidateOnAnimation();
            }
            canvas.restore();
        }
    }

    public final void c(int i) {
        q9d q9dVar = this.c;
        if (q9dVar != null && i > 0) {
            this.n = i;
            q9dVar.m(i);
            if (!this.r) {
                this.r = true;
                q9dVar.k(bad.a(this.d, true));
                v9d v9dVar = this.h;
                if (v9dVar == null) {
                    v9dVar = new v9d(this, am.p);
                    this.h = v9dVar;
                }
                v9dVar.b(q9dVar);
                this.h.q(true);
                j9d.u(q9dVar);
            }
        }
    }

    @Override
    public final void i() {
        this.a.invalidate();
    }

    @Override
    public final void j() {
        zy2 zy2Var = this.a;
        zy2Var.requestLayout();
        zy2Var.invalidate();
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
