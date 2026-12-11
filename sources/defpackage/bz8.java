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
public final class bz8 extends bva implements qq7 {
    public final k89 T;
    public final ProfileActivity U;
    public boolean V;
    public final Paint W;
    public boolean a0;
    public final ArrayList b0;
    public final or7 c0;
    public final ProfileActivity d0;

    public bz8(ProfileActivity profileActivity, Context context) {
        super(context, null);
        this.d0 = profileActivity;
        this.U = profileActivity;
        this.T = new k89((byte) 3);
        this.W = new Paint();
        this.b0 = new ArrayList();
        this.c0 = new or7((byte) 10);
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bz8.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float f;
        ypa[] ypaVarArr;
        ypa ypaVar;
        ProfileActivity profileActivity = this.d0;
        float[] fArr = profileActivity.z6;
        jy8 jy8Var = profileActivity.Z4;
        if (jy8Var.n) {
            return jy8Var.h(motionEvent);
        }
        sx8 sx8Var = profileActivity.O;
        boolean z = false;
        if (sx8Var != null && (ypaVar = (ypaVarArr = sx8Var.n0)[0]) != null && ypaVar.h.getFastScroll() != null && ypaVarArr[0].h.getFastScroll().n) {
            sx8 sx8Var2 = profileActivity.O;
            if (sx8Var2.d) {
                return sx8Var2.K(motionEvent);
            }
        }
        sx8 sx8Var3 = profileActivity.O;
        if (sx8Var3 == null || !sx8Var3.B(motionEvent)) {
            f29 f29Var = profileActivity.w0;
            if (f29Var != null) {
                boolean z2 = f29Var.g0;
                profileActivity.l2(fArr);
                f29 f29Var2 = profileActivity.w0;
                float x = motionEvent.getX() - fArr[0];
                float y = motionEvent.getY() - fArr[1];
                f29Var2.getClass();
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 0) {
                    float f2 = 2.4166098E-4f;
                    if (actionMasked != 1) {
                        if (actionMasked != 2) {
                            if (actionMasked != 3) {
                                z = f29Var2.g0;
                            }
                        } else if (f29Var2.f0) {
                            VelocityTracker velocityTracker = f29Var2.n0;
                            if (velocityTracker != null) {
                                velocityTracker.addMovement(motionEvent);
                            }
                            if (!f29Var2.g0) {
                                float f3 = x - f29Var2.h0;
                                float f4 = y - f29Var2.i0;
                                float scaledTouchSlop = ViewConfiguration.get(f29Var2.getContext()).getScaledTouchSlop();
                                if (Math.abs(f3) > scaledTouchSlop && Math.abs(f3) > Math.abs(f4) * 1.2f) {
                                    f29Var2.g0 = true;
                                    if (!ae6.e(131072)) {
                                        f2 = 0.0f;
                                    }
                                    f29Var2.l0 = f2 + f29Var2.W;
                                    f29Var2.W = 0.0f;
                                    f29Var2.j0 = x;
                                    f29Var2.k0 = motionEvent.getEventTime();
                                    f29Var2.invalidate();
                                } else if (Math.abs(f4) > scaledTouchSlop) {
                                    f29Var2.f0 = false;
                                }
                            } else {
                                float f5 = (-(x - f29Var2.j0)) / f29Var2.a0;
                                f29Var2.U += f5;
                                long eventTime = motionEvent.getEventTime() - f29Var2.k0;
                                if (eventTime > 0) {
                                    float f6 = (float) eventTime;
                                    f29Var2.l0 = am.U1(f29Var2.l0, f5 / f6, Math.min(1.0f, f6 / 60.0f));
                                }
                                f29Var2.j0 = x;
                                f29Var2.k0 = motionEvent.getEventTime();
                                f29Var2.invalidate();
                            }
                            z = true;
                        }
                    }
                    boolean z3 = f29Var2.g0;
                    if (z3) {
                        if (f29Var2.n0 != null && motionEvent.getActionMasked() == 1) {
                            f29Var2.n0.addMovement(motionEvent);
                            f29Var2.n0.computeCurrentVelocity(1);
                            f = (-f29Var2.n0.getXVelocity()) / f29Var2.a0;
                        } else {
                            f = 0.0f;
                        }
                        if (!ae6.e(131072)) {
                            f2 = 0.0f;
                        }
                        f29Var2.W = Utilities.i(f, 0.015707964f, -0.015707964f) - f2;
                        f29Var2.V = AnimationUtils.currentAnimationTimeMillis();
                        f29Var2.invalidate();
                    }
                    f29Var2.g0 = false;
                    f29Var2.f0 = false;
                    VelocityTracker velocityTracker2 = f29Var2.n0;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                        f29Var2.n0 = null;
                    }
                    z = z3;
                } else {
                    f29Var2.g0 = false;
                    boolean b = f29Var2.b(x, y);
                    f29Var2.f0 = b;
                    if (b) {
                        f29Var2.h0 = x;
                        f29Var2.i0 = y;
                        VelocityTracker velocityTracker3 = f29Var2.n0;
                        if (velocityTracker3 == null) {
                            f29Var2.n0 = VelocityTracker.obtain();
                        } else {
                            velocityTracker3.clear();
                        }
                        f29Var2.n0.addMovement(motionEvent);
                        if (f29Var2.getParent() != null) {
                            f29Var2.getParent().requestDisallowInterceptTouchEvent(true);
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
                ye9 currentListView = profileActivity.O.getCurrentListView();
                if (profileActivity.O.getTop() == 0) {
                    iArr[1] = i4;
                    currentListView.scrollBy(0, i4);
                }
            }
        } catch (Throwable th) {
            lf4.g(th, true);
            am.f3(new az8(this, (byte) 1));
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
        nm nmVar = profileActivity.G;
        if (nmVar != null) {
            nmVar.a();
        }
        nm nmVar2 = profileActivity.H;
        if (nmVar2 != null) {
            nmVar2.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ProfileActivity profileActivity = this.d0;
        profileActivity.H0 = false;
        nm nmVar = profileActivity.G;
        if (nmVar != null) {
            nmVar.b();
        }
        nm nmVar2 = profileActivity.H;
        if (nmVar2 != null) {
            nmVar2.b();
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ProfileActivity profileActivity = this.d0;
        profileActivity.J6 = -1;
        profileActivity.X4 = false;
        profileActivity.Y4 = false;
        profileActivity.M1();
    }

    @Override
    public final void onMeasure(int r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bz8.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        ProfileActivity profileActivity = this.d0;
        em0.d(profileActivity.j7, profileActivity.fragmentView);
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
        ye9 currentListView;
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
                    if (top <= 0 && (currentListView = profileActivity.O.getCurrentListView()) != null && (K0 = ((pa6) currentListView.getLayoutManager()).K0()) != -1) {
                        zf9 L = currentListView.L(K0);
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
                    ye9 currentListView2 = profileActivity.O.getCurrentListView();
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
