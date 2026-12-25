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
public abstract class ejc extends ro0 {
    public static final int r3 = 0;
    public boolean n3;
    public boolean o3;
    public float p3;
    public final gjc q3;

    public ejc(gjc gjcVar, Context context) {
        super(context, null);
        this.q3 = gjcVar;
        this.n3 = true;
        this.j1 = true;
        this.l3 = cn.M(200.0f);
    }

    public final void K1(boolean z, am3 am3Var) {
        gjc gjcVar = this.q3;
        gjcVar.I = z;
        byte b = 2;
        boolean z2 = true;
        if (!z) {
            if (am3Var != null) {
                gjcVar.J.g1(1, 0);
                if (gjcVar.I) {
                    b = 0;
                }
                gjcVar.H = b;
                io3 io3Var = gjcVar.x;
                if (io3Var != null) {
                    if (b == 0) {
                        z2 = false;
                    }
                    io3Var.X = z2;
                }
            }
        } else {
            gjcVar.J.g1(0, 0);
            if (gjcVar.I) {
                b = 0;
            }
            gjcVar.H = b;
            io3 io3Var2 = gjcVar.x;
            if (io3Var2 != null) {
                if (b == 0) {
                    z2 = false;
                }
                io3Var2.X = z2;
            }
            if (am3Var != null) {
                am3Var.Z();
                am3Var.invalidate();
            }
        }
        xic xicVar = gjcVar.I0;
        if (xicVar != null) {
            xicVar.forceLayout();
        }
    }

    @Override
    public final boolean M0(View view) {
        if ((view instanceof tr5) && !view.isClickable()) {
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
        gjc gjcVar = this.q3;
        if (gjcVar.g1 != null) {
            canvas.save();
            canvas.translate(gjcVar.g1.getLeft(), gjcVar.g1.getY());
            gjcVar.g1.draw(canvas);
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
        gjc gjcVar = this.q3;
        if (gjcVar.x != null && this.p3 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            gjcVar.x.c(canvas, true);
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
            HashSet hashSet = gjc.v1;
            gjc gjcVar = this.q3;
            if (gjcVar.getParentLayout() == null || !((ActionBarLayout) gjcVar.getParentLayout()).w()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) gjcVar).actionBar;
                    aVar.getClass();
                    zn9 adapter = getAdapter();
                    if (gjcVar.c != adapter.b()) {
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
            gjc gjcVar = this.q3;
            if (gjcVar.getMessagesController().W1) {
                if (gjcVar.y > 0) {
                    this.o3 = true;
                    aVar = ((e) gjcVar).actionBar;
                    ((bi6) getLayoutManager()).g1(1, (int) aVar.getTranslationY());
                    this.o3 = false;
                }
                this.n3 = false;
            }
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        bi6 bi6Var;
        int K0;
        float f;
        if (!this.Z1) {
            HashSet hashSet = gjc.v1;
            gjc gjcVar = this.q3;
            if (gjcVar.getParentLayout() == null || !((ActionBarLayout) gjcVar.getParentLayout()).w()) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                if (action == 1 || action == 3) {
                    mic micVar = gjcVar.S;
                    if (micVar.H != 0 && gjcVar.T.e && micVar.i(null, 4) != 0) {
                        gjcVar.T.getClass();
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if ((action == 1 || action == 3) && gjcVar.H == 2 && gjcVar.y > 0 && (K0 = (bi6Var = (bi6) getLayoutManager()).K0()) == 0) {
                    int paddingTop = getPaddingTop();
                    View m = bi6Var.m(K0);
                    if (xwa.l1) {
                        f = 78.0f;
                    } else {
                        f = 72.0f;
                    }
                    int M = (int) (cn.M(f) * 0.85f);
                    int measuredHeight = m.getMeasuredHeight() + (m.getTop() - paddingTop);
                    long currentTimeMillis = System.currentTimeMillis() - gjcVar.c0;
                    if (measuredHeight >= M && currentTimeMillis >= 200) {
                        if (gjcVar.H != 1) {
                            if (this.p3 == 0.0f) {
                                C0(0, m.getTop() - paddingTop, k93.h);
                            }
                            if (!gjcVar.d0) {
                                gjcVar.d0 = true;
                                try {
                                    performHapticFeedback(3, 2);
                                } catch (Exception unused) {
                                }
                                io3 io3Var = gjcVar.x;
                                if (io3Var != null) {
                                    io3Var.a(true);
                                }
                            }
                            ((am3) m).f0();
                            gjcVar.H = (byte) 1;
                        }
                    } else {
                        C0(0, measuredHeight, k93.h);
                        gjcVar.H = (byte) 2;
                    }
                    float f2 = this.p3;
                    if (f2 != 0.0f) {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, 0.0f);
                        ofFloat.addUpdateListener(new grb(this, (byte) 15));
                        ofFloat.setDuration(Math.max(100L, bxb.x(this.p3, cn.M(72.0f), 120.0f, 350.0f)));
                        ofFloat.setInterpolator(k93.h);
                        setScrollEnabled(false);
                        ofFloat.addListener(new rhb(this, (byte) 17));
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
    public final void setAdapter(zn9 zn9Var) {
        super.setAdapter(zn9Var);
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
