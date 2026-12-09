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
public final class l9c extends gic {
    public final xo3 o3;
    public final gn p3;
    public final gn q3;
    public final RectF r3;
    public final Paint s3;
    public final gn t3;
    public Drawable u3;
    public int v3;
    public final Paint w3;
    public final x9c x3;

    public l9c(x9c x9cVar, Activity activity, int i, k9c k9cVar, f9c f9cVar, f9c f9cVar2, iwb iwbVar) {
        super(activity, i, 0, false, k9cVar, f9cVar, f9cVar2, iwbVar);
        this.x3 = x9cVar;
        this.o3 = new xo3((byte) 8);
        t63 t63Var = t63.h;
        this.p3 = new gn(320L, this, t63Var);
        this.q3 = new gn(320L, this, t63Var);
        this.r3 = new RectF();
        this.s3 = new Paint(1);
        this.t3 = new gn(420L, this, t63Var);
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
            if (childAt instanceof s9c) {
                s9c s9cVar = (s9c) childAt;
                if (s9cVar.s) {
                    if (width > s9cVar.getX()) {
                        width = s9cVar.getX();
                        RecyclerView.S(s9cVar);
                    }
                    if (f4 < s9cVar.getX() + s9cVar.getWidth()) {
                        f4 = s9cVar.getX() + s9cVar.getWidth();
                        RecyclerView.S(s9cVar);
                    }
                }
            }
        }
        int i4 = (f4 > width ? 1 : (f4 == width ? 0 : -1));
        iwb iwbVar = this.o2;
        if (i4 > 0) {
            int r1 = nwb.r1(0.06f, nwb.w0(nwb.G6, iwbVar));
            Paint paint = this.w3;
            paint.setColor(r1);
            RectF rectF = bm.P;
            f2 = 14.0f;
            f = 1.0f;
            rectF.set(width + bm.M(1.0f), (getHeight() - bm.M(28.0f)) / 2.0f, f4 - bm.M(1.0f), (bm.M(28.0f) + getHeight()) / 2.0f);
            canvas2.drawRoundRect(rectF, bm.M(14.0f), bm.M(14.0f), paint);
            if (this.u3 == null) {
                this.u3 = getContext().getResources().getDrawable(2131232211).mutate();
            }
            int w0 = nwb.w0(nwb.b9, iwbVar);
            if (this.v3 != w0) {
                Drawable drawable = this.u3;
                this.v3 = w0;
                drawable.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
            }
            this.u3.setBounds((int) (bm.M(-17.0f) + f4), (int) (rectF.top + bm.M(10.0f)), (int) (f4 + bm.M(-7.0f)), (int) (rectF.top + bm.M(20.0f)));
            this.u3.draw(canvas2);
        } else {
            f = 1.0f;
            f2 = 14.0f;
        }
        super.dispatchDraw(canvas);
        x9c x9cVar = this.x3;
        long j = x9cVar.L;
        int i5 = (j > x9cVar.f0 ? 1 : (j == x9cVar.f0 ? 0 : -1));
        gn gnVar = this.t3;
        if (i5 != 0) {
            x9cVar.M = j;
            gnVar.e(true, 0.0f);
        }
        x9cVar.L = x9cVar.f0;
        s9c s9cVar2 = null;
        s9c s9cVar3 = null;
        int i6 = 0;
        while (i6 < getChildCount()) {
            View childAt2 = getChildAt(i6);
            if (childAt2 instanceof s9c) {
                s9c s9cVar4 = (s9c) childAt2;
                if (!s9cVar4.y) {
                    i = i2;
                    if (s9cVar4.getTopicId() == x9cVar.f0) {
                        s9cVar2 = s9cVar4;
                    }
                    z2 = z;
                    if (s9cVar4.getTopicId() == x9cVar.M) {
                        s9cVar3 = s9cVar4;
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
        if (s9cVar2 != null) {
            float x = s9cVar2.getX() + bm.M(f);
            float y = s9cVar2.getY() + bm.M(4.0f);
            float x2 = (s9cVar2.getX() + s9cVar2.getWidth()) - bm.M(f);
            float y2 = (s9cVar2.getY() + getHeight()) - bm.M(4.0f);
            RectF rectF2 = this.r3;
            rectF2.set(x, y, x2, y2);
            if (s9cVar3 != null) {
                RectF rectF3 = bm.P;
                rectF3.set(s9cVar3.getX() + bm.M(f), s9cVar3.getY() + bm.M(4.0f), (s9cVar3.getX() + s9cVar3.getWidth()) - bm.M(f), (s9cVar3.getY() + getHeight()) - bm.M(4.0f));
                bm.Y1(gnVar.e(false, f), rectF3, rectF2, rectF2);
            }
            int o = vo2.o(nwb.w0(nwb.Di, iwbVar), 31);
            Paint paint2 = this.s3;
            paint2.setColor(o);
            canvas2.drawRoundRect(rectF2, bm.M(f2), bm.M(f2), paint2);
        }
        if (z3) {
            canvas2.save();
            xo3 xo3Var = this.o3;
            if (i7 > 0) {
                RectF rectF4 = bm.P;
                f3 = 0.0f;
                rectF4.set(0.0f, 0.0f, bm.M(12.0f), getHeight());
                xo3Var.r(canvas2, rectF4, 0, d);
            } else {
                f3 = 0.0f;
            }
            if (d2 > f3) {
                RectF rectF5 = bm.P;
                rectF5.set(getWidth() - bm.M(12.0f), f3, getWidth(), getHeight());
                xo3Var.r(canvas2, rectF5, 2, d2);
            }
            canvas2.restore();
            canvas2.restore();
        }
    }
}
