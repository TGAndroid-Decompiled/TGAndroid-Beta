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
public abstract class okc extends so0 {
    public static final int r3 = 0;
    public boolean n3;
    public boolean o3;
    public float p3;
    public final qkc q3;

    public okc(qkc qkcVar, Context context) {
        super(context, null);
        this.q3 = qkcVar;
        this.n3 = true;
        this.j1 = true;
        this.l3 = cn.M(200.0f);
    }

    public final void J1(boolean z, cm3 cm3Var) {
        qkc qkcVar = this.q3;
        qkcVar.I = z;
        byte b = 2;
        boolean z2 = true;
        if (!z) {
            if (cm3Var != null) {
                qkcVar.J.g1(1, 0);
                if (qkcVar.I) {
                    b = 0;
                }
                qkcVar.H = b;
                ko3 ko3Var = qkcVar.x;
                if (ko3Var != null) {
                    if (b == 0) {
                        z2 = false;
                    }
                    ko3Var.X = z2;
                }
            }
        } else {
            qkcVar.J.g1(0, 0);
            if (qkcVar.I) {
                b = 0;
            }
            qkcVar.H = b;
            ko3 ko3Var2 = qkcVar.x;
            if (ko3Var2 != null) {
                if (b == 0) {
                    z2 = false;
                }
                ko3Var2.X = z2;
            }
            if (cm3Var != null) {
                cm3Var.Y();
                cm3Var.invalidate();
            }
        }
        hkc hkcVar = qkcVar.I0;
        if (hkcVar != null) {
            hkcVar.forceLayout();
        }
    }

    @Override
    public final boolean M0(View view) {
        if ((view instanceof xr5) && !view.isClickable()) {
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
        qkc qkcVar = this.q3;
        if (qkcVar.g1 != null) {
            canvas.save();
            canvas.translate(qkcVar.g1.getLeft(), qkcVar.g1.getY());
            qkcVar.g1.draw(canvas);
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
        qkc qkcVar = this.q3;
        if (qkcVar.x != null && this.p3 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            qkcVar.x.c(canvas, true);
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
            HashSet hashSet = qkc.v1;
            qkc qkcVar = this.q3;
            if (qkcVar.getParentLayout() == null || !((ActionBarLayout) qkcVar.getParentLayout()).w()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) qkcVar).actionBar;
                    aVar.getClass();
                    zo9 adapter = getAdapter();
                    if (qkcVar.c != adapter.b()) {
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
            qkc qkcVar = this.q3;
            if (qkcVar.getMessagesController().W1) {
                if (qkcVar.y > 0) {
                    this.o3 = true;
                    aVar = ((e) qkcVar).actionBar;
                    ((di6) getLayoutManager()).g1(1, (int) aVar.getTranslationY());
                    this.o3 = false;
                }
                this.n3 = false;
            }
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        di6 di6Var;
        int K0;
        float f;
        if (!this.Z1) {
            HashSet hashSet = qkc.v1;
            qkc qkcVar = this.q3;
            if (qkcVar.getParentLayout() == null || !((ActionBarLayout) qkcVar.getParentLayout()).w()) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                if (action == 1 || action == 3) {
                    wjc wjcVar = qkcVar.S;
                    if (wjcVar.H != 0 && qkcVar.T.e && wjcVar.i(null, 4) != 0) {
                        qkcVar.T.getClass();
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if ((action == 1 || action == 3) && qkcVar.H == 2 && qkcVar.y > 0 && (K0 = (di6Var = (di6) getLayoutManager()).K0()) == 0) {
                    int paddingTop = getPaddingTop();
                    View m = di6Var.m(K0);
                    if (yxa.l1) {
                        f = 78.0f;
                    } else {
                        f = 72.0f;
                    }
                    int M = (int) (cn.M(f) * 0.85f);
                    int measuredHeight = m.getMeasuredHeight() + (m.getTop() - paddingTop);
                    long currentTimeMillis = System.currentTimeMillis() - qkcVar.c0;
                    if (measuredHeight >= M && currentTimeMillis >= 200) {
                        if (qkcVar.H != 1) {
                            if (this.p3 == 0.0f) {
                                C0(0, m.getTop() - paddingTop, m93.h);
                            }
                            if (!qkcVar.d0) {
                                qkcVar.d0 = true;
                                try {
                                    performHapticFeedback(3, 2);
                                } catch (Exception unused) {
                                }
                                ko3 ko3Var = qkcVar.x;
                                if (ko3Var != null) {
                                    ko3Var.a(true);
                                }
                            }
                            ((cm3) m).f0();
                            qkcVar.H = (byte) 1;
                        }
                    } else {
                        C0(0, measuredHeight, m93.h);
                        qkcVar.H = (byte) 2;
                    }
                    float f2 = this.p3;
                    if (f2 != 0.0f) {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, 0.0f);
                        ofFloat.addUpdateListener(new usb(this, (byte) 14));
                        ofFloat.setDuration(Math.max(100L, xyb.x(this.p3, cn.M(72.0f), 120.0f, 350.0f)));
                        ofFloat.setInterpolator(m93.h);
                        setScrollEnabled(false);
                        ofFloat.addListener(new qib(this, (byte) 17));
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
    public final void setAdapter(zo9 zo9Var) {
        super.setAdapter(zo9Var);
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
