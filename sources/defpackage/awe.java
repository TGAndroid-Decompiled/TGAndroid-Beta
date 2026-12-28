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
public final class awe extends t4f {
    public final bl2 q3;
    public final sn r3;
    public final sn s3;
    public final RectF t3;
    public final Paint u3;
    public final sn v3;
    public Drawable w3;
    public int x3;
    public final Paint y3;
    public final nwe z3;

    public awe(nwe nweVar, Activity activity, int i, zve zveVar, tve tveVar, tve tveVar2, wie wieVar) {
        super(activity, i, 0, false, zveVar, tveVar, tveVar2, wieVar);
        this.z3 = nweVar;
        this.q3 = new bl2((byte) 17);
        h63 h63Var = h63.h;
        this.r3 = new sn(320L, this, h63Var);
        this.s3 = new sn(320L, this, h63Var);
        this.t3 = new RectF();
        this.u3 = new Paint(1);
        this.v3 = new sn(420L, this, h63Var);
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
            if (childAt instanceof iwe) {
                iwe iweVar = (iwe) childAt;
                if (iweVar.s) {
                    if (width > iweVar.getX()) {
                        width = iweVar.getX();
                        RecyclerView.U(iweVar);
                    }
                    if (f4 < iweVar.getX() + iweVar.getWidth()) {
                        f4 = iweVar.getX() + iweVar.getWidth();
                        RecyclerView.U(iweVar);
                    }
                }
            }
        }
        int i4 = (f4 > width ? 1 : (f4 == width ? 0 : -1));
        wie wieVar = this.r2;
        if (i4 > 0) {
            int q1 = aje.q1(0.06f, aje.u0(aje.A6, wieVar));
            Paint paint = this.y3;
            paint.setColor(q1);
            RectF rectF = nm.P;
            f2 = 14.0f;
            f = 1.0f;
            rectF.set(width + nm.M(1.0f), (getHeight() - nm.M(28.0f)) / 2.0f, f4 - nm.M(1.0f), (nm.M(28.0f) + getHeight()) / 2.0f);
            canvas2.drawRoundRect(rectF, nm.M(14.0f), nm.M(14.0f), paint);
            if (this.w3 == null) {
                this.w3 = getContext().getResources().getDrawable(2131232216).mutate();
            }
            int u0 = aje.u0(aje.V8, wieVar);
            if (this.x3 != u0) {
                Drawable drawable = this.w3;
                this.x3 = u0;
                drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
            this.w3.setBounds((int) (nm.M(-17.0f) + f4), (int) (rectF.top + nm.M(10.0f)), (int) (f4 + nm.M(-7.0f)), (int) (rectF.top + nm.M(20.0f)));
            this.w3.draw(canvas2);
        } else {
            f = 1.0f;
            f2 = 14.0f;
        }
        super.dispatchDraw(canvas);
        nwe nweVar = this.z3;
        long j = nweVar.O;
        int i5 = (j > nweVar.i0 ? 1 : (j == nweVar.i0 ? 0 : -1));
        sn snVar = this.v3;
        if (i5 != 0) {
            nweVar.P = j;
            snVar.f(true, 0.0f);
        }
        nweVar.O = nweVar.i0;
        iwe iweVar2 = null;
        iwe iweVar3 = null;
        int i6 = 0;
        while (i6 < getChildCount()) {
            View childAt2 = getChildAt(i6);
            if (childAt2 instanceof iwe) {
                iwe iweVar4 = (iwe) childAt2;
                if (!iweVar4.y) {
                    i = i2;
                    if (iweVar4.getTopicId() == nweVar.i0) {
                        iweVar2 = iweVar4;
                    }
                    z2 = z;
                    if (iweVar4.getTopicId() == nweVar.P) {
                        iweVar3 = iweVar4;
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
        if (iweVar2 != null) {
            float x = iweVar2.getX() + nm.M(f);
            float y = iweVar2.getY() + nm.M(4.0f);
            float x2 = (iweVar2.getX() + iweVar2.getWidth()) - nm.M(f);
            float y2 = (iweVar2.getY() + getHeight()) - nm.M(4.0f);
            RectF rectF2 = this.t3;
            rectF2.set(x, y, x2, y2);
            if (iweVar3 != null) {
                RectF rectF3 = nm.P;
                rectF3.set(iweVar3.getX() + nm.M(f), iweVar3.getY() + nm.M(4.0f), (iweVar3.getX() + iweVar3.getWidth()) - nm.M(f), (iweVar3.getY() + getHeight()) - nm.M(4.0f));
                nm.Z1(snVar.f(false, f), rectF3, rectF2, rectF2);
            }
            int p = ro2.p(aje.u0(aje.xi, wieVar), 31);
            Paint paint2 = this.u3;
            paint2.setColor(p);
            canvas2.drawRoundRect(rectF2, nm.M(f2), nm.M(f2), paint2);
        }
        if (z3) {
            canvas2.save();
            bl2 bl2Var = this.q3;
            if (i7 > 0) {
                RectF rectF4 = nm.P;
                f3 = 0.0f;
                rectF4.set(0.0f, 0.0f, nm.M(12.0f), getHeight());
                bl2Var.l(canvas2, rectF4, 0, e);
            } else {
                f3 = 0.0f;
            }
            if (e2 > f3) {
                RectF rectF5 = nm.P;
                rectF5.set(getWidth() - nm.M(12.0f), f3, getWidth(), getHeight());
                bl2Var.l(canvas2, rectF5, 2, e2);
            }
            canvas2.restore();
            canvas2.restore();
        }
    }
}
