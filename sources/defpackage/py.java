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
public final class py extends b6b implements v01 {
    public final Paint a0;
    public final Paint b0;
    public final Paint c0;
    public final Paint d0;
    public final go e0;
    public boolean f0;
    private final Path g0;
    public final RectF h0;
    public final RectF i0;
    private Path j0;
    public boolean k0;
    public final qy l0;

    public py(qy qyVar, Context context) {
        super(context, null);
        this.l0 = qyVar;
        this.a0 = new Paint(1);
        this.b0 = new Paint(1);
        this.c0 = new Paint(1);
        this.d0 = new Paint(1);
        new Paint(1);
        this.e0 = new go(this, 0L, 420L, d93.h);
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
        qy qyVar = this.l0;
        o oVar = qyVar.O;
        if (this.f0) {
            return;
        }
        float min = Math.min(qyVar.x, 1.0f - qyVar.y);
        Paint paint = this.a0;
        paint.setColor(-16777216);
        paint.setAlpha((int) ((1.0f - qyVar.M) * 96.0f * min));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        int y = qyVar.y() - an.M(20.0f);
        if (y < a.getCurrentActionBarHeight() + an.m && min > 0.95f) {
            z = true;
        } else {
            z = false;
        }
        if (qyVar.J != z) {
            qyVar.J = z;
            qyVar.u();
        }
        float e = this.e0.e(z);
        boolean z6 = qyVar.K;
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
            qyVar.K = z5;
            qyVar.r();
        }
        int Y1 = an.Y1(Utilities.l(e), y, 0);
        float max = Math.max(1.0f - qyVar.x, qyVar.y) * qyVar.x();
        canvas.save();
        canvas.translate(getWidth() * qyVar.M, max);
        float f2 = Y1;
        int height = getHeight();
        RectF rectF = this.h0;
        rectF.set(0.0f, f2, getWidth(), an.M(16.0f) + height);
        float f3 = 1.0f - e;
        float M = an.M(24.0f) * f3;
        int i4 = (e > 1.0f ? 1 : (e == 1.0f ? 0 : -1));
        if (i4 < 0) {
            Paint paint2 = this.b0;
            paint2.setColor(0);
            i = 0;
            z3 = z;
            f = 0.0f;
            paint2.setShadowLayer(an.M(18.0f), 0.0f, -an.M(3.0f), ord.q1(min * 0.26f, -16777216));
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
        RectF rectF2 = an.P;
        rectF2.set(rectF);
        rectF2.left = oVar.y0[i].getX();
        canvas.drawRect(rectF2, paint3);
        tv tvVar = oVar.l0;
        if (z3 && an.M(20.0f) + y <= an.m + oVar.N0) {
            z4 = true;
        } else {
            z4 = i;
        }
        tvVar.w0 = z4;
        if (e > 0.0f) {
            canvas.save();
            float Y12 = an.Y1(e, an.M(20.0f) + y + 1, i);
            canvas.translate(0.0f, Y12);
            oVar.l0.a(de9.v(20.0f, y, 1) - Y12, e, canvas, true);
            canvas.restore();
        }
        canvas.translate(0.0f, -max);
        if (!an.n0 && (!oVar.y0[0].e() || canvas.isHardwareAccelerated())) {
            super.dispatchDraw(canvas);
        }
        canvas.translate(0.0f, max);
        if (i4 < 0) {
            if (an.B(qyVar.v()) < 0.721f) {
                i2 = -1;
            } else {
                i2 = -16777216;
            }
            int f4 = gr2.f(e, ord.q1(0.15f, i2), -16777216);
            Paint paint4 = this.d0;
            paint4.setColor(f4);
            paint4.setAlpha((int) (paint4.getAlpha() * f3));
            float width = getWidth() / 2.0f;
            float M2 = ((an.M(20.0f) / 2.0f) + f2) - (an.M(8.0f) * e);
            float Y13 = an.Y1(e, an.M(32.0f), an.M(48.0f)) / 2.0f;
            rectF.set(width - Y13, M2 - an.M(2.0f), width + Y13, M2 + an.M(2.0f));
            canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint4);
        }
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int y;
        if (motionEvent.getAction() == 0) {
            float y2 = motionEvent.getY();
            qy qyVar = this.l0;
            if (qyVar.J) {
                y = 0;
            } else {
                y = qyVar.y();
            }
            if (y2 < y) {
                qyVar.a(true);
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public RectF getRect() {
        int y;
        qy qyVar = this.l0;
        if (qyVar.J) {
            y = 0;
        } else {
            y = qyVar.y() - an.M(20.0f);
        }
        float max = Math.max(1.0f - qyVar.x, qyVar.y) * qyVar.x();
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
        qy qyVar = this.l0;
        o oVar = qyVar.O;
        if (!oVar.T0.w()) {
            m mVar = oVar.y0[0];
            if (mVar.b()) {
                z = !mVar.b.canScrollVertically(-1);
            } else {
                z = false;
            }
            if (z && f2 < -1000.0f) {
                qyVar.a(true);
            } else {
                qyVar.n(false, null);
            }
        }
        if (f != 0.0f || f2 != 0.0f) {
            qpd qpdVar = oVar.T0;
            an.r(qpdVar.f0);
            qpdVar.z = false;
        }
        this.k0 = true;
        return onNestedPreFling;
    }

    @Override
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        boolean z;
        boolean z2;
        qy qyVar = this.l0;
        o oVar = qyVar.O;
        if (!qyVar.L) {
            if (i2 != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            qyVar.L = z2;
        }
        m mVar = oVar.y0[0];
        if (mVar.b()) {
            z = !mVar.b.canScrollVertically(-1);
        } else {
            z = false;
        }
        if (z && !oVar.T0.w()) {
            iArr[1] = Math.min((int) (qyVar.x() * qyVar.y), i2);
            qyVar.y = Utilities.i(qyVar.y - (i2 / qyVar.x()), 1.0f, 0.0f);
            qyVar.A();
            qyVar.r();
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        qpd qpdVar = oVar.T0;
        an.r(qpdVar.f0);
        qpdVar.z = false;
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
        qy qyVar = this.l0;
        qyVar.L = false;
        if (!this.k0 && !qyVar.O.T0.w()) {
            if (qyVar.y > 0.25f) {
                qyVar.a(true);
            } else {
                qyVar.n(false, null);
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
        an.Z1(f, rectF2, rectF, rectF2);
        qy qyVar = this.l0;
        o oVar = qyVar.O;
        float min = Math.min(qyVar.x, 1.0f - qyVar.y);
        float f3 = 1.0f - f;
        Paint paint = this.a0;
        paint.setColor(-16777216);
        paint.setAlpha((int) ((1.0f - qyVar.M) * min * f3 * 96.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        float Y1 = an.Y1(f, an.M(16.0f), an.M(18.0f));
        int i = 0;
        int v0 = ord.v0(null, ord.X5, false);
        Paint paint2 = this.c0;
        paint2.setColor(v0);
        this.j0.rewind();
        this.j0.addRoundRect(rectF2, Y1, Y1, Path.Direction.CW);
        canvas.drawPath(this.j0, paint2);
        if (getChildCount() == 1) {
            if (qyVar.J) {
                canvas.save();
                canvas.clipPath(this.j0);
                canvas.translate(0.0f, rectF2.top);
                oVar.l0.draw(canvas);
                canvas.restore();
            }
            View childAt = getChildAt(0);
            canvas.save();
            float V1 = an.V1(1.0f, 0.99f, f);
            float f4 = V1 - 1.0f;
            if (Math.abs(f4) > 0.01f) {
                canvas.scale(V1, V1, rectF2.centerX(), rectF2.centerY());
            }
            canvas.clipPath(this.j0);
            if (Math.abs(f4) > 0.01f) {
                float f5 = 1.0f / V1;
                canvas.scale(f5, f5, rectF2.centerX(), rectF2.centerY());
            }
            float f6 = (-qyVar.y()) + rectF2.top;
            if (qyVar.J) {
                i = oVar.l0.getMeasuredHeight();
            }
            canvas.translate(0.0f, (i * f3) + f6);
            childAt.draw(canvas);
            canvas.restore();
        }
        return Y1;
    }
}
