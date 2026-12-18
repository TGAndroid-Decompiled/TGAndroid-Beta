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
public final class qx extends l4b implements b01 {
    public final Paint a0;
    public final Paint b0;
    public final Paint c0;
    public final Paint d0;
    public final hn e0;
    public boolean f0;
    private final Path g0;
    public final RectF h0;
    public final RectF i0;
    private Path j0;
    public boolean k0;
    public final rx l0;

    public qx(rx rxVar, Context context) {
        super(context, null);
        this.l0 = rxVar;
        this.a0 = new Paint(1);
        this.b0 = new Paint(1);
        this.c0 = new Paint(1);
        this.d0 = new Paint(1);
        new Paint(1);
        this.e0 = new hn(this, 0L, 420L, i83.h);
        this.g0 = new Path();
        this.h0 = new RectF();
        this.i0 = new RectF();
        this.j0 = new Path();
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
        rx rxVar = this.l0;
        o oVar = rxVar.O;
        if (this.f0) {
            return;
        }
        float min = Math.min(rxVar.x, 1.0f - rxVar.y);
        Paint paint = this.a0;
        paint.setColor(-16777216);
        paint.setAlpha((int) ((1.0f - rxVar.M) * 96.0f * min));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        int y = rxVar.y() - cm.M(20.0f);
        if (y < a.getCurrentActionBarHeight() + cm.m && min > 0.95f) {
            z = true;
        } else {
            z = false;
        }
        if (rxVar.J != z) {
            rxVar.J = z;
            rxVar.u();
        }
        float d = this.e0.d(z);
        boolean z6 = rxVar.K;
        int i3 = (d > 0.999f ? 1 : (d == 0.999f ? 0 : -1));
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
            rxVar.K = z5;
            rxVar.r();
        }
        int X1 = cm.X1(Utilities.l(d), y, 0);
        float max = Math.max(1.0f - rxVar.x, rxVar.y) * rxVar.x();
        canvas.save();
        canvas.translate(getWidth() * rxVar.M, max);
        float f2 = X1;
        int height = getHeight();
        RectF rectF = this.h0;
        rectF.set(0.0f, f2, getWidth(), cm.M(16.0f) + height);
        float f3 = 1.0f - d;
        float M = cm.M(24.0f) * f3;
        int i4 = (d > 1.0f ? 1 : (d == 1.0f ? 0 : -1));
        if (i4 < 0) {
            Paint paint2 = this.b0;
            paint2.setColor(0);
            i = 0;
            z3 = z;
            f = 0.0f;
            paint2.setShadowLayer(cm.M(18.0f), 0.0f, -cm.M(3.0f), j6c.p1(min * 0.26f, -16777216));
            canvas.drawRoundRect(rectF, M, M, paint2);
        } else {
            z3 = z;
            i = 0;
            f = 0.0f;
        }
        if (M <= f) {
            canvas.clipRect(rectF);
        } else {
            this.g0.rewind();
            this.g0.addRoundRect(rectF, M, M, Path.Direction.CW);
            canvas.clipPath(this.g0);
        }
        int backgroundColor = oVar.y0[1].getBackgroundColor();
        Paint paint3 = this.c0;
        paint3.setColor(backgroundColor);
        canvas.drawRect(rectF, paint3);
        paint3.setColor(oVar.y0[i].getBackgroundColor());
        RectF rectF2 = cm.P;
        rectF2.set(rectF);
        rectF2.left = oVar.y0[i].getX();
        canvas.drawRect(rectF2, paint3);
        vu vuVar = oVar.l0;
        if (z3 && cm.M(20.0f) + y <= cm.m + oVar.N0) {
            z4 = true;
        } else {
            z4 = i;
        }
        vuVar.w0 = z4;
        if (d > 0.0f) {
            canvas.save();
            float X12 = cm.X1(d, cm.M(20.0f) + y + 1, i);
            canvas.translate(0.0f, X12);
            oVar.l0.a(le9.w(20.0f, y, 1) - X12, d, canvas, true);
            canvas.restore();
        }
        canvas.translate(0.0f, -max);
        if (!cm.n0 && (!oVar.y0[0].e() || canvas.isHardwareAccelerated())) {
            super.dispatchDraw(canvas);
        }
        canvas.translate(0.0f, max);
        if (i4 < 0) {
            if (cm.B(rxVar.v()) < 0.721f) {
                i2 = -1;
            } else {
                i2 = -16777216;
            }
            int f4 = lq2.f(d, j6c.p1(0.15f, i2), -16777216);
            Paint paint4 = this.d0;
            paint4.setColor(f4);
            paint4.setAlpha((int) (paint4.getAlpha() * f3));
            float width = getWidth() / 2.0f;
            float M2 = ((cm.M(20.0f) / 2.0f) + f2) - (cm.M(8.0f) * d);
            float X13 = cm.X1(d, cm.M(32.0f), cm.M(48.0f)) / 2.0f;
            rectF.set(width - X13, M2 - cm.M(2.0f), width + X13, M2 + cm.M(2.0f));
            canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint4);
        }
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int y;
        if (motionEvent.getAction() == 0) {
            float y2 = motionEvent.getY();
            rx rxVar = this.l0;
            if (rxVar.J) {
                y = 0;
            } else {
                y = rxVar.y();
            }
            if (y2 < y) {
                rxVar.a(true);
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public RectF getRect() {
        int y;
        rx rxVar = this.l0;
        if (rxVar.J) {
            y = 0;
        } else {
            y = rxVar.y() - cm.M(20.0f);
        }
        float max = Math.max(1.0f - rxVar.x, rxVar.y) * rxVar.x();
        RectF rectF = this.i0;
        rectF.set(0.0f, max + y, getWidth(), getHeight());
        return rectF;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.l0.A();
    }

    @Override
    public final boolean onNestedPreFling(View view, float f, float f2) {
        boolean z;
        boolean onNestedPreFling = super.onNestedPreFling(view, f, f2);
        rx rxVar = this.l0;
        o oVar = rxVar.O;
        if (!oVar.T0.w()) {
            m mVar = oVar.y0[0];
            if (mVar.b()) {
                z = !mVar.b.canScrollVertically(-1);
            } else {
                z = false;
            }
            if (z && f2 < -1000.0f) {
                rxVar.a(true);
            } else {
                rxVar.n(false, null);
            }
        }
        if (f != 0.0f || f2 != 0.0f) {
            k4c k4cVar = oVar.T0;
            cm.r(k4cVar.f0);
            k4cVar.z = false;
        }
        this.k0 = true;
        return onNestedPreFling;
    }

    @Override
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        boolean z;
        boolean z2;
        rx rxVar = this.l0;
        o oVar = rxVar.O;
        if (!rxVar.L) {
            if (i2 != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            rxVar.L = z2;
        }
        m mVar = oVar.y0[0];
        if (mVar.b()) {
            z = !mVar.b.canScrollVertically(-1);
        } else {
            z = false;
        }
        if (z && !oVar.T0.w()) {
            iArr[1] = Math.min((int) (rxVar.x() * rxVar.y), i2);
            rxVar.y = Utilities.i(rxVar.y - (i2 / rxVar.x()), 1.0f, 0.0f);
            rxVar.A();
            rxVar.r();
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        k4c k4cVar = oVar.T0;
        cm.r(k4cVar.f0);
        k4cVar.z = false;
    }

    @Override
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        this.k0 = false;
        if (i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final void onStopNestedScroll(View view) {
        rx rxVar = this.l0;
        rxVar.L = false;
        if (!this.k0 && !rxVar.O.T0.w()) {
            if (rxVar.y > 0.25f) {
                rxVar.a(true);
            } else {
                rxVar.n(false, null);
            }
        }
        super.onStopNestedScroll(view);
    }

    @Override
    public void setDrawingFromOverlay(boolean z) {
        if (this.f0 != z) {
            this.f0 = z;
            invalidate();
        }
    }

    @Override
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        rectF2.set(getRect());
        cm.Y1(f, rectF2, rectF, rectF2);
        rx rxVar = this.l0;
        o oVar = rxVar.O;
        float min = Math.min(rxVar.x, 1.0f - rxVar.y);
        float f3 = 1.0f - f;
        Paint paint = this.a0;
        paint.setColor(-16777216);
        paint.setAlpha((int) ((1.0f - rxVar.M) * min * f3 * 96.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        float X1 = cm.X1(f, cm.M(16.0f), cm.M(18.0f));
        int i = 0;
        int v0 = j6c.v0(null, j6c.X5, false);
        Paint paint2 = this.c0;
        paint2.setColor(v0);
        this.j0.rewind();
        this.j0.addRoundRect(rectF2, X1, X1, Path.Direction.CW);
        canvas.drawPath(this.j0, paint2);
        if (getChildCount() == 1) {
            if (rxVar.J) {
                canvas.save();
                canvas.clipPath(this.j0);
                canvas.translate(0.0f, rectF2.top);
                oVar.l0.draw(canvas);
                canvas.restore();
            }
            View childAt = getChildAt(0);
            canvas.save();
            float U1 = cm.U1(1.0f, 0.99f, f);
            float f4 = U1 - 1.0f;
            if (Math.abs(f4) > 0.01f) {
                canvas.scale(U1, U1, rectF2.centerX(), rectF2.centerY());
            }
            canvas.clipPath(this.j0);
            if (Math.abs(f4) > 0.01f) {
                float f5 = 1.0f / U1;
                canvas.scale(f5, f5, rectF2.centerX(), rectF2.centerY());
            }
            float f6 = (-rxVar.y()) + rectF2.top;
            if (rxVar.J) {
                i = oVar.l0.getMeasuredHeight();
            }
            canvas.translate(0.0f, (i * f3) + f6);
            childAt.draw(canvas);
            canvas.restore();
        }
        return X1;
    }
}
