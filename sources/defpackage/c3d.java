package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
public final class c3d implements r3d {
    public final ex2 a;
    public final String b;
    public final n3d c;
    public final kqb d;
    public final Paint e = new Paint(1);
    private final Path f = new Path();
    public s3d h;
    public int n;
    public boolean r;

    public c3d(ex2 ex2Var, int i, TLRPC.BotInlineResult botInlineResult, kqb kqbVar) {
        this.a = ex2Var;
        this.d = kqbVar;
        String w = h3d.w(i, botInlineResult);
        this.b = w;
        this.c = h3d.h(w);
    }

    public final void a(Canvas canvas, float f, float f2) {
        int i;
        n3d n3dVar = this.c;
        if (n3dVar != null && (i = this.n) > 0) {
            int min = Math.min(h3d.c(this.b, n3dVar, i), gl.M(320.0f));
            float M = gl.M(kha.U0);
            canvas.save();
            canvas.translate(f, f2);
            this.f.rewind();
            RectF rectF = gl.P;
            rectF.set(0.0f, 0.0f, this.n, min);
            this.f.addRoundRect(rectF, M, M, Path.Direction.CW);
            canvas.clipPath(this.f);
            Paint paint = this.e;
            paint.setColor(pqb.v0(pqb.rb, this.d) | (-16777216));
            canvas.drawRect(rectF, paint);
            s3d s3dVar = this.h;
            if (s3dVar != null && s3dVar.c(canvas, this.n)) {
                this.a.postInvalidateOnAnimation();
            }
            canvas.restore();
        }
    }

    public final void c(int i) {
        n3d n3dVar = this.c;
        if (n3dVar != null && i > 0) {
            this.n = i;
            n3dVar.m(i);
            if (!this.r) {
                this.r = true;
                n3dVar.k(z3d.a(this.d, true));
                s3d s3dVar = this.h;
                if (s3dVar == null) {
                    s3dVar = new s3d(this, gl.p);
                    this.h = s3dVar;
                }
                s3dVar.b(n3dVar);
                this.h.q(true);
                h3d.u(n3dVar);
            }
        }
    }

    @Override
    public final void f() {
        this.a.invalidate();
    }

    @Override
    public final void h() {
        ex2 ex2Var = this.a;
        ex2Var.requestLayout();
        ex2Var.invalidate();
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
