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
public abstract class qcc extends zm0 {
    public static final int o3 = 0;
    public boolean k3;
    public boolean l3;
    public float m3;
    public final scc n3;

    public qcc(scc sccVar, Context context) {
        super(context, null);
        this.n3 = sccVar;
        this.k3 = true;
        this.g1 = true;
        this.i3 = bm.M(200.0f);
    }

    public final void J1(boolean z, ii3 ii3Var) {
        scc sccVar = this.n3;
        sccVar.F = z;
        byte b = 2;
        boolean z2 = true;
        if (!z) {
            if (ii3Var != null) {
                sccVar.G.g1(1, 0);
                if (sccVar.F) {
                    b = 0;
                }
                sccVar.E = b;
                rk3 rk3Var = sccVar.x;
                if (rk3Var != null) {
                    if (b == 0) {
                        z2 = false;
                    }
                    rk3Var.X = z2;
                }
            }
        } else {
            sccVar.G.g1(0, 0);
            if (sccVar.F) {
                b = 0;
            }
            sccVar.E = b;
            rk3 rk3Var2 = sccVar.x;
            if (rk3Var2 != null) {
                if (b == 0) {
                    z2 = false;
                }
                rk3Var2.X = z2;
            }
            if (ii3Var != null) {
                ii3Var.a0();
                ii3Var.invalidate();
            }
        }
        jcc jccVar = sccVar.F0;
        if (jccVar != null) {
            jccVar.forceLayout();
        }
    }

    @Override
    public final boolean M0(View view) {
        if ((view instanceof jm5) && !view.isClickable()) {
            return false;
        }
        return true;
    }

    @Override
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(this.m3);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        scc sccVar = this.n3;
        if (sccVar.d1 != null) {
            canvas.save();
            canvas.translate(sccVar.d1.getLeft(), sccVar.d1.getY());
            sccVar.d1.draw(canvas);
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
        if (this.n3.d1 == view) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        scc sccVar = this.n3;
        if (sccVar.x != null && this.m3 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            sccVar.x.c(canvas, true);
            if (paddingTop != 0) {
                canvas.restore();
            }
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (!this.W1) {
            HashSet hashSet = scc.s1;
            scc sccVar = this.n3;
            if (sccVar.getParentLayout() == null || !((ActionBarLayout) sccVar.getParentLayout()).v()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) sccVar).actionBar;
                    aVar.getClass();
                    gi9 adapter = getAdapter();
                    if (sccVar.c != adapter.b()) {
                        this.l3 = true;
                        adapter.f();
                        this.l3 = false;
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
        if (this.k3) {
            scc sccVar = this.n3;
            if (sccVar.getMessagesController().T1) {
                if (sccVar.y > 0) {
                    this.l3 = true;
                    aVar = ((e) sccVar).actionBar;
                    ((cc6) getLayoutManager()).g1(1, (int) aVar.getTranslationY());
                    this.l3 = false;
                }
                this.k3 = false;
            }
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        cc6 cc6Var;
        int K0;
        float f;
        if (!this.W1) {
            HashSet hashSet = scc.s1;
            scc sccVar = this.n3;
            if (sccVar.getParentLayout() == null || !((ActionBarLayout) sccVar.getParentLayout()).v()) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                if (action == 1 || action == 3) {
                    ybc ybcVar = sccVar.P;
                    if (ybcVar.E != 0 && sccVar.Q.e && ybcVar.i(null, 4) != 0) {
                        sccVar.Q.getClass();
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if ((action == 1 || action == 3) && sccVar.E == 2 && sccVar.y > 0 && (K0 = (cc6Var = (cc6) getLayoutManager()).K0()) == 0) {
                    int paddingTop = getPaddingTop();
                    View m = cc6Var.m(K0);
                    if (hqa.m1) {
                        f = 78.0f;
                    } else {
                        f = 72.0f;
                    }
                    int M = (int) (bm.M(f) * 0.85f);
                    int measuredHeight = m.getMeasuredHeight() + (m.getTop() - paddingTop);
                    long currentTimeMillis = System.currentTimeMillis() - sccVar.Z;
                    if (measuredHeight >= M && currentTimeMillis >= 200) {
                        if (sccVar.E != 1) {
                            if (this.m3 == 0.0f) {
                                C0(0, m.getTop() - paddingTop, a73.h);
                            }
                            if (!sccVar.a0) {
                                sccVar.a0 = true;
                                try {
                                    performHapticFeedback(3, 2);
                                } catch (Exception unused) {
                                }
                                rk3 rk3Var = sccVar.x;
                                if (rk3Var != null) {
                                    rk3Var.a(true);
                                }
                            }
                            ((ii3) m).g0();
                            sccVar.E = (byte) 1;
                        }
                    } else {
                        C0(0, measuredHeight, a73.h);
                        sccVar.E = (byte) 2;
                    }
                    float f2 = this.m3;
                    if (f2 != 0.0f) {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, 0.0f);
                        ofFloat.addUpdateListener(new wlb(this, (byte) 12));
                        ofFloat.setDuration(Math.max(100L, nu9.x(this.m3, bm.M(72.0f), 120.0f, 350.0f)));
                        ofFloat.setInterpolator(a73.h);
                        setScrollEnabled(false);
                        ofFloat.addListener(new eeb(this, (byte) 15));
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
        if (this.l3) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void setAdapter(gi9 gi9Var) {
        super.setAdapter(gi9Var);
        this.k3 = true;
    }

    public final void setViewsOffset(float f) {
        View m;
        this.m3 = f;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setTranslationY(f);
        }
        if (this.D1 != -1 && (m = getLayoutManager().m(this.D1)) != null) {
            int right = m.getRight();
            int bottom = (int) (m.getBottom() + f);
            Rect rect = this.F1;
            rect.set(m.getLeft(), (int) (m.getTop() + f), right, bottom);
            this.C1.setBounds(rect);
        }
        invalidate();
    }
}
