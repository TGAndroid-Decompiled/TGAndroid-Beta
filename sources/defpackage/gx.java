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
public final class gx extends bn9 {
    public final byte j3 = 2;
    public final Object k3;
    public final KeyEvent.Callback l3;

    public gx(to2 to2Var, Activity activity) {
        super(activity, null);
        this.l3 = to2Var;
        this.k3 = new re3((byte) 12);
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
        byte b = this.j3;
        KeyEvent.Callback callback = this.l3;
        Object obj = this.k3;
        switch (b) {
            case 0:
                HashSet hashSet = o.g1;
                ((o) obj).k();
                super.dispatchDraw(canvas);
                return;
            case 1:
                to2 to2Var = (to2) callback;
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (to2Var.d * 255.0f), 31);
                canvas.save();
                float paddingLeft = getPaddingLeft();
                float width = getWidth() - getPaddingRight();
                canvas.clipRect(paddingLeft, 0.0f, width, getHeight());
                canvas.translate((1.0f - to2Var.d) * width, 0.0f);
                super.dispatchDraw(canvas);
                canvas.restore();
                canvas.save();
                RectF rectF = cm.P;
                rectF.set(paddingLeft, 0.0f, cm.M(12.0f) + paddingLeft, getHeight());
                re3 re3Var = (re3) obj;
                re3Var.n(canvas, rectF, 0, to2Var.d);
                rectF.set(width - cm.M(12.0f), 0.0f, width, getHeight());
                re3Var.n(canvas, rectF, 2, to2Var.d);
                canvas.restore();
                canvas.restore();
                return;
            default:
                Paint paint = (Paint) obj;
                h44 h44Var = (h44) callback;
                hn hnVar = h44Var.F1;
                if (hnVar != null && h44Var.D1 >= 0 && h44Var.E1 >= 0 && h44Var.q1 != null && this.K) {
                    float e = hnVar.e(false, 0.0f);
                    if (e > 0.0f) {
                        int i = Integer.MAX_VALUE;
                        int i2 = Integer.MIN_VALUE;
                        for (int i3 = 0; i3 < getChildCount(); i3++) {
                            View childAt = getChildAt(i3);
                            int U = RecyclerView.U(childAt);
                            if (U != -1 && U >= h44Var.D1 && U <= h44Var.E1) {
                                i = Math.min(i, childAt.getTop() + ((int) childAt.getTranslationY()));
                                i2 = Math.max(i2, childAt.getBottom() + ((int) childAt.getTranslationY()));
                            }
                        }
                        if (i < i2) {
                            paint.setColor(j6c.p1(e, j6c.u0(j6c.we, this.r2)));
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
        switch (this.j3) {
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
        switch (this.j3) {
            case 2:
                return false;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        switch (this.j3) {
            case 2:
                super.onDetachedFromWindow();
                h44 h44Var = (h44) this.l3;
                cn.release(h44Var.b, h44Var.k1);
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
        switch (this.j3) {
            case 0:
                o oVar = (o) this.k3;
                if (oVar.d != null && oVar.b == null && (((o8Var = oVar.L) == null || !o8Var.isShowing()) && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3))) {
                    oVar.b = null;
                    oVar.d = null;
                    oVar.f = null;
                } else if (oVar.d != null && oVar.b != null && motionEvent.getAction() == 1 && (getAdapter() instanceof dy)) {
                    motionEvent2 = motionEvent;
                    o.i(oVar, (dy) getAdapter(), motionEvent2, oVar.f, oVar.d, 0, 0);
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
                n03 e = n03.e();
                h44 h44Var = (h44) this.l3;
                boolean h = e.h(motionEvent, h44Var.p1, h44Var.G1, this.r2);
                if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.j3;
        KeyEvent.Callback callback = this.l3;
        switch (b) {
            case 0:
                G1(z, i, i2, i3, i4);
                ((m) callback).N = -1.0f;
                return;
            case 1:
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                ((h44) callback).o1.a();
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.j3) {
            case 2:
                View.MeasureSpec.getSize(i);
                ((h44) this.l3).w1.x1(40);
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
        switch (this.j3) {
            case 0:
                o oVar = (o) this.k3;
                if (oVar.d != null && oVar.b == null && (((o8Var = oVar.L) == null || !o8Var.isShowing()) && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3))) {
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
    public final void q0(int i) {
        qx qxVar;
        switch (this.j3) {
            case 0:
                rx rxVar = ((o) this.k3).O;
                if (rxVar != null && (qxVar = rxVar.c) != null) {
                    qxVar.invalidate();
                    return;
                }
                return;
            case 1:
            default:
                return;
            case 2:
                h44 h44Var = (h44) this.l3;
                h44Var.o1.a();
                h44Var.b.invalidate();
                return;
        }
    }

    public gx(h44 h44Var, Context context, f6c f6cVar) {
        super(context, f6cVar);
        this.l3 = h44Var;
        this.k3 = new Paint(1);
    }

    public gx(m mVar, Activity activity) {
        super(activity, null);
        this.l3 = mVar;
        this.k3 = mVar.P;
    }
}
