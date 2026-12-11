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
public abstract class v32 extends FrameLayout {
    public static final hua c0 = new hua(new p32((byte) 2), new p32((byte) 3));
    public Runnable E;
    public Runnable F;
    public u32 G;
    public zxa H;
    public int I;
    public ny4 J;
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
    public final dd3 b;
    public float b0;
    public boolean c;
    public boolean d;
    public float e;
    public float f;
    public float h;
    public float n;
    public float r;
    public boolean s;
    public zxa w;
    public boolean x;
    public uw0 y;

    public v32(Context context) {
        super(context);
        float f;
        this.e = a.getCurrentActionBarHeight();
        this.f = 0.0f;
        this.h = -1.0f;
        this.n = -2.1474836E9f;
        this.J = new p32((byte) 4);
        this.N = true;
        this.S = 0.0f;
        this.T = false;
        this.U = am.M(60.0f);
        this.V = true;
        this.b = new dd3(context, new t32(this, ViewConfiguration.get(context).getScaledTouchSlop(), (byte) 0));
        Point point = am.q;
        if (point.x > point.y) {
            f = 8.0f;
        } else {
            f = 64.0f;
        }
        this.I = am.M(f);
    }

    public final void a(boolean z, boolean z2) {
        this.P = z;
        this.Q = z2;
    }

    public final boolean b(boolean z) {
        uw0 uw0Var = this.y;
        if (uw0Var != null && uw0Var.O) {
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
        am.r(new jp1(this, (byte) 22));
        am.f3(new jp1(this, (byte) 22));
        Runnable runnable = this.E;
        if (runnable != null) {
            runnable.run();
        }
        e41 e41Var = e41.x;
        if (e41Var != null) {
            e41Var.l();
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
                RenderNode e = ao0.e(obj);
                e.setPosition(0, 0, getWidth(), getHeight());
                recordingCanvas = e.beginRecording();
            } else {
                recordingCanvas = canvas;
            }
            super.dispatchDraw(recordingCanvas);
            Object obj2 = this.a;
            if (obj2 != null) {
                RenderNode e2 = ao0.e(obj2);
                e2.endRecording();
                canvas.drawRenderNode(e2);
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
            boolean onTouchEvent = ((GestureDetector) this.b.b).onTouchEvent(obtain);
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
                            Typeface typeface = am.a;
                            float f5 = f3 - x;
                            float f6 = f4 - y;
                            float sqrt = (float) Math.sqrt((f6 * f6) + (f5 * f5));
                            long eventTime = motionEvent.getEventTime() - this.W;
                            if (this.G != null && (eventTime > 250 || sqrt > am.M(200.0f))) {
                                this.G.e(!z);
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
        zxa zxaVar;
        if (this.K && !z) {
            f = (-getOffsetY()) + getTopActionBarOffsetY();
        }
        if (this.r != f && ((zxaVar = this.H) == null || ((float) zxaVar.m.i) != f)) {
            this.n = f;
            zxa zxaVar2 = this.w;
            if (zxaVar2 != null) {
                zxaVar2.d();
            }
            zxa zxaVar3 = this.H;
            if (zxaVar3 != null) {
                zxaVar3.d();
            }
            zxa zxaVar4 = new zxa(this, c0, f);
            zxaVar4.m = kq1.l(f, 1200.0f, 1.0f);
            zxaVar4.a(new g31(this, runnable, (byte) 2));
            this.H = zxaVar4;
            zxaVar4.h();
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
            this.a = em1.c();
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
        Point point = am.q;
        if (point.x > point.y) {
            f = 8.0f;
        } else {
            f = 64.0f;
        }
        this.I = am.M(f);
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

    public void setDelegate(u32 u32Var) {
        this.G = u32Var;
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

    public void setIsKeyboardVisible(ny4 ny4Var) {
        this.J = ny4Var;
    }

    public void setOffsetY(final float f) {
        final boolean z;
        if (this.n != -2.1474836E9f) {
            this.h = f;
            return;
        }
        zxa zxaVar = this.w;
        if (zxaVar != null) {
            zxaVar.d();
        }
        final float f2 = this.f;
        final float f3 = f - f2;
        if (Math.abs((this.r + f2) - this.e) <= am.M(1.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (!this.s) {
            zxa zxaVar2 = this.w;
            if (zxaVar2 != null) {
                zxaVar2.d();
            }
            zxa zxaVar3 = new zxa(new eo4(f2));
            zxaVar3.m = kq1.l(f, 1400.0f, 1.0f);
            zxaVar3.b(new av3() {
                @Override
                public final void a(zxa zxaVar4, float f4, float f5) {
                    float f6;
                    v32 v32Var = v32.this;
                    v32Var.f = f4;
                    float f7 = f3;
                    int i = (f7 > 0.0f ? 1 : (f7 == 0.0f ? 0 : -1));
                    float f8 = f2;
                    if (i == 0) {
                        f6 = 1.0f;
                    } else {
                        f6 = (f4 - f8) / f7;
                    }
                    if (z) {
                        v32Var.r = i2f.a(v32Var.r - (Math.max(0.0f, f7) * f6), (-v32Var.f) + v32Var.e, (v32Var.getHeight() - v32Var.f) + v32Var.e);
                    }
                    zxa zxaVar5 = v32Var.H;
                    if (zxaVar5 != null) {
                        aya ayaVar = zxaVar5.m;
                        float f9 = v32Var.e;
                        if (((float) ayaVar.i) == (-f8) + f9) {
                            ayaVar.i = (-f) + f9;
                        }
                    }
                    v32Var.c();
                }
            });
            zxaVar3.a(new s32(this, f, (byte) 0));
            this.w = zxaVar3;
            zxaVar3.h();
            return;
        }
        this.f = f;
        if (z) {
            this.r = i2f.a(this.r - Math.max(0.0f, f3), (-this.f) + this.e, (getHeight() - this.f) + this.e);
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

    public void setWebView(uw0 uw0Var) {
        this.y = uw0Var;
    }
}
