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
public final class hw extends l99 {
    public final byte f3 = 1;
    public final Object g3;
    public final KeyEvent.Callback h3;

    public hw(nl2 nl2Var, Activity activity) {
        super(activity, null);
        this.h3 = nl2Var;
        this.g3 = new zm3((byte) 7);
    }

    public final void C1(boolean z, int i, int i2, int i3, int i4) {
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
        byte b = this.f3;
        KeyEvent.Callback callback = this.h3;
        Object obj = this.g3;
        switch (b) {
            case 0:
                HashSet hashSet = o.d1;
                ((o) obj).k();
                super.dispatchDraw(canvas);
                return;
            case 1:
                nl2 nl2Var = (nl2) callback;
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (nl2Var.d * 255.0f), 31);
                canvas.save();
                float paddingLeft = getPaddingLeft();
                float width = getWidth() - getPaddingRight();
                canvas.clipRect(paddingLeft, 0.0f, width, getHeight());
                canvas.translate((1.0f - nl2Var.d) * width, 0.0f);
                super.dispatchDraw(canvas);
                canvas.restore();
                canvas.save();
                RectF rectF = gl.P;
                rectF.set(paddingLeft, 0.0f, gl.M(12.0f) + paddingLeft, getHeight());
                zm3 zm3Var = (zm3) obj;
                zm3Var.r(canvas, rectF, 0, nl2Var.d);
                rectF.set(width - gl.M(12.0f), 0.0f, width, getHeight());
                zm3Var.r(canvas, rectF, 2, nl2Var.d);
                canvas.restore();
                canvas.restore();
                return;
            default:
                Paint paint = (Paint) obj;
                uy3 uy3Var = (uy3) callback;
                lm lmVar = uy3Var.G1;
                if (lmVar != null && uy3Var.E1 >= 0 && uy3Var.F1 >= 0 && uy3Var.r1 != null && this.H) {
                    float e = lmVar.e(false, 0.0f);
                    if (e > 0.0f) {
                        int i = Integer.MAX_VALUE;
                        int i2 = Integer.MIN_VALUE;
                        for (int i3 = 0; i3 < getChildCount(); i3++) {
                            View childAt = getChildAt(i3);
                            int S = RecyclerView.S(childAt);
                            if (S != -1 && S >= uy3Var.E1 && S <= uy3Var.F1) {
                                i = Math.min(i, childAt.getTop() + ((int) childAt.getTranslationY()));
                                i2 = Math.max(i2, childAt.getBottom() + ((int) childAt.getTranslationY()));
                            }
                        }
                        if (i < i2) {
                            paint.setColor(pqb.p1(e, pqb.v0(pqb.Ce, this.o2)));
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
        switch (this.f3) {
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
        switch (this.f3) {
            case 2:
                return false;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final void o0(int i) {
        rw rwVar;
        switch (this.f3) {
            case 0:
                sw swVar = ((o) this.g3).L;
                if (swVar != null && (rwVar = swVar.c) != null) {
                    rwVar.invalidate();
                    return;
                }
                return;
            case 1:
            default:
                return;
            case 2:
                uy3 uy3Var = (uy3) this.h3;
                uy3Var.p1.a();
                uy3Var.b.invalidate();
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        switch (this.f3) {
            case 2:
                super.onDetachedFromWindow();
                uy3 uy3Var = (uy3) this.h3;
                gm.release(uy3Var.b, uy3Var.l1);
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        m8 m8Var;
        switch (this.f3) {
            case 0:
                o oVar = (o) this.g3;
                if (oVar.d != null && oVar.b == null && (((m8Var = oVar.I) == null || !m8Var.isShowing()) && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3))) {
                    oVar.b = null;
                    oVar.d = null;
                    oVar.f = null;
                } else if (oVar.d != null && oVar.b != null && motionEvent.getAction() == 1 && (getAdapter() instanceof dx)) {
                    motionEvent2 = motionEvent;
                    o.i(oVar, (dx) getAdapter(), motionEvent2, oVar.f, oVar.d, 0, 0);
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
                ax2 e = ax2.e();
                uy3 uy3Var = (uy3) this.h3;
                boolean h = e.h(motionEvent, uy3Var.q1, uy3Var.H1, this.o2);
                if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.f3;
        KeyEvent.Callback callback = this.h3;
        switch (b) {
            case 0:
                C1(z, i, i2, i3, i4);
                ((m) callback).K = -1.0f;
                return;
            case 1:
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                ((uy3) callback).p1.a();
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.f3) {
            case 2:
                View.MeasureSpec.getSize(i);
                ((uy3) this.h3).x1.x1(40);
                super.onMeasure(i, i2);
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        m8 m8Var;
        switch (this.f3) {
            case 0:
                o oVar = (o) this.g3;
                if (oVar.d != null && oVar.b == null && (((m8Var = oVar.I) == null || !m8Var.isShowing()) && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3))) {
                    oVar.b = null;
                    oVar.d = null;
                    oVar.f = null;
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    public hw(uy3 uy3Var, Context context, kqb kqbVar) {
        super(context, kqbVar);
        this.h3 = uy3Var;
        this.g3 = new Paint(1);
    }

    public hw(m mVar, Activity activity) {
        super(activity, null);
        this.h3 = mVar;
        this.g3 = mVar.M;
    }
}
