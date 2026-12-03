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
public abstract class o5c extends pm0 {
    public static final int o3 = 0;
    public boolean k3;
    public boolean l3;
    public float m3;
    public final q5c n3;

    public o5c(q5c q5cVar, Context context) {
        super(context, null);
        this.n3 = q5cVar;
        this.k3 = true;
        this.g1 = true;
        this.i3 = ol.M(200.0f);
    }

    public final void I1(boolean z, mh3 mh3Var) {
        q5c q5cVar = this.n3;
        q5cVar.F = z;
        byte b = 2;
        boolean z2 = true;
        if (!z) {
            if (mh3Var != null) {
                q5cVar.G.g1(1, 0);
                if (q5cVar.F) {
                    b = 0;
                }
                q5cVar.E = b;
                vj3 vj3Var = q5cVar.x;
                if (vj3Var != null) {
                    if (b == 0) {
                        z2 = false;
                    }
                    vj3Var.X = z2;
                }
            }
        } else {
            q5cVar.G.g1(0, 0);
            if (q5cVar.F) {
                b = 0;
            }
            q5cVar.E = b;
            vj3 vj3Var2 = q5cVar.x;
            if (vj3Var2 != null) {
                if (b == 0) {
                    z2 = false;
                }
                vj3Var2.X = z2;
            }
            if (mh3Var != null) {
                mh3Var.d0();
                mh3Var.invalidate();
            }
        }
        g5c g5cVar = q5cVar.F0;
        if (g5cVar != null) {
            g5cVar.forceLayout();
        }
    }

    @Override
    public final boolean J0(View view) {
        if ((view instanceof fj5) && !view.isClickable()) {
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
        q5c q5cVar = this.n3;
        if (q5cVar.d1 != null) {
            canvas.save();
            canvas.translate(q5cVar.d1.getLeft(), q5cVar.d1.getY());
            q5cVar.d1.draw(canvas);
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
        q5c q5cVar = this.n3;
        if (q5cVar.x != null && this.m3 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            q5cVar.x.c(canvas, true);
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
            HashSet hashSet = q5c.s1;
            q5c q5cVar = this.n3;
            if (q5cVar.getParentLayout() == null || !((ActionBarLayout) q5cVar.getParentLayout()).w()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) q5cVar).actionBar;
                    aVar.getClass();
                    rc9 adapter = getAdapter();
                    if (q5cVar.c != adapter.b()) {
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
            q5c q5cVar = this.n3;
            if (q5cVar.getMessagesController().R1) {
                if (q5cVar.y > 0) {
                    this.l3 = true;
                    aVar = ((e) q5cVar).actionBar;
                    ((u86) getLayoutManager()).g1(1, (int) aVar.getTranslationY());
                    this.l3 = false;
                }
                this.k3 = false;
            }
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        u86 u86Var;
        int K0;
        float f;
        if (!this.W1) {
            HashSet hashSet = q5c.s1;
            q5c q5cVar = this.n3;
            if (q5cVar.getParentLayout() == null || !((ActionBarLayout) q5cVar.getParentLayout()).w()) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                if (action == 1 || action == 3) {
                    v4c v4cVar = q5cVar.P;
                    if (v4cVar.E != 0 && q5cVar.Q.e && v4cVar.i(null, 4) != 0) {
                        q5cVar.Q.getClass();
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if ((action == 1 || action == 3) && q5cVar.E == 2 && q5cVar.y > 0 && (K0 = (u86Var = (u86) getLayoutManager()).K0()) == 0) {
                    int paddingTop = getPaddingTop();
                    View m = u86Var.m(K0);
                    if (lka.k1) {
                        f = 78.0f;
                    } else {
                        f = 72.0f;
                    }
                    int M = (int) (ol.M(f) * 0.85f);
                    int measuredHeight = m.getMeasuredHeight() + (m.getTop() - paddingTop);
                    long currentTimeMillis = System.currentTimeMillis() - q5cVar.Z;
                    if (measuredHeight >= M && currentTimeMillis >= 200) {
                        if (q5cVar.E != 1) {
                            if (this.m3 == 0.0f) {
                                A0(0, m.getTop() - paddingTop, j63.h);
                            }
                            if (!q5cVar.a0) {
                                q5cVar.a0 = true;
                                try {
                                    performHapticFeedback(3, 2);
                                } catch (Exception unused) {
                                }
                                vj3 vj3Var = q5cVar.x;
                                if (vj3Var != null) {
                                    vj3Var.a(true);
                                }
                            }
                            ((mh3) m).j0();
                            q5cVar.E = (byte) 1;
                        }
                    } else {
                        A0(0, measuredHeight, j63.h);
                        q5cVar.E = (byte) 2;
                    }
                    float f2 = this.m3;
                    if (f2 != 0.0f) {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, 0.0f);
                        ofFloat.addUpdateListener(new s2c(this, (byte) 4));
                        ofFloat.setDuration(Math.max(100L, cn9.x(this.m3, ol.M(72.0f), 120.0f, 350.0f)));
                        ofFloat.setInterpolator(j63.h);
                        setScrollEnabled(false);
                        ofFloat.addListener(new jfb(this, (byte) 7));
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
    public final void setAdapter(rc9 rc9Var) {
        super.setAdapter(rc9Var);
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
