package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
public final class m3d implements c4d {
    public final by2 a;
    public final String b;
    public final y3d c;
    public final wqb d;
    public final Paint e = new Paint(1);
    private final Path f = new Path();
    public d4d h;
    public int n;
    public boolean r;

    public m3d(by2 by2Var, int i, TLRPC.BotInlineResult botInlineResult, wqb wqbVar) {
        this.a = by2Var;
        this.d = wqbVar;
        String w = r3d.w(i, botInlineResult);
        this.b = w;
        this.c = r3d.h(w);
    }

    public final void a(Canvas canvas, float f, float f2) {
        int i;
        y3d y3dVar = this.c;
        if (y3dVar != null && (i = this.n) > 0) {
            int min = Math.min(r3d.c(this.b, y3dVar, i), hm.L(320.0f));
            float L = hm.L(rha.U0);
            canvas.save();
            canvas.translate(f, f2);
            this.f.rewind();
            RectF rectF = hm.P;
            rectF.set(0.0f, 0.0f, this.n, min);
            this.f.addRoundRect(rectF, L, L, Path.Direction.CW);
            canvas.clipPath(this.f);
            Paint paint = this.e;
            paint.setColor(brb.v0(brb.rb, this.d) | (-16777216));
            canvas.drawRect(rectF, paint);
            d4d d4dVar = this.h;
            if (d4dVar != null && d4dVar.c(canvas, this.n)) {
                this.a.postInvalidateOnAnimation();
            }
            canvas.restore();
        }
    }

    public final void c(int i) {
        y3d y3dVar = this.c;
        if (y3dVar != null && i > 0) {
            this.n = i;
            y3dVar.m(i);
            if (!this.r) {
                this.r = true;
                y3dVar.k(k4d.a(this.d, true));
                d4d d4dVar = this.h;
                if (d4dVar == null) {
                    d4dVar = new d4d(this, hm.p);
                    this.h = d4dVar;
                }
                d4dVar.b(y3dVar);
                this.h.q(true);
                r3d.u(y3dVar);
            }
        }
    }

    @Override
    public final void f() {
        this.a.invalidate();
    }

    @Override
    public final void i() {
        by2 by2Var = this.a;
        by2Var.requestLayout();
        by2Var.invalidate();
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
