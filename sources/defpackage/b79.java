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
public final class b79 extends l4b implements vx7 {
    public final mg9 a0;
    public final ProfileActivity b0;
    public boolean c0;
    public final Paint d0;
    public boolean e0;
    public final ArrayList f0;
    public final ku7 g0;
    public final ProfileActivity h0;

    public b79(ProfileActivity profileActivity, Context context) {
        super(context, null);
        this.h0 = profileActivity;
        this.b0 = profileActivity;
        this.a0 = new mg9((byte) 3);
        this.d0 = new Paint();
        this.f0 = new ArrayList();
        this.g0 = new ku7((byte) 11);
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b79.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float f;
        ProfileActivity profileActivity = this.h0;
        float[] fArr = profileActivity.C6;
        j69 j69Var = profileActivity.c5;
        if (j69Var.n) {
            return j69Var.h(motionEvent);
        }
        s59 s59Var = profileActivity.R;
        if (s59Var != null && s59Var.s0()) {
            s59 s59Var2 = profileActivity.R;
            if (s59Var2.a) {
                return s59Var2.J(motionEvent);
            }
        }
        ga9 ga9Var = profileActivity.z0;
        if (ga9Var != null) {
            boolean z = ga9Var.j0;
            profileActivity.s2(fArr);
            ga9 ga9Var2 = profileActivity.z0;
            boolean z2 = false;
            float x = motionEvent.getX() - fArr[0];
            float y = motionEvent.getY() - fArr[1];
            ga9Var2.getClass();
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                float f2 = 2.4166098E-4f;
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked != 3) {
                            z2 = ga9Var2.j0;
                        }
                    } else if (ga9Var2.i0) {
                        VelocityTracker velocityTracker = ga9Var2.q0;
                        if (velocityTracker != null) {
                            velocityTracker.addMovement(motionEvent);
                        }
                        if (!ga9Var2.j0) {
                            float f3 = x - ga9Var2.k0;
                            float f4 = y - ga9Var2.l0;
                            float scaledTouchSlop = ViewConfiguration.get(ga9Var2.getContext()).getScaledTouchSlop();
                            if (Math.abs(f3) > scaledTouchSlop && Math.abs(f3) > Math.abs(f4) * 1.2f) {
                                ga9Var2.j0 = true;
                                if (!fk6.e(131072)) {
                                    f2 = 0.0f;
                                }
                                ga9Var2.o0 = f2 + ga9Var2.c0;
                                ga9Var2.c0 = 0.0f;
                                ga9Var2.m0 = x;
                                ga9Var2.n0 = motionEvent.getEventTime();
                                ga9Var2.invalidate();
                            } else if (Math.abs(f4) > scaledTouchSlop) {
                                ga9Var2.i0 = false;
                            }
                        } else {
                            float f5 = (-(x - ga9Var2.m0)) / ga9Var2.d0;
                            ga9Var2.a0 += f5;
                            long eventTime = motionEvent.getEventTime() - ga9Var2.n0;
                            if (eventTime > 0) {
                                float f6 = (float) eventTime;
                                ga9Var2.o0 = cm.U1(ga9Var2.o0, f5 / f6, Math.min(1.0f, f6 / 60.0f));
                            }
                            ga9Var2.m0 = x;
                            ga9Var2.n0 = motionEvent.getEventTime();
                            ga9Var2.invalidate();
                        }
                        z2 = true;
                    }
                }
                boolean z3 = ga9Var2.j0;
                if (z3) {
                    if (ga9Var2.q0 != null && motionEvent.getActionMasked() == 1) {
                        ga9Var2.q0.addMovement(motionEvent);
                        ga9Var2.q0.computeCurrentVelocity(1);
                        f = (-ga9Var2.q0.getXVelocity()) / ga9Var2.d0;
                    } else {
                        f = 0.0f;
                    }
                    if (!fk6.e(131072)) {
                        f2 = 0.0f;
                    }
                    ga9Var2.c0 = Utilities.i(f, 0.015707964f, -0.015707964f) - f2;
                    ga9Var2.b0 = AnimationUtils.currentAnimationTimeMillis();
                    ga9Var2.invalidate();
                }
                ga9Var2.j0 = false;
                ga9Var2.i0 = false;
                VelocityTracker velocityTracker2 = ga9Var2.q0;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    ga9Var2.q0 = null;
                }
                z2 = z3;
            } else {
                ga9Var2.j0 = false;
                boolean b = ga9Var2.b(x, y);
                ga9Var2.i0 = b;
                if (b) {
                    ga9Var2.k0 = x;
                    ga9Var2.l0 = y;
                    VelocityTracker velocityTracker3 = ga9Var2.q0;
                    if (velocityTracker3 == null) {
                        ga9Var2.q0 = VelocityTracker.obtain();
                    } else {
                        velocityTracker3.clear();
                    }
                    ga9Var2.q0.addMovement(motionEvent);
                    if (ga9Var2.getParent() != null) {
                        ga9Var2.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                }
            }
            if (z2) {
                if (!z) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.setAction(3);
                    super.dispatchTouchEvent(obtain);
                    obtain.recycle();
                }
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        ProfileActivity profileActivity = this.h0;
        if (profileActivity.c5.n) {
            if (view != profileActivity.c0) {
                aVar = ((e) profileActivity).actionBar;
                if (view == aVar || view == profileActivity.s) {
                    return true;
                }
            } else {
                return true;
            }
        }
        if (view == profileActivity.X) {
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
        this.a0.b = 0;
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        ProfileActivity profileActivity = this.b0;
        try {
            if (view == profileActivity.a && profileActivity.T) {
                bn9 currentListView = profileActivity.R.getCurrentListView();
                if (profileActivity.R.getTop() == 0) {
                    iArr[1] = i4;
                    currentListView.scrollBy(0, i4);
                }
            }
        } catch (Throwable th) {
            pj4.g(th, true);
            cm.f3(new a79(this, (byte) 1));
        }
    }

    @Override
    public final boolean n(View view, View view2, int i, int i2) {
        if (this.b0.Q4 != -1 && i == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ProfileActivity profileActivity = this.h0;
        profileActivity.K0 = true;
        pm pmVar = profileActivity.J;
        if (pmVar != null) {
            pmVar.a();
        }
        pm pmVar2 = profileActivity.K;
        if (pmVar2 != null) {
            pmVar2.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ProfileActivity profileActivity = this.h0;
        profileActivity.K0 = false;
        pm pmVar = profileActivity.J;
        if (pmVar != null) {
            pmVar.b();
        }
        pm pmVar2 = profileActivity.K;
        if (pmVar2 != null) {
            pmVar2.b();
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ProfileActivity profileActivity = this.h0;
        profileActivity.M6 = -1;
        profileActivity.a5 = false;
        profileActivity.b5 = false;
        profileActivity.T1();
    }

    @Override
    public final void onMeasure(int r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b79.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        ProfileActivity profileActivity = this.h0;
        um0.d(profileActivity.m7, profileActivity.fragmentView);
        profileActivity.n7.d();
    }

    @Override
    public final void q(View view, View view2, int i, int i2) {
        this.a0.b = i;
    }

    @Override
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        a aVar;
        int i4;
        bn9 currentListView;
        int K0;
        int max;
        ProfileActivity profileActivity = this.b0;
        if (view == profileActivity.a) {
            int i5 = -1;
            if (profileActivity.Q4 != -1 && profileActivity.T) {
                aVar = ((e) profileActivity).actionBar;
                boolean z = aVar.r0;
                int top = profileActivity.R.getTop();
                boolean z2 = false;
                if (i2 < 0) {
                    if (top <= 0 && (currentListView = profileActivity.R.getCurrentListView()) != null && (K0 = ((ug6) currentListView.getLayoutManager()).K0()) != -1) {
                        co9 N = currentListView.N(K0);
                        if (N != null) {
                            i5 = N.a.getTop();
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
                    bn9 currentListView2 = profileActivity.R.getCurrentListView();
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
        if (this.c0) {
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
