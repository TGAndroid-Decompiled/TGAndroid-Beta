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
public abstract class r4c extends dm0 {
    public static final int o3 = 0;
    public boolean k3;
    public boolean l3;
    public float m3;
    public final t4c n3;

    public r4c(t4c t4cVar, Context context) {
        super(context, null);
        this.n3 = t4cVar;
        this.k3 = true;
        this.g1 = true;
        this.i3 = gl.M(200.0f);
    }

    public final void H1(boolean z, tg3 tg3Var) {
        t4c t4cVar = this.n3;
        t4cVar.F = z;
        byte b = 2;
        boolean z2 = true;
        if (!z) {
            if (tg3Var != null) {
                t4cVar.G.g1(1, 0);
                if (t4cVar.F) {
                    b = 0;
                }
                t4cVar.E = b;
                cj3 cj3Var = t4cVar.x;
                if (cj3Var != null) {
                    if (b == 0) {
                        z2 = false;
                    }
                    cj3Var.X = z2;
                }
            }
        } else {
            t4cVar.G.g1(0, 0);
            if (t4cVar.F) {
                b = 0;
            }
            t4cVar.E = b;
            cj3 cj3Var2 = t4cVar.x;
            if (cj3Var2 != null) {
                if (b == 0) {
                    z2 = false;
                }
                cj3Var2.X = z2;
            }
            if (tg3Var != null) {
                tg3Var.c0();
                tg3Var.invalidate();
            }
        }
        j4c j4cVar = t4cVar.F0;
        if (j4cVar != null) {
            j4cVar.forceLayout();
        }
    }

    @Override
    public final boolean J0(View view) {
        if ((view instanceof li5) && !view.isClickable()) {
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
        t4c t4cVar = this.n3;
        if (t4cVar.d1 != null) {
            canvas.save();
            canvas.translate(t4cVar.d1.getLeft(), t4cVar.d1.getY());
            t4cVar.d1.draw(canvas);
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
        t4c t4cVar = this.n3;
        if (t4cVar.x != null && this.m3 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            t4cVar.x.c(canvas, true);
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
            HashSet hashSet = t4c.s1;
            t4c t4cVar = this.n3;
            if (t4cVar.getParentLayout() == null || !((ActionBarLayout) t4cVar.getParentLayout()).w()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) t4cVar).actionBar;
                    aVar.getClass();
                    yb9 adapter = getAdapter();
                    if (t4cVar.c != adapter.b()) {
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
            t4c t4cVar = this.n3;
            if (t4cVar.getMessagesController().R1) {
                if (t4cVar.y > 0) {
                    this.l3 = true;
                    aVar = ((e) t4cVar).actionBar;
                    ((a86) getLayoutManager()).g1(1, (int) aVar.getTranslationY());
                    this.l3 = false;
                }
                this.k3 = false;
            }
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a86 a86Var;
        int K0;
        float f;
        if (!this.W1) {
            HashSet hashSet = t4c.s1;
            t4c t4cVar = this.n3;
            if (t4cVar.getParentLayout() == null || !((ActionBarLayout) t4cVar.getParentLayout()).w()) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                if (action == 1 || action == 3) {
                    y3c y3cVar = t4cVar.P;
                    if (y3cVar.E != 0 && t4cVar.Q.e && y3cVar.i(null, 4) != 0) {
                        t4cVar.Q.getClass();
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if ((action == 1 || action == 3) && t4cVar.E == 2 && t4cVar.y > 0 && (K0 = (a86Var = (a86) getLayoutManager()).K0()) == 0) {
                    int paddingTop = getPaddingTop();
                    View m = a86Var.m(K0);
                    if (sja.l1) {
                        f = 78.0f;
                    } else {
                        f = 72.0f;
                    }
                    int M = (int) (gl.M(f) * 0.85f);
                    int measuredHeight = m.getMeasuredHeight() + (m.getTop() - paddingTop);
                    long currentTimeMillis = System.currentTimeMillis() - t4cVar.Z;
                    if (measuredHeight >= M && currentTimeMillis >= 200) {
                        if (t4cVar.E != 1) {
                            if (this.m3 == 0.0f) {
                                A0(0, m.getTop() - paddingTop, q53.h);
                            }
                            if (!t4cVar.a0) {
                                t4cVar.a0 = true;
                                try {
                                    performHapticFeedback(3, 2);
                                } catch (Exception unused) {
                                }
                                cj3 cj3Var = t4cVar.x;
                                if (cj3Var != null) {
                                    cj3Var.a(true);
                                }
                            }
                            ((tg3) m).i0();
                            t4cVar.E = (byte) 1;
                        }
                    } else {
                        A0(0, measuredHeight, q53.h);
                        t4cVar.E = (byte) 2;
                    }
                    float f2 = this.m3;
                    if (f2 != 0.0f) {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, 0.0f);
                        ofFloat.addUpdateListener(new v1c(this, (byte) 4));
                        ofFloat.setDuration(Math.max(100L, jm9.x(this.m3, gl.M(72.0f), 120.0f, 350.0f)));
                        ofFloat.setInterpolator(q53.h);
                        setScrollEnabled(false);
                        ofFloat.addListener(new neb(this, (byte) 7));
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
    public final void setAdapter(yb9 yb9Var) {
        super.setAdapter(yb9Var);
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
