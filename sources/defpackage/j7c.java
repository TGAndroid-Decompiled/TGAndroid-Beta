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
public abstract class j7c extends vm0 {
    public static final int p3 = 0;
    public boolean l3;
    public boolean m3;
    public float n3;
    public final l7c o3;

    public j7c(l7c l7cVar, Context context) {
        super(context, null);
        this.o3 = l7cVar;
        this.l3 = true;
        this.g1 = true;
        this.j3 = ul.M(200.0f);
    }

    public final void I1(boolean z, sh3 sh3Var) {
        l7c l7cVar = this.o3;
        l7cVar.F = z;
        byte b = 2;
        boolean z2 = true;
        if (!z) {
            if (sh3Var != null) {
                l7cVar.G.g1(1, 0);
                if (l7cVar.F) {
                    b = 0;
                }
                l7cVar.E = b;
                bk3 bk3Var = l7cVar.x;
                if (bk3Var != null) {
                    if (b == 0) {
                        z2 = false;
                    }
                    bk3Var.X = z2;
                }
            }
        } else {
            l7cVar.G.g1(0, 0);
            if (l7cVar.F) {
                b = 0;
            }
            l7cVar.E = b;
            bk3 bk3Var2 = l7cVar.x;
            if (bk3Var2 != null) {
                if (b == 0) {
                    z2 = false;
                }
                bk3Var2.X = z2;
            }
            if (sh3Var != null) {
                sh3Var.c0();
                sh3Var.invalidate();
            }
        }
        c7c c7cVar = l7cVar.F0;
        if (c7cVar != null) {
            c7cVar.forceLayout();
        }
    }

    @Override
    public final boolean K0(View view) {
        if ((view instanceof vj5) && !view.isClickable()) {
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
        l7c l7cVar = this.o3;
        if (l7cVar.d1 != null) {
            canvas.save();
            canvas.translate(l7cVar.d1.getLeft(), l7cVar.d1.getY());
            l7cVar.d1.draw(canvas);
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
        l7c l7cVar = this.o3;
        if (l7cVar.x != null && this.n3 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            l7cVar.x.c(canvas, true);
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
            HashSet hashSet = l7c.s1;
            l7c l7cVar = this.o3;
            if (l7cVar.getParentLayout() == null || !((ActionBarLayout) l7cVar.getParentLayout()).w()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) l7cVar).actionBar;
                    aVar.getClass();
                    ie9 adapter = getAdapter();
                    if (l7cVar.c != adapter.b()) {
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
            l7c l7cVar = this.o3;
            if (l7cVar.getMessagesController().T1) {
                if (l7cVar.y > 0) {
                    this.m3 = true;
                    aVar = ((e) l7cVar).actionBar;
                    ((l96) getLayoutManager()).g1(1, (int) aVar.getTranslationY());
                    this.m3 = false;
                }
                this.l3 = false;
            }
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        l96 l96Var;
        int K0;
        float f;
        if (!this.W1) {
            HashSet hashSet = l7c.s1;
            l7c l7cVar = this.o3;
            if (l7cVar.getParentLayout() == null || !((ActionBarLayout) l7cVar.getParentLayout()).w()) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                if (action == 1 || action == 3) {
                    r6c r6cVar = l7cVar.P;
                    if (r6cVar.E != 0 && l7cVar.Q.e && r6cVar.i(null, 4) != 0) {
                        l7cVar.Q.getClass();
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if ((action == 1 || action == 3) && l7cVar.E == 2 && l7cVar.y > 0 && (K0 = (l96Var = (l96) getLayoutManager()).K0()) == 0) {
                    int paddingTop = getPaddingTop();
                    View m = l96Var.m(K0);
                    if (fma.k1) {
                        f = 78.0f;
                    } else {
                        f = 72.0f;
                    }
                    int M = (int) (ul.M(f) * 0.85f);
                    int measuredHeight = m.getMeasuredHeight() + (m.getTop() - paddingTop);
                    long currentTimeMillis = System.currentTimeMillis() - l7cVar.Z;
                    if (measuredHeight >= M && currentTimeMillis >= 200) {
                        if (l7cVar.E != 1) {
                            if (this.n3 == 0.0f) {
                                A0(0, m.getTop() - paddingTop, n63.h);
                            }
                            if (!l7cVar.a0) {
                                l7cVar.a0 = true;
                                try {
                                    performHapticFeedback(3, 2);
                                } catch (Exception unused) {
                                }
                                bk3 bk3Var = l7cVar.x;
                                if (bk3Var != null) {
                                    bk3Var.a(true);
                                }
                            }
                            ((sh3) m).i0();
                            l7cVar.E = (byte) 1;
                        }
                    } else {
                        A0(0, measuredHeight, n63.h);
                        l7cVar.E = (byte) 2;
                    }
                    float f2 = this.n3;
                    if (f2 != 0.0f) {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, 0.0f);
                        ofFloat.addUpdateListener(new dxb(this, (byte) 8));
                        ofFloat.setDuration(Math.max(100L, to9.x(this.n3, ul.M(72.0f), 120.0f, 350.0f)));
                        ofFloat.setInterpolator(n63.h);
                        setScrollEnabled(false);
                        ofFloat.addListener(new tcb(this, (byte) 11));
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
    public final void setAdapter(ie9 ie9Var) {
        super.setAdapter(ie9Var);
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
