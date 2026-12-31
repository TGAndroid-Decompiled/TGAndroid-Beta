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
public final class mx extends rb9 {
    public final byte i3 = 4;
    public final Object j3;
    public final KeyEvent.Callback k3;

    public mx(ml2 ml2Var, Activity activity) {
        super(activity, null);
        this.k3 = ml2Var;
        this.j3 = new oh2((byte) 20);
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
                if (f >= pm.M(58.0f) + ((edf) this.k3).I) {
                    return true;
                }
                return false;
            default:
                return super.L0(f);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mx.dispatchDraw(android.graphics.Canvas):void");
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
                ((edf) this.k3).J = true;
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
                if (view == ((rd5) this.k3).L4) {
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
                l04 l04Var = (l04) this.k3;
                pn.release(l04Var.b, l04Var.k1);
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
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 0:
                l lVar = (l) obj;
                if (lVar.d != null && lVar.b == null && (((o8Var = lVar.L) == null || !o8Var.isShowing()) && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3))) {
                    lVar.b = null;
                    lVar.d = null;
                    lVar.f = null;
                } else if (lVar.d != null && lVar.b != null && motionEvent.getAction() == 1 && (getAdapter() instanceof iy)) {
                    motionEvent2 = motionEvent;
                    l.i(lVar, (iy) getAdapter(), motionEvent2, lVar.f, lVar.d, 0, 0);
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
                zw2 e = zw2.e();
                l04 l04Var = (l04) this.k3;
                boolean h = e.h(motionEvent, l04Var.p1, l04Var.G1, this.r2);
                if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                    return false;
                }
                return true;
            case 3:
            default:
                return super.onInterceptTouchEvent(motionEvent);
            case 4:
                boolean d = ((bdf) obj).d(this, motionEvent);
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
                ((l04) callback).o1.a();
                return;
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                hd5 hd5Var = ((rd5) callback).P1;
                HashSet hashSet = hd5Var.I;
                rd5 rd5Var = hd5Var.L;
                HashSet hashSet2 = hd5Var.H;
                if (hd5Var.G == null) {
                    hashSet2.clear();
                    hashSet2.addAll(hd5Var.q);
                    hashSet.clear();
                    hashSet.addAll(hd5Var.p);
                    hd5Var.J = 0.0f;
                    hd5Var.K = Float.MAX_VALUE;
                    if (!hashSet2.isEmpty() || !hashSet.isEmpty()) {
                        mx mxVar = rd5Var.I1;
                        int childCount = mxVar.getChildCount();
                        for (int i6 = 0; i6 < childCount; i6++) {
                            View childAt = mxVar.getChildAt(i6);
                            rc9 J = mxVar.J(childAt);
                            if (J != null && (i5 = J.f) != 3 && i5 != 4 && i5 != 5 && i5 != 7 && !hashSet2.contains(J)) {
                                hd5Var.J = Math.max(hd5Var.J, childAt.getY() + childAt.getMeasuredHeight());
                                hd5Var.K = Math.min(hd5Var.K, Math.max(0.0f, childAt.getY()));
                            }
                        }
                        hd5Var.F = 0.0f;
                        mxVar.invalidate();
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
                ((l04) this.k3).w1.x1(40);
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
        switch (this.i3) {
            case 0:
                l lVar = (l) this.j3;
                if (lVar.d != null && lVar.b == null && (((o8Var = lVar.L) == null || !o8Var.isShowing()) && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3))) {
                    lVar.b = null;
                    lVar.d = null;
                    lVar.f = null;
                }
                return super.onTouchEvent(motionEvent);
            case 4:
                if (((edf) this.k3).P != null) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void q0(int i) {
        vx vxVar;
        switch (this.i3) {
            case 0:
                wx wxVar = ((l) this.j3).O;
                if (wxVar != null && (vxVar = wxVar.c) != null) {
                    vxVar.invalidate();
                    return;
                }
                return;
            case 1:
            default:
                return;
            case 2:
                l04 l04Var = (l04) this.k3;
                l04Var.o1.a();
                l04Var.b.invalidate();
                return;
        }
    }

    @Override
    public final void requestLayout() {
        switch (this.i3) {
            case 4:
                if (!((edf) this.k3).L) {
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
                        if (childAt instanceof xd5) {
                            rd5 rd5Var = (rd5) this.k3;
                            xd5 xd5Var = (xd5) childAt;
                            if (childAt.isAttachedToWindow() && i == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            rd5Var.z0(xd5Var, z);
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

    public mx(edf edfVar, Context context, bdf bdfVar) {
        super(context, null);
        this.k3 = edfVar;
        this.j3 = bdfVar;
    }

    public mx(l04 l04Var, Context context, wue wueVar) {
        super(context, wueVar);
        this.k3 = l04Var;
        this.j3 = new Paint(1);
    }

    public mx(rd5 rd5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.k3 = rd5Var;
        this.j3 = new LongSparseIntArray();
    }

    public mx(k kVar, Activity activity) {
        super(activity, null);
        this.k3 = kVar;
        this.j3 = kVar.P;
    }
}
