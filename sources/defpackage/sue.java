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
public abstract class sue extends sn0 {
    public static final int r3 = 0;
    public boolean n3;
    public boolean o3;
    public float p3;
    public final uue q3;

    public sue(uue uueVar, Context context) {
        super(context, null);
        this.q3 = uueVar;
        this.n3 = true;
        this.j1 = true;
        this.l3 = nm.M(200.0f);
    }

    public final void K1(boolean z, xi3 xi3Var) {
        uue uueVar = this.q3;
        uueVar.I = z;
        byte b = 2;
        boolean z2 = true;
        if (!z) {
            if (xi3Var != null) {
                uueVar.J.g1(1, 0);
                if (uueVar.I) {
                    b = 0;
                }
                uueVar.H = b;
                fl3 fl3Var = uueVar.x;
                if (fl3Var != null) {
                    if (b == 0) {
                        z2 = false;
                    }
                    fl3Var.X = z2;
                }
            }
        } else {
            uueVar.J.g1(0, 0);
            if (uueVar.I) {
                b = 0;
            }
            uueVar.H = b;
            fl3 fl3Var2 = uueVar.x;
            if (fl3Var2 != null) {
                if (b == 0) {
                    z2 = false;
                }
                fl3Var2.X = z2;
            }
            if (xi3Var != null) {
                xi3Var.b0();
                xi3Var.invalidate();
            }
        }
        lue lueVar = uueVar.I0;
        if (lueVar != null) {
            lueVar.forceLayout();
        }
    }

    @Override
    public final boolean M0(View view) {
        if ((view instanceof zl5) && !view.isClickable()) {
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
        uue uueVar = this.q3;
        if (uueVar.g1 != null) {
            canvas.save();
            canvas.translate(uueVar.g1.getLeft(), uueVar.g1.getY());
            uueVar.g1.draw(canvas);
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
        uue uueVar = this.q3;
        if (uueVar.x != null && this.p3 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            uueVar.x.c(canvas, true);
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
            HashSet hashSet = uue.v1;
            uue uueVar = this.q3;
            if (uueVar.getParentLayout() == null || !((ActionBarLayout) uueVar.getParentLayout()).w()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) uueVar).actionBar;
                    aVar.getClass();
                    of9 adapter = getAdapter();
                    if (uueVar.c != adapter.b()) {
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
            uue uueVar = this.q3;
            if (uueVar.getMessagesController().W1) {
                if (uueVar.y > 0) {
                    this.o3 = true;
                    aVar = ((e) uueVar).actionBar;
                    ((tb6) getLayoutManager()).g1(1, (int) aVar.getTranslationY());
                    this.o3 = false;
                }
                this.n3 = false;
            }
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        tb6 tb6Var;
        int K0;
        float f;
        if (!this.Z1) {
            HashSet hashSet = uue.v1;
            uue uueVar = this.q3;
            if (uueVar.getParentLayout() == null || !((ActionBarLayout) uueVar.getParentLayout()).w()) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                if (action == 1 || action == 3) {
                    aue aueVar = uueVar.S;
                    if (aueVar.H != 0 && uueVar.T.e && aueVar.i(null, 4) != 0) {
                        uueVar.T.getClass();
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if ((action == 1 || action == 3) && uueVar.H == 2 && uueVar.y > 0 && (K0 = (tb6Var = (tb6) getLayoutManager()).K0()) == 0) {
                    int paddingTop = getPaddingTop();
                    View m = tb6Var.m(K0);
                    if (fna.l1) {
                        f = 78.0f;
                    } else {
                        f = 72.0f;
                    }
                    int M = (int) (nm.M(f) * 0.85f);
                    int measuredHeight = m.getMeasuredHeight() + (m.getTop() - paddingTop);
                    long currentTimeMillis = System.currentTimeMillis() - uueVar.c0;
                    if (measuredHeight >= M && currentTimeMillis >= 200) {
                        if (uueVar.H != 1) {
                            if (this.p3 == 0.0f) {
                                C0(0, m.getTop() - paddingTop, h63.h);
                            }
                            if (!uueVar.d0) {
                                uueVar.d0 = true;
                                try {
                                    performHapticFeedback(3, 2);
                                } catch (Exception unused) {
                                }
                                fl3 fl3Var = uueVar.x;
                                if (fl3Var != null) {
                                    fl3Var.a(true);
                                }
                            }
                            ((xi3) m).i0();
                            uueVar.H = (byte) 1;
                        }
                    } else {
                        C0(0, measuredHeight, h63.h);
                        uueVar.H = (byte) 2;
                    }
                    float f2 = this.p3;
                    if (f2 != 0.0f) {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, 0.0f);
                        ofFloat.addUpdateListener(new ogb(this, (byte) 15));
                        ofFloat.setDuration(Math.max(100L, emb.x(this.p3, nm.M(72.0f), 120.0f, 350.0f)));
                        ofFloat.setInterpolator(h63.h);
                        setScrollEnabled(false);
                        ofFloat.addListener(new jxa(this, (byte) 19));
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
    public final void setAdapter(of9 of9Var) {
        super.setAdapter(of9Var);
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
