package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public abstract class n2a extends FrameLayout {
    public static long U;
    public static final int V = 0;
    public float H;
    public ao3 I;
    public int J;
    public int K;
    public boolean L;
    public boolean M;
    public int N;
    public int O;
    public VelocityTracker P;
    public boolean Q;
    public float R;
    public float S;
    public Paint T;
    public ao3 a;
    public View b;
    public ylb c;
    public a d;
    public float e;
    public boolean f;
    public ValueAnimator h;
    public ro n;
    public boolean r;
    public int s;
    public boolean w;
    public aw5 x;
    public j7b y;

    public static void f(ao3 ao3Var, ao3 ao3Var2, float f) {
        int measuredWidth;
        if (ao3Var == null) {
            if (ao3Var2 != null) {
                measuredWidth = ao3Var2.getFragmentView().getMeasuredWidth();
            } else {
                return;
            }
        } else {
            measuredWidth = ao3Var.getFragmentView().getMeasuredWidth();
        }
        if (ao3Var != null) {
            if (ao3Var.getFragmentView() != null) {
                ao3Var.getFragmentView().setAlpha(1.0f - f);
                ao3Var.getFragmentView().setTranslationX(measuredWidth * 0.6f * f);
            }
            ao3Var.setPreviewOpenedProgress(1.0f - f);
        }
        if (ao3Var2 != null) {
            if (ao3Var2.getFragmentView() != null) {
                ao3Var2.getFragmentView().setAlpha(1.0f);
                ao3Var2.getFragmentView().setTranslationX((1.0f - f) * measuredWidth);
            }
            ao3Var2.setPreviewReplaceProgress(f);
        }
    }

    public static int getRightPaddingSize() {
        if (hwa.l1) {
            return 74;
        }
        return 76;
    }

    public final void a() {
        if (!this.f) {
            return;
        }
        e(false);
        b();
    }

    public final void b() {
        this.f = false;
        if (!hwa.c()) {
            this.e = 0.0f;
            g();
            ao3 ao3Var = this.a;
            if (ao3Var != null) {
                ao3Var.onPause();
                this.a.onFragmentDestroy();
                removeAllViews();
                this.a = null;
                v18.e().k(v18.w4, new Object[0]);
            }
            d(false);
            return;
        }
        this.n.d();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.e, 0.0f);
        this.h = ofFloat;
        ofFloat.addUpdateListener(new k2a(this, (byte) 0));
        this.h.addListener(new m2a(this, (byte) 0));
        this.h.setDuration(250L);
        this.h.setInterpolator(i83.f);
        this.h.start();
    }

    public final boolean c() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    public abstract void d(boolean z);

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        if (this.w) {
            f(this.I, this.a, this.H);
            invalidate();
        }
        super.dispatchDraw(canvas);
        float f3 = this.e;
        a aVar = this.d;
        if (aVar != null && aVar.getActionMode() != null) {
            f = this.d.getActionMode().getAlpha();
        } else {
            f = 0.0f;
        }
        a aVar2 = this.d;
        if (aVar2 == null) {
            f2 = 0.0f;
        } else {
            f2 = aVar2.s0;
        }
        float max = Math.max(f, f2) * f3;
        if (this.a != null && this.d != null && max > 0.0f) {
            Paint paint = this.T;
            if (paint == null) {
                paint = new Paint();
                this.T = paint;
            }
            paint.setColor(j6c.v0(null, j6c.q8, false));
            if (max == 1.0f) {
                canvas.save();
            } else {
                canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), this.S, (int) (max * 255.0f), 31);
            }
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), this.S, this.T);
            canvas.translate(this.d.getX(), this.d.getY());
            canvas.save();
            canvas.translate(this.d.getBackButton().getX(), this.d.getBackButton().getY());
            this.d.getBackButton().draw(canvas);
            canvas.restore();
            if (this.d.getActionMode() != null) {
                int i = (max > (this.d.getActionMode().getAlpha() * this.e) ? 1 : (max == (this.d.getActionMode().getAlpha() * this.e) ? 0 : -1));
                a aVar3 = this.d;
                if (i != 0) {
                    aVar3.draw(canvas);
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), this.S, (int) (this.d.getActionMode().getAlpha() * 255.0f), 31);
                    this.d.getActionMode().draw(canvas);
                    canvas.restore();
                } else {
                    aVar3.getActionMode().draw(canvas);
                }
            } else {
                this.d.draw(canvas);
            }
            canvas.restore();
            invalidate();
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar = this.d;
        if (view == aVar && aVar.getActionMode() != null && this.d.getActionMode().getAlpha() == 1.0f) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public abstract void e(boolean z);

    public final void g() {
        if (!this.w && c()) {
            setOpenProgress(this.e);
            View view = this.b;
            if (view != null) {
                view.setTranslationX((1.0f - this.e) * (getMeasuredWidth() - cm.M(getRightPaddingSize())));
            }
            a aVar = this.d;
            if (aVar != null) {
                aVar.setTranslationX((1.0f - this.e) * cm.M(48.0f));
            }
            ao3 ao3Var = this.a;
            if (ao3Var != null) {
                ao3Var.setPreviewOpenedProgress(this.e);
            }
            invalidate();
        }
    }

    public long getCurrentFragmetDialogId() {
        return U;
    }

    public e getFragment() {
        return this.a;
    }

    public View getFragmentView() {
        return this.b;
    }

    public abstract boolean getOccupyStatusbar();

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return onTouchEvent(motionEvent);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        if (getOccupyStatusbar()) {
            i3 = cm.m;
        } else {
            i3 = 0;
        }
        View view = this.b;
        if (view != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            layoutParams.leftMargin = cm.M(getRightPaddingSize());
            layoutParams.topMargin = a.getCurrentActionBarHeight() + i3 + this.s;
        }
        a aVar = this.d;
        if (aVar != null) {
            ((FrameLayout.LayoutParams) aVar.getLayoutParams()).topMargin = i3;
        }
        super.onMeasure(i, i2);
        int measuredWidth = (getMeasuredWidth() + getMeasuredHeight()) << 16;
        if (this.J != measuredWidth) {
            this.J = measuredWidth;
            g();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        aw5 aw5Var = this.x;
        if ((aw5Var != null && ((ActionBarLayout) aw5Var).v()) || !c() || !this.Q) {
            return false;
        }
        if (motionEvent != null) {
            if (motionEvent.getAction() == 0) {
                this.K = motionEvent.getPointerId(0);
                this.L = true;
                this.N = (int) motionEvent.getX();
                this.O = (int) motionEvent.getY();
                VelocityTracker velocityTracker = this.P;
                if (velocityTracker != null) {
                    velocityTracker.clear();
                }
            } else if (motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.K) {
                if (this.P == null) {
                    this.P = VelocityTracker.obtain();
                }
                int max = Math.max(0, (int) (motionEvent.getX() - this.N));
                int abs = Math.abs(((int) motionEvent.getY()) - this.O);
                this.P.addMovement(motionEvent);
                if (this.L && !this.M && max >= cm.c1(true, 0.4f) && Math.abs(max) / 3 > abs) {
                    if (ActionBarLayout.r(this, motionEvent.getX(), motionEvent.getY()) == null) {
                        this.L = false;
                        this.M = true;
                        this.N = (int) motionEvent.getX();
                        e(false);
                    } else {
                        this.L = false;
                    }
                } else if (this.M) {
                    float f = max;
                    this.R = f;
                    this.e = Utilities.i(1.0f - (f / getMeasuredWidth()), 1.0f, 0.0f);
                    g();
                }
            }
            return this.M;
        }
        if (motionEvent != null && motionEvent.getPointerId(0) == this.K && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6)) {
            VelocityTracker velocityTracker2 = this.P;
            if (velocityTracker2 == null) {
                velocityTracker2 = VelocityTracker.obtain();
                this.P = velocityTracker2;
            }
            velocityTracker2.computeCurrentVelocity(1000);
            if (this.M) {
                float f2 = this.R;
                float xVelocity = this.P.getXVelocity();
                float yVelocity = this.P.getYVelocity();
                if (f2 < getMeasuredWidth() / 3.0f && (xVelocity < 3500.0f || xVelocity < yVelocity)) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.e, 1.0f);
                    this.h = ofFloat;
                    ofFloat.addUpdateListener(new k2a(this, (byte) 1));
                    this.h.addListener(new m2a(this, (byte) 1));
                    this.h.setDuration(250L);
                    this.h.setInterpolator(i83.f);
                    this.h.start();
                } else {
                    b();
                }
            }
            this.L = false;
            this.M = false;
            VelocityTracker velocityTracker3 = this.P;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                this.P = null;
            }
        } else if (motionEvent == null) {
            this.L = false;
            this.M = false;
            VelocityTracker velocityTracker4 = this.P;
            if (velocityTracker4 != null) {
                velocityTracker4.recycle();
                this.P = null;
            }
        }
        return this.M;
    }

    @Override
    public final void removeView(View view) {
        super.removeView(view);
        if (view == this.b) {
            a();
        }
    }

    @Override
    public final void removeViewInLayout(View view) {
        super.removeViewInLayout(view);
        if (view == this.b) {
            a();
        }
    }

    public void setCurrentTop(int i) {
        this.S = i;
        View view = this.b;
        if (view != null) {
            view.setTranslationY((i - view.getTop()) + this.s);
        }
        ylb ylbVar = this.c;
        if (ylbVar != null) {
            ylbVar.setTranslationY(i - ylbVar.getTop());
        }
    }

    public void setFragmentViewPadding(int i) {
        this.s = i;
    }

    public void setTransitionPaddingBottom(int i) {
        ao3 ao3Var = this.a;
        if (wz8.B(ao3Var)) {
            float f = i;
            ao3Var.b1 = f;
            ao3Var.h.setTranslationY(((-f) - ao3Var.k1) - ao3Var.j1);
        }
    }

    public void setOpenProgress(float f) {
    }
}
