package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class ox extends oya implements jz0 {
    public final Paint U;
    public final Paint V;
    public final Paint W;
    public final Paint a0;
    public final gn b0;
    public boolean c0;
    private final Path d0;
    public final RectF e0;
    public final RectF f0;
    private Path g0;
    public boolean h0;
    public final px i0;

    public ox(px pxVar, Context context) {
        super(context, null);
        this.i0 = pxVar;
        this.U = new Paint(1);
        this.V = new Paint(1);
        this.W = new Paint(1);
        this.a0 = new Paint(1);
        new Paint(1);
        this.b0 = new gn(this, 0L, 420L, a73.h);
        this.d0 = new Path();
        this.e0 = new RectF();
        this.f0 = new RectF();
        this.g0 = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        float f;
        boolean z4;
        int i2;
        boolean z5;
        px pxVar = this.i0;
        o oVar = pxVar.L;
        if (this.c0) {
            return;
        }
        float min = Math.min(pxVar.x, 1.0f - pxVar.y);
        Paint paint = this.U;
        paint.setColor(-16777216);
        paint.setAlpha((int) ((1.0f - pxVar.J) * 96.0f * min));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        int y = pxVar.y() - bm.M(20.0f);
        if (y < a.getCurrentActionBarHeight() + bm.m && min > 0.95f) {
            z = true;
        } else {
            z = false;
        }
        if (pxVar.G != z) {
            pxVar.G = z;
            pxVar.u();
        }
        float e = this.b0.e(z);
        boolean z6 = pxVar.H;
        int i3 = (e > 0.999f ? 1 : (e == 0.999f ? 0 : -1));
        if (i3 >= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z6 != z2) {
            if (i3 >= 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            pxVar.H = z5;
            pxVar.r();
        }
        int Y1 = bm.Y1(Utilities.l(e), y, 0);
        float max = Math.max(1.0f - pxVar.x, pxVar.y) * pxVar.x();
        canvas.save();
        canvas.translate(getWidth() * pxVar.J, max);
        float f2 = Y1;
        int height = getHeight();
        RectF rectF = this.e0;
        rectF.set(0.0f, f2, getWidth(), bm.M(16.0f) + height);
        float f3 = 1.0f - e;
        float M = bm.M(24.0f) * f3;
        int i4 = (e > 1.0f ? 1 : (e == 1.0f ? 0 : -1));
        if (i4 < 0) {
            Paint paint2 = this.V;
            paint2.setColor(0);
            i = 0;
            z3 = z;
            f = 0.0f;
            paint2.setShadowLayer(bm.M(18.0f), 0.0f, -bm.M(3.0f), p0c.p1(min * 0.26f, -16777216));
            canvas.drawRoundRect(rectF, M, M, paint2);
        } else {
            z3 = z;
            i = 0;
            f = 0.0f;
        }
        if (M <= f) {
            canvas.clipRect(rectF);
        } else {
            this.d0.rewind();
            this.d0.addRoundRect(rectF, M, M, Path.Direction.CW);
            canvas.clipPath(this.d0);
        }
        int backgroundColor = oVar.v0[1].getBackgroundColor();
        Paint paint3 = this.W;
        paint3.setColor(backgroundColor);
        canvas.drawRect(rectF, paint3);
        paint3.setColor(oVar.v0[i].getBackgroundColor());
        RectF rectF2 = bm.P;
        rectF2.set(rectF);
        rectF2.left = oVar.v0[i].getX();
        canvas.drawRect(rectF2, paint3);
        tu tuVar = oVar.i0;
        if (z3 && bm.M(20.0f) + y <= bm.m + oVar.K0) {
            z4 = true;
        } else {
            z4 = i;
        }
        tuVar.t0 = z4;
        if (e > 0.0f) {
            canvas.save();
            float Y12 = bm.Y1(e, bm.M(20.0f) + y + 1, i);
            canvas.translate(0.0f, Y12);
            oVar.i0.a(nu9.w(20.0f, y, 1) - Y12, e, canvas, true);
            canvas.restore();
        }
        canvas.translate(0.0f, -max);
        if (!bm.n0 && (!oVar.v0[0].e() || canvas.isHardwareAccelerated())) {
            super.dispatchDraw(canvas);
        }
        canvas.translate(0.0f, max);
        if (i4 < 0) {
            if (bm.B(pxVar.v()) < 0.721f) {
                i2 = -1;
            } else {
                i2 = -16777216;
            }
            int f4 = fp2.f(e, p0c.p1(0.15f, i2), -16777216);
            Paint paint4 = this.a0;
            paint4.setColor(f4);
            paint4.setAlpha((int) (paint4.getAlpha() * f3));
            float width = getWidth() / 2.0f;
            float M2 = ((bm.M(20.0f) / 2.0f) + f2) - (bm.M(8.0f) * e);
            float Y13 = bm.Y1(e, bm.M(32.0f), bm.M(48.0f)) / 2.0f;
            rectF.set(width - Y13, M2 - bm.M(2.0f), width + Y13, M2 + bm.M(2.0f));
            canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint4);
        }
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int y;
        if (motionEvent.getAction() == 0) {
            float y2 = motionEvent.getY();
            px pxVar = this.i0;
            if (pxVar.G) {
                y = 0;
            } else {
                y = pxVar.y();
            }
            if (y2 < y) {
                pxVar.a(true);
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public RectF getRect() {
        int y;
        px pxVar = this.i0;
        if (pxVar.G) {
            y = 0;
        } else {
            y = pxVar.y() - bm.M(20.0f);
        }
        float max = Math.max(1.0f - pxVar.x, pxVar.y) * pxVar.x();
        RectF rectF = this.f0;
        rectF.set(0.0f, max + y, getWidth(), getHeight());
        return rectF;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.i0.A();
    }

    @Override
    public final boolean onNestedPreFling(View view, float f, float f2) {
        boolean z;
        boolean onNestedPreFling = super.onNestedPreFling(view, f, f2);
        px pxVar = this.i0;
        o oVar = pxVar.L;
        if (!oVar.Q0.w()) {
            m mVar = oVar.v0[0];
            if (mVar.b()) {
                z = !mVar.b.canScrollVertically(-1);
            } else {
                z = false;
            }
            if (z && f2 < -1000.0f) {
                pxVar.a(true);
            } else {
                pxVar.m(false, null);
            }
        }
        if (f != 0.0f || f2 != 0.0f) {
            qyb qybVar = oVar.Q0;
            bm.r(qybVar.f0);
            qybVar.z = false;
        }
        this.h0 = true;
        return onNestedPreFling;
    }

    @Override
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        boolean z;
        boolean z2;
        px pxVar = this.i0;
        o oVar = pxVar.L;
        if (!pxVar.I) {
            if (i2 != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            pxVar.I = z2;
        }
        m mVar = oVar.v0[0];
        if (mVar.b()) {
            z = !mVar.b.canScrollVertically(-1);
        } else {
            z = false;
        }
        if (z && !oVar.Q0.w()) {
            iArr[1] = Math.min((int) (pxVar.x() * pxVar.y), i2);
            pxVar.y = Utilities.i(pxVar.y - (i2 / pxVar.x()), 1.0f, 0.0f);
            pxVar.A();
            pxVar.r();
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        qyb qybVar = oVar.Q0;
        bm.r(qybVar.f0);
        qybVar.z = false;
    }

    @Override
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        this.h0 = false;
        if (i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final void onStopNestedScroll(View view) {
        px pxVar = this.i0;
        pxVar.I = false;
        if (!this.h0 && !pxVar.L.Q0.w()) {
            if (pxVar.y > 0.25f) {
                pxVar.a(true);
            } else {
                pxVar.m(false, null);
            }
        }
        super.onStopNestedScroll(view);
    }

    @Override
    public void setDrawingFromOverlay(boolean z) {
        if (this.c0 != z) {
            this.c0 = z;
            invalidate();
        }
    }

    @Override
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        rectF2.set(getRect());
        bm.Z1(f, rectF2, rectF, rectF2);
        px pxVar = this.i0;
        o oVar = pxVar.L;
        float min = Math.min(pxVar.x, 1.0f - pxVar.y);
        float f3 = 1.0f - f;
        Paint paint = this.U;
        paint.setColor(-16777216);
        paint.setAlpha((int) ((1.0f - pxVar.J) * min * f3 * 96.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        float Y1 = bm.Y1(f, bm.M(16.0f), bm.M(18.0f));
        int i = 0;
        int v0 = p0c.v0(null, p0c.X5, false);
        Paint paint2 = this.W;
        paint2.setColor(v0);
        this.g0.rewind();
        this.g0.addRoundRect(rectF2, Y1, Y1, Path.Direction.CW);
        canvas.drawPath(this.g0, paint2);
        if (getChildCount() == 1) {
            if (pxVar.G) {
                canvas.save();
                canvas.clipPath(this.g0);
                canvas.translate(0.0f, rectF2.top);
                oVar.i0.draw(canvas);
                canvas.restore();
            }
            View childAt = getChildAt(0);
            canvas.save();
            float V1 = bm.V1(1.0f, 0.99f, f);
            float f4 = V1 - 1.0f;
            if (Math.abs(f4) > 0.01f) {
                canvas.scale(V1, V1, rectF2.centerX(), rectF2.centerY());
            }
            canvas.clipPath(this.g0);
            if (Math.abs(f4) > 0.01f) {
                float f5 = 1.0f / V1;
                canvas.scale(f5, f5, rectF2.centerX(), rectF2.centerY());
            }
            float f6 = (-pxVar.y()) + rectF2.top;
            if (pxVar.G) {
                i = oVar.i0.getMeasuredHeight();
            }
            canvas.translate(0.0f, (i * f3) + f6);
            childAt.draw(canvas);
            canvas.restore();
        }
        return Y1;
    }
}
