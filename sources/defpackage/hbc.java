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
public final class hbc extends yjc {
    public final lp3 o3;
    public final gn p3;
    public final gn q3;
    public final RectF r3;
    public final Paint s3;
    public final gn t3;
    public Drawable u3;
    public int v3;
    public final Paint w3;
    public final tbc x3;

    public hbc(tbc tbcVar, Activity activity, int i, gbc gbcVar, abc abcVar, abc abcVar2, ayb aybVar) {
        super(activity, i, 0, false, gbcVar, abcVar, abcVar2, aybVar);
        this.x3 = tbcVar;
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
            if (childAt instanceof obc) {
                obc obcVar = (obc) childAt;
                if (obcVar.s) {
                    if (width > obcVar.getX()) {
                        width = obcVar.getX();
                        RecyclerView.T(obcVar);
                    }
                    if (f4 < obcVar.getX() + obcVar.getWidth()) {
                        f4 = obcVar.getX() + obcVar.getWidth();
                        RecyclerView.T(obcVar);
                    }
                }
            }
        }
        int i4 = (f4 > width ? 1 : (f4 == width ? 0 : -1));
        ayb aybVar = this.o2;
        if (i4 > 0) {
            int p1 = eyb.p1(0.06f, eyb.u0(eyb.A6, aybVar));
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
            int u0 = eyb.u0(eyb.V8, aybVar);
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
        tbc tbcVar = this.x3;
        long j = tbcVar.L;
        int i5 = (j > tbcVar.f0 ? 1 : (j == tbcVar.f0 ? 0 : -1));
        gn gnVar = this.t3;
        if (i5 != 0) {
            tbcVar.M = j;
            gnVar.e(true, 0.0f);
        }
        tbcVar.L = tbcVar.f0;
        obc obcVar2 = null;
        obc obcVar3 = null;
        int i6 = 0;
        while (i6 < getChildCount()) {
            View childAt2 = getChildAt(i6);
            if (childAt2 instanceof obc) {
                obc obcVar4 = (obc) childAt2;
                if (!obcVar4.y) {
                    i = i2;
                    if (obcVar4.getTopicId() == tbcVar.f0) {
                        obcVar2 = obcVar4;
                    }
                    z2 = z;
                    if (obcVar4.getTopicId() == tbcVar.M) {
                        obcVar3 = obcVar4;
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
        if (obcVar2 != null) {
            float x = obcVar2.getX() + bm.M(f);
            float y = obcVar2.getY() + bm.M(4.0f);
            float x2 = (obcVar2.getX() + obcVar2.getWidth()) - bm.M(f);
            float y2 = (obcVar2.getY() + getHeight()) - bm.M(4.0f);
            RectF rectF2 = this.r3;
            rectF2.set(x, y, x2, y2);
            if (obcVar3 != null) {
                RectF rectF3 = bm.P;
                rectF3.set(obcVar3.getX() + bm.M(f), obcVar3.getY() + bm.M(4.0f), (obcVar3.getX() + obcVar3.getWidth()) - bm.M(f), (obcVar3.getY() + getHeight()) - bm.M(4.0f));
                bm.Y1(gnVar.e(false, f), rectF3, rectF2, rectF2);
            }
            int o = hp2.o(eyb.u0(eyb.xi, aybVar), 31);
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
