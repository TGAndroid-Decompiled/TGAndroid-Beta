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
public final class c09 extends jwa implements mr7 {
    public final l99 U;
    public final ProfileActivity V;
    public boolean W;
    public final Paint a0;
    public boolean b0;
    public final ArrayList c0;
    public final ks7 d0;
    public final ProfileActivity e0;

    public c09(ProfileActivity profileActivity, Context context) {
        super(context, null);
        this.e0 = profileActivity;
        this.V = profileActivity;
        this.U = new l99((byte) 3);
        this.a0 = new Paint();
        this.c0 = new ArrayList();
        this.d0 = new ks7((byte) 10);
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c09.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float f;
        gra[] graVarArr;
        gra graVar;
        ProfileActivity profileActivity = this.e0;
        float[] fArr = profileActivity.z6;
        jz8 jz8Var = profileActivity.Z4;
        if (jz8Var.n) {
            return jz8Var.h(motionEvent);
        }
        sy8 sy8Var = profileActivity.O;
        boolean z = false;
        if (sy8Var != null && (graVar = (graVarArr = sy8Var.n0)[0]) != null && graVar.h.getFastScroll() != null && graVarArr[0].h.getFastScroll().n) {
            sy8 sy8Var2 = profileActivity.O;
            if (sy8Var2.d) {
                return sy8Var2.K(motionEvent);
            }
        }
        sy8 sy8Var3 = profileActivity.O;
        if (sy8Var3 == null || !sy8Var3.B(motionEvent)) {
            i39 i39Var = profileActivity.w0;
            if (i39Var != null) {
                boolean z2 = i39Var.g0;
                profileActivity.l2(fArr);
                i39 i39Var2 = profileActivity.w0;
                float x = motionEvent.getX() - fArr[0];
                float y = motionEvent.getY() - fArr[1];
                i39Var2.getClass();
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 0) {
                    float f2 = 2.4166098E-4f;
                    if (actionMasked != 1) {
                        if (actionMasked != 2) {
                            if (actionMasked != 3) {
                                z = i39Var2.g0;
                            }
                        } else if (i39Var2.f0) {
                            VelocityTracker velocityTracker = i39Var2.n0;
                            if (velocityTracker != null) {
                                velocityTracker.addMovement(motionEvent);
                            }
                            if (!i39Var2.g0) {
                                float f3 = x - i39Var2.h0;
                                float f4 = y - i39Var2.i0;
                                float scaledTouchSlop = ViewConfiguration.get(i39Var2.getContext()).getScaledTouchSlop();
                                if (Math.abs(f3) > scaledTouchSlop && Math.abs(f3) > Math.abs(f4) * 1.2f) {
                                    i39Var2.g0 = true;
                                    if (!we6.e(131072)) {
                                        f2 = 0.0f;
                                    }
                                    i39Var2.l0 = f2 + i39Var2.W;
                                    i39Var2.W = 0.0f;
                                    i39Var2.j0 = x;
                                    i39Var2.k0 = motionEvent.getEventTime();
                                    i39Var2.invalidate();
                                } else if (Math.abs(f4) > scaledTouchSlop) {
                                    i39Var2.f0 = false;
                                }
                            } else {
                                float f5 = (-(x - i39Var2.j0)) / i39Var2.a0;
                                i39Var2.U += f5;
                                long eventTime = motionEvent.getEventTime() - i39Var2.k0;
                                if (eventTime > 0) {
                                    float f6 = (float) eventTime;
                                    i39Var2.l0 = bm.U1(i39Var2.l0, f5 / f6, Math.min(1.0f, f6 / 60.0f));
                                }
                                i39Var2.j0 = x;
                                i39Var2.k0 = motionEvent.getEventTime();
                                i39Var2.invalidate();
                            }
                            z = true;
                        }
                    }
                    boolean z3 = i39Var2.g0;
                    if (z3) {
                        if (i39Var2.n0 != null && motionEvent.getActionMasked() == 1) {
                            i39Var2.n0.addMovement(motionEvent);
                            i39Var2.n0.computeCurrentVelocity(1);
                            f = (-i39Var2.n0.getXVelocity()) / i39Var2.a0;
                        } else {
                            f = 0.0f;
                        }
                        if (!we6.e(131072)) {
                            f2 = 0.0f;
                        }
                        i39Var2.W = Utilities.i(f, 0.015707964f, -0.015707964f) - f2;
                        i39Var2.V = AnimationUtils.currentAnimationTimeMillis();
                        i39Var2.invalidate();
                    }
                    i39Var2.g0 = false;
                    i39Var2.f0 = false;
                    VelocityTracker velocityTracker2 = i39Var2.n0;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                        i39Var2.n0 = null;
                    }
                    z = z3;
                } else {
                    i39Var2.g0 = false;
                    boolean b = i39Var2.b(x, y);
                    i39Var2.f0 = b;
                    if (b) {
                        i39Var2.h0 = x;
                        i39Var2.i0 = y;
                        VelocityTracker velocityTracker3 = i39Var2.n0;
                        if (velocityTracker3 == null) {
                            i39Var2.n0 = VelocityTracker.obtain();
                        } else {
                            velocityTracker3.clear();
                        }
                        i39Var2.n0.addMovement(motionEvent);
                        if (i39Var2.getParent() != null) {
                            i39Var2.getParent().requestDisallowInterceptTouchEvent(true);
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
        ProfileActivity profileActivity = this.e0;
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
        this.U.b = 0;
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        ProfileActivity profileActivity = this.V;
        try {
            if (view == profileActivity.a && profileActivity.Q) {
                ag9 currentListView = profileActivity.O.getCurrentListView();
                if (profileActivity.O.getTop() == 0) {
                    iArr[1] = i4;
                    currentListView.scrollBy(0, i4);
                }
            }
        } catch (Throwable th) {
            zf4.g(th, true);
            bm.f3(new b09(this, (byte) 1));
        }
    }

    @Override
    public final boolean n(View view, View view2, int i, int i2) {
        if (this.V.N4 != -1 && i == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ProfileActivity profileActivity = this.e0;
        profileActivity.H0 = true;
        om omVar = profileActivity.G;
        if (omVar != null) {
            omVar.a();
        }
        om omVar2 = profileActivity.H;
        if (omVar2 != null) {
            omVar2.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ProfileActivity profileActivity = this.e0;
        profileActivity.H0 = false;
        om omVar = profileActivity.G;
        if (omVar != null) {
            omVar.b();
        }
        om omVar2 = profileActivity.H;
        if (omVar2 != null) {
            omVar2.b();
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ProfileActivity profileActivity = this.e0;
        profileActivity.J6 = -1;
        profileActivity.X4 = false;
        profileActivity.Y4 = false;
        profileActivity.M1();
    }

    @Override
    public final void onMeasure(int r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c09.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        ProfileActivity profileActivity = this.e0;
        em0.d(profileActivity.j7, profileActivity.fragmentView);
        profileActivity.k7.d();
    }

    @Override
    public final void q(View view, View view2, int i, int i2) {
        this.U.b = i;
    }

    @Override
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        a aVar;
        int i4;
        ag9 currentListView;
        int K0;
        int max;
        ProfileActivity profileActivity = this.V;
        if (view == profileActivity.a) {
            int i5 = -1;
            if (profileActivity.N4 != -1 && profileActivity.Q) {
                aVar = ((e) profileActivity).actionBar;
                boolean z = aVar.o0;
                int top = profileActivity.O.getTop();
                boolean z2 = false;
                if (i2 < 0) {
                    if (top <= 0 && (currentListView = profileActivity.O.getCurrentListView()) != null && (K0 = ((lb6) currentListView.getLayoutManager()).K0()) != -1) {
                        bh9 M = currentListView.M(K0);
                        if (M != null) {
                            i5 = M.a.getTop();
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
                    ag9 currentListView2 = profileActivity.O.getCurrentListView();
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
        if (this.W) {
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
