package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AnimationUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class ey8 extends kua implements vp7 {
    public final n79 T;
    public final ProfileActivity U;
    public boolean V;
    public final Paint W;
    public boolean a0;
    public final ArrayList b0;
    public final ir7 c0;
    public final ProfileActivity d0;

    public ey8(ProfileActivity profileActivity, Context context) {
        super(context, null);
        this.d0 = profileActivity;
        this.U = profileActivity;
        this.T = new n79((byte) 3);
        this.W = new Paint();
        this.b0 = new ArrayList();
        this.c0 = new ir7((byte) 9);
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ey8.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float f;
        jpa[] jpaVarArr;
        jpa jpaVar;
        ProfileActivity profileActivity = this.d0;
        float[] fArr = profileActivity.z6;
        mx8 mx8Var = profileActivity.Z4;
        if (mx8Var.n) {
            return mx8Var.h(motionEvent);
        }
        vw8 vw8Var = profileActivity.O;
        boolean z = false;
        if (vw8Var != null && (jpaVar = (jpaVarArr = vw8Var.n0)[0]) != null && jpaVar.h.getFastScroll() != null && jpaVarArr[0].h.getFastScroll().n) {
            vw8 vw8Var2 = profileActivity.O;
            if (vw8Var2.d) {
                return vw8Var2.K(motionEvent);
            }
        }
        vw8 vw8Var3 = profileActivity.O;
        if (vw8Var3 == null || !vw8Var3.B(motionEvent)) {
            h19 h19Var = profileActivity.w0;
            if (h19Var != null) {
                boolean z2 = h19Var.g0;
                profileActivity.k2(fArr);
                h19 h19Var2 = profileActivity.w0;
                float x = motionEvent.getX() - fArr[0];
                float y = motionEvent.getY() - fArr[1];
                h19Var2.getClass();
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 0) {
                    float f2 = 2.4166098E-4f;
                    if (actionMasked != 1) {
                        if (actionMasked != 2) {
                            if (actionMasked != 3) {
                                z = h19Var2.g0;
                            }
                        } else if (h19Var2.f0) {
                            VelocityTracker velocityTracker = h19Var2.n0;
                            if (velocityTracker != null) {
                                velocityTracker.addMovement(motionEvent);
                            }
                            if (!h19Var2.g0) {
                                float f3 = x - h19Var2.h0;
                                float f4 = y - h19Var2.i0;
                                float scaledTouchSlop = ViewConfiguration.get(h19Var2.getContext()).getScaledTouchSlop();
                                if (Math.abs(f3) > scaledTouchSlop && Math.abs(f3) > Math.abs(f4) * 1.2f) {
                                    h19Var2.g0 = true;
                                    if (!wc6.e(131072)) {
                                        f2 = 0.0f;
                                    }
                                    h19Var2.l0 = f2 + h19Var2.W;
                                    h19Var2.W = 0.0f;
                                    h19Var2.j0 = x;
                                    h19Var2.k0 = motionEvent.getEventTime();
                                    h19Var2.invalidate();
                                } else if (Math.abs(f4) > scaledTouchSlop) {
                                    h19Var2.f0 = false;
                                }
                            } else {
                                float f5 = (-(x - h19Var2.j0)) / h19Var2.a0;
                                h19Var2.U += f5;
                                long eventTime = motionEvent.getEventTime() - h19Var2.k0;
                                if (eventTime > 0) {
                                    float f6 = (float) eventTime;
                                    h19Var2.l0 = ul.T1(h19Var2.l0, f5 / f6, Math.min(1.0f, f6 / 60.0f));
                                }
                                h19Var2.j0 = x;
                                h19Var2.k0 = motionEvent.getEventTime();
                                h19Var2.invalidate();
                            }
                            z = true;
                        }
                    }
                    boolean z3 = h19Var2.g0;
                    if (z3) {
                        if (h19Var2.n0 != null && motionEvent.getActionMasked() == 1) {
                            h19Var2.n0.addMovement(motionEvent);
                            h19Var2.n0.computeCurrentVelocity(1);
                            f = (-h19Var2.n0.getXVelocity()) / h19Var2.a0;
                        } else {
                            f = 0.0f;
                        }
                        if (!wc6.e(131072)) {
                            f2 = 0.0f;
                        }
                        h19Var2.W = Utilities.i(f, 0.015707964f, -0.015707964f) - f2;
                        h19Var2.V = AnimationUtils.currentAnimationTimeMillis();
                        h19Var2.invalidate();
                    }
                    h19Var2.g0 = false;
                    h19Var2.f0 = false;
                    VelocityTracker velocityTracker2 = h19Var2.n0;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                        h19Var2.n0 = null;
                    }
                    z = z3;
                } else {
                    h19Var2.g0 = false;
                    boolean b = h19Var2.b(x, y);
                    h19Var2.f0 = b;
                    if (b) {
                        h19Var2.h0 = x;
                        h19Var2.i0 = y;
                        VelocityTracker velocityTracker3 = h19Var2.n0;
                        if (velocityTracker3 == null) {
                            h19Var2.n0 = VelocityTracker.obtain();
                        } else {
                            velocityTracker3.clear();
                        }
                        h19Var2.n0.addMovement(motionEvent);
                        if (h19Var2.getParent() != null) {
                            h19Var2.getParent().requestDisallowInterceptTouchEvent(true);
                        }
                    }
                }
                if (z) {
                    if (!z2) {
                        MotionEvent obtain = MotionEvent.obtain(motionEvent);
                        obtain.setAction(3);
                        super.dispatchTouchEvent(obtain);
                        obtain.recycle();
                    }
                }
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        ProfileActivity profileActivity = this.d0;
        if (profileActivity.Z4.n) {
            if (view != profileActivity.Z) {
                aVar = ((e) profileActivity).actionBar;
                if (view == aVar || view == profileActivity.s) {
                    return true;
                }
            } else {
                return true;
            }
        }
        if (view == profileActivity.U) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void k(int i, View view) {
        this.T.b = 0;
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        ProfileActivity profileActivity = this.U;
        try {
            if (view == profileActivity.a && profileActivity.Q) {
                ce9 currentListView = profileActivity.O.getCurrentListView();
                if (profileActivity.O.getTop() == 0) {
                    iArr[1] = i4;
                    currentListView.scrollBy(0, i4);
                }
            }
        } catch (Throwable th) {
            if4.g(th, true);
            ul.e3(new dy8(this, (byte) 1));
        }
    }

    @Override
    public final boolean n(View view, View view2, int i, int i2) {
        if (this.U.N4 != -1 && i == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ProfileActivity profileActivity = this.d0;
        profileActivity.H0 = true;
        hm hmVar = profileActivity.G;
        if (hmVar != null) {
            hmVar.a();
        }
        hm hmVar2 = profileActivity.H;
        if (hmVar2 != null) {
            hmVar2.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ProfileActivity profileActivity = this.d0;
        profileActivity.H0 = false;
        hm hmVar = profileActivity.G;
        if (hmVar != null) {
            hmVar.b();
        }
        hm hmVar2 = profileActivity.H;
        if (hmVar2 != null) {
            hmVar2.b();
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ProfileActivity profileActivity = this.d0;
        profileActivity.J6 = -1;
        profileActivity.X4 = false;
        profileActivity.Y4 = false;
        profileActivity.L1();
    }

    @Override
    public final void onMeasure(int r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ey8.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        ProfileActivity profileActivity = this.d0;
        yl0.d(profileActivity.j7, profileActivity.fragmentView);
        profileActivity.k7.d();
    }

    @Override
    public final void q(View view, View view2, int i, int i2) {
        this.T.b = i;
    }

    @Override
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        a aVar;
        int i4;
        ce9 currentListView;
        int K0;
        int max;
        ProfileActivity profileActivity = this.U;
        if (view == profileActivity.a) {
            int i5 = -1;
            if (profileActivity.N4 != -1 && profileActivity.Q) {
                aVar = ((e) profileActivity).actionBar;
                boolean z = aVar.o0;
                int top = profileActivity.O.getTop();
                boolean z2 = false;
                if (i2 < 0) {
                    if (top <= 0 && (currentListView = profileActivity.O.getCurrentListView()) != null && (K0 = ((l96) currentListView.getLayoutManager()).K0()) != -1) {
                        ef9 L = currentListView.L(K0);
                        if (L != null) {
                            i5 = L.a.getTop();
                        }
                        int paddingTop = currentListView.getPaddingTop();
                        if (i5 != paddingTop || K0 != 0) {
                            if (K0 != 0) {
                                max = i2;
                            } else {
                                max = Math.max(i2, i5 - paddingTop);
                            }
                            iArr[1] = max;
                            currentListView.scrollBy(0, i2);
                            z2 = true;
                        }
                    }
                    if (z) {
                        if (!z2 && top < 0) {
                            iArr[1] = i2 - Math.max(top, i2);
                        } else {
                            iArr[1] = i2;
                        }
                    }
                } else if (z) {
                    ce9 currentListView2 = profileActivity.O.getCurrentListView();
                    iArr[1] = i2;
                    if (top > 0) {
                        iArr[1] = 0;
                    }
                    if (currentListView2 != null && (i4 = iArr[1]) > 0) {
                        currentListView2.scrollBy(0, i4);
                    }
                }
            }
        }
    }

    @Override
    public final void requestLayout() {
        if (this.V) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void onStopNestedScroll(View view) {
    }

    @Override
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
