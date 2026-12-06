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
public final class r8c extends mhc {
    public final uo3 o3;
    public final zm p3;
    public final zm q3;
    public final RectF r3;
    public final Paint s3;
    public final zm t3;
    public Drawable u3;
    public int v3;
    public final Paint w3;
    public final d9c x3;

    public r8c(d9c d9cVar, Activity activity, int i, q8c q8cVar, l8c l8cVar, l8c l8cVar2, nvb nvbVar) {
        super(activity, i, 0, false, q8cVar, l8cVar, l8cVar2, nvbVar);
        this.x3 = d9cVar;
        this.o3 = new uo3((byte) 8);
        n63 n63Var = n63.h;
        this.p3 = new zm(320L, this, n63Var);
        this.q3 = new zm(320L, this, n63Var);
        this.r3 = new RectF();
        this.s3 = new Paint(1);
        this.t3 = new zm(420L, this, n63Var);
        this.w3 = new Paint(1);
    }

    @Override
    public final Integer b1(int i) {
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
        float d = this.p3.d(canScrollHorizontally(-1));
        float d2 = this.q3.d(canScrollHorizontally(1));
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
            if (childAt instanceof y8c) {
                y8c y8cVar = (y8c) childAt;
                if (y8cVar.s) {
                    if (width > y8cVar.getX()) {
                        width = y8cVar.getX();
                        RecyclerView.S(y8cVar);
                    }
                    if (f4 < y8cVar.getX() + y8cVar.getWidth()) {
                        f4 = y8cVar.getX() + y8cVar.getWidth();
                        RecyclerView.S(y8cVar);
                    }
                }
            }
        }
        int i4 = (f4 > width ? 1 : (f4 == width ? 0 : -1));
        nvb nvbVar = this.o2;
        if (i4 > 0) {
            int r1 = svb.r1(0.06f, svb.w0(svb.G6, nvbVar));
            Paint paint = this.w3;
            paint.setColor(r1);
            RectF rectF = ul.P;
            f2 = 14.0f;
            f = 1.0f;
            rectF.set(width + ul.M(1.0f), (getHeight() - ul.M(28.0f)) / 2.0f, f4 - ul.M(1.0f), (ul.M(28.0f) + getHeight()) / 2.0f);
            canvas2.drawRoundRect(rectF, ul.M(14.0f), ul.M(14.0f), paint);
            if (this.u3 == null) {
                this.u3 = getContext().getResources().getDrawable(2131232209).mutate();
            }
            int w0 = svb.w0(svb.b9, nvbVar);
            if (this.v3 != w0) {
                Drawable drawable = this.u3;
                this.v3 = w0;
                drawable.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
            }
            this.u3.setBounds((int) (ul.M(-17.0f) + f4), (int) (rectF.top + ul.M(10.0f)), (int) (f4 + ul.M(-7.0f)), (int) (rectF.top + ul.M(20.0f)));
            this.u3.draw(canvas2);
        } else {
            f = 1.0f;
            f2 = 14.0f;
        }
        super.dispatchDraw(canvas);
        d9c d9cVar = this.x3;
        long j = d9cVar.L;
        int i5 = (j > d9cVar.f0 ? 1 : (j == d9cVar.f0 ? 0 : -1));
        zm zmVar = this.t3;
        if (i5 != 0) {
            d9cVar.M = j;
            zmVar.e(true, 0.0f);
        }
        d9cVar.L = d9cVar.f0;
        y8c y8cVar2 = null;
        y8c y8cVar3 = null;
        int i6 = 0;
        while (i6 < getChildCount()) {
            View childAt2 = getChildAt(i6);
            if (childAt2 instanceof y8c) {
                y8c y8cVar4 = (y8c) childAt2;
                if (!y8cVar4.y) {
                    i = i2;
                    if (y8cVar4.getTopicId() == d9cVar.f0) {
                        y8cVar2 = y8cVar4;
                    }
                    z2 = z;
                    if (y8cVar4.getTopicId() == d9cVar.M) {
                        y8cVar3 = y8cVar4;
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
        if (y8cVar2 != null) {
            float x = y8cVar2.getX() + ul.M(f);
            float y = y8cVar2.getY() + ul.M(4.0f);
            float x2 = (y8cVar2.getX() + y8cVar2.getWidth()) - ul.M(f);
            float y2 = (y8cVar2.getY() + getHeight()) - ul.M(4.0f);
            RectF rectF2 = this.r3;
            rectF2.set(x, y, x2, y2);
            if (y8cVar3 != null) {
                RectF rectF3 = ul.P;
                rectF3.set(y8cVar3.getX() + ul.M(f), y8cVar3.getY() + ul.M(4.0f), (y8cVar3.getX() + y8cVar3.getWidth()) - ul.M(f), (y8cVar3.getY() + getHeight()) - ul.M(4.0f));
                ul.X1(zmVar.e(false, f), rectF3, rectF2, rectF2);
            }
            int o = qo2.o(svb.w0(svb.Di, nvbVar), 31);
            Paint paint2 = this.s3;
            paint2.setColor(o);
            canvas2.drawRoundRect(rectF2, ul.M(f2), ul.M(f2), paint2);
        }
        if (z3) {
            canvas2.save();
            uo3 uo3Var = this.o3;
            if (i7 > 0) {
                RectF rectF4 = ul.P;
                f3 = 0.0f;
                rectF4.set(0.0f, 0.0f, ul.M(12.0f), getHeight());
                uo3Var.r(canvas2, rectF4, 0, d);
            } else {
                f3 = 0.0f;
            }
            if (d2 > f3) {
                RectF rectF5 = ul.P;
                rectF5.set(getWidth() - ul.M(12.0f), f3, getWidth(), getHeight());
                uo3Var.r(canvas2, rectF5, 2, d2);
            }
            canvas2.restore();
            canvas2.restore();
        }
    }
}
