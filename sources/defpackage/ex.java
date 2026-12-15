package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashSet;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class ex extends dg9 {
    public final byte g3 = 2;
    public final Object h3;
    public final KeyEvent.Callback i3;

    public ex(qn2 qn2Var, Activity activity) {
        super(activity, null);
        this.i3 = qn2Var;
        this.h3 = new lp3((byte) 8);
    }

    public final void G1(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 90 && childAt.getBottom() < getMeasuredHeight()) {
                int measuredHeight = getMeasuredHeight();
                childAt.layout(0, measuredHeight - childAt.getMeasuredHeight(), childAt.getMeasuredWidth(), measuredHeight);
                return;
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.g3;
        KeyEvent.Callback callback = this.i3;
        Object obj = this.h3;
        switch (b) {
            case 0:
                HashSet hashSet = o.d1;
                ((o) obj).k();
                super.dispatchDraw(canvas);
                return;
            case 1:
                qn2 qn2Var = (qn2) callback;
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (qn2Var.d * 255.0f), 31);
                canvas.save();
                float paddingLeft = getPaddingLeft();
                float width = getWidth() - getPaddingRight();
                canvas.clipRect(paddingLeft, 0.0f, width, getHeight());
                canvas.translate((1.0f - qn2Var.d) * width, 0.0f);
                super.dispatchDraw(canvas);
                canvas.restore();
                canvas.save();
                RectF rectF = bm.P;
                rectF.set(paddingLeft, 0.0f, bm.M(12.0f) + paddingLeft, getHeight());
                lp3 lp3Var = (lp3) obj;
                lp3Var.q(canvas, rectF, 0, qn2Var.d);
                rectF.set(width - bm.M(12.0f), 0.0f, width, getHeight());
                lp3Var.q(canvas, rectF, 2, qn2Var.d);
                canvas.restore();
                canvas.restore();
                return;
            default:
                Paint paint = (Paint) obj;
                l14 l14Var = (l14) callback;
                gn gnVar = l14Var.C1;
                if (gnVar != null && l14Var.A1 >= 0 && l14Var.B1 >= 0 && l14Var.n1 != null && this.H) {
                    float e = gnVar.e(false, 0.0f);
                    if (e > 0.0f) {
                        int i = Integer.MAX_VALUE;
                        int i2 = Integer.MIN_VALUE;
                        for (int i3 = 0; i3 < getChildCount(); i3++) {
                            View childAt = getChildAt(i3);
                            int T = RecyclerView.T(childAt);
                            if (T != -1 && T >= l14Var.A1 && T <= l14Var.B1) {
                                i = Math.min(i, childAt.getTop() + ((int) childAt.getTranslationY()));
                                i2 = Math.max(i2, childAt.getBottom() + ((int) childAt.getTranslationY()));
                            }
                        }
                        if (i < i2) {
                            paint.setColor(cyb.p1(e, cyb.u0(cyb.we, this.o2)));
                            canvas.drawRect(0.0f, i, getMeasuredWidth(), i2, paint);
                        }
                        invalidate();
                    }
                }
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.g3) {
            case 1:
                if (motionEvent.getX() > getPaddingLeft() && motionEvent.getX() < getWidth() - getPaddingRight()) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return false;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.g3) {
            case 2:
                return false;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        switch (this.g3) {
            case 2:
                super.onDetachedFromWindow();
                l14 l14Var = (l14) this.i3;
                bn.release(l14Var.b, l14Var.h1);
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        o8 o8Var;
        switch (this.g3) {
            case 0:
                o oVar = (o) this.h3;
                if (oVar.d != null && oVar.b == null && (((o8Var = oVar.I) == null || !o8Var.isShowing()) && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3))) {
                    oVar.b = null;
                    oVar.d = null;
                    oVar.f = null;
                } else if (oVar.d != null && oVar.b != null && motionEvent.getAction() == 1 && (getAdapter() instanceof ay)) {
                    motionEvent2 = motionEvent;
                    o.i(oVar, (ay) getAdapter(), motionEvent2, oVar.f, oVar.d, 0, 0);
                    return super.onInterceptTouchEvent(motionEvent2);
                }
                motionEvent2 = motionEvent;
                return super.onInterceptTouchEvent(motionEvent2);
            case 1:
                if (motionEvent.getX() <= getPaddingLeft() || motionEvent.getX() >= getWidth() - getPaddingRight()) {
                    return false;
                }
                getParent().requestDisallowInterceptTouchEvent(true);
                return super.onInterceptTouchEvent(motionEvent);
            default:
                iz2 e = iz2.e();
                l14 l14Var = (l14) this.i3;
                boolean h = e.h(motionEvent, l14Var.m1, l14Var.D1, this.o2);
                if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.g3;
        KeyEvent.Callback callback = this.i3;
        switch (b) {
            case 0:
                G1(z, i, i2, i3, i4);
                ((m) callback).K = -1.0f;
                return;
            case 1:
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                ((l14) callback).l1.a();
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.g3) {
            case 2:
                View.MeasureSpec.getSize(i);
                ((l14) this.i3).t1.x1(40);
                super.onMeasure(i, i2);
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        o8 o8Var;
        switch (this.g3) {
            case 0:
                o oVar = (o) this.h3;
                if (oVar.d != null && oVar.b == null && (((o8Var = oVar.I) == null || !o8Var.isShowing()) && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3))) {
                    oVar.b = null;
                    oVar.d = null;
                    oVar.f = null;
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void p0(int i) {
        ox oxVar;
        switch (this.g3) {
            case 0:
                px pxVar = ((o) this.h3).L;
                if (pxVar != null && (oxVar = pxVar.c) != null) {
                    oxVar.invalidate();
                    return;
                }
                return;
            case 1:
            default:
                return;
            case 2:
                l14 l14Var = (l14) this.i3;
                l14Var.l1.a();
                l14Var.b.invalidate();
                return;
        }
    }

    public ex(l14 l14Var, Context context, yxb yxbVar) {
        super(context, yxbVar);
        this.i3 = l14Var;
        this.h3 = new Paint(1);
    }

    public ex(m mVar, Activity activity) {
        super(activity, null);
        this.i3 = mVar;
        this.h3 = mVar.M;
    }
}
