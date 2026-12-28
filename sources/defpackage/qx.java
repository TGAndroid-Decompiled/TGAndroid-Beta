package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.k;
import org.telegram.ui.l;
public final class qx extends kf9 {
    public final byte i3 = 2;
    public final Object j3;
    public final KeyEvent.Callback k3;

    public qx(ym2 ym2Var, Activity activity) {
        super(activity, null);
        this.k3 = ym2Var;
        this.j3 = new bl2((byte) 17);
    }

    public final void I1(boolean z, int i, int i2, int i3, int i4) {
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
    public final boolean L0(float f) {
        switch (this.i3) {
            case 4:
                if (f >= nm.M(58.0f) + ((g1f) this.k3).I) {
                    return true;
                }
                return false;
            default:
                return super.L0(f);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qx.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.i3) {
            case 1:
                if (motionEvent.getX() > getPaddingLeft() && motionEvent.getX() < getWidth() - getPaddingRight()) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return false;
            case 4:
                ((g1f) this.k3).J = true;
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.i3) {
            case 2:
                return false;
            case 3:
                if (view == ((mg5) this.k3).L4) {
                    return false;
                }
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        switch (this.i3) {
            case 2:
                super.onDetachedFromWindow();
                e24 e24Var = (e24) this.k3;
                nn.release(e24Var.b, e24Var.k1);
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
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 0:
                l lVar = (l) obj;
                if (lVar.d != null && lVar.b == null && (((m8Var = lVar.L) == null || !m8Var.isShowing()) && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3))) {
                    lVar.b = null;
                    lVar.d = null;
                    lVar.f = null;
                } else if (lVar.d != null && lVar.b != null && motionEvent.getAction() == 1 && (getAdapter() instanceof my)) {
                    motionEvent2 = motionEvent;
                    l.i(lVar, (my) getAdapter(), motionEvent2, lVar.f, lVar.d, 0, 0);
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
            case 2:
                my2 e = my2.e();
                e24 e24Var = (e24) this.k3;
                boolean h = e.h(motionEvent, e24Var.p1, e24Var.G1, this.r2);
                if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                    return false;
                }
                return true;
            case 3:
            default:
                return super.onInterceptTouchEvent(motionEvent);
            case 4:
                boolean d = ((d1f) obj).d(this, motionEvent);
                if (!super.onInterceptTouchEvent(motionEvent) && !d) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        byte b = this.i3;
        KeyEvent.Callback callback = this.k3;
        switch (b) {
            case 0:
                I1(z, i, i2, i3, i4);
                ((k) callback).N = -1.0f;
                return;
            case 1:
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                ((e24) callback).o1.a();
                return;
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                cg5 cg5Var = ((mg5) callback).P1;
                HashSet hashSet = cg5Var.I;
                mg5 mg5Var = cg5Var.L;
                HashSet hashSet2 = cg5Var.H;
                if (cg5Var.G == null) {
                    hashSet2.clear();
                    hashSet2.addAll(cg5Var.q);
                    hashSet.clear();
                    hashSet.addAll(cg5Var.p);
                    cg5Var.J = 0.0f;
                    cg5Var.K = Float.MAX_VALUE;
                    if (!hashSet2.isEmpty() || !hashSet.isEmpty()) {
                        qx qxVar = mg5Var.I1;
                        int childCount = qxVar.getChildCount();
                        for (int i6 = 0; i6 < childCount; i6++) {
                            View childAt = qxVar.getChildAt(i6);
                            kg9 J = qxVar.J(childAt);
                            if (J != null && (i5 = J.f) != 3 && i5 != 4 && i5 != 5 && i5 != 7 && !hashSet2.contains(J)) {
                                cg5Var.J = Math.max(cg5Var.J, childAt.getY() + childAt.getMeasuredHeight());
                                cg5Var.K = Math.min(cg5Var.K, Math.max(0.0f, childAt.getY()));
                            }
                        }
                        cg5Var.F = 0.0f;
                        qxVar.invalidate();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.i3) {
            case 2:
                View.MeasureSpec.getSize(i);
                ((e24) this.k3).w1.x1(40);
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
        switch (this.i3) {
            case 0:
                l lVar = (l) this.j3;
                if (lVar.d != null && lVar.b == null && (((m8Var = lVar.L) == null || !m8Var.isShowing()) && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3))) {
                    lVar.b = null;
                    lVar.d = null;
                    lVar.f = null;
                }
                return super.onTouchEvent(motionEvent);
            case 4:
                if (((g1f) this.k3).P != null) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void q0(int i) {
        zx zxVar;
        switch (this.i3) {
            case 0:
                ay ayVar = ((l) this.j3).O;
                if (ayVar != null && (zxVar = ayVar.c) != null) {
                    zxVar.invalidate();
                    return;
                }
                return;
            case 1:
            default:
                return;
            case 2:
                e24 e24Var = (e24) this.k3;
                e24Var.o1.a();
                e24Var.b.invalidate();
                return;
        }
    }

    @Override
    public final void requestLayout() {
        switch (this.i3) {
            case 4:
                if (!((g1f) this.k3).L) {
                    super.requestLayout();
                    return;
                }
                return;
            default:
                super.requestLayout();
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        switch (this.i3) {
            case 3:
                if (getVisibility() != i) {
                    for (int i2 = 0; i2 < getChildCount(); i2++) {
                        View childAt = getChildAt(i2);
                        if (childAt instanceof sg5) {
                            mg5 mg5Var = (mg5) this.k3;
                            sg5 sg5Var = (sg5) childAt;
                            if (childAt.isAttachedToWindow() && i == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            mg5Var.A0(sg5Var, z);
                        }
                    }
                }
                super.setVisibility(i);
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }

    public qx(g1f g1fVar, Context context, d1f d1fVar) {
        super(context, null);
        this.k3 = g1fVar;
        this.j3 = d1fVar;
    }

    public qx(e24 e24Var, Context context, wie wieVar) {
        super(context, wieVar);
        this.k3 = e24Var;
        this.j3 = new Paint(1);
    }

    public qx(mg5 mg5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.k3 = mg5Var;
        this.j3 = new LongSparseIntArray();
    }

    public qx(k kVar, Activity activity) {
        super(activity, null);
        this.k3 = kVar;
        this.j3 = kVar.P;
    }
}
