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
public abstract class s2c extends sm0 {
    public static final int o3 = 0;
    public boolean k3;
    public boolean l3;
    public float m3;
    public final u2c n3;

    public s2c(u2c u2cVar, Context context) {
        super(context, null);
        this.n3 = u2cVar;
        this.k3 = true;
        this.g1 = true;
        this.i3 = hm.L(200.0f);
    }

    public final void D1(boolean z, xg3 xg3Var) {
        u2c u2cVar = this.n3;
        u2cVar.F = z;
        byte b = 2;
        boolean z2 = true;
        if (!z) {
            if (xg3Var != null) {
                u2cVar.G.g1(1, 0);
                if (u2cVar.F) {
                    b = 0;
                }
                u2cVar.E = b;
                ej3 ej3Var = u2cVar.x;
                if (ej3Var != null) {
                    if (b == 0) {
                        z2 = false;
                    }
                    ej3Var.X = z2;
                }
            }
        } else {
            u2cVar.G.g1(0, 0);
            if (u2cVar.F) {
                b = 0;
            }
            u2cVar.E = b;
            ej3 ej3Var2 = u2cVar.x;
            if (ej3Var2 != null) {
                if (b == 0) {
                    z2 = false;
                }
                ej3Var2.X = z2;
            }
            if (xg3Var != null) {
                xg3Var.d0();
                xg3Var.invalidate();
            }
        }
        k2c k2cVar = u2cVar.F0;
        if (k2cVar != null) {
            k2cVar.forceLayout();
        }
    }

    @Override
    public final boolean H0(View view) {
        if ((view instanceof fh5) && !view.isClickable()) {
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
        u2c u2cVar = this.n3;
        if (u2cVar.d1 != null) {
            canvas.save();
            canvas.translate(u2cVar.d1.getLeft(), u2cVar.d1.getY());
            u2cVar.d1.draw(canvas);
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
        u2c u2cVar = this.n3;
        if (u2cVar.x != null && this.m3 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            u2cVar.x.c(canvas, true);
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
            HashSet hashSet = u2c.s1;
            u2c u2cVar = this.n3;
            if (u2cVar.getParentLayout() == null || !((ActionBarLayout) u2cVar.getParentLayout()).w()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) u2cVar).actionBar;
                    aVar.getClass();
                    aa9 adapter = getAdapter();
                    if (u2cVar.c != adapter.b()) {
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
            u2c u2cVar = this.n3;
            if (u2cVar.getMessagesController().R1) {
                if (u2cVar.y > 0) {
                    this.l3 = true;
                    aVar = ((e) u2cVar).actionBar;
                    ((v66) getLayoutManager()).g1(1, (int) aVar.getTranslationY());
                    this.l3 = false;
                }
                this.k3 = false;
            }
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        v66 v66Var;
        int K0;
        float f;
        if (!this.W1) {
            HashSet hashSet = u2c.s1;
            u2c u2cVar = this.n3;
            if (u2cVar.getParentLayout() == null || !((ActionBarLayout) u2cVar.getParentLayout()).w()) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                if (action == 1 || action == 3) {
                    z1c z1cVar = u2cVar.P;
                    if (z1cVar.E != 0 && u2cVar.Q.e && z1cVar.i(null, 4) != 0) {
                        u2cVar.Q.getClass();
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if ((action == 1 || action == 3) && u2cVar.E == 2 && u2cVar.y > 0 && (K0 = (v66Var = (v66) getLayoutManager()).K0()) == 0) {
                    int paddingTop = getPaddingTop();
                    View m = v66Var.m(K0);
                    if (rha.l1) {
                        f = 78.0f;
                    } else {
                        f = 72.0f;
                    }
                    int L = (int) (hm.L(f) * 0.85f);
                    int measuredHeight = m.getMeasuredHeight() + (m.getTop() - paddingTop);
                    long currentTimeMillis = System.currentTimeMillis() - u2cVar.Z;
                    if (measuredHeight >= L && currentTimeMillis >= 200) {
                        if (u2cVar.E != 1) {
                            if (this.m3 == 0.0f) {
                                y0(0, m.getTop() - paddingTop, r53.h);
                            }
                            if (!u2cVar.a0) {
                                u2cVar.a0 = true;
                                try {
                                    performHapticFeedback(3, 2);
                                } catch (Exception unused) {
                                }
                                ej3 ej3Var = u2cVar.x;
                                if (ej3Var != null) {
                                    ej3Var.a(true);
                                }
                            }
                            ((xg3) m).j0();
                            u2cVar.E = (byte) 1;
                        }
                    } else {
                        y0(0, measuredHeight, r53.h);
                        u2cVar.E = (byte) 2;
                    }
                    float f2 = this.m3;
                    if (f2 != 0.0f) {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, 0.0f);
                        ofFloat.addUpdateListener(new w1c(this, (byte) 2));
                        ofFloat.setDuration(Math.max(100L, mk9.x(this.m3, hm.L(72.0f), 120.0f, 350.0f)));
                        ofFloat.setInterpolator(r53.h);
                        setScrollEnabled(false);
                        ofFloat.addListener(new ocb(this, (byte) 7));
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
    public final void setAdapter(aa9 aa9Var) {
        super.setAdapter(aa9Var);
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
