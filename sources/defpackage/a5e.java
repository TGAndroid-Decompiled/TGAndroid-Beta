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
public final class a5e extends cee {
    public final t63 q3;
    public final go r3;
    public final go s3;
    public final RectF t3;
    public final Paint u3;
    public final go v3;
    public Drawable w3;
    public int x3;
    public final Paint y3;
    public final m5e z3;

    public a5e(m5e m5eVar, Activity activity, int i, z4e z4eVar, t4e t4eVar, t4e t4eVar2, krd krdVar) {
        super(activity, i, 0, false, z4eVar, t4eVar, t4eVar2, krdVar);
        this.z3 = m5eVar;
        this.q3 = new t63((byte) 13);
        d93 d93Var = d93.h;
        this.r3 = new go(320L, this, d93Var);
        this.s3 = new go(320L, this, d93Var);
        this.t3 = new RectF();
        this.u3 = new Paint(1);
        this.v3 = new go(420L, this, d93Var);
        this.y3 = new Paint(1);
    }

    @Override
    public final Integer d1(int i) {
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
        float e = this.r3.e(canScrollHorizontally(-1));
        float e2 = this.s3.e(canScrollHorizontally(1));
        int i2 = (e > 0.0f ? 1 : (e == 0.0f ? 0 : -1));
        if (i2 <= 0 && e2 <= 0.0f) {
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
            if (childAt instanceof h5e) {
                h5e h5eVar = (h5e) childAt;
                if (h5eVar.s) {
                    if (width > h5eVar.getX()) {
                        width = h5eVar.getX();
                        RecyclerView.U(h5eVar);
                    }
                    if (f4 < h5eVar.getX() + h5eVar.getWidth()) {
                        f4 = h5eVar.getX() + h5eVar.getWidth();
                        RecyclerView.U(h5eVar);
                    }
                }
            }
        }
        int i4 = (f4 > width ? 1 : (f4 == width ? 0 : -1));
        krd krdVar = this.r2;
        if (i4 > 0) {
            int q1 = ord.q1(0.06f, ord.u0(ord.A6, krdVar));
            Paint paint = this.y3;
            paint.setColor(q1);
            RectF rectF = an.P;
            f2 = 14.0f;
            f = 1.0f;
            rectF.set(width + an.M(1.0f), (getHeight() - an.M(28.0f)) / 2.0f, f4 - an.M(1.0f), (an.M(28.0f) + getHeight()) / 2.0f);
            canvas2.drawRoundRect(rectF, an.M(14.0f), an.M(14.0f), paint);
            if (this.w3 == null) {
                this.w3 = getContext().getResources().getDrawable(2131232216).mutate();
            }
            int u0 = ord.u0(ord.V8, krdVar);
            if (this.x3 != u0) {
                Drawable drawable = this.w3;
                this.x3 = u0;
                drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
            this.w3.setBounds((int) (an.M(-17.0f) + f4), (int) (rectF.top + an.M(10.0f)), (int) (f4 + an.M(-7.0f)), (int) (rectF.top + an.M(20.0f)));
            this.w3.draw(canvas2);
        } else {
            f = 1.0f;
            f2 = 14.0f;
        }
        super.dispatchDraw(canvas);
        m5e m5eVar = this.z3;
        long j = m5eVar.O;
        int i5 = (j > m5eVar.i0 ? 1 : (j == m5eVar.i0 ? 0 : -1));
        go goVar = this.v3;
        if (i5 != 0) {
            m5eVar.P = j;
            goVar.f(true, 0.0f);
        }
        m5eVar.O = m5eVar.i0;
        h5e h5eVar2 = null;
        h5e h5eVar3 = null;
        int i6 = 0;
        while (i6 < getChildCount()) {
            View childAt2 = getChildAt(i6);
            if (childAt2 instanceof h5e) {
                h5e h5eVar4 = (h5e) childAt2;
                if (!h5eVar4.y) {
                    i = i2;
                    if (h5eVar4.getTopicId() == m5eVar.i0) {
                        h5eVar2 = h5eVar4;
                    }
                    z2 = z;
                    if (h5eVar4.getTopicId() == m5eVar.P) {
                        h5eVar3 = h5eVar4;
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
        if (h5eVar2 != null) {
            float x = h5eVar2.getX() + an.M(f);
            float y = h5eVar2.getY() + an.M(4.0f);
            float x2 = (h5eVar2.getX() + h5eVar2.getWidth()) - an.M(f);
            float y2 = (h5eVar2.getY() + getHeight()) - an.M(4.0f);
            RectF rectF2 = this.t3;
            rectF2.set(x, y, x2, y2);
            if (h5eVar3 != null) {
                RectF rectF3 = an.P;
                rectF3.set(h5eVar3.getX() + an.M(f), h5eVar3.getY() + an.M(4.0f), (h5eVar3.getX() + h5eVar3.getWidth()) - an.M(f), (h5eVar3.getY() + getHeight()) - an.M(4.0f));
                an.Z1(goVar.f(false, f), rectF3, rectF2, rectF2);
            }
            int p = gr2.p(ord.u0(ord.xi, krdVar), 31);
            Paint paint2 = this.u3;
            paint2.setColor(p);
            canvas2.drawRoundRect(rectF2, an.M(f2), an.M(f2), paint2);
        }
        if (z3) {
            canvas2.save();
            t63 t63Var = this.q3;
            if (i7 > 0) {
                RectF rectF4 = an.P;
                f3 = 0.0f;
                rectF4.set(0.0f, 0.0f, an.M(12.0f), getHeight());
                t63Var.l(canvas2, rectF4, 0, e);
            } else {
                f3 = 0.0f;
            }
            if (e2 > f3) {
                RectF rectF5 = an.P;
                rectF5.set(getWidth() - an.M(12.0f), f3, getWidth(), getHeight());
                t63Var.l(canvas2, rectF5, 2, e2);
            }
            canvas2.restore();
            canvas2.restore();
        }
    }
}
