package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class c6f extends mn0 {
    public static final int s3 = 0;
    public boolean n3;
    public boolean o3;
    public float p3;
    public final l6f q3;
    public final l6f r3;

    public c6f(l6f l6fVar, Context context) {
        super(context, null);
        this.r3 = l6fVar;
        this.q3 = l6fVar;
        this.n3 = true;
        this.j1 = true;
        this.l3 = pm.M(200.0f);
    }

    public final void K1(boolean z, hh3 hh3Var) {
        l6f l6fVar = this.q3;
        l6fVar.I = z;
        byte b = 2;
        boolean z2 = true;
        if (!z) {
            if (hh3Var != null) {
                l6fVar.J.g1(1, 0);
                if (l6fVar.I) {
                    b = 0;
                }
                l6fVar.H = b;
                qj3 qj3Var = l6fVar.x;
                if (qj3Var != null) {
                    if (b == 0) {
                        z2 = false;
                    }
                    qj3Var.X = z2;
                }
            }
        } else {
            l6fVar.J.g1(0, 0);
            if (l6fVar.I) {
                b = 0;
            }
            l6fVar.H = b;
            qj3 qj3Var2 = l6fVar.x;
            if (qj3Var2 != null) {
                if (b == 0) {
                    z2 = false;
                }
                qj3Var2.X = z2;
            }
            if (hh3Var != null) {
                hh3Var.Z();
                hh3Var.invalidate();
            }
        }
        i91 i91Var = l6fVar.I0;
        if (i91Var != null) {
            i91Var.forceLayout();
        }
    }

    @Override
    public final boolean M0(View view) {
        if ((view instanceof xi5) && !view.isClickable()) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean Z0() {
        ArrayList arrayList = this.r3.b;
        if (getAdapter() == null || this.Z1 || (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((g6f) arrayList.get(0)).c == null || ((g6f) arrayList.get(0)).c.id != 1 ? getAdapter().b() > 1 : getAdapter().b() > 2)) {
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
        l6f l6fVar = this.q3;
        if (l6fVar.g1 != null) {
            canvas.save();
            canvas.translate(l6fVar.g1.getLeft(), l6fVar.g1.getY());
            l6fVar.g1.draw(canvas);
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
        l6f l6fVar = this.q3;
        if (l6fVar.x != null && this.p3 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            l6fVar.x.c(canvas, true);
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
            l6f l6fVar = this.q3;
            if (l6fVar.getParentLayout() == null || !((ActionBarLayout) l6fVar.getParentLayout()).w()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) l6fVar).actionBar;
                    aVar.getClass();
                    vb9 adapter = getAdapter();
                    if (l6fVar.c != adapter.b()) {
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
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.r3.H0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        a aVar;
        if (this.n3) {
            l6f l6fVar = this.q3;
            if (l6fVar.getMessagesController().W1) {
                if (l6fVar.y > 0) {
                    this.o3 = true;
                    aVar = ((e) l6fVar).actionBar;
                    ((l86) getLayoutManager()).g1(1, (int) aVar.getTranslationY());
                    this.o3 = false;
                }
                this.n3 = false;
            }
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        l86 l86Var;
        int K0;
        float f;
        if (!this.Z1) {
            l6f l6fVar = this.q3;
            if (l6fVar.getParentLayout() == null || !((ActionBarLayout) l6fVar.getParentLayout()).w()) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                if (action == 1 || action == 3) {
                    x5f x5fVar = l6fVar.S;
                    if (x5fVar.H != 0 && l6fVar.T.e && x5fVar.i(null, 4) != 0) {
                        l6fVar.T.getClass();
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if ((action == 1 || action == 3) && l6fVar.H == 2 && l6fVar.y > 0 && (K0 = (l86Var = (l86) getLayoutManager()).K0()) == 0) {
                    int paddingTop = getPaddingTop();
                    View m = l86Var.m(K0);
                    if (oia.l1) {
                        f = 78.0f;
                    } else {
                        f = 72.0f;
                    }
                    int M = (int) (pm.M(f) * 0.85f);
                    int measuredHeight = m.getMeasuredHeight() + (m.getTop() - paddingTop);
                    long currentTimeMillis = System.currentTimeMillis() - l6fVar.c0;
                    if (measuredHeight >= M && currentTimeMillis >= 200) {
                        if (l6fVar.H != 1) {
                            if (this.p3 == 0.0f) {
                                C0(0, m.getTop() - paddingTop, t43.h);
                            }
                            if (!l6fVar.d0) {
                                l6fVar.d0 = true;
                                try {
                                    performHapticFeedback(3, 2);
                                } catch (Exception unused) {
                                }
                                qj3 qj3Var = l6fVar.x;
                                if (qj3Var != null) {
                                    qj3Var.a(true);
                                }
                            }
                            ((hh3) m).g0();
                            l6fVar.H = (byte) 1;
                        }
                    } else {
                        C0(0, measuredHeight, t43.h);
                        l6fVar.H = (byte) 2;
                    }
                    float f2 = this.p3;
                    if (f2 != 0.0f) {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, 0.0f);
                        ofFloat.addUpdateListener(new fbb(this, (byte) 15));
                        ofFloat.setDuration(Math.max(100L, loa.x(this.p3, pm.M(72.0f), 120.0f, 350.0f)));
                        ofFloat.setInterpolator(t43.h);
                        setScrollEnabled(false);
                        ofFloat.addListener(new msa(this, (byte) 19));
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
    public final void setAdapter(vb9 vb9Var) {
        super.setAdapter(vb9Var);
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
