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
public abstract class q9c extends bn0 {
    public static final int p3 = 0;
    public boolean l3;
    public boolean m3;
    public float n3;
    public final s9c o3;

    public q9c(s9c s9cVar, Context context) {
        super(context, null);
        this.o3 = s9cVar;
        this.l3 = true;
        this.g1 = true;
        this.j3 = bm.M(200.0f);
    }

    public final void I1(boolean z, ji3 ji3Var) {
        s9c s9cVar = this.o3;
        s9cVar.F = z;
        byte b = 2;
        boolean z2 = true;
        if (!z) {
            if (ji3Var != null) {
                s9cVar.G.g1(1, 0);
                if (s9cVar.F) {
                    b = 0;
                }
                s9cVar.E = b;
                rk3 rk3Var = s9cVar.x;
                if (rk3Var != null) {
                    if (b == 0) {
                        z2 = false;
                    }
                    rk3Var.X = z2;
                }
            }
        } else {
            s9cVar.G.g1(0, 0);
            if (s9cVar.F) {
                b = 0;
            }
            s9cVar.E = b;
            rk3 rk3Var2 = s9cVar.x;
            if (rk3Var2 != null) {
                if (b == 0) {
                    z2 = false;
                }
                rk3Var2.X = z2;
            }
            if (ji3Var != null) {
                ji3Var.b0();
                ji3Var.invalidate();
            }
        }
        j9c j9cVar = s9cVar.F0;
        if (j9cVar != null) {
            j9cVar.forceLayout();
        }
    }

    @Override
    public final boolean L0(View view) {
        if ((view instanceof tl5) && !view.isClickable()) {
            return false;
        }
        return true;
    }

    @Override
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(this.n3);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        s9c s9cVar = this.o3;
        if (s9cVar.d1 != null) {
            canvas.save();
            canvas.translate(s9cVar.d1.getLeft(), s9cVar.d1.getY());
            s9cVar.d1.draw(canvas);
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
        if (this.o3.d1 == view) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        s9c s9cVar = this.o3;
        if (s9cVar.x != null && this.n3 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            s9cVar.x.c(canvas, true);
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
            HashSet hashSet = s9c.s1;
            s9c s9cVar = this.o3;
            if (s9cVar.getParentLayout() == null || !((ActionBarLayout) s9cVar.getParentLayout()).v()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) s9cVar).actionBar;
                    aVar.getClass();
                    fg9 adapter = getAdapter();
                    if (s9cVar.c != adapter.b()) {
                        this.m3 = true;
                        adapter.f();
                        this.m3 = false;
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
        if (this.l3) {
            s9c s9cVar = this.o3;
            if (s9cVar.getMessagesController().T1) {
                if (s9cVar.y > 0) {
                    this.m3 = true;
                    aVar = ((e) s9cVar).actionBar;
                    ((lb6) getLayoutManager()).g1(1, (int) aVar.getTranslationY());
                    this.m3 = false;
                }
                this.l3 = false;
            }
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        lb6 lb6Var;
        int K0;
        float f;
        if (!this.W1) {
            HashSet hashSet = s9c.s1;
            s9c s9cVar = this.o3;
            if (s9cVar.getParentLayout() == null || !((ActionBarLayout) s9cVar.getParentLayout()).v()) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                if (action == 1 || action == 3) {
                    y8c y8cVar = s9cVar.P;
                    if (y8cVar.E != 0 && s9cVar.Q.e && y8cVar.i(null, 4) != 0) {
                        s9cVar.Q.getClass();
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if ((action == 1 || action == 3) && s9cVar.E == 2 && s9cVar.y > 0 && (K0 = (lb6Var = (lb6) getLayoutManager()).K0()) == 0) {
                    int paddingTop = getPaddingTop();
                    View m = lb6Var.m(K0);
                    if (doa.l1) {
                        f = 78.0f;
                    } else {
                        f = 72.0f;
                    }
                    int M = (int) (bm.M(f) * 0.85f);
                    int measuredHeight = m.getMeasuredHeight() + (m.getTop() - paddingTop);
                    long currentTimeMillis = System.currentTimeMillis() - s9cVar.Z;
                    if (measuredHeight >= M && currentTimeMillis >= 200) {
                        if (s9cVar.E != 1) {
                            if (this.n3 == 0.0f) {
                                B0(0, m.getTop() - paddingTop, f73.h);
                            }
                            if (!s9cVar.a0) {
                                s9cVar.a0 = true;
                                try {
                                    performHapticFeedback(3, 2);
                                } catch (Exception unused) {
                                }
                                rk3 rk3Var = s9cVar.x;
                                if (rk3Var != null) {
                                    rk3Var.a(true);
                                }
                            }
                            ((ji3) m).h0();
                            s9cVar.E = (byte) 1;
                        }
                    } else {
                        B0(0, measuredHeight, f73.h);
                        s9cVar.E = (byte) 2;
                    }
                    float f2 = this.n3;
                    if (f2 != 0.0f) {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, 0.0f);
                        ofFloat.addUpdateListener(new mjb(this, (byte) 12));
                        ofFloat.setDuration(Math.max(100L, ms9.w(this.n3, bm.M(72.0f), 120.0f, 350.0f)));
                        ofFloat.setInterpolator(f73.h);
                        setScrollEnabled(false);
                        ofFloat.addListener(new ecb(this, (byte) 15));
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
        if (this.m3) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void setAdapter(fg9 fg9Var) {
        super.setAdapter(fg9Var);
        this.l3 = true;
    }

    public final void setViewsOffset(float f) {
        View m;
        this.n3 = f;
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
