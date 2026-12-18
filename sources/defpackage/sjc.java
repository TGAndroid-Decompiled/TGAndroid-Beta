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
public final class sjc extends qsc {
    public final ekc A3;
    public final re3 r3;
    public final hn s3;
    public final hn t3;
    public final RectF u3;
    public final Paint v3;
    public final hn w3;
    public Drawable x3;
    public int y3;
    public final Paint z3;

    public sjc(ekc ekcVar, Activity activity, int i, rjc rjcVar, ljc ljcVar, ljc ljcVar2, f6c f6cVar) {
        super(activity, i, 0, false, rjcVar, ljcVar, ljcVar2, f6cVar);
        this.A3 = ekcVar;
        this.r3 = new re3((byte) 12);
        i83 i83Var = i83.h;
        this.s3 = new hn(320L, this, i83Var);
        this.t3 = new hn(320L, this, i83Var);
        this.u3 = new RectF();
        this.v3 = new Paint(1);
        this.w3 = new hn(420L, this, i83Var);
        this.z3 = new Paint(1);
    }

    @Override
    public final Integer c1(int i) {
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
        float d = this.s3.d(canScrollHorizontally(-1));
        float d2 = this.t3.d(canScrollHorizontally(1));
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
            if (childAt instanceof zjc) {
                zjc zjcVar = (zjc) childAt;
                if (zjcVar.s) {
                    if (width > zjcVar.getX()) {
                        width = zjcVar.getX();
                        RecyclerView.U(zjcVar);
                    }
                    if (f4 < zjcVar.getX() + zjcVar.getWidth()) {
                        f4 = zjcVar.getX() + zjcVar.getWidth();
                        RecyclerView.U(zjcVar);
                    }
                }
            }
        }
        int i4 = (f4 > width ? 1 : (f4 == width ? 0 : -1));
        f6c f6cVar = this.r2;
        if (i4 > 0) {
            int p1 = j6c.p1(0.06f, j6c.u0(j6c.A6, f6cVar));
            Paint paint = this.z3;
            paint.setColor(p1);
            RectF rectF = cm.P;
            f2 = 14.0f;
            f = 1.0f;
            rectF.set(width + cm.M(1.0f), (getHeight() - cm.M(28.0f)) / 2.0f, f4 - cm.M(1.0f), (cm.M(28.0f) + getHeight()) / 2.0f);
            canvas2.drawRoundRect(rectF, cm.M(14.0f), cm.M(14.0f), paint);
            if (this.x3 == null) {
                this.x3 = getContext().getResources().getDrawable(2131232215).mutate();
            }
            int u0 = j6c.u0(j6c.V8, f6cVar);
            if (this.y3 != u0) {
                Drawable drawable = this.x3;
                this.y3 = u0;
                drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
            this.x3.setBounds((int) (cm.M(-17.0f) + f4), (int) (rectF.top + cm.M(10.0f)), (int) (f4 + cm.M(-7.0f)), (int) (rectF.top + cm.M(20.0f)));
            this.x3.draw(canvas2);
        } else {
            f = 1.0f;
            f2 = 14.0f;
        }
        super.dispatchDraw(canvas);
        ekc ekcVar = this.A3;
        long j = ekcVar.O;
        int i5 = (j > ekcVar.i0 ? 1 : (j == ekcVar.i0 ? 0 : -1));
        hn hnVar = this.w3;
        if (i5 != 0) {
            ekcVar.P = j;
            hnVar.e(true, 0.0f);
        }
        ekcVar.O = ekcVar.i0;
        zjc zjcVar2 = null;
        zjc zjcVar3 = null;
        int i6 = 0;
        while (i6 < getChildCount()) {
            View childAt2 = getChildAt(i6);
            if (childAt2 instanceof zjc) {
                zjc zjcVar4 = (zjc) childAt2;
                if (!zjcVar4.y) {
                    i = i2;
                    if (zjcVar4.getTopicId() == ekcVar.i0) {
                        zjcVar2 = zjcVar4;
                    }
                    z2 = z;
                    if (zjcVar4.getTopicId() == ekcVar.P) {
                        zjcVar3 = zjcVar4;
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
        if (zjcVar2 != null) {
            float x = zjcVar2.getX() + cm.M(f);
            float y = zjcVar2.getY() + cm.M(4.0f);
            float x2 = (zjcVar2.getX() + zjcVar2.getWidth()) - cm.M(f);
            float y2 = (zjcVar2.getY() + getHeight()) - cm.M(4.0f);
            RectF rectF2 = this.u3;
            rectF2.set(x, y, x2, y2);
            if (zjcVar3 != null) {
                RectF rectF3 = cm.P;
                rectF3.set(zjcVar3.getX() + cm.M(f), zjcVar3.getY() + cm.M(4.0f), (zjcVar3.getX() + zjcVar3.getWidth()) - cm.M(f), (zjcVar3.getY() + getHeight()) - cm.M(4.0f));
                cm.Y1(hnVar.e(false, f), rectF3, rectF2, rectF2);
            }
            int o = lq2.o(j6c.u0(j6c.xi, f6cVar), 31);
            Paint paint2 = this.v3;
            paint2.setColor(o);
            canvas2.drawRoundRect(rectF2, cm.M(f2), cm.M(f2), paint2);
        }
        if (z3) {
            canvas2.save();
            re3 re3Var = this.r3;
            if (i7 > 0) {
                RectF rectF4 = cm.P;
                f3 = 0.0f;
                rectF4.set(0.0f, 0.0f, cm.M(12.0f), getHeight());
                re3Var.n(canvas2, rectF4, 0, d);
            } else {
                f3 = 0.0f;
            }
            if (d2 > f3) {
                RectF rectF5 = cm.P;
                rectF5.set(getWidth() - cm.M(12.0f), f3, getWidth(), getHeight());
                re3Var.n(canvas2, rectF5, 2, d2);
            }
            canvas2.restore();
            canvas2.restore();
        }
    }
}
