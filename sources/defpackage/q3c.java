package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class q3c extends hcc {
    public final zm3 n3;
    public final lm o3;
    public final lm p3;
    public final RectF q3;
    public final Paint r3;
    public final lm s3;
    public Drawable t3;
    public int u3;
    public final Paint v3;
    public final c4c w3;

    public q3c(c4c c4cVar, Activity activity, int i, p3c p3cVar, k3c k3cVar, k3c k3cVar2, kqb kqbVar) {
        super(activity, i, 0, false, p3cVar, k3cVar, k3cVar2, kqbVar);
        this.w3 = c4cVar;
        this.n3 = new zm3((byte) 7);
        t43 t43Var = t43.h;
        this.o3 = new lm(320L, this, t43Var);
        this.p3 = new lm(320L, this, t43Var);
        this.q3 = new RectF();
        this.r3 = new Paint(1);
        this.s3 = new lm(420L, this, t43Var);
        this.v3 = new Paint(1);
    }

    @Override
    public final Integer Z0(int i) {
        return 0;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        Canvas canvas2;
        float f;
        float f2;
        float f3;
        int i;
        boolean z2;
        float d = this.o3.d(canScrollHorizontally(-1));
        float d2 = this.p3.d(canScrollHorizontally(1));
        int i2 = (d > 0.0f ? 1 : (d == 0.0f ? 0 : -1));
        if (i2 <= 0 && d2 <= 0.0f) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        } else {
            canvas2 = canvas;
        }
        float width = getWidth();
        float f4 = 0.0f;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof x3c) {
                x3c x3cVar = (x3c) childAt;
                if (x3cVar.s) {
                    if (width > x3cVar.getX()) {
                        width = x3cVar.getX();
                        RecyclerView.S(x3cVar);
                    }
                    if (f4 < x3cVar.getX() + x3cVar.getWidth()) {
                        f4 = x3cVar.getX() + x3cVar.getWidth();
                        RecyclerView.S(x3cVar);
                    }
                }
            }
        }
        int i4 = (f4 > width ? 1 : (f4 == width ? 0 : -1));
        kqb kqbVar = this.o2;
        if (i4 > 0) {
            int p1 = pqb.p1(0.06f, pqb.v0(pqb.G6, kqbVar));
            Paint paint = this.v3;
            paint.setColor(p1);
            RectF rectF = gl.P;
            f2 = 14.0f;
            f = 1.0f;
            rectF.set(width + gl.M(1.0f), (getHeight() - gl.M(28.0f)) / 2.0f, f4 - gl.M(1.0f), (gl.M(28.0f) + getHeight()) / 2.0f);
            canvas2.drawRoundRect(rectF, gl.M(14.0f), gl.M(14.0f), paint);
            if (this.t3 == null) {
                this.t3 = getContext().getResources().getDrawable(2131232209).mutate();
            }
            int v0 = pqb.v0(pqb.b9, kqbVar);
            if (this.u3 != v0) {
                Drawable drawable = this.t3;
                this.u3 = v0;
                drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            this.t3.setBounds((int) (gl.M(-17.0f) + f4), (int) (rectF.top + gl.M(10.0f)), (int) (f4 + gl.M(-7.0f)), (int) (rectF.top + gl.M(20.0f)));
            this.t3.draw(canvas2);
        } else {
            f = 1.0f;
            f2 = 14.0f;
        }
        super.dispatchDraw(canvas);
        c4c c4cVar = this.w3;
        long j = c4cVar.L;
        int i5 = (j > c4cVar.f0 ? 1 : (j == c4cVar.f0 ? 0 : -1));
        lm lmVar = this.s3;
        if (i5 != 0) {
            c4cVar.M = j;
            lmVar.e(true, 0.0f);
        }
        c4cVar.L = c4cVar.f0;
        x3c x3cVar2 = null;
        x3c x3cVar3 = null;
        int i6 = 0;
        while (i6 < getChildCount()) {
            View childAt2 = getChildAt(i6);
            if (childAt2 instanceof x3c) {
                x3c x3cVar4 = (x3c) childAt2;
                if (!x3cVar4.y) {
                    i = i2;
                    if (x3cVar4.getTopicId() == c4cVar.f0) {
                        x3cVar2 = x3cVar4;
                    }
                    z2 = z;
                    if (x3cVar4.getTopicId() == c4cVar.M) {
                        x3cVar3 = x3cVar4;
                    }
                    i6++;
                    i2 = i;
                    z = z2;
                }
            }
            i = i2;
            z2 = z;
            i6++;
            i2 = i;
            z = z2;
        }
        int i7 = i2;
        boolean z3 = z;
        if (x3cVar2 != null) {
            float x = x3cVar2.getX() + gl.M(f);
            float y = x3cVar2.getY() + gl.M(4.0f);
            float x2 = (x3cVar2.getX() + x3cVar2.getWidth()) - gl.M(f);
            float y2 = (x3cVar2.getY() + getHeight()) - gl.M(4.0f);
            RectF rectF2 = this.q3;
            rectF2.set(x, y, x2, y2);
            if (x3cVar3 != null) {
                RectF rectF3 = gl.P;
                rectF3.set(x3cVar3.getX() + gl.M(f), x3cVar3.getY() + gl.M(4.0f), (x3cVar3.getX() + x3cVar3.getWidth()) - gl.M(f), (x3cVar3.getY() + getHeight()) - gl.M(4.0f));
                gl.W1(lmVar.e(false, f), rectF3, rectF2, rectF2);
            }
            int o = en2.o(pqb.v0(pqb.Fi, kqbVar), 31);
            Paint paint2 = this.r3;
            paint2.setColor(o);
            canvas2.drawRoundRect(rectF2, gl.M(f2), gl.M(f2), paint2);
        }
        if (z3) {
            canvas2.save();
            zm3 zm3Var = this.n3;
            if (i7 > 0) {
                RectF rectF4 = gl.P;
                f3 = 0.0f;
                rectF4.set(0.0f, 0.0f, gl.M(12.0f), getHeight());
                zm3Var.r(canvas2, rectF4, 0, d);
            } else {
                f3 = 0.0f;
            }
            if (d2 > f3) {
                RectF rectF5 = gl.P;
                rectF5.set(getWidth() - gl.M(12.0f), f3, getWidth(), getHeight());
                zm3Var.r(canvas2, rectF5, 2, d2);
            }
            canvas2.restore();
            canvas2.restore();
        }
    }
}
