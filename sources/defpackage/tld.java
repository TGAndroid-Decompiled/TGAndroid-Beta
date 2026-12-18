package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
public final class tld implements lmd {
    public final r03 a;
    public final String b;
    public final hmd c;
    public final f6c d;
    public final Paint e = new Paint(1);
    private final Path f = new Path();
    public mmd h;
    public int n;
    public boolean r;

    public tld(r03 r03Var, int i, TLRPC.BotInlineResult botInlineResult, f6c f6cVar) {
        this.a = r03Var;
        this.d = f6cVar;
        String w = amd.w(i, botInlineResult);
        this.b = w;
        this.c = amd.h(w);
    }

    public final void a(Canvas canvas, float f, float f2) {
        int i;
        hmd hmdVar = this.c;
        if (hmdVar != null && (i = this.n) > 0) {
            int min = Math.min(amd.c(this.b, hmdVar, i), cm.M(320.0f));
            float M = cm.M(hwa.U0);
            canvas.save();
            canvas.translate(f, f2);
            this.f.rewind();
            RectF rectF = cm.P;
            rectF.set(0.0f, 0.0f, this.n, min);
            this.f.addRoundRect(rectF, M, M, Path.Direction.CW);
            canvas.clipPath(this.f);
            Paint paint = this.e;
            paint.setColor(j6c.u0(j6c.lb, this.d) | (-16777216));
            canvas.drawRect(rectF, paint);
            mmd mmdVar = this.h;
            if (mmdVar != null && mmdVar.c(canvas, this.n)) {
                this.a.postInvalidateOnAnimation();
            }
            canvas.restore();
        }
    }

    public final void c(int i) {
        hmd hmdVar = this.c;
        if (hmdVar != null && i > 0) {
            this.n = i;
            hmdVar.m(i);
            if (!this.r) {
                this.r = true;
                hmdVar.k(smd.a(this.d, true));
                mmd mmdVar = this.h;
                if (mmdVar == null) {
                    mmdVar = new mmd(this, cm.p);
                    this.h = mmdVar;
                }
                mmdVar.b(hmdVar);
                this.h.q(true);
                amd.u(hmdVar);
            }
        }
    }

    @Override
    public final void h() {
        this.a.invalidate();
    }

    @Override
    public final void j() {
        r03 r03Var = this.a;
        r03Var.requestLayout();
        r03Var.invalidate();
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
