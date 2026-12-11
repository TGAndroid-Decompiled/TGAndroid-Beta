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
public final class f9c extends whc {
    public final wo3 o3;
    public final fn p3;
    public final fn q3;
    public final RectF r3;
    public final Paint s3;
    public final fn t3;
    public Drawable u3;
    public int v3;
    public final Paint w3;
    public final r9c x3;

    public f9c(r9c r9cVar, Activity activity, int i, e9c e9cVar, y8c y8cVar, y8c y8cVar2, ewb ewbVar) {
        super(activity, i, 0, false, e9cVar, y8cVar, y8cVar2, ewbVar);
        this.x3 = r9cVar;
        this.o3 = new wo3((byte) 8);
        r63 r63Var = r63.h;
        this.p3 = new fn(320L, this, r63Var);
        this.q3 = new fn(320L, this, r63Var);
        this.r3 = new RectF();
        this.s3 = new Paint(1);
        this.t3 = new fn(420L, this, r63Var);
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
            if (childAt instanceof m9c) {
                m9c m9cVar = (m9c) childAt;
                if (m9cVar.s) {
                    if (width > m9cVar.getX()) {
                        width = m9cVar.getX();
                        RecyclerView.S(m9cVar);
                    }
                    if (f4 < m9cVar.getX() + m9cVar.getWidth()) {
                        f4 = m9cVar.getX() + m9cVar.getWidth();
                        RecyclerView.S(m9cVar);
                    }
                }
            }
        }
        int i4 = (f4 > width ? 1 : (f4 == width ? 0 : -1));
        ewb ewbVar = this.o2;
        if (i4 > 0) {
            int r1 = jwb.r1(0.06f, jwb.w0(jwb.G6, ewbVar));
            Paint paint = this.w3;
            paint.setColor(r1);
            RectF rectF = am.P;
            f2 = 14.0f;
            f = 1.0f;
            rectF.set(width + am.M(1.0f), (getHeight() - am.M(28.0f)) / 2.0f, f4 - am.M(1.0f), (am.M(28.0f) + getHeight()) / 2.0f);
            canvas2.drawRoundRect(rectF, am.M(14.0f), am.M(14.0f), paint);
            if (this.u3 == null) {
                this.u3 = getContext().getResources().getDrawable(2131232211).mutate();
            }
            int w0 = jwb.w0(jwb.b9, ewbVar);
            if (this.v3 != w0) {
                Drawable drawable = this.u3;
                this.v3 = w0;
                drawable.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
            }
            this.u3.setBounds((int) (am.M(-17.0f) + f4), (int) (rectF.top + am.M(10.0f)), (int) (f4 + am.M(-7.0f)), (int) (rectF.top + am.M(20.0f)));
            this.u3.draw(canvas2);
        } else {
            f = 1.0f;
            f2 = 14.0f;
        }
        super.dispatchDraw(canvas);
        r9c r9cVar = this.x3;
        long j = r9cVar.L;
        int i5 = (j > r9cVar.f0 ? 1 : (j == r9cVar.f0 ? 0 : -1));
        fn fnVar = this.t3;
        if (i5 != 0) {
            r9cVar.M = j;
            fnVar.e(true, 0.0f);
        }
        r9cVar.L = r9cVar.f0;
        m9c m9cVar2 = null;
        m9c m9cVar3 = null;
        int i6 = 0;
        while (i6 < getChildCount()) {
            View childAt2 = getChildAt(i6);
            if (childAt2 instanceof m9c) {
                m9c m9cVar4 = (m9c) childAt2;
                if (!m9cVar4.y) {
                    i = i2;
                    if (m9cVar4.getTopicId() == r9cVar.f0) {
                        m9cVar2 = m9cVar4;
                    }
                    z2 = z;
                    if (m9cVar4.getTopicId() == r9cVar.M) {
                        m9cVar3 = m9cVar4;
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
        if (m9cVar2 != null) {
            float x = m9cVar2.getX() + am.M(f);
            float y = m9cVar2.getY() + am.M(4.0f);
            float x2 = (m9cVar2.getX() + m9cVar2.getWidth()) - am.M(f);
            float y2 = (m9cVar2.getY() + getHeight()) - am.M(4.0f);
            RectF rectF2 = this.r3;
            rectF2.set(x, y, x2, y2);
            if (m9cVar3 != null) {
                RectF rectF3 = am.P;
                rectF3.set(m9cVar3.getX() + am.M(f), m9cVar3.getY() + am.M(4.0f), (m9cVar3.getX() + m9cVar3.getWidth()) - am.M(f), (m9cVar3.getY() + getHeight()) - am.M(4.0f));
                am.Y1(fnVar.e(false, f), rectF3, rectF2, rectF2);
            }
            int o = vo2.o(jwb.w0(jwb.Di, ewbVar), 31);
            Paint paint2 = this.s3;
            paint2.setColor(o);
            canvas2.drawRoundRect(rectF2, am.M(f2), am.M(f2), paint2);
        }
        if (z3) {
            canvas2.save();
            wo3 wo3Var = this.o3;
            if (i7 > 0) {
                RectF rectF4 = am.P;
                f3 = 0.0f;
                rectF4.set(0.0f, 0.0f, am.M(12.0f), getHeight());
                wo3Var.r(canvas2, rectF4, 0, d);
            } else {
                f3 = 0.0f;
            }
            if (d2 > f3) {
                RectF rectF5 = am.P;
                rectF5.set(getWidth() - am.M(12.0f), f3, getWidth(), getHeight());
                wo3Var.r(canvas2, rectF5, 2, d2);
            }
            canvas2.restore();
            canvas2.restore();
        }
    }
}
