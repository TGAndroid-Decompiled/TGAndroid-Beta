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
public abstract class i2c extends sl0 {
    public static final int o3 = 0;
    public boolean k3;
    public boolean l3;
    public float m3;
    public final k2c n3;

    public i2c(k2c k2cVar, Context context) {
        super(context, null);
        this.n3 = k2cVar;
        this.k3 = true;
        this.g1 = true;
        this.i3 = gl.M(200.0f);
    }

    public final void E1(boolean z, xf3 xf3Var) {
        k2c k2cVar = this.n3;
        k2cVar.F = z;
        byte b = 2;
        boolean z2 = true;
        if (!z) {
            if (xf3Var != null) {
                k2cVar.G.g1(1, 0);
                if (k2cVar.F) {
                    b = 0;
                }
                k2cVar.E = b;
                gi3 gi3Var = k2cVar.x;
                if (gi3Var != null) {
                    if (b == 0) {
                        z2 = false;
                    }
                    gi3Var.X = z2;
                }
            }
        } else {
            k2cVar.G.g1(0, 0);
            if (k2cVar.F) {
                b = 0;
            }
            k2cVar.E = b;
            gi3 gi3Var2 = k2cVar.x;
            if (gi3Var2 != null) {
                if (b == 0) {
                    z2 = false;
                }
                gi3Var2.X = z2;
            }
            if (xf3Var != null) {
                xf3Var.c0();
                xf3Var.invalidate();
            }
        }
        z1c z1cVar = k2cVar.F0;
        if (z1cVar != null) {
            z1cVar.forceLayout();
        }
    }

    @Override
    public final boolean I0(View view) {
        if ((view instanceof kg5) && !view.isClickable()) {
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
        k2c k2cVar = this.n3;
        if (k2cVar.d1 != null) {
            canvas.save();
            canvas.translate(k2cVar.d1.getLeft(), k2cVar.d1.getY());
            k2cVar.d1.draw(canvas);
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
        k2c k2cVar = this.n3;
        if (k2cVar.x != null && this.m3 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            k2cVar.x.c(canvas, true);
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
            HashSet hashSet = k2c.s1;
            k2c k2cVar = this.n3;
            if (k2cVar.getParentLayout() == null || !((ActionBarLayout) k2cVar.getParentLayout()).w()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) k2cVar).actionBar;
                    aVar.getClass();
                    r99 adapter = getAdapter();
                    if (k2cVar.c != adapter.b()) {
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
            k2c k2cVar = this.n3;
            if (k2cVar.getMessagesController().R1) {
                if (k2cVar.y > 0) {
                    this.l3 = true;
                    aVar = ((e) k2cVar).actionBar;
                    ((a66) getLayoutManager()).g1(1, (int) aVar.getTranslationY());
                    this.l3 = false;
                }
                this.k3 = false;
            }
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a66 a66Var;
        int K0;
        float f;
        if (!this.W1) {
            HashSet hashSet = k2c.s1;
            k2c k2cVar = this.n3;
            if (k2cVar.getParentLayout() == null || !((ActionBarLayout) k2cVar.getParentLayout()).w()) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                if (action == 1 || action == 3) {
                    o1c o1cVar = k2cVar.P;
                    if (o1cVar.E != 0 && k2cVar.Q.e && o1cVar.i(null, 4) != 0) {
                        k2cVar.Q.getClass();
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if ((action == 1 || action == 3) && k2cVar.E == 2 && k2cVar.y > 0 && (K0 = (a66Var = (a66) getLayoutManager()).K0()) == 0) {
                    int paddingTop = getPaddingTop();
                    View m = a66Var.m(K0);
                    if (kha.l1) {
                        f = 78.0f;
                    } else {
                        f = 72.0f;
                    }
                    int M = (int) (gl.M(f) * 0.85f);
                    int measuredHeight = m.getMeasuredHeight() + (m.getTop() - paddingTop);
                    long currentTimeMillis = System.currentTimeMillis() - k2cVar.Z;
                    if (measuredHeight >= M && currentTimeMillis >= 200) {
                        if (k2cVar.E != 1) {
                            if (this.m3 == 0.0f) {
                                z0(0, m.getTop() - paddingTop, t43.h);
                            }
                            if (!k2cVar.a0) {
                                k2cVar.a0 = true;
                                try {
                                    performHapticFeedback(3, 2);
                                } catch (Exception unused) {
                                }
                                gi3 gi3Var = k2cVar.x;
                                if (gi3Var != null) {
                                    gi3Var.a(true);
                                }
                            }
                            ((xf3) m).i0();
                            k2cVar.E = (byte) 1;
                        }
                    } else {
                        z0(0, measuredHeight, t43.h);
                        k2cVar.E = (byte) 2;
                    }
                    float f2 = this.m3;
                    if (f2 != 0.0f) {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, 0.0f);
                        ofFloat.addUpdateListener(new h2c(this, (byte) 0));
                        ofFloat.setDuration(Math.max(100L, ck9.x(this.m3, gl.M(72.0f), 120.0f, 350.0f)));
                        ofFloat.setInterpolator(t43.h);
                        setScrollEnabled(false);
                        ofFloat.addListener(new epb(this, (byte) 5));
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
    public final void setAdapter(r99 r99Var) {
        super.setAdapter(r99Var);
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
