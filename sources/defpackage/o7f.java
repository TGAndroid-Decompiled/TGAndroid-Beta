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
public final class o7f extends pgf {
    public final oh2 q3;
    public final un r3;
    public final un s3;
    public final RectF t3;
    public final Paint u3;
    public final un v3;
    public Drawable w3;
    public int x3;
    public final Paint y3;
    public final z7f z3;

    public o7f(z7f z7fVar, Activity activity, int i, n7f n7fVar, h7f h7fVar, h7f h7fVar2, wue wueVar) {
        super(activity, i, 0, false, n7fVar, h7fVar, h7fVar2, wueVar);
        this.z3 = z7fVar;
        this.q3 = new oh2((byte) 20);
        t43 t43Var = t43.h;
        this.r3 = new un(320L, this, t43Var);
        this.s3 = new un(320L, this, t43Var);
        this.t3 = new RectF();
        this.u3 = new Paint(1);
        this.v3 = new un(420L, this, t43Var);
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
            if (childAt instanceof u7f) {
                u7f u7fVar = (u7f) childAt;
                if (u7fVar.s) {
                    if (width > u7fVar.getX()) {
                        width = u7fVar.getX();
                        RecyclerView.U(u7fVar);
                    }
                    if (f4 < u7fVar.getX() + u7fVar.getWidth()) {
                        f4 = u7fVar.getX() + u7fVar.getWidth();
                        RecyclerView.U(u7fVar);
                    }
                }
            }
        }
        int i4 = (f4 > width ? 1 : (f4 == width ? 0 : -1));
        wue wueVar = this.r2;
        if (i4 > 0) {
            int q1 = ave.q1(0.06f, ave.u0(ave.A6, wueVar));
            Paint paint = this.y3;
            paint.setColor(q1);
            RectF rectF = pm.P;
            f2 = 14.0f;
            f = 1.0f;
            rectF.set(width + pm.M(1.0f), (getHeight() - pm.M(28.0f)) / 2.0f, f4 - pm.M(1.0f), (pm.M(28.0f) + getHeight()) / 2.0f);
            canvas2.drawRoundRect(rectF, pm.M(14.0f), pm.M(14.0f), paint);
            if (this.w3 == null) {
                this.w3 = getContext().getResources().getDrawable(2131232216).mutate();
            }
            int u0 = ave.u0(ave.V8, wueVar);
            if (this.x3 != u0) {
                Drawable drawable = this.w3;
                this.x3 = u0;
                drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
            this.w3.setBounds((int) (pm.M(-17.0f) + f4), (int) (rectF.top + pm.M(10.0f)), (int) (f4 + pm.M(-7.0f)), (int) (rectF.top + pm.M(20.0f)));
            this.w3.draw(canvas2);
        } else {
            f = 1.0f;
            f2 = 14.0f;
        }
        super.dispatchDraw(canvas);
        z7f z7fVar = this.z3;
        long j = z7fVar.O;
        int i5 = (j > z7fVar.i0 ? 1 : (j == z7fVar.i0 ? 0 : -1));
        un unVar = this.v3;
        if (i5 != 0) {
            z7fVar.P = j;
            unVar.f(true, 0.0f);
        }
        z7fVar.O = z7fVar.i0;
        u7f u7fVar2 = null;
        u7f u7fVar3 = null;
        int i6 = 0;
        while (i6 < getChildCount()) {
            View childAt2 = getChildAt(i6);
            if (childAt2 instanceof u7f) {
                u7f u7fVar4 = (u7f) childAt2;
                if (!u7fVar4.y) {
                    i = i2;
                    if (u7fVar4.getTopicId() == z7fVar.i0) {
                        u7fVar2 = u7fVar4;
                    }
                    z2 = z;
                    if (u7fVar4.getTopicId() == z7fVar.P) {
                        u7fVar3 = u7fVar4;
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
        if (u7fVar2 != null) {
            float x = u7fVar2.getX() + pm.M(f);
            float y = u7fVar2.getY() + pm.M(4.0f);
            float x2 = (u7fVar2.getX() + u7fVar2.getWidth()) - pm.M(f);
            float y2 = (u7fVar2.getY() + getHeight()) - pm.M(4.0f);
            RectF rectF2 = this.t3;
            rectF2.set(x, y, x2, y2);
            if (u7fVar3 != null) {
                RectF rectF3 = pm.P;
                rectF3.set(u7fVar3.getX() + pm.M(f), u7fVar3.getY() + pm.M(4.0f), (u7fVar3.getX() + u7fVar3.getWidth()) - pm.M(f), (u7fVar3.getY() + getHeight()) - pm.M(4.0f));
                pm.Z1(unVar.f(false, f), rectF3, rectF2, rectF2);
            }
            int p = en2.p(ave.u0(ave.xi, wueVar), 31);
            Paint paint2 = this.u3;
            paint2.setColor(p);
            canvas2.drawRoundRect(rectF2, pm.M(f2), pm.M(f2), paint2);
        }
        if (z3) {
            canvas2.save();
            oh2 oh2Var = this.q3;
            if (i7 > 0) {
                RectF rectF4 = pm.P;
                f3 = 0.0f;
                rectF4.set(0.0f, 0.0f, pm.M(12.0f), getHeight());
                oh2Var.l(canvas2, rectF4, 0, e);
            } else {
                f3 = 0.0f;
            }
            if (e2 > f3) {
                RectF rectF5 = pm.P;
                rectF5.set(getWidth() - pm.M(12.0f), f3, getWidth(), getHeight());
                oh2Var.l(canvas2, rectF5, 2, e2);
            }
            canvas2.restore();
            canvas2.restore();
        }
    }
}
