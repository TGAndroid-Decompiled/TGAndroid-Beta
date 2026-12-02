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
public final class dx extends psa implements cz0 {
    public boolean A0;
    public final ex B0;
    public final Paint q0;
    public final Paint r0;
    public final Paint s0;
    public final Paint t0;
    public final tm u0;
    public boolean v0;
    private final Path w0;
    public final RectF x0;
    public final RectF y0;
    private Path z0;

    public dx(ex exVar, Context context) {
        super(context, null);
        this.B0 = exVar;
        this.q0 = new Paint(1);
        this.r0 = new Paint(1);
        this.s0 = new Paint(1);
        this.t0 = new Paint(1);
        new Paint(1);
        this.u0 = new tm(this, 0L, 420L, j63.h);
        this.w0 = new Path();
        this.x0 = new RectF();
        this.y0 = new RectF();
        this.z0 = new Path();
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
        ex exVar = this.B0;
        o oVar = exVar.L;
        if (this.v0) {
            return;
        }
        float min = Math.min(exVar.x, 1.0f - exVar.y);
        Paint paint = this.q0;
        paint.setColor(-16777216);
        paint.setAlpha((int) ((1.0f - exVar.J) * 96.0f * min));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        int y = exVar.y() - ol.M(20.0f);
        if (y < a.getCurrentActionBarHeight() + ol.m && min > 0.95f) {
            z = true;
        } else {
            z = false;
        }
        if (exVar.G != z) {
            exVar.G = z;
            exVar.u();
        }
        float d = this.u0.d(z);
        boolean z6 = exVar.H;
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
            exVar.H = z5;
            exVar.r();
        }
        int V1 = ol.V1(Utilities.l(d), y, 0);
        float max = Math.max(1.0f - exVar.x, exVar.y) * exVar.x();
        canvas.save();
        canvas.translate(getWidth() * exVar.J, max);
        float f2 = V1;
        int height = getHeight();
        RectF rectF = this.x0;
        rectF.set(0.0f, f2, getWidth(), ol.M(16.0f) + height);
        float f3 = 1.0f - d;
        float M = ol.M(24.0f) * f3;
        int i4 = (d > 1.0f ? 1 : (d == 1.0f ? 0 : -1));
        if (i4 < 0) {
            Paint paint2 = this.r0;
            paint2.setColor(0);
            i = 0;
            z3 = z;
            f = 0.0f;
            paint2.setShadowLayer(ol.M(18.0f), 0.0f, -ol.M(3.0f), xtb.p1(min * 0.26f, -16777216));
            canvas.drawRoundRect(rectF, M, M, paint2);
        } else {
            z3 = z;
            i = 0;
            f = 0.0f;
        }
        if (M <= f) {
            canvas.clipRect(rectF);
        } else {
            this.w0.rewind();
            this.w0.addRoundRect(rectF, M, M, Path.Direction.CW);
            canvas.clipPath(this.w0);
        }
        int backgroundColor = oVar.v0[1].getBackgroundColor();
        Paint paint3 = this.s0;
        paint3.setColor(backgroundColor);
        canvas.drawRect(rectF, paint3);
        paint3.setColor(oVar.v0[i].getBackgroundColor());
        RectF rectF2 = ol.P;
        rectF2.set(rectF);
        rectF2.left = oVar.v0[i].getX();
        canvas.drawRect(rectF2, paint3);
        iu iuVar = oVar.i0;
        if (z3 && ol.M(20.0f) + y <= ol.m + oVar.K0) {
            z4 = true;
        } else {
            z4 = i;
        }
        iuVar.t0 = z4;
        if (d > 0.0f) {
            canvas.save();
            float V12 = ol.V1(d, ol.M(20.0f) + y + 1, i);
            canvas.translate(0.0f, V12);
            oVar.i0.a(dn9.w(20.0f, y, 1) - V12, d, canvas, true);
            canvas.restore();
        }
        canvas.translate(0.0f, -max);
        if (!ol.m0 && (!oVar.v0[0].e() || canvas.isHardwareAccelerated())) {
            super.dispatchDraw(canvas);
        }
        canvas.translate(0.0f, max);
        if (i4 < 0) {
            if (ol.B(exVar.v()) < 0.721f) {
                i2 = -1;
            } else {
                i2 = -16777216;
            }
            int f4 = lo2.f(d, xtb.p1(0.15f, i2), -16777216);
            Paint paint4 = this.t0;
            paint4.setColor(f4);
            paint4.setAlpha((int) (paint4.getAlpha() * f3));
            float width = getWidth() / 2.0f;
            float M2 = ((ol.M(20.0f) / 2.0f) + f2) - (ol.M(8.0f) * d);
            float V13 = ol.V1(d, ol.M(32.0f), ol.M(48.0f)) / 2.0f;
            rectF.set(width - V13, M2 - ol.M(2.0f), width + V13, M2 + ol.M(2.0f));
            canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint4);
        }
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int y;
        if (motionEvent.getAction() == 0) {
            float y2 = motionEvent.getY();
            ex exVar = this.B0;
            if (exVar.G) {
                y = 0;
            } else {
                y = exVar.y();
            }
            if (y2 < y) {
                exVar.a(true);
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public RectF getRect() {
        int y;
        ex exVar = this.B0;
        if (exVar.G) {
            y = 0;
        } else {
            y = exVar.y() - ol.M(20.0f);
        }
        float max = Math.max(1.0f - exVar.x, exVar.y) * exVar.x();
        RectF rectF = this.y0;
        rectF.set(0.0f, max + y, getWidth(), getHeight());
        return rectF;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.B0.A();
    }

    @Override
    public final boolean onNestedPreFling(View view, float f, float f2) {
        boolean z;
        boolean onNestedPreFling = super.onNestedPreFling(view, f, f2);
        ex exVar = this.B0;
        o oVar = exVar.L;
        if (!oVar.Q0.w()) {
            m mVar = oVar.v0[0];
            if (mVar.b()) {
                z = !mVar.b.canScrollVertically(-1);
            } else {
                z = false;
            }
            if (z && f2 < -1000.0f) {
                exVar.a(true);
            } else {
                exVar.m(false, null);
            }
        }
        if (f != 0.0f || f2 != 0.0f) {
            zrb zrbVar = oVar.Q0;
            ol.r(zrbVar.f0);
            zrbVar.z = false;
        }
        this.A0 = true;
        return onNestedPreFling;
    }

    @Override
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        boolean z;
        boolean z2;
        ex exVar = this.B0;
        o oVar = exVar.L;
        if (!exVar.I) {
            if (i2 != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            exVar.I = z2;
        }
        m mVar = oVar.v0[0];
        if (mVar.b()) {
            z = !mVar.b.canScrollVertically(-1);
        } else {
            z = false;
        }
        if (z && !oVar.Q0.w()) {
            iArr[1] = Math.min((int) (exVar.x() * exVar.y), i2);
            exVar.y = Utilities.i(exVar.y - (i2 / exVar.x()), 1.0f, 0.0f);
            exVar.A();
            exVar.r();
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        zrb zrbVar = oVar.Q0;
        ol.r(zrbVar.f0);
        zrbVar.z = false;
    }

    @Override
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        this.A0 = false;
        if (i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final void onStopNestedScroll(View view) {
        ex exVar = this.B0;
        exVar.I = false;
        if (!this.A0 && !exVar.L.Q0.w()) {
            if (exVar.y > 0.25f) {
                exVar.a(true);
            } else {
                exVar.m(false, null);
            }
        }
        super.onStopNestedScroll(view);
    }

    @Override
    public void setDrawingFromOverlay(boolean z) {
        if (this.v0 != z) {
            this.v0 = z;
            invalidate();
        }
    }

    @Override
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        rectF2.set(getRect());
        ol.W1(f, rectF2, rectF, rectF2);
        ex exVar = this.B0;
        o oVar = exVar.L;
        float min = Math.min(exVar.x, 1.0f - exVar.y);
        float f3 = 1.0f - f;
        Paint paint = this.q0;
        paint.setColor(-16777216);
        paint.setAlpha((int) ((1.0f - exVar.J) * min * f3 * 96.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        float V1 = ol.V1(f, ol.M(16.0f), ol.M(18.0f));
        int i = 0;
        int w0 = xtb.w0(null, xtb.d6, false);
        Paint paint2 = this.s0;
        paint2.setColor(w0);
        this.z0.rewind();
        this.z0.addRoundRect(rectF2, V1, V1, Path.Direction.CW);
        canvas.drawPath(this.z0, paint2);
        if (getChildCount() == 1) {
            if (exVar.G) {
                canvas.save();
                canvas.clipPath(this.z0);
                canvas.translate(0.0f, rectF2.top);
                oVar.i0.draw(canvas);
                canvas.restore();
            }
            View childAt = getChildAt(0);
            canvas.save();
            float S1 = ol.S1(1.0f, 0.99f, f);
            float f4 = S1 - 1.0f;
            if (Math.abs(f4) > 0.01f) {
                canvas.scale(S1, S1, rectF2.centerX(), rectF2.centerY());
            }
            canvas.clipPath(this.z0);
            if (Math.abs(f4) > 0.01f) {
                float f5 = 1.0f / S1;
                canvas.scale(f5, f5, rectF2.centerX(), rectF2.centerY());
            }
            float f6 = (-exVar.y()) + rectF2.top;
            if (exVar.G) {
                i = oVar.i0.getMeasuredHeight();
            }
            canvas.translate(0.0f, (i * f3) + f6);
            childAt.draw(canvas);
            canvas.restore();
        }
        return V1;
    }
}
