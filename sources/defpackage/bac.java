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
public abstract class bac extends bn0 {
    public static final int p3 = 0;
    public boolean l3;
    public boolean m3;
    public float n3;
    public final dac o3;

    public bac(dac dacVar, Context context) {
        super(context, null);
        this.o3 = dacVar;
        this.l3 = true;
        this.g1 = true;
        this.j3 = bm.M(200.0f);
    }

    public final void I1(boolean z, ki3 ki3Var) {
        dac dacVar = this.o3;
        dacVar.F = z;
        byte b = 2;
        boolean z2 = true;
        if (!z) {
            if (ki3Var != null) {
                dacVar.G.g1(1, 0);
                if (dacVar.F) {
                    b = 0;
                }
                dacVar.E = b;
                sk3 sk3Var = dacVar.x;
                if (sk3Var != null) {
                    if (b == 0) {
                        z2 = false;
                    }
                    sk3Var.X = z2;
                }
            }
        } else {
            dacVar.G.g1(0, 0);
            if (dacVar.F) {
                b = 0;
            }
            dacVar.E = b;
            sk3 sk3Var2 = dacVar.x;
            if (sk3Var2 != null) {
                if (b == 0) {
                    z2 = false;
                }
                sk3Var2.X = z2;
            }
            if (ki3Var != null) {
                ki3Var.b0();
                ki3Var.invalidate();
            }
        }
        u9c u9cVar = dacVar.F0;
        if (u9cVar != null) {
            u9cVar.forceLayout();
        }
    }

    @Override
    public final boolean L0(View view) {
        if ((view instanceof yl5) && !view.isClickable()) {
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
        dac dacVar = this.o3;
        if (dacVar.d1 != null) {
            canvas.save();
            canvas.translate(dacVar.d1.getLeft(), dacVar.d1.getY());
            dacVar.d1.draw(canvas);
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
        dac dacVar = this.o3;
        if (dacVar.x != null && this.n3 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            dacVar.x.c(canvas, true);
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
            HashSet hashSet = dac.s1;
            dac dacVar = this.o3;
            if (dacVar.getParentLayout() == null || !((ActionBarLayout) dacVar.getParentLayout()).v()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) dacVar).actionBar;
                    aVar.getClass();
                    lg9 adapter = getAdapter();
                    if (dacVar.c != adapter.b()) {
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
            dac dacVar = this.o3;
            if (dacVar.getMessagesController().T1) {
                if (dacVar.y > 0) {
                    this.m3 = true;
                    aVar = ((e) dacVar).actionBar;
                    ((qb6) getLayoutManager()).g1(1, (int) aVar.getTranslationY());
                    this.m3 = false;
                }
                this.l3 = false;
            }
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        qb6 qb6Var;
        int K0;
        float f;
        if (!this.W1) {
            HashSet hashSet = dac.s1;
            dac dacVar = this.o3;
            if (dacVar.getParentLayout() == null || !((ActionBarLayout) dacVar.getParentLayout()).v()) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                if (action == 1 || action == 3) {
                    j9c j9cVar = dacVar.P;
                    if (j9cVar.E != 0 && dacVar.Q.e && j9cVar.i(null, 4) != 0) {
                        dacVar.Q.getClass();
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if ((action == 1 || action == 3) && dacVar.E == 2 && dacVar.y > 0 && (K0 = (qb6Var = (qb6) getLayoutManager()).K0()) == 0) {
                    int paddingTop = getPaddingTop();
                    View m = qb6Var.m(K0);
                    if (joa.l1) {
                        f = 78.0f;
                    } else {
                        f = 72.0f;
                    }
                    int M = (int) (bm.M(f) * 0.85f);
                    int measuredHeight = m.getMeasuredHeight() + (m.getTop() - paddingTop);
                    long currentTimeMillis = System.currentTimeMillis() - dacVar.Z;
                    if (measuredHeight >= M && currentTimeMillis >= 200) {
                        if (dacVar.E != 1) {
                            if (this.n3 == 0.0f) {
                                B0(0, m.getTop() - paddingTop, f73.h);
                            }
                            if (!dacVar.a0) {
                                dacVar.a0 = true;
                                try {
                                    performHapticFeedback(3, 2);
                                } catch (Exception unused) {
                                }
                                sk3 sk3Var = dacVar.x;
                                if (sk3Var != null) {
                                    sk3Var.a(true);
                                }
                            }
                            ((ki3) m).h0();
                            dacVar.E = (byte) 1;
                        }
                    } else {
                        B0(0, measuredHeight, f73.h);
                        dacVar.E = (byte) 2;
                    }
                    float f2 = this.n3;
                    if (f2 != 0.0f) {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, 0.0f);
                        ofFloat.addUpdateListener(new yjb(this, (byte) 12));
                        ofFloat.setDuration(Math.max(100L, ss9.w(this.n3, bm.M(72.0f), 120.0f, 350.0f)));
                        ofFloat.setInterpolator(f73.h);
                        setScrollEnabled(false);
                        ofFloat.addListener(new kcb(this, (byte) 15));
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
    public final void setAdapter(lg9 lg9Var) {
        super.setAdapter(lg9Var);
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
