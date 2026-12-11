package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.animation.LinearInterpolator;
import android.view.animation.OvershootInterpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;
import org.telegram.messenger.Utilities;
public class rw4 extends TextureView implements TextureView.SurfaceTextureListener, bwb {
    public volatile int E;
    public int F;
    public int G;
    public volatile boolean H;
    public volatile boolean I;
    public boolean J;
    public volatile qw4 K;
    public final int L;
    public final short M;
    public boolean N;
    public final byte O;
    public int P;
    public final ArrayList Q;
    public boolean R;
    public k3b S;
    public final byte T;
    public volatile boolean U;
    public final int[] V;
    public final int[] W;
    public boolean a;
    public volatile boolean a0;
    public hw4 b;
    public volatile Runnable b0;
    public SurfaceTexture c;
    public final GestureDetector c0;
    public final Object d;
    public ValueAnimator d0;
    public hw4 e;
    public AnimatorSet e0;
    public EGLDisplay f;
    public final nw4 f0;
    public final jw4 g0;
    public EGLSurface h;
    public final jw4 h0;
    public final jw4 i0;
    public EGLContext n;
    public EGL10 r;
    public EGLConfig s;
    public GL10 w;
    public long x;
    public volatile int y;

    public rw4(Context context, int i, int i2) {
        super(context);
        byte b;
        long j;
        this.d = new Object();
        this.H = true;
        int i3 = 0;
        this.I = false;
        this.J = false;
        this.N = true;
        this.Q = new ArrayList();
        this.V = new int[1];
        this.W = new int[1];
        this.e0 = new AnimatorSet();
        this.f0 = new nw4(this, (byte) 0);
        this.g0 = new ValueAnimator.AnimatorUpdateListener(this) {
            public final rw4 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b2 = r2;
                rw4 rw4Var = this.b;
                switch (b2) {
                    case 0:
                        rw4Var.b.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        return;
                    case 1:
                        rw4Var.b.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        return;
                    default:
                        rw4Var.b.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        return;
                }
            }
        };
        this.h0 = new ValueAnimator.AnimatorUpdateListener(this) {
            public final rw4 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b2 = r2;
                rw4 rw4Var = this.b;
                switch (b2) {
                    case 0:
                        rw4Var.b.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        return;
                    case 1:
                        rw4Var.b.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        return;
                    default:
                        rw4Var.b.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        return;
                }
            }
        };
        this.i0 = new ValueAnimator.AnimatorUpdateListener(this) {
            public final rw4 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b2 = r2;
                rw4 rw4Var = this.b;
                switch (b2) {
                    case 0:
                        rw4Var.b.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        return;
                    case 1:
                        rw4Var.b.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        return;
                    default:
                        rw4Var.b.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        return;
                }
            }
        };
        this.T = i2;
        if (i2 != 1 && i2 != 4 && i2 != 3) {
            b = 5;
        } else {
            b = 1;
        }
        this.O = b;
        if (i2 == 4) {
            j = 0;
        } else {
            j = 2000;
        }
        this.M = (int) j;
        setOpaque(false);
        setRenderer(new hw4(context, i, i2));
        this.L = (int) am.r;
        setSurfaceTextureListener(this);
        GestureDetector gestureDetector = new GestureDetector(context, new mw4(this, i2));
        this.c0 = gestureDetector;
        gestureDetector.setIsLongpressEnabled(true);
        while (true) {
            byte b2 = this.O;
            ArrayList arrayList = this.Q;
            if (i3 < b2) {
                i3 = ah4.g(i3, i3, 1, arrayList);
            } else {
                Collections.shuffle(arrayList);
                return;
            }
        }
    }

    public final void a() {
        ValueAnimator valueAnimator = this.d0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.d0.cancel();
            this.d0 = null;
        }
        AnimatorSet animatorSet = this.e0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.e0.cancel();
            this.e0 = null;
        }
    }

    public final void b() {
        if (this.n.equals(this.r.eglGetCurrentContext()) && this.h.equals(this.r.eglGetCurrentSurface(12377))) {
            return;
        }
        c();
        EGL10 egl10 = this.r;
        EGLDisplay eGLDisplay = this.f;
        EGLSurface eGLSurface = this.h;
        if (egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.n)) {
            c();
        } else {
            odc.j(GLUtils.getEGLErrorString(this.r.eglGetError()), "eglMakeCurrent failed ");
        }
    }

    public final void c() {
        if (this.r.eglGetError() != 12288) {
            lf4.d("cannot swap buffers!");
        }
    }

    public final void d() {
        int glGetError = this.w.glGetError();
        if (glGetError != 0 && this.T == 4) {
            pb5.o(Integer.toHexString(glGetError), "Diamond GL error: 0x");
        }
    }

    public final synchronized void e(float f) {
        int i;
        b();
        if (this.b != null) {
            int i2 = this.E;
            int i3 = this.y;
            if (this.U) {
                this.r.eglQuerySurface(this.f, this.h, 12375, this.V);
                this.r.eglQuerySurface(this.f, this.h, 12374, this.W);
                int i4 = this.V[0];
                if (i4 > 0 && (i = this.W[0]) > 0 && (i4 != i2 || i != i3)) {
                    this.c.setDefaultBufferSize(i2, i3);
                    i2 = this.V[0];
                    i3 = this.W[0];
                }
            }
            if (i2 != this.F || i3 != this.G) {
                this.F = i2;
                this.G = i3;
                this.b.onSurfaceChanged(this.w, i2, i3);
            }
            hw4 hw4Var = this.b;
            hw4Var.G = f;
            hw4Var.onDrawFrame(this.w);
        }
        d();
        if (!this.r.eglSwapBuffers(this.f, this.h) && this.T == 4) {
            throw new IllegalStateException("Diamond buffer swap failed: " + this.r.eglGetError());
        }
    }

    public final synchronized void f(hw4 hw4Var) {
        if (hw4Var != null) {
            this.e = hw4Var;
            hw4Var.onSurfaceCreated(this.w, this.s);
            this.F = this.E;
            int i = this.y;
            this.G = i;
            hw4Var.onSurfaceChanged(this.w, this.F, i);
        }
    }

    public int getMaxFrameRate() {
        if (this.T == 4) {
            if (uma.o() == 2) {
                return 60;
            }
            return 30;
        }
        return this.L;
    }

    public int getMsaaSamples() {
        return 4;
    }

    public float getRenderScale() {
        return 1.0f;
    }

    public final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rw4.i():void");
    }

    public final void j(long j) {
        nw4 nw4Var = this.f0;
        am.r(nw4Var);
        if (!this.J && this.N) {
            am.g3(nw4Var, j);
        }
    }

    public final void k(SurfaceTexture surfaceTexture, int i, int i2) {
        boolean z;
        float renderScale = getRenderScale();
        int i3 = (renderScale > 1.0f ? 1 : (renderScale == 1.0f ? 0 : -1));
        if (i3 < 0) {
            z = true;
        } else {
            z = false;
        }
        this.U = z;
        if (i3 < 0 && i > 0 && i2 > 0) {
            i = Math.max(1, Math.round(i * renderScale));
            i2 = Math.max(1, Math.round(i2 * renderScale));
            surfaceTexture.setDefaultBufferSize(i, i2);
        }
        this.E = i;
        this.y = i2;
    }

    public final void l() {
        a();
        hw4 hw4Var = this.b;
        float f = hw4Var.d;
        float f2 = hw4Var.i;
        float f3 = hw4Var.e;
        float f4 = f + f2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.d0 = ofFloat;
        ofFloat.addUpdateListener(new kw4(this, f, f3, f2, (byte) 0));
        this.d0.setDuration(600L);
        this.d0.setInterpolator(new OvershootInterpolator());
        this.d0.start();
        k3b k3bVar = this.S;
        if (k3bVar != null) {
            k3bVar.b(Math.abs(f4));
        }
        j(this.M);
    }

    public final void m(long j) {
        hw4 hw4Var = this.b;
        if (hw4Var != null) {
            hw4Var.d = -180.0f;
            am.g3(new nw4(this, (byte) 1), j);
        }
    }

    public void n() {
        int i;
        if (this.R && this.N) {
            int i2 = this.P;
            ArrayList arrayList = this.Q;
            int intValue = ((Integer) arrayList.get(i2)).intValue();
            int i3 = this.P + 1;
            this.P = i3;
            if (i3 >= arrayList.size()) {
                Collections.shuffle(arrayList);
                this.P = 0;
            }
            jw4 jw4Var = this.i0;
            jw4 jw4Var2 = this.h0;
            if (intValue == 0) {
                int abs = Math.abs(Utilities.b.nextInt() % 4);
                this.e0 = new AnimatorSet();
                byte b = this.T;
                if (b == 4) {
                    float f = this.b.d;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 360.0f + f);
                    ofFloat.addUpdateListener(jw4Var2);
                    ofFloat.setDuration(12000L);
                    ofFloat.setInterpolator(new LinearInterpolator());
                    this.e0.playTogether(ofFloat);
                } else if (abs == 0 && b != 1 && b != 3) {
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.b.i, 48.0f);
                    ofFloat2.addUpdateListener(jw4Var);
                    ofFloat2.setDuration(2300L);
                    ofFloat2.setInterpolator(r63.h);
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(48.0f, 0.0f);
                    ofFloat3.addUpdateListener(jw4Var);
                    ofFloat3.setDuration(500L);
                    ofFloat3.setStartDelay(2300L);
                    ofFloat3.setInterpolator(am.H);
                    this.e0.playTogether(ofFloat2, ofFloat3);
                } else {
                    if (b != 1 && b != 3) {
                        i = 485;
                    } else {
                        i = 360;
                    }
                    if (abs == 2) {
                        i = -i;
                    }
                    float f2 = i;
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(this.b.i, f2);
                    ofFloat4.addUpdateListener(jw4Var2);
                    ofFloat4.setDuration(3000L);
                    ofFloat4.setInterpolator(r63.h);
                    ValueAnimator ofFloat5 = ValueAnimator.ofFloat(f2, 0.0f);
                    ofFloat5.addUpdateListener(jw4Var2);
                    ofFloat5.setDuration(1000L);
                    ofFloat5.setStartDelay(3000L);
                    ofFloat5.setInterpolator(am.H);
                    this.e0.playTogether(ofFloat4, ofFloat5);
                }
                this.e0.addListener(new ow4(this, (byte) 1));
                this.e0.start();
            } else if (intValue == 1) {
                this.e0 = new AnimatorSet();
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(this.b.d, 360.0f);
                ofFloat6.addUpdateListener(jw4Var2);
                ofFloat6.setDuration(8000L);
                ofFloat6.setInterpolator(r63.f);
                this.e0.playTogether(ofFloat6);
                this.e0.addListener(new ow4(this, (byte) 0));
                this.e0.start();
            } else if (intValue == 2) {
                this.e0 = new AnimatorSet();
                ValueAnimator ofFloat7 = ValueAnimator.ofFloat(this.b.d, 184.0f);
                ofFloat7.addUpdateListener(jw4Var2);
                ofFloat7.setDuration(600L);
                r63 r63Var = r63.g;
                ofFloat7.setInterpolator(r63Var);
                ValueAnimator ofFloat8 = ValueAnimator.ofFloat(this.b.i, 50.0f);
                ofFloat8.addUpdateListener(jw4Var);
                ofFloat8.setDuration(600L);
                ofFloat8.setInterpolator(r63Var);
                ValueAnimator ofFloat9 = ValueAnimator.ofFloat(180.0f, 0.0f);
                ofFloat9.addUpdateListener(jw4Var2);
                ofFloat9.setDuration(800L);
                ofFloat9.setStartDelay(10000L);
                OvershootInterpolator overshootInterpolator = am.H;
                ofFloat9.setInterpolator(overshootInterpolator);
                ValueAnimator ofFloat10 = ValueAnimator.ofFloat(60.0f, 0.0f);
                ofFloat10.addUpdateListener(jw4Var);
                ofFloat10.setDuration(800L);
                ofFloat10.setStartDelay(10000L);
                ofFloat10.setInterpolator(overshootInterpolator);
                ValueAnimator ofFloat11 = ValueAnimator.ofFloat(0.0f, 2.0f, -3.0f, 2.0f, -1.0f, 2.0f, -3.0f, 2.0f, -1.0f, 0.0f);
                ofFloat11.addUpdateListener(this.g0);
                ofFloat11.setDuration(10000L);
                ofFloat11.setInterpolator(new LinearInterpolator());
                this.e0.playTogether(ofFloat7, ofFloat8, ofFloat9, ofFloat10, ofFloat11);
                this.e0.addListener(new ow4(this, (byte) 3));
                this.e0.start();
            } else {
                this.e0 = new AnimatorSet();
                ValueAnimator ofFloat12 = ValueAnimator.ofFloat(this.b.d, 180.0f);
                ofFloat12.addUpdateListener(jw4Var2);
                ofFloat12.setDuration(600L);
                r63 r63Var2 = r63.f;
                ofFloat12.setInterpolator(r63Var2);
                ValueAnimator ofFloat13 = ValueAnimator.ofFloat(180.0f, 360.0f);
                ofFloat13.addUpdateListener(jw4Var2);
                ofFloat13.setDuration(600L);
                ofFloat13.setStartDelay(2000L);
                ofFloat13.setInterpolator(r63Var2);
                this.e0.playTogether(ofFloat12, ofFloat13);
                this.e0.addListener(new ow4(this, (byte) 2));
                this.e0.start();
            }
        }
    }

    public final void o() {
        qw4 qw4Var = this.K;
        this.K = null;
        this.a0 = false;
        if (qw4Var != null) {
            qw4Var.b = true;
            qw4Var.interrupt();
        }
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.R = true;
        this.I = true;
        j(this.M);
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a();
        hw4 hw4Var = this.b;
        if (hw4Var != null) {
            hw4Var.d = 0.0f;
            hw4Var.i = 0.0f;
            hw4Var.e = 0.0f;
        }
        this.R = false;
    }

    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        o();
        this.a0 = false;
        this.K = new qw4(this, surfaceTexture);
        k(surfaceTexture, i, i2);
        this.x = 1000000000 / Math.max(1, Math.min(this.L, getMaxFrameRate()));
        this.K.start();
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.a0 = false;
        o();
        return true;
    }

    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        k(surfaceTexture, i, i2);
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            this.a = false;
            l();
            getParent().requestDisallowInterceptTouchEvent(false);
        }
        return this.c0.onTouchEvent(motionEvent);
    }

    public void setBackgroundBitmap(Bitmap bitmap) {
        hw4 hw4Var = this.b;
        ar5 ar5Var = hw4Var.c;
        if (ar5Var != null && ar5Var.a == null) {
            ar5Var.Z = bitmap;
        }
        hw4Var.r = bitmap;
    }

    public void setDialogVisible(boolean z) {
        this.J = z;
        if (z) {
            am.r(this.f0);
            l();
            return;
        }
        j(this.M);
    }

    public void setIdleAnimationEnabled(boolean z) {
        this.N = z;
        if (z) {
            j(this.M);
            return;
        }
        am.r(this.f0);
        a();
    }

    public void setPaused(boolean z) {
        boolean z2 = this.H;
        this.H = z;
        if (z2 && !z && this.K != null) {
            this.K.interrupt();
        }
    }

    public synchronized void setRenderer(hw4 hw4Var) {
        this.b = hw4Var;
        this.I = true;
    }

    public void setStarParticlesView(k3b k3bVar) {
        this.S = k3bVar;
    }

    @Override
    public final void updateColors() {
        try {
            hw4 hw4Var = this.b;
            if (hw4Var != null) {
                hw4Var.b();
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void g() {
    }

    public void h() {
    }

    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
