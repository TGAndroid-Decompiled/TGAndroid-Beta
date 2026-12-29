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
public abstract class p32 extends FrameLayout {
    public static final yva f0 = new yva(new ay1((byte) 5), new ay1((byte) 6));
    public Runnable H;
    public Runnable I;
    public o32 J;
    public sza K;
    public int L;
    public g05 M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public float U;
    public float V;
    public boolean W;
    public Object a;
    public final float a0;
    public final cf3 b;
    public final boolean b0;
    public boolean c;
    public long c0;
    public boolean d;
    public float d0;
    public float e;
    public float e0;
    public float f;
    public float h;
    public float n;
    public float r;
    public boolean s;
    public sza w;
    public boolean x;
    public dx0 y;

    public p32(Context context) {
        super(context);
        float f;
        this.e = a.getCurrentActionBarHeight();
        this.f = 0.0f;
        this.h = -1.0f;
        this.n = -2.1474836E9f;
        this.M = new ay1((byte) 7);
        this.Q = true;
        this.V = 0.0f;
        this.W = false;
        this.a0 = nm.M(60.0f);
        this.b0 = true;
        this.b = new cf3(context, new n32(this, ViewConfiguration.get(context).getScaledTouchSlop(), (byte) 0));
        Point point = nm.q;
        if (point.x > point.y) {
            f = 8.0f;
        } else {
            f = 64.0f;
        }
        this.L = nm.M(f);
    }

    public final void a(boolean z, boolean z2) {
        this.S = z;
        this.T = z2;
    }

    public final boolean b(boolean z) {
        dx0 dx0Var = this.y;
        if (dx0Var != null && dx0Var.R) {
            if (z) {
                if (!this.S) {
                    return false;
                }
                return true;
            } else if (!this.T) {
                return false;
            } else {
                return true;
            }
        }
        return true;
    }

    public final void c() {
        setTranslationY(Math.max(this.e, this.f + this.r));
        nm.r(new jp1(this, (byte) 24));
        nm.h3(new jp1(this, (byte) 24));
        Runnable runnable = this.H;
        if (runnable != null) {
            runnable.run();
        }
        o41 o41Var = o41.x;
        if (o41Var != null) {
            o41Var.l();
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
                RenderNode h = pn0.h(obj);
                h.setPosition(0, 0, getWidth(), getHeight());
                recordingCanvas = h.beginRecording();
            } else {
                recordingCanvas = canvas;
            }
            super.dispatchDraw(recordingCanvas);
            Object obj2 = this.a;
            if (obj2 != null) {
                RenderNode h2 = pn0.h(obj2);
                h2.endRecording();
                canvas.drawRenderNode(h2);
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
                this.c0 = motionEvent.getEventTime();
                this.d0 = motionEvent.getX();
                this.e0 = motionEvent.getY();
                this.W = false;
                this.V = 0.0f;
                if (this.R) {
                    this.S = false;
                    this.T = false;
                }
            }
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            int actionIndex = motionEvent.getActionIndex();
            if (Build.VERSION.SDK_INT >= 29) {
                obtain.setLocation(motionEvent.getRawX(actionIndex), motionEvent.getRawY(actionIndex));
            } else {
                obtain.setLocation(motionEvent.getX(actionIndex) + (motionEvent.getRawX() - motionEvent.getX()), motionEvent.getY(actionIndex) + (motionEvent.getRawY() - motionEvent.getY()));
            }
            boolean onTouchEvent = ((GestureDetector) this.b.b).onTouchEvent(obtain);
            obtain.recycle();
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                boolean z = this.c;
                this.d = false;
                this.c = false;
                if (!this.N || this.P) {
                    if (this.x) {
                        this.x = false;
                    } else if (this.Q && (!this.R || (this.r != (-this.f) + this.e && b(false)))) {
                        float f = this.r;
                        int i = this.L;
                        float f2 = -i;
                        int i2 = (f > f2 ? 1 : (f == f2 ? 0 : -1));
                        boolean z2 = this.b0;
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
                            float f3 = this.d0;
                            float f4 = this.e0;
                            Typeface typeface = nm.a;
                            float f5 = f3 - x;
                            float f6 = f4 - y;
                            float sqrt = (float) Math.sqrt((f6 * f6) + (f5 * f5));
                            long eventTime = motionEvent.getEventTime() - this.c0;
                            if (this.J != null && (eventTime > 250 || sqrt > nm.M(200.0f))) {
                                this.J.d(!z);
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
        sza szaVar;
        if (this.N && !z) {
            f = (-getOffsetY()) + getTopActionBarOffsetY();
        }
        if (this.r != f && ((szaVar = this.K) == null || ((float) szaVar.m.i) != f)) {
            this.n = f;
            sza szaVar2 = this.w;
            if (szaVar2 != null) {
                szaVar2.d();
            }
            sza szaVar3 = this.K;
            if (szaVar3 != null) {
                szaVar3.d();
            }
            sza szaVar4 = new sza(this, f0, f);
            szaVar4.m = oq1.k(f, 1200.0f, 1.0f);
            szaVar4.a(new r31(this, runnable, (byte) 2));
            this.K = szaVar4;
            szaVar4.h();
            return;
        }
        if (runnable != null) {
            runnable.run();
        }
        Runnable runnable2 = this.I;
        if (runnable2 != null) {
            runnable2.run();
        }
    }

    public float getOffsetY() {
        return this.f;
    }

    public Object getRenderNode() {
        if (this.a == null && Build.VERSION.SDK_INT >= 31) {
            this.a = aw1.c();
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
        Point point = nm.q;
        if (point.x > point.y) {
            f = 8.0f;
        } else {
            f = 64.0f;
        }
        this.L = nm.M(f);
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
        this.P = z;
    }

    public void setAllowSwipes(boolean z) {
        if (this.Q != z) {
            this.Q = z;
        }
    }

    public void setDelegate(o32 o32Var) {
        this.J = o32Var;
    }

    public void setForceOffsetY(float f) {
        this.f = f;
        c();
    }

    public void setFullSize(boolean z) {
        if (this.N != z) {
            this.N = z;
            if (z) {
                if (this.O) {
                    d(getTopActionBarOffsetY() + (-getOffsetY()));
                    return;
                }
                return;
            }
            d(0.0f);
        }
    }

    public void setIsKeyboardVisible(g05 g05Var) {
        this.M = g05Var;
    }

    public void setOffsetY(final float f) {
        final boolean z;
        if (this.n != -2.1474836E9f) {
            this.h = f;
            return;
        }
        sza szaVar = this.w;
        if (szaVar != null) {
            szaVar.d();
        }
        final float f2 = this.f;
        final float f3 = f - f2;
        if (Math.abs((this.r + f2) - this.e) <= nm.M(1.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (!this.s) {
            sza szaVar2 = this.w;
            if (szaVar2 != null) {
                szaVar2.d();
            }
            sza szaVar3 = new sza(new pp4(f2));
            szaVar3.m = oq1.k(f, 1400.0f, 1.0f);
            szaVar3.b(new gw3() {
                @Override
                public final void a(sza szaVar4, float f4, float f5) {
                    float f6;
                    p32 p32Var = p32.this;
                    p32Var.f = f4;
                    float f7 = f3;
                    int i = (f7 > 0.0f ? 1 : (f7 == 0.0f ? 0 : -1));
                    float f8 = f2;
                    if (i == 0) {
                        f6 = 1.0f;
                    } else {
                        f6 = (f4 - f8) / f7;
                    }
                    if (z) {
                        p32Var.r = mvh.a(p32Var.r - (Math.max(0.0f, f7) * f6), (-p32Var.f) + p32Var.e, (p32Var.getHeight() - p32Var.f) + p32Var.e);
                    }
                    sza szaVar5 = p32Var.K;
                    if (szaVar5 != null) {
                        tza tzaVar = szaVar5.m;
                        float f9 = p32Var.e;
                        if (((float) tzaVar.i) == (-f8) + f9) {
                            tzaVar.i = (-f) + f9;
                        }
                    }
                    p32Var.c();
                }
            });
            szaVar3.a(new m32(this, f, (byte) 0));
            this.w = szaVar3;
            szaVar3.h();
            return;
        }
        this.f = f;
        if (z) {
            this.r = mvh.a(this.r - Math.max(0.0f, f3), (-this.f) + this.e, (getHeight() - this.f) + this.e);
        }
        c();
    }

    public void setScrollEndListener(Runnable runnable) {
        this.I = runnable;
    }

    public void setScrollListener(Runnable runnable) {
        this.H = runnable;
    }

    public void setShouldWaitWebViewScroll(boolean z) {
        this.R = z;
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

    public void setWebView(dx0 dx0Var) {
        this.y = dx0Var;
    }
}
