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
public final class l8c extends fhc {
    public final oo3 n3;
    public final um o3;
    public final um p3;
    public final RectF q3;
    public final Paint r3;
    public final um s3;
    public Drawable t3;
    public int u3;
    public final Paint v3;
    public final x8c w3;

    public l8c(x8c x8cVar, Activity activity, int i, k8c k8cVar, f8c f8cVar, f8c f8cVar2, hvb hvbVar) {
        super(activity, i, 0, false, k8cVar, f8cVar, f8cVar2, hvbVar);
        this.w3 = x8cVar;
        this.n3 = new oo3((byte) 8);
        j63 j63Var = j63.h;
        this.o3 = new um(320L, this, j63Var);
        this.p3 = new um(320L, this, j63Var);
        this.q3 = new RectF();
        this.r3 = new Paint(1);
        this.s3 = new um(420L, this, j63Var);
        this.v3 = new Paint(1);
    }

    @Override
    public final Integer a1(int i) {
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
            if (childAt instanceof s8c) {
                s8c s8cVar = (s8c) childAt;
                if (s8cVar.s) {
                    if (width > s8cVar.getX()) {
                        width = s8cVar.getX();
                        RecyclerView.S(s8cVar);
                    }
                    if (f4 < s8cVar.getX() + s8cVar.getWidth()) {
                        f4 = s8cVar.getX() + s8cVar.getWidth();
                        RecyclerView.S(s8cVar);
                    }
                }
            }
        }
        int i4 = (f4 > width ? 1 : (f4 == width ? 0 : -1));
        hvb hvbVar = this.o2;
        if (i4 > 0) {
            int p1 = lvb.p1(0.06f, lvb.v0(lvb.G6, hvbVar));
            Paint paint = this.v3;
            paint.setColor(p1);
            RectF rectF = pl.P;
            f2 = 14.0f;
            f = 1.0f;
            rectF.set(width + pl.M(1.0f), (getHeight() - pl.M(28.0f)) / 2.0f, f4 - pl.M(1.0f), (pl.M(28.0f) + getHeight()) / 2.0f);
            canvas2.drawRoundRect(rectF, pl.M(14.0f), pl.M(14.0f), paint);
            if (this.t3 == null) {
                this.t3 = getContext().getResources().getDrawable(2131232209).mutate();
            }
            int v0 = lvb.v0(lvb.b9, hvbVar);
            if (this.u3 != v0) {
                Drawable drawable = this.t3;
                this.u3 = v0;
                drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            this.t3.setBounds((int) (pl.M(-17.0f) + f4), (int) (rectF.top + pl.M(10.0f)), (int) (f4 + pl.M(-7.0f)), (int) (rectF.top + pl.M(20.0f)));
            this.t3.draw(canvas2);
        } else {
            f = 1.0f;
            f2 = 14.0f;
        }
        super.dispatchDraw(canvas);
        x8c x8cVar = this.w3;
        long j = x8cVar.L;
        int i5 = (j > x8cVar.f0 ? 1 : (j == x8cVar.f0 ? 0 : -1));
        um umVar = this.s3;
        if (i5 != 0) {
            x8cVar.M = j;
            umVar.e(true, 0.0f);
        }
        x8cVar.L = x8cVar.f0;
        s8c s8cVar2 = null;
        s8c s8cVar3 = null;
        int i6 = 0;
        while (i6 < getChildCount()) {
            View childAt2 = getChildAt(i6);
            if (childAt2 instanceof s8c) {
                s8c s8cVar4 = (s8c) childAt2;
                if (!s8cVar4.y) {
                    i = i2;
                    if (s8cVar4.getTopicId() == x8cVar.f0) {
                        s8cVar2 = s8cVar4;
                    }
                    z2 = z;
                    if (s8cVar4.getTopicId() == x8cVar.M) {
                        s8cVar3 = s8cVar4;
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
        if (s8cVar2 != null) {
            float x = s8cVar2.getX() + pl.M(f);
            float y = s8cVar2.getY() + pl.M(4.0f);
            float x2 = (s8cVar2.getX() + s8cVar2.getWidth()) - pl.M(f);
            float y2 = (s8cVar2.getY() + getHeight()) - pl.M(4.0f);
            RectF rectF2 = this.q3;
            rectF2.set(x, y, x2, y2);
            if (s8cVar3 != null) {
                RectF rectF3 = pl.P;
                rectF3.set(s8cVar3.getX() + pl.M(f), s8cVar3.getY() + pl.M(4.0f), (s8cVar3.getX() + s8cVar3.getWidth()) - pl.M(f), (s8cVar3.getY() + getHeight()) - pl.M(4.0f));
                pl.X1(umVar.e(false, f), rectF3, rectF2, rectF2);
            }
            int o = mo2.o(lvb.v0(lvb.Fi, hvbVar), 31);
            Paint paint2 = this.r3;
            paint2.setColor(o);
            canvas2.drawRoundRect(rectF2, pl.M(f2), pl.M(f2), paint2);
        }
        if (z3) {
            canvas2.save();
            oo3 oo3Var = this.n3;
            if (i7 > 0) {
                RectF rectF4 = pl.P;
                f3 = 0.0f;
                rectF4.set(0.0f, 0.0f, pl.M(12.0f), getHeight());
                oo3Var.r(canvas2, rectF4, 0, d);
            } else {
                f3 = 0.0f;
            }
            if (d2 > f3) {
                RectF rectF5 = pl.P;
                rectF5.set(getWidth() - pl.M(12.0f), f3, getWidth(), getHeight());
                oo3Var.r(canvas2, rectF5, 2, d2);
            }
            canvas2.restore();
            canvas2.restore();
        }
    }
}
