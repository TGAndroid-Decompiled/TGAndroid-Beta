package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.graphics.Typeface;
import android.os.Build;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public abstract class q32 extends FrameLayout {
    public static final dta c0 = new dta(new k32((byte) 2), new k32((byte) 3));
    public Runnable E;
    public Runnable F;
    public p32 G;
    public axa H;
    public int I;
    public fy4 J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public float R;
    public float S;
    public boolean T;
    public final float U;
    public final boolean V;
    public long W;
    public Object a;
    public float a0;
    public final or3 b;
    public float b0;
    public boolean c;
    public boolean d;
    public float e;
    public float f;
    public float h;
    public float n;
    public float r;
    public boolean s;
    public axa w;
    public boolean x;
    public lw0 y;

    public q32(Context context) {
        super(context);
        float f;
        this.e = a.getCurrentActionBarHeight();
        this.f = 0.0f;
        this.h = -1.0f;
        this.n = -2.1474836E9f;
        this.J = new k32((byte) 4);
        this.N = true;
        this.S = 0.0f;
        this.T = false;
        this.U = pl.M(60.0f);
        this.V = true;
        this.b = new or3(context, new o32(this, ViewConfiguration.get(context).getScaledTouchSlop(), (byte) 0));
        Point point = pl.q;
        if (point.x > point.y) {
            f = 8.0f;
        } else {
            f = 64.0f;
        }
        this.I = pl.M(f);
    }

    public final void a(boolean z, boolean z2) {
        this.P = z;
        this.Q = z2;
    }

    public final boolean b(boolean z) {
        lw0 lw0Var = this.y;
        if (lw0Var != null && lw0Var.O) {
            if (z) {
                if (!this.P) {
                    return false;
                }
                return true;
            } else if (!this.Q) {
                return false;
            } else {
                return true;
            }
        }
        return true;
    }

    public final void c() {
        setTranslationY(Math.max(this.e, this.f + this.r));
        pl.r(new bp1(this, (byte) 22));
        pl.e3(new bp1(this, (byte) 22));
        Runnable runnable = this.E;
        if (runnable != null) {
            runnable.run();
        }
        u31 u31Var = u31.x;
        if (u31Var != null) {
            u31Var.l();
        }
    }

    public final void d(float f) {
        e(f, false, null);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        RecordingCanvas recordingCanvas;
        if (canvas.isHardwareAccelerated()) {
            Object obj = this.a;
            if (obj != null) {
                RenderNode g = pn0.g(obj);
                g.setPosition(0, 0, getWidth(), getHeight());
                recordingCanvas = g.beginRecording();
            } else {
                recordingCanvas = canvas;
            }
            super.dispatchDraw(recordingCanvas);
            Object obj2 = this.a;
            if (obj2 != null) {
                RenderNode g2 = pn0.g(obj2);
                g2.endRecording();
                canvas.drawRenderNode(g2);
                return;
            }
            return;
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.c || motionEvent.getActionIndex() == 0) {
            if (motionEvent.getAction() == 0) {
                this.W = motionEvent.getEventTime();
                this.a0 = motionEvent.getX();
                this.b0 = motionEvent.getY();
                this.T = false;
                this.S = 0.0f;
                if (this.O) {
                    this.P = false;
                    this.Q = false;
                }
            }
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            int actionIndex = motionEvent.getActionIndex();
            if (Build.VERSION.SDK_INT >= 29) {
                obtain.setLocation(motionEvent.getRawX(actionIndex), motionEvent.getRawY(actionIndex));
            } else {
                obtain.setLocation(motionEvent.getX(actionIndex) + (motionEvent.getRawX() - motionEvent.getX()), motionEvent.getY(actionIndex) + (motionEvent.getRawY() - motionEvent.getY()));
            }
            boolean onTouchEvent = ((GestureDetector) this.b.a).onTouchEvent(obtain);
            obtain.recycle();
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                boolean z = this.c;
                this.d = false;
                this.c = false;
                if (!this.K || this.M) {
                    if (this.x) {
                        this.x = false;
                    } else if (this.N && (!this.O || (this.r != (-this.f) + this.e && b(false)))) {
                        float f = this.r;
                        int i = this.I;
                        float f2 = -i;
                        int i2 = (f > f2 ? 1 : (f == f2 ? 0 : -1));
                        boolean z2 = this.V;
                        if (i2 <= 0) {
                            if (z2) {
                                d((-this.f) + this.e);
                            }
                        } else if (f > f2 && f <= i) {
                            if (z2) {
                                d(0.0f);
                            }
                        } else {
                            float x = motionEvent.getX();
                            float y = motionEvent.getY();
                            float f3 = this.a0;
                            float f4 = this.b0;
                            Typeface typeface = pl.a;
                            float f5 = f3 - x;
                            float f6 = f4 - y;
                            float sqrt = (float) Math.sqrt((f6 * f6) + (f5 * f5));
                            long eventTime = motionEvent.getEventTime() - this.W;
                            if (this.G != null && (eventTime > 250 || sqrt > pl.M(200.0f))) {
                                this.G.c(!z);
                            } else if (z2) {
                                d((-this.f) + this.e);
                            }
                        }
                    }
                }
            }
            boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
            if ((!dispatchTouchEvent && !onTouchEvent && motionEvent.getAction() == 0) || dispatchTouchEvent || onTouchEvent) {
                return true;
            }
        }
        return false;
    }

    public final void e(float f, boolean z, Runnable runnable) {
        axa axaVar;
        if (this.K && !z) {
            f = (-getOffsetY()) + getTopActionBarOffsetY();
        }
        if (this.r != f && ((axaVar = this.H) == null || ((float) axaVar.m.i) != f)) {
            this.n = f;
            axa axaVar2 = this.w;
            if (axaVar2 != null) {
                axaVar2.d();
            }
            axa axaVar3 = this.H;
            if (axaVar3 != null) {
                axaVar3.d();
            }
            axa axaVar4 = new axa(this, c0, f);
            axaVar4.m = cq1.k(f, 1200.0f, 1.0f);
            axaVar4.a(new w21(this, runnable, (byte) 2));
            this.H = axaVar4;
            axaVar4.h();
            return;
        }
        if (runnable != null) {
            runnable.run();
        }
        Runnable runnable2 = this.F;
        if (runnable2 != null) {
            runnable2.run();
        }
    }

    public float getOffsetY() {
        return this.f;
    }

    public Object getRenderNode() {
        if (this.a == null && Build.VERSION.SDK_INT >= 31) {
            this.a = wl1.c();
        }
        return this.a;
    }

    public float getSwipeOffsetY() {
        return this.r;
    }

    public float getTopActionBarOffsetY() {
        return this.e;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        float f;
        super.onConfigurationChanged(configuration);
        Point point = pl.q;
        if (point.x > point.y) {
            f = 8.0f;
        } else {
            f = 64.0f;
        }
        this.I = pl.M(f);
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (z) {
            this.d = true;
            this.c = false;
        }
    }

    public void setAllowFullSizeSwipe(boolean z) {
        this.M = z;
    }

    public void setAllowSwipes(boolean z) {
        if (this.N != z) {
            this.N = z;
        }
    }

    public void setDelegate(p32 p32Var) {
        this.G = p32Var;
    }

    public void setForceOffsetY(float f) {
        this.f = f;
        c();
    }

    public void setFullSize(boolean z) {
        if (this.K != z) {
            this.K = z;
            if (z) {
                if (this.L) {
                    d(getTopActionBarOffsetY() + (-getOffsetY()));
                    return;
                }
                return;
            }
            d(0.0f);
        }
    }

    public void setIsKeyboardVisible(fy4 fy4Var) {
        this.J = fy4Var;
    }

    public void setOffsetY(final float f) {
        final boolean z;
        if (this.n != -2.1474836E9f) {
            this.h = f;
            return;
        }
        axa axaVar = this.w;
        if (axaVar != null) {
            axaVar.d();
        }
        final float f2 = this.f;
        final float f3 = f - f2;
        if (Math.abs((this.r + f2) - this.e) <= pl.M(1.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (!this.s) {
            axa axaVar2 = this.w;
            if (axaVar2 != null) {
                axaVar2.d();
            }
            axa axaVar3 = new axa(new zn4(f2));
            axaVar3.m = cq1.k(f, 1400.0f, 1.0f);
            axaVar3.b(new uu3() {
                @Override
                public final void a(axa axaVar4, float f4, float f5) {
                    float f6;
                    q32 q32Var = q32.this;
                    q32Var.f = f4;
                    float f7 = f3;
                    int i = (f7 > 0.0f ? 1 : (f7 == 0.0f ? 0 : -1));
                    float f8 = f2;
                    if (i == 0) {
                        f6 = 1.0f;
                    } else {
                        f6 = (f4 - f8) / f7;
                    }
                    if (z) {
                        q32Var.r = p1f.a(q32Var.r - (Math.max(0.0f, f7) * f6), (-q32Var.f) + q32Var.e, (q32Var.getHeight() - q32Var.f) + q32Var.e);
                    }
                    axa axaVar5 = q32Var.H;
                    if (axaVar5 != null) {
                        bxa bxaVar = axaVar5.m;
                        float f9 = q32Var.e;
                        if (((float) bxaVar.i) == (-f8) + f9) {
                            bxaVar.i = (-f) + f9;
                        }
                    }
                    q32Var.c();
                }
            });
            axaVar3.a(new n32(this, f, (byte) 0));
            this.w = axaVar3;
            axaVar3.h();
            return;
        }
        this.f = f;
        if (z) {
            this.r = p1f.a(this.r - Math.max(0.0f, f3), (-this.f) + this.e, (getHeight() - this.f) + this.e);
        }
        c();
    }

    public void setScrollEndListener(Runnable runnable) {
        this.F = runnable;
    }

    public void setScrollListener(Runnable runnable) {
        this.E = runnable;
    }

    public void setShouldWaitWebViewScroll(boolean z) {
        this.O = z;
    }

    public void setSwipeOffsetAnimationDisallowed(boolean z) {
        this.s = z;
    }

    public void setSwipeOffsetY(float f) {
        this.r = f;
        c();
    }

    public void setTopActionBarOffsetY(float f) {
        this.e = f;
        c();
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
    }

    public void setWebView(lw0 lw0Var) {
        this.y = lw0Var;
    }
}
