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
public final class a4c extends scc {
    public final wn3 n3;
    public final mn o3;
    public final mn p3;
    public final RectF q3;
    public final Paint r3;
    public final mn s3;
    public Drawable t3;
    public int u3;
    public final Paint v3;
    public final m4c w3;

    public a4c(m4c m4cVar, Activity activity, int i, z3c z3cVar, u3c u3cVar, u3c u3cVar2, wqb wqbVar) {
        super(activity, i, 0, false, z3cVar, u3cVar, u3cVar2, wqbVar);
        this.w3 = m4cVar;
        this.n3 = new wn3((byte) 8);
        r53 r53Var = r53.h;
        this.o3 = new mn(320L, this, r53Var);
        this.p3 = new mn(320L, this, r53Var);
        this.q3 = new RectF();
        this.r3 = new Paint(1);
        this.s3 = new mn(420L, this, r53Var);
        this.v3 = new Paint(1);
    }

    @Override
    public final Integer Y0(int i) {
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
            if (childAt instanceof h4c) {
                h4c h4cVar = (h4c) childAt;
                if (h4cVar.s) {
                    if (width > h4cVar.getX()) {
                        width = h4cVar.getX();
                        RecyclerView.S(h4cVar);
                    }
                    if (f4 < h4cVar.getX() + h4cVar.getWidth()) {
                        f4 = h4cVar.getX() + h4cVar.getWidth();
                        RecyclerView.S(h4cVar);
                    }
                }
            }
        }
        int i4 = (f4 > width ? 1 : (f4 == width ? 0 : -1));
        wqb wqbVar = this.o2;
        if (i4 > 0) {
            int p1 = brb.p1(0.06f, brb.v0(brb.G6, wqbVar));
            Paint paint = this.v3;
            paint.setColor(p1);
            RectF rectF = hm.P;
            f2 = 14.0f;
            f = 1.0f;
            rectF.set(width + hm.L(1.0f), (getHeight() - hm.L(28.0f)) / 2.0f, f4 - hm.L(1.0f), (hm.L(28.0f) + getHeight()) / 2.0f);
            canvas2.drawRoundRect(rectF, hm.L(14.0f), hm.L(14.0f), paint);
            if (this.t3 == null) {
                this.t3 = getContext().getResources().getDrawable(2131232207).mutate();
            }
            int v0 = brb.v0(brb.b9, wqbVar);
            if (this.u3 != v0) {
                Drawable drawable = this.t3;
                this.u3 = v0;
                drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            this.t3.setBounds((int) (hm.L(-17.0f) + f4), (int) (rectF.top + hm.L(10.0f)), (int) (f4 + hm.L(-7.0f)), (int) (rectF.top + hm.L(20.0f)));
            this.t3.draw(canvas2);
        } else {
            f = 1.0f;
            f2 = 14.0f;
        }
        super.dispatchDraw(canvas);
        m4c m4cVar = this.w3;
        long j = m4cVar.L;
        int i5 = (j > m4cVar.f0 ? 1 : (j == m4cVar.f0 ? 0 : -1));
        mn mnVar = this.s3;
        if (i5 != 0) {
            m4cVar.M = j;
            mnVar.e(true, 0.0f);
        }
        m4cVar.L = m4cVar.f0;
        h4c h4cVar2 = null;
        h4c h4cVar3 = null;
        int i6 = 0;
        while (i6 < getChildCount()) {
            View childAt2 = getChildAt(i6);
            if (childAt2 instanceof h4c) {
                h4c h4cVar4 = (h4c) childAt2;
                if (!h4cVar4.y) {
                    i = i2;
                    if (h4cVar4.getTopicId() == m4cVar.f0) {
                        h4cVar2 = h4cVar4;
                    }
                    z2 = z;
                    if (h4cVar4.getTopicId() == m4cVar.M) {
                        h4cVar3 = h4cVar4;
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
        if (h4cVar2 != null) {
            float x = h4cVar2.getX() + hm.L(f);
            float y = h4cVar2.getY() + hm.L(4.0f);
            float x2 = (h4cVar2.getX() + h4cVar2.getWidth()) - hm.L(f);
            float y2 = (h4cVar2.getY() + getHeight()) - hm.L(4.0f);
            RectF rectF2 = this.q3;
            rectF2.set(x, y, x2, y2);
            if (h4cVar3 != null) {
                RectF rectF3 = hm.P;
                rectF3.set(h4cVar3.getX() + hm.L(f), h4cVar3.getY() + hm.L(4.0f), (h4cVar3.getX() + h4cVar3.getWidth()) - hm.L(f), (h4cVar3.getY() + getHeight()) - hm.L(4.0f));
                hm.X1(rectF3, rectF2, mnVar.e(false, f), rectF2);
            }
            int p = co2.p(brb.v0(brb.Fi, wqbVar), 31);
            Paint paint2 = this.r3;
            paint2.setColor(p);
            canvas2.drawRoundRect(rectF2, hm.L(f2), hm.L(f2), paint2);
        }
        if (z3) {
            canvas2.save();
            wn3 wn3Var = this.n3;
            if (i7 > 0) {
                RectF rectF4 = hm.P;
                f3 = 0.0f;
                rectF4.set(0.0f, 0.0f, hm.L(12.0f), getHeight());
                wn3Var.r(canvas2, rectF4, 0, d);
            } else {
                f3 = 0.0f;
            }
            if (d2 > f3) {
                RectF rectF5 = hm.P;
                rectF5.set(getWidth() - hm.L(12.0f), f3, getWidth(), getHeight());
                wn3Var.r(canvas2, rectF5, 2, d2);
            }
            canvas2.restore();
            canvas2.restore();
        }
    }
}
