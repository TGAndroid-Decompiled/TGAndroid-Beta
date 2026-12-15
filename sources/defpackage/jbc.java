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
public final class jbc extends akc {
    public final lp3 o3;
    public final gn p3;
    public final gn q3;
    public final RectF r3;
    public final Paint s3;
    public final gn t3;
    public Drawable u3;
    public int v3;
    public final Paint w3;
    public final vbc x3;

    public jbc(vbc vbcVar, Activity activity, int i, ibc ibcVar, cbc cbcVar, cbc cbcVar2, cyb cybVar) {
        super(activity, i, 0, false, ibcVar, cbcVar, cbcVar2, cybVar);
        this.x3 = vbcVar;
        this.o3 = new lp3((byte) 8);
        f73 f73Var = f73.h;
        this.p3 = new gn(320L, this, f73Var);
        this.q3 = new gn(320L, this, f73Var);
        this.r3 = new RectF();
        this.s3 = new Paint(1);
        this.t3 = new gn(420L, this, f73Var);
        this.w3 = new Paint(1);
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
            if (childAt instanceof qbc) {
                qbc qbcVar = (qbc) childAt;
                if (qbcVar.s) {
                    if (width > qbcVar.getX()) {
                        width = qbcVar.getX();
                        RecyclerView.T(qbcVar);
                    }
                    if (f4 < qbcVar.getX() + qbcVar.getWidth()) {
                        f4 = qbcVar.getX() + qbcVar.getWidth();
                        RecyclerView.T(qbcVar);
                    }
                }
            }
        }
        int i4 = (f4 > width ? 1 : (f4 == width ? 0 : -1));
        cyb cybVar = this.o2;
        if (i4 > 0) {
            int p1 = gyb.p1(0.06f, gyb.u0(gyb.A6, cybVar));
            Paint paint = this.w3;
            paint.setColor(p1);
            RectF rectF = bm.P;
            f2 = 14.0f;
            f = 1.0f;
            rectF.set(width + bm.M(1.0f), (getHeight() - bm.M(28.0f)) / 2.0f, f4 - bm.M(1.0f), (bm.M(28.0f) + getHeight()) / 2.0f);
            canvas2.drawRoundRect(rectF, bm.M(14.0f), bm.M(14.0f), paint);
            if (this.u3 == null) {
                this.u3 = getContext().getResources().getDrawable(2131232211).mutate();
            }
            int u0 = gyb.u0(gyb.V8, cybVar);
            if (this.v3 != u0) {
                Drawable drawable = this.u3;
                this.v3 = u0;
                drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
            this.u3.setBounds((int) (bm.M(-17.0f) + f4), (int) (rectF.top + bm.M(10.0f)), (int) (f4 + bm.M(-7.0f)), (int) (rectF.top + bm.M(20.0f)));
            this.u3.draw(canvas2);
        } else {
            f = 1.0f;
            f2 = 14.0f;
        }
        super.dispatchDraw(canvas);
        vbc vbcVar = this.x3;
        long j = vbcVar.L;
        int i5 = (j > vbcVar.f0 ? 1 : (j == vbcVar.f0 ? 0 : -1));
        gn gnVar = this.t3;
        if (i5 != 0) {
            vbcVar.M = j;
            gnVar.e(true, 0.0f);
        }
        vbcVar.L = vbcVar.f0;
        qbc qbcVar2 = null;
        qbc qbcVar3 = null;
        int i6 = 0;
        while (i6 < getChildCount()) {
            View childAt2 = getChildAt(i6);
            if (childAt2 instanceof qbc) {
                qbc qbcVar4 = (qbc) childAt2;
                if (!qbcVar4.y) {
                    i = i2;
                    if (qbcVar4.getTopicId() == vbcVar.f0) {
                        qbcVar2 = qbcVar4;
                    }
                    z2 = z;
                    if (qbcVar4.getTopicId() == vbcVar.M) {
                        qbcVar3 = qbcVar4;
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
        if (qbcVar2 != null) {
            float x = qbcVar2.getX() + bm.M(f);
            float y = qbcVar2.getY() + bm.M(4.0f);
            float x2 = (qbcVar2.getX() + qbcVar2.getWidth()) - bm.M(f);
            float y2 = (qbcVar2.getY() + getHeight()) - bm.M(4.0f);
            RectF rectF2 = this.r3;
            rectF2.set(x, y, x2, y2);
            if (qbcVar3 != null) {
                RectF rectF3 = bm.P;
                rectF3.set(qbcVar3.getX() + bm.M(f), qbcVar3.getY() + bm.M(4.0f), (qbcVar3.getX() + qbcVar3.getWidth()) - bm.M(f), (qbcVar3.getY() + getHeight()) - bm.M(4.0f));
                bm.Y1(gnVar.e(false, f), rectF3, rectF2, rectF2);
            }
            int o = hp2.o(gyb.u0(gyb.xi, cybVar), 31);
            Paint paint2 = this.s3;
            paint2.setColor(o);
            canvas2.drawRoundRect(rectF2, bm.M(f2), bm.M(f2), paint2);
        }
        if (z3) {
            canvas2.save();
            lp3 lp3Var = this.o3;
            if (i7 > 0) {
                RectF rectF4 = bm.P;
                f3 = 0.0f;
                rectF4.set(0.0f, 0.0f, bm.M(12.0f), getHeight());
                lp3Var.q(canvas2, rectF4, 0, d);
            } else {
                f3 = 0.0f;
            }
            if (d2 > f3) {
                RectF rectF5 = bm.P;
                rectF5.set(getWidth() - bm.M(12.0f), f3, getWidth(), getHeight());
                lp3Var.q(canvas2, rectF5, 2, d2);
            }
            canvas2.restore();
            canvas2.restore();
        }
    }
}
