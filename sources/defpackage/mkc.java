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
public final class mkc extends ptc {
    public final z63 q3;
    public final io r3;
    public final io s3;
    public final RectF t3;
    public final Paint u3;
    public final io v3;
    public Drawable w3;
    public int x3;
    public final Paint y3;
    public final ykc z3;

    public mkc(ykc ykcVar, Activity activity, int i, lkc lkcVar, fkc fkcVar, fkc fkcVar2, z6c z6cVar) {
        super(activity, i, 0, false, lkcVar, fkcVar, fkcVar2, z6cVar);
        this.z3 = ykcVar;
        this.q3 = new z63((byte) 13);
        k93 k93Var = k93.h;
        this.r3 = new io(320L, this, k93Var);
        this.s3 = new io(320L, this, k93Var);
        this.t3 = new RectF();
        this.u3 = new Paint(1);
        this.v3 = new io(420L, this, k93Var);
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
            if (childAt instanceof tkc) {
                tkc tkcVar = (tkc) childAt;
                if (tkcVar.s) {
                    if (width > tkcVar.getX()) {
                        width = tkcVar.getX();
                        RecyclerView.U(tkcVar);
                    }
                    if (f4 < tkcVar.getX() + tkcVar.getWidth()) {
                        f4 = tkcVar.getX() + tkcVar.getWidth();
                        RecyclerView.U(tkcVar);
                    }
                }
            }
        }
        int i4 = (f4 > width ? 1 : (f4 == width ? 0 : -1));
        z6c z6cVar = this.r2;
        if (i4 > 0) {
            int q1 = d7c.q1(0.06f, d7c.u0(d7c.A6, z6cVar));
            Paint paint = this.y3;
            paint.setColor(q1);
            RectF rectF = cn.P;
            f2 = 14.0f;
            f = 1.0f;
            rectF.set(width + cn.M(1.0f), (getHeight() - cn.M(28.0f)) / 2.0f, f4 - cn.M(1.0f), (cn.M(28.0f) + getHeight()) / 2.0f);
            canvas2.drawRoundRect(rectF, cn.M(14.0f), cn.M(14.0f), paint);
            if (this.w3 == null) {
                this.w3 = getContext().getResources().getDrawable(2131232216).mutate();
            }
            int u0 = d7c.u0(d7c.V8, z6cVar);
            if (this.x3 != u0) {
                Drawable drawable = this.w3;
                this.x3 = u0;
                drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
            this.w3.setBounds((int) (cn.M(-17.0f) + f4), (int) (rectF.top + cn.M(10.0f)), (int) (f4 + cn.M(-7.0f)), (int) (rectF.top + cn.M(20.0f)));
            this.w3.draw(canvas2);
        } else {
            f = 1.0f;
            f2 = 14.0f;
        }
        super.dispatchDraw(canvas);
        ykc ykcVar = this.z3;
        long j = ykcVar.O;
        int i5 = (j > ykcVar.i0 ? 1 : (j == ykcVar.i0 ? 0 : -1));
        io ioVar = this.v3;
        if (i5 != 0) {
            ykcVar.P = j;
            ioVar.f(true, 0.0f);
        }
        ykcVar.O = ykcVar.i0;
        tkc tkcVar2 = null;
        tkc tkcVar3 = null;
        int i6 = 0;
        while (i6 < getChildCount()) {
            View childAt2 = getChildAt(i6);
            if (childAt2 instanceof tkc) {
                tkc tkcVar4 = (tkc) childAt2;
                if (!tkcVar4.y) {
                    i = i2;
                    if (tkcVar4.getTopicId() == ykcVar.i0) {
                        tkcVar2 = tkcVar4;
                    }
                    z2 = z;
                    if (tkcVar4.getTopicId() == ykcVar.P) {
                        tkcVar3 = tkcVar4;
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
        if (tkcVar2 != null) {
            float x = tkcVar2.getX() + cn.M(f);
            float y = tkcVar2.getY() + cn.M(4.0f);
            float x2 = (tkcVar2.getX() + tkcVar2.getWidth()) - cn.M(f);
            float y2 = (tkcVar2.getY() + getHeight()) - cn.M(4.0f);
            RectF rectF2 = this.t3;
            rectF2.set(x, y, x2, y2);
            if (tkcVar3 != null) {
                RectF rectF3 = cn.P;
                rectF3.set(tkcVar3.getX() + cn.M(f), tkcVar3.getY() + cn.M(4.0f), (tkcVar3.getX() + tkcVar3.getWidth()) - cn.M(f), (tkcVar3.getY() + getHeight()) - cn.M(4.0f));
                cn.Z1(ioVar.f(false, f), rectF3, rectF2, rectF2);
            }
            int p = mr2.p(d7c.u0(d7c.xi, z6cVar), 31);
            Paint paint2 = this.u3;
            paint2.setColor(p);
            canvas2.drawRoundRect(rectF2, cn.M(f2), cn.M(f2), paint2);
        }
        if (z3) {
            canvas2.save();
            z63 z63Var = this.q3;
            if (i7 > 0) {
                RectF rectF4 = cn.P;
                f3 = 0.0f;
                rectF4.set(0.0f, 0.0f, cn.M(12.0f), getHeight());
                z63Var.l(canvas2, rectF4, 0, e);
            } else {
                f3 = 0.0f;
            }
            if (e2 > f3) {
                RectF rectF5 = cn.P;
                rectF5.set(getWidth() - cn.M(12.0f), f3, getWidth(), getHeight());
                z63Var.l(canvas2, rectF5, 2, e2);
            }
            canvas2.restore();
            canvas2.restore();
        }
    }
}
