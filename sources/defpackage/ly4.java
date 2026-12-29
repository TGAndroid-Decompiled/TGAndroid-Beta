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
public class ly4 extends TextureView implements TextureView.SurfaceTextureListener, rle {
    public volatile int H;
    public int I;
    public int J;
    public volatile boolean K;
    public volatile boolean L;
    public boolean M;
    public volatile ky4 N;
    public final int O;
    public final short P;
    public boolean Q;
    public final byte R;
    public int S;
    public final ArrayList T;
    public boolean U;
    public c5b V;
    public final byte W;
    public boolean a;
    public volatile boolean a0;
    public by4 b;
    public final int[] b0;
    public SurfaceTexture c;
    public final int[] c0;
    public final Object d;
    public volatile boolean d0;
    public by4 e;
    public volatile Runnable e0;
    public EGLDisplay f;
    public final GestureDetector f0;
    public ValueAnimator g0;
    public EGLSurface h;
    public AnimatorSet h0;
    public final hy4 i0;
    public final dy4 j0;
    public final dy4 k0;
    public final dy4 l0;
    public EGLContext n;
    public EGL10 r;
    public EGLConfig s;
    public GL10 w;
    public long x;
    public volatile int y;

    public ly4(Context context, int i, int i2) {
        super(context);
        byte b;
        long j;
        this.d = new Object();
        this.K = true;
        int i3 = 0;
        this.L = false;
        this.M = false;
        this.Q = true;
        this.T = new ArrayList();
        this.b0 = new int[1];
        this.c0 = new int[1];
        this.h0 = new AnimatorSet();
        this.i0 = new hy4(this, (byte) 0);
        this.j0 = new ValueAnimator.AnimatorUpdateListener(this) {
            public final ly4 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b2 = r2;
                ly4 ly4Var = this.b;
                switch (b2) {
                    case 0:
                        ly4Var.b.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        return;
                    case 1:
                        ly4Var.b.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        return;
                    default:
                        ly4Var.b.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        return;
                }
            }
        };
        this.k0 = new ValueAnimator.AnimatorUpdateListener(this) {
            public final ly4 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b2 = r2;
                ly4 ly4Var = this.b;
                switch (b2) {
                    case 0:
                        ly4Var.b.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        return;
                    case 1:
                        ly4Var.b.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        return;
                    default:
                        ly4Var.b.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        return;
                }
            }
        };
        this.l0 = new ValueAnimator.AnimatorUpdateListener(this) {
            public final ly4 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b2 = r2;
                ly4 ly4Var = this.b;
                switch (b2) {
                    case 0:
                        ly4Var.b.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        return;
                    case 1:
                        ly4Var.b.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        return;
                    default:
                        ly4Var.b.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        return;
                }
            }
        };
        this.W = i2;
        if (i2 != 1 && i2 != 4 && i2 != 3) {
            b = 5;
        } else {
            b = 1;
        }
        this.R = b;
        if (i2 == 4) {
            j = 0;
        } else {
            j = 2000;
        }
        this.P = (int) j;
        setOpaque(false);
        setRenderer(new by4(context, i, i2));
        this.O = (int) nm.r;
        setSurfaceTextureListener(this);
        GestureDetector gestureDetector = new GestureDetector(context, new gy4(this, i2));
        this.f0 = gestureDetector;
        gestureDetector.setIsLongpressEnabled(true);
        while (true) {
            byte b2 = this.R;
            ArrayList arrayList = this.T;
            if (i3 < b2) {
                i3 = zt6.g(i3, i3, 1, arrayList);
            } else {
                Collections.shuffle(arrayList);
                return;
            }
        }
    }

    public final void a() {
        ValueAnimator valueAnimator = this.g0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.g0.cancel();
            this.g0 = null;
        }
        AnimatorSet animatorSet = this.h0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.h0.cancel();
            this.h0 = null;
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
            cze.m(GLUtils.getEGLErrorString(this.r.eglGetError()), "eglMakeCurrent failed ");
        }
    }

    public final void c() {
        if (this.r.eglGetError() != 12288) {
            ug4.d("cannot swap buffers!");
        }
    }

    public final void d() {
        int glGetError = this.w.glGetError();
        if (glGetError != 0 && this.W == 4) {
            wa5.p(Integer.toHexString(glGetError), "Diamond GL error: 0x");
        }
    }

    public final synchronized void e(float f) {
        int i;
        b();
        if (this.b != null) {
            int i2 = this.H;
            int i3 = this.y;
            if (this.a0) {
                this.r.eglQuerySurface(this.f, this.h, 12375, this.b0);
                this.r.eglQuerySurface(this.f, this.h, 12374, this.c0);
                int i4 = this.b0[0];
                if (i4 > 0 && (i = this.c0[0]) > 0 && (i4 != i2 || i != i3)) {
                    this.c.setDefaultBufferSize(i2, i3);
                    i2 = this.b0[0];
                    i3 = this.c0[0];
                }
            }
            if (i2 != this.I || i3 != this.J) {
                this.I = i2;
                this.J = i3;
                this.b.onSurfaceChanged(this.w, i2, i3);
            }
            by4 by4Var = this.b;
            by4Var.G = f;
            by4Var.onDrawFrame(this.w);
        }
        d();
        if (!this.r.eglSwapBuffers(this.f, this.h) && this.W == 4) {
            throw new IllegalStateException("Diamond buffer swap failed: " + this.r.eglGetError());
        }
    }

    public final synchronized void f(by4 by4Var) {
        if (by4Var != null) {
            this.e = by4Var;
            by4Var.onSurfaceCreated(this.w, this.s);
            this.I = this.H;
            int i = this.y;
            this.J = i;
            by4Var.onSurfaceChanged(this.w, this.I, i);
        }
    }

    public int getMaxFrameRate() {
        if (this.W == 4) {
            if (apa.o() == 2) {
                return 60;
            }
            return 30;
        }
        return this.O;
    }

    public int getMsaaSamples() {
        return 4;
    }

    public float getRenderScale() {
        return 1.0f;
    }

    public final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ly4.i():void");
    }

    public final void j(long j) {
        hy4 hy4Var = this.i0;
        nm.r(hy4Var);
        if (!this.M && this.Q) {
            nm.i3(hy4Var, j);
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
        this.a0 = z;
        if (i3 < 0 && i > 0 && i2 > 0) {
            i = Math.max(1, Math.round(i * renderScale));
            i2 = Math.max(1, Math.round(i2 * renderScale));
            surfaceTexture.setDefaultBufferSize(i, i2);
        }
        this.H = i;
        this.y = i2;
    }

    public final void l() {
        a();
        by4 by4Var = this.b;
        float f = by4Var.d;
        float f2 = by4Var.i;
        float f3 = by4Var.e;
        float f4 = f + f2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.g0 = ofFloat;
        ofFloat.addUpdateListener(new ey4(this, f, f3, f2, (byte) 0));
        this.g0.setDuration(600L);
        this.g0.setInterpolator(new OvershootInterpolator());
        this.g0.start();
        c5b c5bVar = this.V;
        if (c5bVar != null) {
            c5bVar.b(Math.abs(f4));
        }
        j(this.P);
    }

    public final void m(long j) {
        by4 by4Var = this.b;
        if (by4Var != null) {
            by4Var.d = -180.0f;
            nm.i3(new hy4(this, (byte) 1), j);
        }
    }

    public void n() {
        int i;
        if (this.U && this.Q) {
            int i2 = this.S;
            ArrayList arrayList = this.T;
            int intValue = ((Integer) arrayList.get(i2)).intValue();
            int i3 = this.S + 1;
            this.S = i3;
            if (i3 >= arrayList.size()) {
                Collections.shuffle(arrayList);
                this.S = 0;
            }
            dy4 dy4Var = this.l0;
            dy4 dy4Var2 = this.k0;
            if (intValue == 0) {
                int abs = Math.abs(Utilities.b.nextInt() % 4);
                this.h0 = new AnimatorSet();
                byte b = this.W;
                if (b == 4) {
                    float f = this.b.d;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 360.0f + f);
                    ofFloat.addUpdateListener(dy4Var2);
                    ofFloat.setDuration(12000L);
                    ofFloat.setInterpolator(new LinearInterpolator());
                    this.h0.playTogether(ofFloat);
                } else if (abs == 0 && b != 1 && b != 3) {
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.b.i, 48.0f);
                    ofFloat2.addUpdateListener(dy4Var);
                    ofFloat2.setDuration(2300L);
                    ofFloat2.setInterpolator(i63.h);
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(48.0f, 0.0f);
                    ofFloat3.addUpdateListener(dy4Var);
                    ofFloat3.setDuration(500L);
                    ofFloat3.setStartDelay(2300L);
                    ofFloat3.setInterpolator(nm.H);
                    this.h0.playTogether(ofFloat2, ofFloat3);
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
                    ofFloat4.addUpdateListener(dy4Var2);
                    ofFloat4.setDuration(3000L);
                    ofFloat4.setInterpolator(i63.h);
                    ValueAnimator ofFloat5 = ValueAnimator.ofFloat(f2, 0.0f);
                    ofFloat5.addUpdateListener(dy4Var2);
                    ofFloat5.setDuration(1000L);
                    ofFloat5.setStartDelay(3000L);
                    ofFloat5.setInterpolator(nm.H);
                    this.h0.playTogether(ofFloat4, ofFloat5);
                }
                this.h0.addListener(new iy4(this, (byte) 1));
                this.h0.start();
            } else if (intValue == 1) {
                this.h0 = new AnimatorSet();
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(this.b.d, 360.0f);
                ofFloat6.addUpdateListener(dy4Var2);
                ofFloat6.setDuration(8000L);
                ofFloat6.setInterpolator(i63.f);
                this.h0.playTogether(ofFloat6);
                this.h0.addListener(new iy4(this, (byte) 0));
                this.h0.start();
            } else if (intValue == 2) {
                this.h0 = new AnimatorSet();
                ValueAnimator ofFloat7 = ValueAnimator.ofFloat(this.b.d, 184.0f);
                ofFloat7.addUpdateListener(dy4Var2);
                ofFloat7.setDuration(600L);
                i63 i63Var = i63.g;
                ofFloat7.setInterpolator(i63Var);
                ValueAnimator ofFloat8 = ValueAnimator.ofFloat(this.b.i, 50.0f);
                ofFloat8.addUpdateListener(dy4Var);
                ofFloat8.setDuration(600L);
                ofFloat8.setInterpolator(i63Var);
                ValueAnimator ofFloat9 = ValueAnimator.ofFloat(180.0f, 0.0f);
                ofFloat9.addUpdateListener(dy4Var2);
                ofFloat9.setDuration(800L);
                ofFloat9.setStartDelay(10000L);
                OvershootInterpolator overshootInterpolator = nm.H;
                ofFloat9.setInterpolator(overshootInterpolator);
                ValueAnimator ofFloat10 = ValueAnimator.ofFloat(60.0f, 0.0f);
                ofFloat10.addUpdateListener(dy4Var);
                ofFloat10.setDuration(800L);
                ofFloat10.setStartDelay(10000L);
                ofFloat10.setInterpolator(overshootInterpolator);
                ValueAnimator ofFloat11 = ValueAnimator.ofFloat(0.0f, 2.0f, -3.0f, 2.0f, -1.0f, 2.0f, -3.0f, 2.0f, -1.0f, 0.0f);
                ofFloat11.addUpdateListener(this.j0);
                ofFloat11.setDuration(10000L);
                ofFloat11.setInterpolator(new LinearInterpolator());
                this.h0.playTogether(ofFloat7, ofFloat8, ofFloat9, ofFloat10, ofFloat11);
                this.h0.addListener(new iy4(this, (byte) 3));
                this.h0.start();
            } else {
                this.h0 = new AnimatorSet();
                ValueAnimator ofFloat12 = ValueAnimator.ofFloat(this.b.d, 180.0f);
                ofFloat12.addUpdateListener(dy4Var2);
                ofFloat12.setDuration(600L);
                i63 i63Var2 = i63.f;
                ofFloat12.setInterpolator(i63Var2);
                ValueAnimator ofFloat13 = ValueAnimator.ofFloat(180.0f, 360.0f);
                ofFloat13.addUpdateListener(dy4Var2);
                ofFloat13.setDuration(600L);
                ofFloat13.setStartDelay(2000L);
                ofFloat13.setInterpolator(i63Var2);
                this.h0.playTogether(ofFloat12, ofFloat13);
                this.h0.addListener(new iy4(this, (byte) 2));
                this.h0.start();
            }
        }
    }

    public final void o() {
        ky4 ky4Var = this.N;
        this.N = null;
        this.d0 = false;
        if (ky4Var != null) {
            ky4Var.b = true;
            ky4Var.interrupt();
        }
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.U = true;
        this.L = true;
        j(this.P);
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a();
        by4 by4Var = this.b;
        if (by4Var != null) {
            by4Var.d = 0.0f;
            by4Var.i = 0.0f;
            by4Var.e = 0.0f;
        }
        this.U = false;
    }

    @Override
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        o();
        this.d0 = false;
        this.N = new ky4(this, surfaceTexture);
        k(surfaceTexture, i, i2);
        this.x = 1000000000 / Math.max(1, Math.min(this.O, getMaxFrameRate()));
        this.N.start();
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.d0 = false;
        o();
        return true;
    }

    @Override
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
        return this.f0.onTouchEvent(motionEvent);
    }

    public void setBackgroundBitmap(Bitmap bitmap) {
        by4 by4Var = this.b;
        ds5 ds5Var = by4Var.c;
        if (ds5Var != null && ds5Var.a == null) {
            ds5Var.Z = bitmap;
        }
        by4Var.r = bitmap;
    }

    public void setDialogVisible(boolean z) {
        this.M = z;
        if (z) {
            nm.r(this.i0);
            l();
            return;
        }
        j(this.P);
    }

    public void setIdleAnimationEnabled(boolean z) {
        this.Q = z;
        if (z) {
            j(this.P);
            return;
        }
        nm.r(this.i0);
        a();
    }

    public void setPaused(boolean z) {
        boolean z2 = this.K;
        this.K = z;
        if (z2 && !z && this.N != null) {
            this.N.interrupt();
        }
    }

    public synchronized void setRenderer(by4 by4Var) {
        this.b = by4Var;
        this.L = true;
    }

    public void setStarParticlesView(c5b c5bVar) {
        this.V = c5bVar;
    }

    @Override
    public final void updateColors() {
        try {
            by4 by4Var = this.b;
            if (by4Var != null) {
                by4Var.b();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public void g() {
    }

    public void h() {
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
