package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public abstract class jic extends sn0 {
    public static final int s3 = 0;
    public boolean o3;
    public boolean p3;
    public float q3;
    public final lic r3;

    public jic(lic licVar, Context context) {
        super(context, null);
        this.r3 = licVar;
        this.o3 = true;
        this.j1 = true;
        this.m3 = cm.M(200.0f);
    }

    public final void I1(boolean z, yk3 yk3Var) {
        lic licVar = this.r3;
        licVar.I = z;
        byte b = 2;
        boolean z2 = true;
        if (!z) {
            if (yk3Var != null) {
                licVar.J.g1(1, 0);
                if (licVar.I) {
                    b = 0;
                }
                licVar.H = b;
                fn3 fn3Var = licVar.x;
                if (fn3Var != null) {
                    if (b == 0) {
                        z2 = false;
                    }
                    fn3Var.X = z2;
                }
            }
        } else {
            licVar.J.g1(0, 0);
            if (licVar.I) {
                b = 0;
            }
            licVar.H = b;
            fn3 fn3Var2 = licVar.x;
            if (fn3Var2 != null) {
                if (b == 0) {
                    z2 = false;
                }
                fn3Var2.X = z2;
            }
            if (yk3Var != null) {
                yk3Var.a0();
                yk3Var.invalidate();
            }
        }
        cic cicVar = licVar.I0;
        if (cicVar != null) {
            cicVar.forceLayout();
        }
    }

    @Override
    public final boolean L0(View view) {
        if ((view instanceof qq5) && !view.isClickable()) {
            return false;
        }
        return true;
    }

    @Override
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(this.q3);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        lic licVar = this.r3;
        if (licVar.g1 != null) {
            canvas.save();
            canvas.translate(licVar.g1.getLeft(), licVar.g1.getY());
            licVar.g1.draw(canvas);
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        if (getItemAnimator() != null) {
            getItemAnimator().k();
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (getItemAnimator() != null) {
            getItemAnimator().k();
        }
        if (this.r3.g1 == view) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        lic licVar = this.r3;
        if (licVar.x != null && this.q3 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            licVar.x.c(canvas, true);
            if (paddingTop != 0) {
                canvas.restore();
            }
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (!this.Z1) {
            HashSet hashSet = lic.v1;
            lic licVar = this.r3;
            if (licVar.getParentLayout() == null || !((ActionBarLayout) licVar.getParentLayout()).v()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) licVar).actionBar;
                    aVar.getClass();
                    gn9 adapter = getAdapter();
                    if (licVar.c != adapter.b()) {
                        this.p3 = true;
                        adapter.f();
                        this.p3 = false;
                    }
                }
                return super.onInterceptTouchEvent(motionEvent);
            }
        }
        return false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        a aVar;
        if (this.o3) {
            lic licVar = this.r3;
            if (licVar.getMessagesController().W1) {
                if (licVar.y > 0) {
                    this.p3 = true;
                    aVar = ((e) licVar).actionBar;
                    ((ug6) getLayoutManager()).g1(1, (int) aVar.getTranslationY());
                    this.p3 = false;
                }
                this.o3 = false;
            }
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ug6 ug6Var;
        int K0;
        float f;
        if (!this.Z1) {
            HashSet hashSet = lic.v1;
            lic licVar = this.r3;
            if (licVar.getParentLayout() == null || !((ActionBarLayout) licVar.getParentLayout()).v()) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                if (action == 1 || action == 3) {
                    rhc rhcVar = licVar.S;
                    if (rhcVar.H != 0 && licVar.T.e && rhcVar.i(null, 4) != 0) {
                        licVar.T.getClass();
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if ((action == 1 || action == 3) && licVar.H == 2 && licVar.y > 0 && (K0 = (ug6Var = (ug6) getLayoutManager()).K0()) == 0) {
                    int paddingTop = getPaddingTop();
                    View m = ug6Var.m(K0);
                    if (hwa.l1) {
                        f = 78.0f;
                    } else {
                        f = 72.0f;
                    }
                    int M = (int) (cm.M(f) * 0.85f);
                    int measuredHeight = m.getMeasuredHeight() + (m.getTop() - paddingTop);
                    long currentTimeMillis = System.currentTimeMillis() - licVar.c0;
                    if (measuredHeight >= M && currentTimeMillis >= 200) {
                        if (licVar.H != 1) {
                            if (this.q3 == 0.0f) {
                                C0(0, m.getTop() - paddingTop, i83.h);
                            }
                            if (!licVar.d0) {
                                licVar.d0 = true;
                                try {
                                    performHapticFeedback(3, 2);
                                } catch (Exception unused) {
                                }
                                fn3 fn3Var = licVar.x;
                                if (fn3Var != null) {
                                    fn3Var.a(true);
                                }
                            }
                            ((yk3) m).g0();
                            licVar.H = (byte) 1;
                        }
                    } else {
                        C0(0, measuredHeight, i83.h);
                        licVar.H = (byte) 2;
                    }
                    float f2 = this.q3;
                    if (f2 != 0.0f) {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, 0.0f);
                        ofFloat.addUpdateListener(new grb(this, (byte) 13));
                        ofFloat.setDuration(Math.max(100L, cyb.x(this.q3, cm.M(72.0f), 120.0f, 350.0f)));
                        ofFloat.setInterpolator(i83.h);
                        setScrollEnabled(false);
                        ofFloat.addListener(new ckb(this, (byte) 15));
                        ofFloat.start();
                    }
                }
                return onTouchEvent;
            }
        }
        return false;
    }

    @Override
    public final void removeView(View view) {
        super.removeView(view);
        view.setTranslationY(0.0f);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override
    public final void requestLayout() {
        if (this.p3) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void setAdapter(gn9 gn9Var) {
        super.setAdapter(gn9Var);
        this.o3 = true;
    }

    public final void setViewsOffset(float f) {
        View m;
        this.q3 = f;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setTranslationY(f);
        }
        if (this.G1 != -1 && (m = getLayoutManager().m(this.G1)) != null) {
            int right = m.getRight();
            int bottom = (int) (m.getBottom() + f);
            Rect rect = this.I1;
            rect.set(m.getLeft(), (int) (m.getTop() + f), right, bottom);
            this.F1.setBounds(rect);
        }
        invalidate();
    }
}
