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
public abstract class p5c extends pm0 {
    public static final int o3 = 0;
    public boolean k3;
    public boolean l3;
    public float m3;
    public final r5c n3;

    public p5c(r5c r5cVar, Context context) {
        super(context, null);
        this.n3 = r5cVar;
        this.k3 = true;
        this.g1 = true;
        this.i3 = ol.M(200.0f);
    }

    public final void I1(boolean z, mh3 mh3Var) {
        r5c r5cVar = this.n3;
        r5cVar.F = z;
        byte b = 2;
        boolean z2 = true;
        if (!z) {
            if (mh3Var != null) {
                r5cVar.G.g1(1, 0);
                if (r5cVar.F) {
                    b = 0;
                }
                r5cVar.E = b;
                vj3 vj3Var = r5cVar.x;
                if (vj3Var != null) {
                    if (b == 0) {
                        z2 = false;
                    }
                    vj3Var.X = z2;
                }
            }
        } else {
            r5cVar.G.g1(0, 0);
            if (r5cVar.F) {
                b = 0;
            }
            r5cVar.E = b;
            vj3 vj3Var2 = r5cVar.x;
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
        h5c h5cVar = r5cVar.F0;
        if (h5cVar != null) {
            h5cVar.forceLayout();
        }
    }

    @Override
    public final boolean J0(View view) {
        if ((view instanceof gj5) && !view.isClickable()) {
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
        r5c r5cVar = this.n3;
        if (r5cVar.d1 != null) {
            canvas.save();
            canvas.translate(r5cVar.d1.getLeft(), r5cVar.d1.getY());
            r5cVar.d1.draw(canvas);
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
        r5c r5cVar = this.n3;
        if (r5cVar.x != null && this.m3 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            r5cVar.x.c(canvas, true);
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
            HashSet hashSet = r5c.s1;
            r5c r5cVar = this.n3;
            if (r5cVar.getParentLayout() == null || !((ActionBarLayout) r5cVar.getParentLayout()).w()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) r5cVar).actionBar;
                    aVar.getClass();
                    sc9 adapter = getAdapter();
                    if (r5cVar.c != adapter.b()) {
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
            r5c r5cVar = this.n3;
            if (r5cVar.getMessagesController().R1) {
                if (r5cVar.y > 0) {
                    this.l3 = true;
                    aVar = ((e) r5cVar).actionBar;
                    ((v86) getLayoutManager()).g1(1, (int) aVar.getTranslationY());
                    this.l3 = false;
                }
                this.k3 = false;
            }
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        v86 v86Var;
        int K0;
        float f;
        if (!this.W1) {
            HashSet hashSet = r5c.s1;
            r5c r5cVar = this.n3;
            if (r5cVar.getParentLayout() == null || !((ActionBarLayout) r5cVar.getParentLayout()).w()) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                if (action == 1 || action == 3) {
                    w4c w4cVar = r5cVar.P;
                    if (w4cVar.E != 0 && r5cVar.Q.e && w4cVar.i(null, 4) != 0) {
                        r5cVar.Q.getClass();
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if ((action == 1 || action == 3) && r5cVar.E == 2 && r5cVar.y > 0 && (K0 = (v86Var = (v86) getLayoutManager()).K0()) == 0) {
                    int paddingTop = getPaddingTop();
                    View m = v86Var.m(K0);
                    if (mka.k1) {
                        f = 78.0f;
                    } else {
                        f = 72.0f;
                    }
                    int M = (int) (ol.M(f) * 0.85f);
                    int measuredHeight = m.getMeasuredHeight() + (m.getTop() - paddingTop);
                    long currentTimeMillis = System.currentTimeMillis() - r5cVar.Z;
                    if (measuredHeight >= M && currentTimeMillis >= 200) {
                        if (r5cVar.E != 1) {
                            if (this.m3 == 0.0f) {
                                A0(0, m.getTop() - paddingTop, j63.h);
                            }
                            if (!r5cVar.a0) {
                                r5cVar.a0 = true;
                                try {
                                    performHapticFeedback(3, 2);
                                } catch (Exception unused) {
                                }
                                vj3 vj3Var = r5cVar.x;
                                if (vj3Var != null) {
                                    vj3Var.a(true);
                                }
                            }
                            ((mh3) m).j0();
                            r5cVar.E = (byte) 1;
                        }
                    } else {
                        A0(0, measuredHeight, j63.h);
                        r5cVar.E = (byte) 2;
                    }
                    float f2 = this.m3;
                    if (f2 != 0.0f) {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, 0.0f);
                        ofFloat.addUpdateListener(new t2c(this, (byte) 4));
                        ofFloat.setDuration(Math.max(100L, dn9.x(this.m3, ol.M(72.0f), 120.0f, 350.0f)));
                        ofFloat.setInterpolator(j63.h);
                        setScrollEnabled(false);
                        ofFloat.addListener(new kfb(this, (byte) 7));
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
    public final void setAdapter(sc9 sc9Var) {
        super.setAdapter(sc9Var);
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
