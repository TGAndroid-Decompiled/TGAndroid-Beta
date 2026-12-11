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
public final class nx extends bva implements nz0 {
    public final Paint T;
    public final Paint U;
    public final Paint V;
    public final Paint W;
    public final fn a0;
    public boolean b0;
    private final Path c0;
    public final RectF d0;
    public final RectF e0;
    private Path f0;
    public boolean g0;
    public final ox h0;

    public nx(ox oxVar, Context context) {
        super(context, null);
        this.h0 = oxVar;
        this.T = new Paint(1);
        this.U = new Paint(1);
        this.V = new Paint(1);
        this.W = new Paint(1);
        new Paint(1);
        this.a0 = new fn(this, 0L, 420L, r63.h);
        this.c0 = new Path();
        this.d0 = new RectF();
        this.e0 = new RectF();
        this.f0 = new Path();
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
        ox oxVar = this.h0;
        o oVar = oxVar.L;
        if (this.b0) {
            return;
        }
        float min = Math.min(oxVar.x, 1.0f - oxVar.y);
        Paint paint = this.T;
        paint.setColor(-16777216);
        paint.setAlpha((int) ((1.0f - oxVar.J) * 96.0f * min));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        int y = oxVar.y() - am.M(20.0f);
        if (y < a.getCurrentActionBarHeight() + am.m && min > 0.95f) {
            z = true;
        } else {
            z = false;
        }
        if (oxVar.G != z) {
            oxVar.G = z;
            oxVar.s();
        }
        float d = this.a0.d(z);
        boolean z6 = oxVar.H;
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
            oxVar.H = z5;
            oxVar.r();
        }
        int X1 = am.X1(Utilities.l(d), y, 0);
        float max = Math.max(1.0f - oxVar.x, oxVar.y) * oxVar.w();
        canvas.save();
        canvas.translate(getWidth() * oxVar.J, max);
        float f2 = X1;
        int height = getHeight();
        RectF rectF = this.d0;
        rectF.set(0.0f, f2, getWidth(), am.M(16.0f) + height);
        float f3 = 1.0f - d;
        float M = am.M(24.0f) * f3;
        int i4 = (d > 1.0f ? 1 : (d == 1.0f ? 0 : -1));
        if (i4 < 0) {
            Paint paint2 = this.U;
            paint2.setColor(0);
            i = 0;
            z3 = z;
            f = 0.0f;
            paint2.setShadowLayer(am.M(18.0f), 0.0f, -am.M(3.0f), jwb.r1(min * 0.26f, -16777216));
            canvas.drawRoundRect(rectF, M, M, paint2);
        } else {
            z3 = z;
            i = 0;
            f = 0.0f;
        }
        if (M <= f) {
            canvas.clipRect(rectF);
        } else {
            this.c0.rewind();
            this.c0.addRoundRect(rectF, M, M, Path.Direction.CW);
            canvas.clipPath(this.c0);
        }
        int backgroundColor = oVar.v0[1].getBackgroundColor();
        Paint paint3 = this.V;
        paint3.setColor(backgroundColor);
        canvas.drawRect(rectF, paint3);
        paint3.setColor(oVar.v0[i].getBackgroundColor());
        RectF rectF2 = am.P;
        rectF2.set(rectF);
        rectF2.left = oVar.v0[i].getX();
        canvas.drawRect(rectF2, paint3);
        su suVar = oVar.i0;
        if (z3 && am.M(20.0f) + y <= am.m + oVar.K0) {
            z4 = true;
        } else {
            z4 = i;
        }
        suVar.t0 = z4;
        if (d > 0.0f) {
            canvas.save();
            float X12 = am.X1(d, am.M(20.0f) + y + 1, i);
            canvas.translate(0.0f, X12);
            oVar.i0.a(gp9.w(20.0f, y, 1) - X12, d, canvas, true);
            canvas.restore();
        }
        canvas.translate(0.0f, -max);
        if (!am.n0 && (!oVar.v0[0].e() || canvas.isHardwareAccelerated())) {
            super.dispatchDraw(canvas);
        }
        canvas.translate(0.0f, max);
        if (i4 < 0) {
            if (am.B(oxVar.v()) < 0.721f) {
                i2 = -1;
            } else {
                i2 = -16777216;
            }
            int f4 = vo2.f(d, jwb.r1(0.15f, i2), -16777216);
            Paint paint4 = this.W;
            paint4.setColor(f4);
            paint4.setAlpha((int) (paint4.getAlpha() * f3));
            float width = getWidth() / 2.0f;
            float M2 = ((am.M(20.0f) / 2.0f) + f2) - (am.M(8.0f) * d);
            float X13 = am.X1(d, am.M(32.0f), am.M(48.0f)) / 2.0f;
            rectF.set(width - X13, M2 - am.M(2.0f), width + X13, M2 + am.M(2.0f));
            canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint4);
        }
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int y;
        if (motionEvent.getAction() == 0) {
            float y2 = motionEvent.getY();
            ox oxVar = this.h0;
            if (oxVar.G) {
                y = 0;
            } else {
                y = oxVar.y();
            }
            if (y2 < y) {
                oxVar.a(true);
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public RectF getRect() {
        int y;
        ox oxVar = this.h0;
        if (oxVar.G) {
            y = 0;
        } else {
            y = oxVar.y() - am.M(20.0f);
        }
        float max = Math.max(1.0f - oxVar.x, oxVar.y) * oxVar.w();
        RectF rectF = this.e0;
        rectF.set(0.0f, max + y, getWidth(), getHeight());
        return rectF;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.h0.A();
    }

    @Override
    public final boolean onNestedPreFling(View view, float f, float f2) {
        boolean z;
        boolean onNestedPreFling = super.onNestedPreFling(view, f, f2);
        ox oxVar = this.h0;
        o oVar = oxVar.L;
        if (!oVar.Q0.w()) {
            m mVar = oVar.v0[0];
            if (mVar.b()) {
                z = !mVar.b.canScrollVertically(-1);
            } else {
                z = false;
            }
            if (z && f2 < -1000.0f) {
                oxVar.a(true);
            } else {
                oxVar.m(false, null);
            }
        }
        if (f != 0.0f || f2 != 0.0f) {
            lub lubVar = oVar.Q0;
            am.r(lubVar.f0);
            lubVar.z = false;
        }
        this.g0 = true;
        return onNestedPreFling;
    }

    @Override
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        boolean z;
        boolean z2;
        ox oxVar = this.h0;
        o oVar = oxVar.L;
        if (!oxVar.I) {
            if (i2 != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            oxVar.I = z2;
        }
        m mVar = oVar.v0[0];
        if (mVar.b()) {
            z = !mVar.b.canScrollVertically(-1);
        } else {
            z = false;
        }
        if (z && !oVar.Q0.w()) {
            iArr[1] = Math.min((int) (oxVar.w() * oxVar.y), i2);
            oxVar.y = Utilities.i(oxVar.y - (i2 / oxVar.w()), 1.0f, 0.0f);
            oxVar.A();
            oxVar.r();
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        lub lubVar = oVar.Q0;
        am.r(lubVar.f0);
        lubVar.z = false;
    }

    @Override
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        this.g0 = false;
        if (i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final void onStopNestedScroll(View view) {
        ox oxVar = this.h0;
        oxVar.I = false;
        if (!this.g0 && !oxVar.L.Q0.w()) {
            if (oxVar.y > 0.25f) {
                oxVar.a(true);
            } else {
                oxVar.m(false, null);
            }
        }
        super.onStopNestedScroll(view);
    }

    @Override
    public void setDrawingFromOverlay(boolean z) {
        if (this.b0 != z) {
            this.b0 = z;
            invalidate();
        }
    }

    @Override
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        rectF2.set(getRect());
        am.Y1(f, rectF2, rectF, rectF2);
        ox oxVar = this.h0;
        o oVar = oxVar.L;
        float min = Math.min(oxVar.x, 1.0f - oxVar.y);
        float f3 = 1.0f - f;
        Paint paint = this.T;
        paint.setColor(-16777216);
        paint.setAlpha((int) ((1.0f - oxVar.J) * min * f3 * 96.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        float X1 = am.X1(f, am.M(16.0f), am.M(18.0f));
        int i = 0;
        int x0 = jwb.x0(null, jwb.d6, false);
        Paint paint2 = this.V;
        paint2.setColor(x0);
        this.f0.rewind();
        this.f0.addRoundRect(rectF2, X1, X1, Path.Direction.CW);
        canvas.drawPath(this.f0, paint2);
        if (getChildCount() == 1) {
            if (oxVar.G) {
                canvas.save();
                canvas.clipPath(this.f0);
                canvas.translate(0.0f, rectF2.top);
                oVar.i0.draw(canvas);
                canvas.restore();
            }
            View childAt = getChildAt(0);
            canvas.save();
            float U1 = am.U1(1.0f, 0.99f, f);
            float f4 = U1 - 1.0f;
            if (Math.abs(f4) > 0.01f) {
                canvas.scale(U1, U1, rectF2.centerX(), rectF2.centerY());
            }
            canvas.clipPath(this.f0);
            if (Math.abs(f4) > 0.01f) {
                float f5 = 1.0f / U1;
                canvas.scale(f5, f5, rectF2.centerX(), rectF2.centerY());
            }
            float f6 = (-oxVar.y()) + rectF2.top;
            if (oxVar.G) {
                i = oVar.i0.getMeasuredHeight();
            }
            canvas.translate(0.0f, (i * f3) + f6);
            childAt.draw(canvas);
            canvas.restore();
        }
        return X1;
    }
}
