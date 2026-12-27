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
public abstract class s3e extends oo0 {
    public static final int r3 = 0;
    public boolean n3;
    public boolean o3;
    public float p3;
    public final u3e q3;

    public s3e(u3e u3eVar, Context context) {
        super(context, null);
        this.q3 = u3eVar;
        this.n3 = true;
        this.j1 = true;
        this.l3 = an.M(200.0f);
    }

    public final void K1(boolean z, vl3 vl3Var) {
        u3e u3eVar = this.q3;
        u3eVar.I = z;
        byte b = 2;
        boolean z2 = true;
        if (!z) {
            if (vl3Var != null) {
                u3eVar.J.g1(1, 0);
                if (u3eVar.I) {
                    b = 0;
                }
                u3eVar.H = b;
                do3 do3Var = u3eVar.x;
                if (do3Var != null) {
                    if (b == 0) {
                        z2 = false;
                    }
                    do3Var.X = z2;
                }
            }
        } else {
            u3eVar.J.g1(0, 0);
            if (u3eVar.I) {
                b = 0;
            }
            u3eVar.H = b;
            do3 do3Var2 = u3eVar.x;
            if (do3Var2 != null) {
                if (b == 0) {
                    z2 = false;
                }
                do3Var2.X = z2;
            }
            if (vl3Var != null) {
                vl3Var.Z();
                vl3Var.invalidate();
            }
        }
        l3e l3eVar = u3eVar.I0;
        if (l3eVar != null) {
            l3eVar.forceLayout();
        }
    }

    @Override
    public final boolean M0(View view) {
        if ((view instanceof or5) && !view.isClickable()) {
            return false;
        }
        return true;
    }

    @Override
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(this.p3);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        u3e u3eVar = this.q3;
        if (u3eVar.g1 != null) {
            canvas.save();
            canvas.translate(u3eVar.g1.getLeft(), u3eVar.g1.getY());
            u3eVar.g1.draw(canvas);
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
        if (this.q3.g1 == view) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        u3e u3eVar = this.q3;
        if (u3eVar.x != null && this.p3 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            u3eVar.x.c(canvas, true);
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
            HashSet hashSet = u3e.v1;
            u3e u3eVar = this.q3;
            if (u3eVar.getParentLayout() == null || !((ActionBarLayout) u3eVar.getParentLayout()).w()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) u3eVar).actionBar;
                    aVar.getClass();
                    to9 adapter = getAdapter();
                    if (u3eVar.c != adapter.b()) {
                        this.o3 = true;
                        adapter.f();
                        this.o3 = false;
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
        if (this.n3) {
            u3e u3eVar = this.q3;
            if (u3eVar.getMessagesController().W1) {
                if (u3eVar.y > 0) {
                    this.o3 = true;
                    aVar = ((e) u3eVar).actionBar;
                    ((xh6) getLayoutManager()).g1(1, (int) aVar.getTranslationY());
                    this.o3 = false;
                }
                this.n3 = false;
            }
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xh6 xh6Var;
        int K0;
        float f;
        if (!this.Z1) {
            HashSet hashSet = u3e.v1;
            u3e u3eVar = this.q3;
            if (u3eVar.getParentLayout() == null || !((ActionBarLayout) u3eVar.getParentLayout()).w()) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                if (action == 1 || action == 3) {
                    a3e a3eVar = u3eVar.S;
                    if (a3eVar.H != 0 && u3eVar.T.e && a3eVar.i(null, 4) != 0) {
                        u3eVar.T.getClass();
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if ((action == 1 || action == 3) && u3eVar.H == 2 && u3eVar.y > 0 && (K0 = (xh6Var = (xh6) getLayoutManager()).K0()) == 0) {
                    int paddingTop = getPaddingTop();
                    View m = xh6Var.m(K0);
                    if (pxa.l1) {
                        f = 78.0f;
                    } else {
                        f = 72.0f;
                    }
                    int M = (int) (an.M(f) * 0.85f);
                    int measuredHeight = m.getMeasuredHeight() + (m.getTop() - paddingTop);
                    long currentTimeMillis = System.currentTimeMillis() - u3eVar.c0;
                    if (measuredHeight >= M && currentTimeMillis >= 200) {
                        if (u3eVar.H != 1) {
                            if (this.p3 == 0.0f) {
                                C0(0, m.getTop() - paddingTop, d93.h);
                            }
                            if (!u3eVar.d0) {
                                u3eVar.d0 = true;
                                try {
                                    performHapticFeedback(3, 2);
                                } catch (Exception unused) {
                                }
                                do3 do3Var = u3eVar.x;
                                if (do3Var != null) {
                                    do3Var.a(true);
                                }
                            }
                            ((vl3) m).h0();
                            u3eVar.H = (byte) 1;
                        }
                    } else {
                        C0(0, measuredHeight, d93.h);
                        u3eVar.H = (byte) 2;
                    }
                    float f2 = this.p3;
                    if (f2 != 0.0f) {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, 0.0f);
                        ofFloat.addUpdateListener(new yrb(this, (byte) 15));
                        ofFloat.setDuration(Math.max(100L, ayb.x(this.p3, an.M(72.0f), 120.0f, 350.0f)));
                        ofFloat.setInterpolator(d93.h);
                        setScrollEnabled(false);
                        ofFloat.addListener(new wcb(this, (byte) 18));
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
        if (this.o3) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void setAdapter(to9 to9Var) {
        super.setAdapter(to9Var);
        this.n3 = true;
    }

    public final void setViewsOffset(float f) {
        View m;
        this.p3 = f;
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
