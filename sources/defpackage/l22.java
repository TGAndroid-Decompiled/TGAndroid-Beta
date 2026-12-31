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
public abstract class l22 extends FrameLayout {
    public static final hpa f0 = new hpa(new zw1((byte) 5), new zw1((byte) 6));
    public Runnable H;
    public Runnable I;
    public k22 J;
    public ata K;
    public int L;
    public qx4 M;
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
    public final lh3 b;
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
    public ata w;
    public boolean x;
    public sw0 y;

    public l22(Context context) {
        super(context);
        float f;
        this.e = a.getCurrentActionBarHeight();
        this.f = 0.0f;
        this.h = -1.0f;
        this.n = -2.1474836E9f;
        this.M = new zw1((byte) 7);
        this.Q = true;
        this.V = 0.0f;
        this.W = false;
        this.a0 = pm.M(60.0f);
        this.b0 = true;
        this.b = new lh3(context, new j22(this, ViewConfiguration.get(context).getScaledTouchSlop(), (byte) 0));
        Point point = pm.q;
        if (point.x > point.y) {
            f = 8.0f;
        } else {
            f = 64.0f;
        }
        this.L = pm.M(f);
    }

    public final void a(boolean z, boolean z2) {
        this.S = z;
        this.T = z2;
    }

    public final boolean b(boolean z) {
        sw0 sw0Var = this.y;
        if (sw0Var != null && sw0Var.R) {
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
        pm.r(new ro1(this, (byte) 24));
        pm.h3(new ro1(this, (byte) 24));
        Runnable runnable = this.H;
        if (runnable != null) {
            runnable.run();
        }
        c41 c41Var = c41.x;
        if (c41Var != null) {
            c41Var.l();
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
                RenderNode h = jn0.h(obj);
                h.setPosition(0, 0, getWidth(), getHeight());
                recordingCanvas = h.beginRecording();
            } else {
                recordingCanvas = canvas;
            }
            super.dispatchDraw(recordingCanvas);
            Object obj2 = this.a;
            if (obj2 != null) {
                RenderNode h2 = jn0.h(obj2);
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
                            Typeface typeface = pm.a;
                            float f5 = f3 - x;
                            float f6 = f4 - y;
                            float sqrt = (float) Math.sqrt((f6 * f6) + (f5 * f5));
                            long eventTime = motionEvent.getEventTime() - this.c0;
                            if (this.J != null && (eventTime > 250 || sqrt > pm.M(200.0f))) {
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
        ata ataVar;
        if (this.N && !z) {
            f = (-getOffsetY()) + getTopActionBarOffsetY();
        }
        if (this.r != f && ((ataVar = this.K) == null || ((float) ataVar.m.i) != f)) {
            this.n = f;
            ata ataVar2 = this.w;
            if (ataVar2 != null) {
                ataVar2.d();
            }
            ata ataVar3 = this.K;
            if (ataVar3 != null) {
                ataVar3.d();
            }
            ata ataVar4 = new ata(this, f0, f);
            ataVar4.m = vp1.k(f, 1200.0f, 1.0f);
            ataVar4.a(new f31(this, runnable, (byte) 2));
            this.K = ataVar4;
            ataVar4.h();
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
            this.a = yu1.c();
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
        Point point = pm.q;
        if (point.x > point.y) {
            f = 8.0f;
        } else {
            f = 64.0f;
        }
        this.L = pm.M(f);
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

    public void setDelegate(k22 k22Var) {
        this.J = k22Var;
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

    public void setIsKeyboardVisible(qx4 qx4Var) {
        this.M = qx4Var;
    }

    public void setOffsetY(final float f) {
        final boolean z;
        if (this.n != -2.1474836E9f) {
            this.h = f;
            return;
        }
        ata ataVar = this.w;
        if (ataVar != null) {
            ataVar.d();
        }
        final float f2 = this.f;
        final float f3 = f - f2;
        if (Math.abs((this.r + f2) - this.e) <= pm.M(1.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (!this.s) {
            ata ataVar2 = this.w;
            if (ataVar2 != null) {
                ataVar2.d();
            }
            ata ataVar3 = new ata(new dn4(f2));
            ataVar3.m = vp1.k(f, 1400.0f, 1.0f);
            ataVar3.b(new qu3() {
                @Override
                public final void a(ata ataVar4, float f4, float f5) {
                    float f6;
                    l22 l22Var = l22.this;
                    l22Var.f = f4;
                    float f7 = f3;
                    int i = (f7 > 0.0f ? 1 : (f7 == 0.0f ? 0 : -1));
                    float f8 = f2;
                    if (i == 0) {
                        f6 = 1.0f;
                    } else {
                        f6 = (f4 - f8) / f7;
                    }
                    if (z) {
                        l22Var.r = o3i.a(l22Var.r - (Math.max(0.0f, f7) * f6), (-l22Var.f) + l22Var.e, (l22Var.getHeight() - l22Var.f) + l22Var.e);
                    }
                    ata ataVar5 = l22Var.K;
                    if (ataVar5 != null) {
                        bta btaVar = ataVar5.m;
                        float f9 = l22Var.e;
                        if (((float) btaVar.i) == (-f8) + f9) {
                            btaVar.i = (-f) + f9;
                        }
                    }
                    l22Var.c();
                }
            });
            ataVar3.a(new i22(this, f, (byte) 0));
            this.w = ataVar3;
            ataVar3.h();
            return;
        }
        this.f = f;
        if (z) {
            this.r = o3i.a(this.r - Math.max(0.0f, f3), (-this.f) + this.e, (getHeight() - this.f) + this.e);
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

    public void setWebView(sw0 sw0Var) {
        this.y = sw0Var;
    }
}
