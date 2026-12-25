package defpackage;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.GLES30;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.Size;
import android.view.Choreographer;
import android.view.Surface;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.tl.TL_videomessage;
public final class u4a {
    public long A0;
    public long A1;
    public final t4a B;
    public long B0;
    public long B1;
    public final t3a C;
    public long C0;
    public long C1;
    public HandlerThread D;
    public long D0;
    public volatile boolean D1;
    public Handler E;
    public int E0;
    public int E1;
    public SurfaceTexture F;
    public float F0;
    public final float[] F1;
    public Surface G;
    public y5a G0;
    public final r4a G1;
    public SurfaceTexture H;
    public y5a H0;
    public long H1;
    public Surface I;
    public int I0;
    public volatile long I1;
    public long J0;
    public volatile boolean J1;
    public long K0;
    public final q4a K1;
    public EGLSurface L;
    public long L0;
    public long L1;
    public EGLSurface M;
    public long M0;
    public volatile long M1;
    public int N;
    public boolean N0;
    public volatile float N1;
    public int O;
    public volatile boolean O0;
    public volatile float O1;
    public volatile boolean P;
    public long P0;
    public int P1;
    public int Q;
    public long Q0;
    public volatile int Q1;
    public int R;
    public long R0;
    public volatile int R1;
    public int S;
    public int S0;
    public long S1;
    public int T;
    public int T0;
    public long T1;
    public final int[] U;
    public long U0;
    public long U1;
    public final float[] V;
    public long V0;
    public float V1;
    public final float[] W;
    public volatile boolean W0;
    public float W1;
    public d5a X;
    public volatile int X0;
    public float X1;
    public f5a Y;
    public volatile boolean Y0;
    public volatile long Y1;
    public oh6 Z;
    public volatile q3a Z0;
    public volatile long Z1;
    public volatile j32 a;
    public q6a a0;
    public s3a a1;
    public volatile boolean a2;
    public int b;
    public volatile long b0;
    public boolean b1;
    public volatile int b2;
    public int c;
    public volatile long c0;
    public volatile RuntimeException c1;
    public final float[] c2;
    public int d;
    public long d0;
    public final q4a d1;
    public final float[] d2;
    public int e;
    public long e0;
    public i4a e1;
    public boolean e2;
    public ByteBuffer f;
    public long f0;
    public h4a f1;
    public long f2;
    public boolean g;
    public int g0;
    public u3a g1;
    public long g2;
    public long h0;
    public boolean h1;
    public long h2;
    public boolean i0;
    public final ArrayList i1;
    public long i2;
    public int j;
    public volatile float[] j0;
    public final int[] j1;
    public boolean j2;
    public Size k;
    public float[] k0;
    public final FloatBuffer[] k1;
    public final r4a k2;
    public Size l;
    public volatile boolean l0;
    public final int[] l1;
    public Size m;
    public volatile float m0;
    public long m1;
    public final Surface n;
    public volatile float n0;
    public long n1;
    public final Surface o;
    public volatile float o0;
    public boolean o1;
    public final boolean p;
    public volatile float p0;
    public boolean p1;
    public final short q;
    public volatile float q0;
    public boolean q1;
    public final boolean r;
    public int r0;
    public int r1;
    public final f4a s;
    public long s0;
    public int s1;
    public int t;
    public long t0;
    public boolean t1;
    public int u;
    public long u0;
    public boolean u1;
    public int v;
    public long v0;
    public boolean v1;
    public boolean w;
    public boolean w0;
    public int w1;
    public boolean x;
    public boolean x0;
    public byte x1;
    public boolean y;
    public boolean y0;
    public float y1;
    public volatile long z;
    public byte z0;
    public float z1;
    public long h = Long.MIN_VALUE;
    public long i = -1;
    public volatile long A = Long.MAX_VALUE;
    public EGLDisplay J = EGL14.EGL_NO_DISPLAY;
    public EGLContext K = EGL14.EGL_NO_CONTEXT;

    public u4a(Size size, Surface surface, Surface surface2, boolean z, int i, int i2, boolean z2, boolean z3, f4a f4aVar, t4a t4aVar, t3a t3aVar) {
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        this.L = eGLSurface;
        this.M = eGLSurface;
        this.U = new int[1];
        this.V = new float[16];
        this.W = new float[16];
        this.p0 = 1.0f;
        this.t0 = -1L;
        this.v0 = -1L;
        this.d1 = new q4a(this, (byte) 1);
        this.i1 = new ArrayList();
        this.j1 = new int[3];
        this.k1 = new FloatBuffer[2];
        this.l1 = new int[2];
        this.F1 = new float[16];
        this.G1 = new Choreographer.FrameCallback(this) {
            public final u4a b;

            {
                this.b = this;
            }

            @Override
            public final void doFrame(long j) {
                switch (r2) {
                    case 0:
                        u4a u4aVar = this.b;
                        u4aVar.L1 = j;
                        q4a q4aVar = new q4a(u4aVar, (byte) 4);
                        Handler handler = u4aVar.E;
                        if (handler != null) {
                            handler.postAtTime(new dp6(u4aVar, j, q4aVar, (byte) 27), (j / 1000000) + 8);
                            return;
                        }
                        return;
                    default:
                        u4a u4aVar2 = this.b;
                        q4a q4aVar2 = new q4a(u4aVar2, (byte) 3);
                        Handler handler2 = u4aVar2.E;
                        if (handler2 != null) {
                            handler2.postAtTime(new dp6(u4aVar2, j, q4aVar2, (byte) 27), (j / 1000000) + 8);
                            return;
                        }
                        return;
                }
            }
        };
        this.K1 = new q4a(this, (byte) 2);
        this.c2 = new float[3];
        this.d2 = new float[3];
        this.k2 = new Choreographer.FrameCallback(this) {
            public final u4a b;

            {
                this.b = this;
            }

            @Override
            public final void doFrame(long j) {
                switch (r2) {
                    case 0:
                        u4a u4aVar = this.b;
                        u4aVar.L1 = j;
                        q4a q4aVar = new q4a(u4aVar, (byte) 4);
                        Handler handler = u4aVar.E;
                        if (handler != null) {
                            handler.postAtTime(new dp6(u4aVar, j, q4aVar, (byte) 27), (j / 1000000) + 8);
                            return;
                        }
                        return;
                    default:
                        u4a u4aVar2 = this.b;
                        q4a q4aVar2 = new q4a(u4aVar2, (byte) 3);
                        Handler handler2 = u4aVar2.E;
                        if (handler2 != null) {
                            handler2.postAtTime(new dp6(u4aVar2, j, q4aVar2, (byte) 27), (j / 1000000) + 8);
                            return;
                        }
                        return;
                }
            }
        };
        this.k = size;
        this.l = size;
        this.m = size;
        this.n = surface;
        this.o = surface2;
        this.p = z;
        this.q = i;
        this.t = i2;
        this.u = i2;
        this.v = i2;
        this.w = z2;
        this.x = z2;
        this.y = z2;
        this.r = z3;
        this.s = f4aVar;
        this.Q = i;
        this.R = i;
        this.z = 0L;
        this.Y0 = false;
        this.B = t4aVar;
        this.C = t3aVar;
    }

    public static float D(float f) {
        float max = Math.max(0.0f, Math.min(1.0f, f));
        return bxb.B(max, 2.0f, 3.0f, max * max);
    }

    public static void a(String str, boolean z) {
        if (z) {
            return;
        }
        qac.i(y50.l(str, ": 0x"), Integer.toHexString(EGL14.eglGetError()));
    }

    public final void A(long j) {
        int i;
        int glGetError;
        if (this.a != null && !this.g && this.b > 0 && this.i < 0) {
            long j2 = this.h;
            if (j2 == Long.MIN_VALUE || j - j2 >= 250000000) {
                if (this.d == 0) {
                    f4a f4aVar = this.s;
                    String glGetString = GLES20.glGetString(7938);
                    if (glGetString != null && glGetString.startsWith("OpenGL ES 3")) {
                        int i2 = this.b;
                        int[] iArr = new int[1];
                        GLES20.glGenTextures(1, iArr, 0);
                        int i3 = iArr[0];
                        this.c = i3;
                        GLES20.glBindTexture(3553, i3);
                        GLES20.glTexParameteri(3553, 10241, 9729);
                        GLES20.glTexParameteri(3553, 10240, 9729);
                        GLES20.glTexImage2D(3553, 0, 6408, i2, i2, 0, 6408, 5121, null);
                        GLES20.glBindTexture(3553, 0);
                        GLES20.glGenFramebuffers(1, iArr, 0);
                        int i4 = iArr[0];
                        this.d = i4;
                        GLES20.glBindFramebuffer(36160, i4);
                        GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.c, 0);
                        int glCheckFramebufferStatus = GLES20.glCheckFramebufferStatus(36160);
                        GLES20.glBindFramebuffer(36160, 0);
                        if (Build.VERSION.SDK_INT >= 24) {
                            GLES20.glGenBuffers(1, iArr, 0);
                            int i5 = iArr[0];
                            this.e = i5;
                            GLES20.glBindBuffer(35051, i5);
                            GLES20.glBufferData(35051, (i2 * i2) << 2, null, 35041);
                            GLES20.glBindBuffer(35051, 0);
                        } else {
                            this.f = ByteBuffer.allocateDirect((i2 * i2) << 2).order(ByteOrder.nativeOrder());
                        }
                        if (glCheckFramebufferStatus != 36053) {
                            f4aVar.b("keyframes unavailable: framebuffer status=0x" + Integer.toHexString(glCheckFramebufferStatus));
                            w();
                        }
                    } else {
                        f4aVar.b("keyframes unavailable: " + glGetString);
                    }
                    this.g = true;
                    return;
                }
                this.h = j;
                int i6 = this.b;
                boolean glIsEnabled = GLES20.glIsEnabled(3089);
                if (glIsEnabled) {
                    GLES20.glDisable(3089);
                }
                GLES20.glBindFramebuffer(36008, 0);
                GLES20.glBindFramebuffer(36009, this.d);
                if (this.h1) {
                    o4a.a(0, this.q, this.R, this.j1);
                    int i7 = this.R;
                    int[] iArr2 = this.j1;
                    int i8 = iArr2[2];
                    int i9 = (i7 - iArr2[1]) - i8;
                    int i10 = iArr2[0];
                    int i11 = i10 + i8;
                    int i12 = i8 + i9;
                    i = 36008;
                    GLES30.glBlitFramebuffer(i10, i9, i11, i12, 0, i6, i6, 0, 16384, 9729);
                } else {
                    i = 36008;
                    GLES30.glBlitFramebuffer(0, 0, this.Q, this.R, 0, i6, i6, 0, 16384, 9729);
                }
                GLES20.glBindFramebuffer(i, this.d);
                int i13 = this.e;
                if (i13 != 0) {
                    GLES20.glBindBuffer(35051, i13);
                    GLES30.glReadPixels(0, 0, i6, i6, 6408, 5121, 0);
                    GLES20.glBindBuffer(35051, 0);
                } else {
                    this.f.position(0);
                    GLES20.glReadPixels(0, 0, i6, i6, 6408, 5121, this.f);
                }
                GLES20.glBindFramebuffer(36160, 0);
                if (glIsEnabled) {
                    GLES20.glEnable(3089);
                }
                if (this.j == 0 && (glGetError = GLES20.glGetError()) != 0) {
                    this.s.b("keyframes unavailable: readback error=0x" + Integer.toHexString(glGetError));
                    this.g = true;
                    return;
                }
                this.i = j / 1000;
            }
        }
    }

    public final void B(int i, int i2) {
        int i3;
        GLES20.glBindTexture(36197, i);
        if (i2 == this.q) {
            i3 = 9728;
        } else {
            i3 = 9729;
        }
        GLES20.glTexParameteri(36197, 10241, i3);
        GLES20.glTexParameteri(36197, 10240, i3);
    }

    public final int C() {
        float[] fArr = this.j0;
        if (fArr == null) {
            return 0;
        }
        oh6 oh6Var = this.Z;
        if (oh6Var == null) {
            oh6Var = new oh6();
            this.Z = oh6Var;
        }
        if (fArr != this.k0) {
            oh6Var.a(fArr);
            this.k0 = fArr;
        }
        return ((int[]) this.Z.d)[0];
    }

    public final void E() {
        long j = this.H1;
        if (j == 0) {
            j = System.nanoTime();
        }
        EGLExt.eglPresentationTimeANDROID(this.J, this.M, j);
        if (!this.l0) {
            this.I1 = 0L;
            this.J1 = false;
        } else if (this.I1 == 0) {
            this.I1 = j;
        }
    }

    public final void F() {
        Handler handler = this.E;
        HandlerThread handlerThread = this.D;
        if (handler != null) {
            handler.removeCallbacks(this.d1);
        }
        this.E = null;
        this.D = null;
        this.W0 = false;
        if (handler != null && handlerThread != null) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            handler.post(new ig9(this, handlerThread, countDownLatch, (byte) 12));
            try {
                countDownLatch.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public final void G(long j) {
        long j2;
        ArrayList arrayList;
        boolean z;
        long j3;
        this.v0 = j;
        boolean z2 = true;
        try {
            c();
            A(j);
        } catch (RuntimeException e) {
            this.s.b("keyframe capture failed: " + e);
            this.g = true;
            this.i = -1L;
        }
        EGLExt.eglPresentationTimeANDROID(this.J, this.L, j);
        long nanoTime = System.nanoTime();
        if (EGL14.eglSwapBuffers(this.J, this.L)) {
            long nanoTime2 = System.nanoTime();
            this.R0++;
            h4a h4aVar = this.f1;
            long j4 = 1000;
            if (h4aVar != null && !this.i1.isEmpty()) {
                int i = 0;
                while (true) {
                    int size = this.i1.size();
                    arrayList = this.i1;
                    if (i >= size) {
                        break;
                    }
                    TL_videomessage.TL_videoMessageTrackEvent tL_videoMessageTrackEvent = (TL_videomessage.TL_videoMessageTrackEvent) arrayList.get(i);
                    long j5 = j / j4;
                    boolean z3 = tL_videoMessageTrackEvent.instant;
                    TL_videomessage.VideoMessageTrackEventData videoMessageTrackEventData = tL_videoMessageTrackEvent.data;
                    synchronized (h4aVar) {
                        z = z2;
                        j3 = j4;
                        h4aVar.a.add(new g4a(j5, z3, videoMessageTrackEventData));
                    }
                    i++;
                    z2 = z;
                    j4 = j3;
                }
                j2 = j4;
                arrayList.clear();
            } else {
                j2 = 1000;
            }
            long j6 = nanoTime2 - nanoTime;
            this.I0++;
            this.J0 += j6;
            this.K0 = Math.max(this.K0, j6);
            if (this.I0 % 30 == 0) {
                this.s.b("encoder swap: average=" + ((((float) this.J0) / this.I0) / 1000000.0f) + " ms, max=" + (((float) this.K0) / 1000000.0f) + " ms");
            }
            t4a t4aVar = this.B;
            if (t4aVar != null) {
                ((e4a) t4aVar).j(j / j2, nanoTime2);
                return;
            }
            return;
        }
        bf5.o(Integer.toHexString(EGL14.eglGetError()), "Unable to swap EGL buffers: 0x");
    }

    public final float H() {
        long uptimeMillis;
        long j = this.M1;
        if (j == 0) {
            return this.q0;
        }
        long j2 = this.L1;
        if (j2 != 0 && this.e2) {
            uptimeMillis = (j2 / 1000) - (j * 1000);
        } else {
            uptimeMillis = (SystemClock.uptimeMillis() - j) * 1000;
        }
        float max = Math.max(0.0f, Math.min(1.0f, (((float) uptimeMillis) / 1000.0f) / 460.0f));
        if (max >= 1.0f) {
            return this.O1;
        }
        return (n6a.d(max, 0.3f, 0.0f, 0.2f) * (this.O1 - this.N1)) + this.N1;
    }

    public final void I() {
        if (this.W0 && t() && this.E1 != 0) {
            try {
                long nanoTime = System.nanoTime();
                x(this.E1, this.F1);
                long nanoTime2 = System.nanoTime() - nanoTime;
                this.P1++;
                this.T1 += nanoTime2;
                this.U1 = Math.max(this.U1, nanoTime2);
                try {
                    Choreographer.getInstance().postFrameCallback(this.G1);
                    return;
                } catch (RuntimeException unused) {
                    Handler handler = this.E;
                    if (handler != null) {
                        handler.postDelayed(this.K1, 8L);
                        return;
                    } else {
                        this.D1 = false;
                        return;
                    }
                }
            } catch (RuntimeException e) {
                this.D1 = false;
                z(e);
                return;
            }
        }
        if (this.P1 > 0) {
            this.s.b("swap ticks=" + this.P1 + ", shown=" + this.Q1 + ", distinct=" + this.R1 + ", renderAvgMs=" + (((float) (this.T1 / this.P1)) / 1000000.0f) + ", renderMaxMs=" + (((float) this.U1) / 1000000.0f));
        }
        this.Q1 = 0;
        this.R1 = 0;
        this.P1 = 0;
        this.U1 = 0L;
        this.T1 = 0L;
        if (this.M1 != 0 && SystemClock.uptimeMillis() - this.M1 > 460) {
            this.M1 = 0L;
        }
        this.D1 = false;
    }

    public final TL_videomessage.TL_videoMessageTrackEventDataTrackMap J() {
        int i;
        int i2;
        TL_videomessage.TL_videoMessageTrackEventDataTrackMap tL_videoMessageTrackEventDataTrackMap = new TL_videomessage.TL_videoMessageTrackEventDataTrackMap();
        boolean z = this.q1;
        short s = this.q;
        int[] iArr = this.j1;
        if (!z) {
            if (!this.h1) {
                tL_videoMessageTrackEventDataTrackMap.primary = o4a.b(0, 0, this.Q);
                return tL_videoMessageTrackEventDataTrackMap;
            }
            o4a.a(0, s, this.R, iArr);
            tL_videoMessageTrackEventDataTrackMap.primary = o4a.b(iArr[0], iArr[1], iArr[2]);
            return tL_videoMessageTrackEventDataTrackMap;
        }
        if (this.s1 == this.r1) {
            i = 0;
        } else {
            i = 1;
        }
        o4a.a(i, s, this.R, iArr);
        tL_videoMessageTrackEventDataTrackMap.primary = o4a.b(iArr[0], iArr[1], iArr[2]);
        if (this.s1 == this.r1) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        o4a.a(i2, s, this.R, iArr);
        tL_videoMessageTrackEventDataTrackMap.secondary = o4a.b(iArr[0], iArr[1], iArr[2]);
        return tL_videoMessageTrackEventDataTrackMap;
    }

    public final void K() {
        if (this.q1 && this.f1 != null) {
            this.q1 = false;
            this.B1 = 0L;
            l(true, J());
            if (this.t1 || this.u1) {
                this.t1 = false;
                this.u1 = false;
                l(true, new TL_videomessage.TL_videoMessageTrackEventDataLayout());
            }
            u3a u3aVar = this.g1;
            if (u3aVar != null) {
                u3aVar.run();
            }
        }
    }

    public final void L(long r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u4a.L(long):void");
    }

    public final void M(Size size, int i, boolean z) {
        Handler handler = this.E;
        if (this.W0 && handler != null) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            RuntimeException[] runtimeExceptionArr = new RuntimeException[1];
            handler.post(new s4a(this, size, i, z, runtimeExceptionArr, countDownLatch, (byte) 1));
            try {
                countDownLatch.await();
                RuntimeException runtimeException = runtimeExceptionArr[0];
                if (runtimeException != null) {
                    throw runtimeException;
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                fv3.f("Input size update was interrupted", e);
            }
        }
    }

    public final void N() {
        EGLDisplay eGLDisplay = this.J;
        EGLSurface eGLSurface = this.L;
        int[] iArr = this.U;
        if (EGL14.eglQuerySurface(eGLDisplay, eGLSurface, 12375, iArr, 0)) {
            int i = iArr[0];
            if (EGL14.eglQuerySurface(this.J, this.L, 12374, iArr, 0)) {
                int i2 = iArr[0];
                if (i > 0 && i2 > 0 && (i != this.Q || i2 != this.R)) {
                    this.Q = i;
                    this.R = i2;
                    this.s.b("EGL output size changed: " + i + "x" + i2);
                }
                EGLSurface eGLSurface2 = this.M;
                if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                    this.S = u(eGLSurface2, 12375);
                    this.T = u(this.M, 12374);
                }
            }
        }
    }

    public final void b() {
        if (!this.h1) {
            return;
        }
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
    }

    public final void c() {
        boolean z;
        ByteBuffer byteBuffer;
        long j = this.i;
        if (j >= 0) {
            this.i = -1L;
            int i = this.b;
            int i2 = this.e;
            if (i2 != 0) {
                z = true;
            } else {
                z = false;
            }
            try {
                try {
                    if (z) {
                        GLES20.glBindBuffer(35051, i2);
                        byteBuffer = (ByteBuffer) GLES30.glMapBufferRange(35051, 0, (i * i) << 2, 1);
                    } else {
                        byteBuffer = this.f;
                        byteBuffer.position(0);
                    }
                    j32 j32Var = this.a;
                    if (byteBuffer != null && j32Var != null) {
                        Bitmap createBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
                        createBitmap.copyPixelsFromBuffer(byteBuffer);
                        createBitmap.setHasAlpha(false);
                        this.j++;
                        j32Var.l(j, createBitmap);
                    }
                    if (z && byteBuffer != null) {
                        GLES30.glUnmapBuffer(35051);
                    }
                    if (z) {
                        GLES20.glBindBuffer(35051, 0);
                    }
                } catch (RuntimeException e) {
                    this.s.b("keyframe readback failed: " + e);
                    this.g = true;
                    if (z) {
                        GLES20.glBindBuffer(35051, 0);
                    }
                }
            } catch (Throwable th) {
                if (z) {
                    GLES20.glBindBuffer(35051, 0);
                }
                throw th;
            }
        }
    }

    public final void d(int i, float[] fArr, int i2, int i3, boolean z) {
        long j;
        int i4;
        float[] fArr2;
        Size size;
        int i5;
        float f;
        float f2;
        boolean z2;
        if (this.l0 && this.p && this.O != 0) {
            boolean z3 = this.P;
            if (z3) {
                j = this.M0;
            } else {
                j = this.P0;
            }
            if (j != 0) {
                if (this.Y == null) {
                    this.Y = new f5a();
                }
                if (z3) {
                    i4 = this.N;
                    fArr2 = this.V;
                    size = this.l;
                    i5 = this.u;
                } else {
                    i4 = this.O;
                    fArr2 = this.W;
                    size = this.m;
                    i5 = this.v;
                }
                int i6 = i4;
                float[] fArr3 = fArr2;
                Size size2 = size;
                int i7 = i5;
                Size size3 = this.k;
                int i8 = this.t;
                if (size2 != null && size3 != null) {
                    float max = Math.max(0.0f, Math.min(1.0f, H()));
                    float f3 = this.p0;
                    if (max > 0.001f && max < 0.999f) {
                        if (!z) {
                            GLES20.glBindFramebuffer(36160, 0);
                            GLES20.glViewport(0, 0, i2, i3);
                            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                            GLES20.glClear(16384);
                            int C = C();
                            glf.e(max, this.m0, this.n0, this.o0, this.c2, this.d2);
                            float f4 = glf.f(max);
                            if (f4 > 0.0f) {
                                f5a f5aVar = this.Y;
                                int i9 = this.X0;
                                float[] fArr4 = this.c2;
                                f2 = 0.0f;
                                f5aVar.c(i6, fArr3, size2, i7, i9, fArr4[0], fArr4[1], fArr4[2], f3, true, i2, i3, C, max);
                                f = f3;
                            } else {
                                f = f3;
                                f2 = 0.0f;
                            }
                            f5a f5aVar2 = this.Y;
                            int i10 = this.X0;
                            float[] fArr5 = this.d2;
                            f5aVar2.c(i, fArr, size3, i8, i10, fArr5[0], fArr5[1], fArr5[2], 1.0f, true, i2, i3, C, 1.0f - max);
                            if (f4 < 1.0f) {
                                f5a f5aVar3 = this.Y;
                                int i11 = this.X0;
                                float[] fArr6 = this.c2;
                                float f5 = fArr6[0];
                                float f6 = fArr6[1];
                                float f7 = fArr6[2];
                                float f8 = (1.0f - f4) * f;
                                if (f4 <= f2) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                f5aVar3.c(i6, fArr3, size2, i7, i11, f5, f6, f7, f8, z2, i2, i3, C, max);
                            }
                        }
                    } else if (max >= 0.999f) {
                        f5a f5aVar4 = this.Y;
                        int i12 = this.X0;
                        if (!z) {
                            f5aVar4.c(i6, fArr3, size2, i7, i12, 0.5f, 0.5f, 1.5f, 1.0f, false, i2, i3, 0, 0.0f);
                        } else {
                            f5aVar4.c(i, fArr, size3, i8, i12, this.m0, this.n0, this.o0, f3, true, i2, i3, 0, 0.0f);
                        }
                    } else if (z) {
                        this.Y.c(i6, fArr3, size2, i7, this.X0, this.m0, this.n0, this.o0, f3, true, i2, i3, 0, 0.0f);
                    }
                }
            }
        }
    }

    public final void e(boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u4a.e(boolean):void");
    }

    public final void f(int i, long j, float[] fArr) {
        Size size;
        int i2;
        boolean z;
        int i3;
        float[] fArr2;
        int i4;
        int i5;
        K();
        long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        float min = Math.min(1.0f, ((float) (elapsedRealtimeNanos - this.d0)) / 4.6E8f);
        if (this.a0 == null) {
            this.a0 = new q6a();
        }
        boolean z2 = this.i0;
        if (z2) {
            size = this.m;
            i2 = this.v;
        } else {
            size = this.l;
            i2 = this.u;
        }
        if (size != null && size.equals(this.k) && i2 == this.t) {
            z = true;
        } else {
            z = false;
        }
        if (!z && size != null) {
            this.X.D(size, i2);
        }
        d5a d5aVar = this.X;
        if (z2) {
            i3 = this.O;
            fArr2 = this.W;
        } else {
            i3 = this.N;
            fArr2 = this.V;
        }
        d5aVar.f(fArr2, i3, false);
        if (!z && size != null) {
            this.X.D(this.k, this.t);
        }
        this.X.f(fArr, i, true);
        b();
        d5a d5aVar2 = this.X;
        q6a q6aVar = this.a0;
        boolean z3 = this.h1;
        if (z3) {
            i4 = this.q;
        } else {
            i4 = this.Q;
        }
        int i6 = i4;
        if (z3) {
            i5 = this.q;
        } else {
            i5 = this.R;
        }
        d5aVar2.w(q6aVar, min, 0.0f, 1.0f, 0, i6, i5, true);
        long m = m(j);
        if (m < this.A) {
            G(m);
        }
        if (!this.j2) {
            g();
            s();
        }
        s3a s3aVar = this.a1;
        if (s3aVar != null) {
            this.a1 = null;
            s3aVar.run();
        }
        if (min >= 1.0f) {
            this.d0 = 0L;
            this.b2 = 0;
            this.b0 = 150000000 + elapsedRealtimeNanos;
            this.c0 = elapsedRealtimeNanos + 400000000;
        }
    }

    public final void g() {
        if (this.a0 != null && this.M != EGL14.EGL_NO_SURFACE) {
            float min = Math.min(1.0f, ((float) (SystemClock.elapsedRealtimeNanos() - this.d0)) / 4.6E8f);
            EGLDisplay eGLDisplay = this.J;
            EGLSurface eGLSurface = this.M;
            if (EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.K)) {
                this.X.w(this.a0, min, 0.0f, 1.0f, C(), this.S, this.T, false);
                E();
                EGL14.eglSwapBuffers(this.J, this.M);
                this.b2++;
                r();
            }
        }
    }

    public final void h(int r25, float[] r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u4a.h(int, float[]):void");
    }

    public final void i(int i, int i2) {
        Size size;
        int i3;
        float[] fArr;
        long j;
        int i4;
        if (i == 1) {
            size = this.m;
            i3 = this.v;
            fArr = this.W;
        } else {
            size = this.l;
            i3 = this.u;
            fArr = this.V;
        }
        if (size != null) {
            if (i == 1) {
                j = this.P0;
            } else {
                j = this.M0;
            }
            if (j != 0) {
                boolean B = d5a.B(fArr);
                int height = ((((size.getHeight() + (size.getWidth() * 31)) * 31) + i3) * 31) + (this.X0 << 1) + (B ? 1 : 0);
                FloatBuffer[] floatBufferArr = this.k1;
                if (floatBufferArr[i] == null || this.l1[i] != height) {
                    floatBufferArr[i] = d5a.j(size, i3, B, this.X0);
                    this.l1[i] = height;
                }
                o4a.a(i2, this.q, this.R, this.j1);
                d5a d5aVar = this.X;
                if (i == 1) {
                    i4 = this.O;
                } else {
                    i4 = this.N;
                }
                FloatBuffer floatBuffer = this.k1[i];
                int[] iArr = this.j1;
                int i5 = iArr[0];
                int i6 = iArr[2];
                d5aVar.getClass();
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glViewport(i5, (this.R - iArr[1]) - i6, i6, i6);
                GLES20.glDisable(3042);
                z4a z4aVar = d5aVar.j;
                GLES20.glUseProgram(z4aVar.a);
                d5aVar.r.position(0);
                GLES20.glVertexAttribPointer(0, 3, 5126, false, 12, (Buffer) d5aVar.r);
                floatBuffer.position(0);
                GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) floatBuffer);
                GLES20.glUniformMatrix4fv(z4aVar.d, 1, false, fArr, 0);
                d5a.c(i4);
                GLES20.glDrawArrays(5, 0, 4);
            }
        }
    }

    public final void j() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u4a.j():void");
    }

    public final void k(String str) {
        StringBuilder p = k09.p("preview surface lost: step=", str, ", error=0x");
        p.append(Integer.toHexString(EGL14.eglGetError()));
        this.s.b(p.toString());
        r();
        EGL14.eglDestroySurface(this.J, this.M);
        this.M = EGL14.EGL_NO_SURFACE;
    }

    public final void l(boolean z, TL_videomessage.VideoMessageTrackEventData videoMessageTrackEventData) {
        TL_videomessage.TL_videoMessageTrackEvent tL_videoMessageTrackEvent = new TL_videomessage.TL_videoMessageTrackEvent();
        tL_videoMessageTrackEvent.instant = z;
        tL_videoMessageTrackEvent.data = videoMessageTrackEventData;
        this.i1.add(tL_videoMessageTrackEvent);
    }

    public final long m(long j) {
        if (this.z != 0) {
            if (this.w) {
                j = Math.max(0L, j - this.z);
            } else {
                if (this.t0 < 0) {
                    this.t0 = j;
                    this.u0 = n();
                }
                j = Math.max(0L, j - this.t0) + this.u0;
            }
        }
        return Math.max(j, this.v0 + 1000);
    }

    public final long n() {
        long max;
        if (this.z == 0) {
            max = this.v0 + 33333333;
        } else {
            max = Math.max(0L, SystemClock.elapsedRealtimeNanos() - this.z);
        }
        return Math.max(max, this.v0 + 1000);
    }

    public final float o(long j) {
        long max = Math.max(0L, j - this.B0);
        long max2 = Math.max(33L, this.E0) * 1000000;
        float f = ((this.X.a * 4.0f) / 48.0f) * 1.15f;
        if (max <= max2) {
            float max3 = 1.0f - Math.max(0.0f, Math.min(1.0f, ((float) max) / ((float) max2)));
            return (1.0f - (((max3 * max3) * max3) * max3)) * f;
        }
        return f * ((float) Math.sqrt((Math.log1p(((float) (max - max2)) / ((float) max2)) * 0.3499999940395355d) + 1.0d));
    }

    public final void p() {
        boolean z;
        boolean z2;
        boolean z3;
        EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
        this.J = eglGetDisplay;
        if (eglGetDisplay != EGL14.EGL_NO_DISPLAY) {
            int i = 2;
            int[] iArr = new int[2];
            if (EGL14.eglInitialize(eglGetDisplay, iArr, 0, iArr, 1)) {
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                int[] iArr2 = new int[1];
                if (EGL14.eglChooseConfig(this.J, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12610, 1, 12344}, 0, eGLConfigArr, 0, 1, iArr2, 0) && iArr2[0] != 0) {
                    EGLContext eglCreateContext = EGL14.eglCreateContext(this.J, eGLConfigArr[0], EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
                    this.K = eglCreateContext;
                    if (eglCreateContext != EGL14.EGL_NO_CONTEXT) {
                        z = true;
                    } else {
                        z = false;
                    }
                    a("Unable to create EGL context", z);
                    int[] iArr3 = {12344};
                    EGLSurface eglCreateWindowSurface = EGL14.eglCreateWindowSurface(this.J, eGLConfigArr[0], this.n, iArr3, 0);
                    this.L = eglCreateWindowSurface;
                    if (eglCreateWindowSurface != EGL14.EGL_NO_SURFACE) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    a("Unable to create EGL surface", z2);
                    Surface surface = this.o;
                    if (surface != null) {
                        EGLSurface eglCreateWindowSurface2 = EGL14.eglCreateWindowSurface(this.J, eGLConfigArr[0], surface, iArr3, 0);
                        this.M = eglCreateWindowSurface2;
                        if (eglCreateWindowSurface2 != EGL14.EGL_NO_SURFACE) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        a("Unable to create preview EGL surface", z3);
                        this.S = u(this.M, 12375);
                        this.T = u(this.M, 12374);
                    }
                    r();
                    this.s.b("GL initialized: egl=" + iArr[0] + "." + iArr[1] + ", vendor=" + GLES20.glGetString(7936) + ", renderer=" + GLES20.glGetString(7937) + ", version=" + GLES20.glGetString(7938) + ", elapsedMs=" + ((System.nanoTime() - this.V0) / 1000000));
                    boolean z4 = this.p;
                    if (!z4) {
                        i = 1;
                    }
                    int[] iArr4 = new int[i];
                    GLES20.glGenTextures(i, iArr4, 0);
                    int i2 = iArr4[0];
                    this.N = i2;
                    GLES20.glBindTexture(36197, i2);
                    B(i2, this.t);
                    GLES20.glTexParameteri(36197, 10242, 33071);
                    GLES20.glTexParameteri(36197, 10243, 33071);
                    SurfaceTexture surfaceTexture = new SurfaceTexture(this.N);
                    this.F = surfaceTexture;
                    surfaceTexture.setDefaultBufferSize(this.k.getWidth(), this.k.getHeight());
                    this.F.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener(this) {
                        public final u4a b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                            byte b = r2;
                            u4a u4aVar = this.b;
                            switch (b) {
                                case 0:
                                    u4aVar.e(false);
                                    return;
                                default:
                                    u4aVar.e(true);
                                    return;
                            }
                        }
                    }, this.E);
                    this.G = new Surface(this.F);
                    if (z4) {
                        int i3 = iArr4[1];
                        this.O = i3;
                        GLES20.glBindTexture(36197, i3);
                        B(i3, this.t);
                        GLES20.glTexParameteri(36197, 10242, 33071);
                        GLES20.glTexParameteri(36197, 10243, 33071);
                        SurfaceTexture surfaceTexture2 = new SurfaceTexture(this.O);
                        this.H = surfaceTexture2;
                        surfaceTexture2.setDefaultBufferSize(this.k.getWidth(), this.k.getHeight());
                        this.H.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener(this) {
                            public final u4a b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onFrameAvailable(SurfaceTexture surfaceTexture22) {
                                byte b = r2;
                                u4a u4aVar = this.b;
                                switch (b) {
                                    case 0:
                                        u4aVar.e(false);
                                        return;
                                    default:
                                        u4aVar.e(true);
                                        return;
                                }
                            }
                        }, this.E);
                        this.I = new Surface(this.H);
                    }
                    d5a d5aVar = new d5a(this.q, Math.min(this.S, this.T), this.k, this.t, this.r);
                    this.X = d5aVar;
                    int i4 = ((this.X0 % 360) + 360) % 360;
                    if (d5aVar.v != i4) {
                        d5aVar.v = i4;
                        d5aVar.C();
                    }
                    short s = this.q;
                    GLES20.glViewport(0, 0, s, s);
                    return;
                }
                qac.g("Unable to choose EGL config");
                return;
            }
            qac.g("Unable to initialize EGL");
            return;
        }
        qac.g("Unable to get EGL display");
    }

    public final boolean q(int i, float[] fArr) {
        long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        long j = this.f0;
        if (j == 0) {
            this.f0 = elapsedRealtimeNanos;
            j = elapsedRealtimeNanos;
        }
        boolean z = false;
        if (elapsedRealtimeNanos - j > 600000000) {
            return false;
        }
        if (this.X.o(i, fArr) <= 8) {
            z = true;
        }
        int i2 = this.g0;
        if (z) {
            this.g0 = i2 + 1;
            return z;
        }
        if (i2 > 0) {
            this.s.b("startup black frames skipped: count=" + this.g0 + ", elapsedMs=" + (((float) (elapsedRealtimeNanos - this.f0)) / 1000000.0f));
        }
        return z;
    }

    public final void r() {
        EGLDisplay eGLDisplay = this.J;
        EGLSurface eGLSurface = this.L;
        if (EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.K)) {
            return;
        }
        bf5.o(Integer.toHexString(EGL14.eglGetError()), "Unable to make EGL context current: 0x");
    }

    public final void s() {
        if (!this.j2) {
            this.j2 = true;
            try {
                Choreographer.getInstance().postFrameCallback(this.k2);
            } catch (RuntimeException unused) {
                this.j2 = false;
                Handler handler = this.E;
                if (handler != null) {
                    handler.postDelayed(this.d1, 16L);
                }
            }
        }
    }

    public final boolean t() {
        if (this.l0 && this.p && this.O != 0) {
            long j = this.M1;
            if (j == 0 || SystemClock.uptimeMillis() - j >= 460) {
                float H = H();
                if (H > 0.001f && H < 0.999f) {
                    return true;
                }
            } else {
                return true;
            }
        }
        if (this.l0 && this.p && this.O != 0 && SystemClock.uptimeMillis() < this.Y1) {
            return true;
        }
        return false;
    }

    public final int u(EGLSurface eGLSurface, int i) {
        EGLDisplay eGLDisplay = this.J;
        int[] iArr = this.U;
        if (!EGL14.eglQuerySurface(eGLDisplay, eGLSurface, i, iArr, 0)) {
            return this.q;
        }
        return Math.max(1, iArr[0]);
    }

    public final void v() {
        long nanoTime;
        String valueOf;
        String valueOf2;
        EGLSurface eGLSurface;
        EGLContext eGLContext;
        int i = this.d;
        f4a f4aVar = this.s;
        if (i != 0) {
            try {
                c();
                w();
            } catch (RuntimeException unused) {
            }
            f4aVar.b("keyframes captured: " + this.j);
        }
        q6a q6aVar = this.a0;
        if (q6aVar != null) {
            try {
                GLES20.glDeleteProgram(q6aVar.a);
            } catch (RuntimeException unused2) {
            }
            this.a0 = null;
        }
        f5a f5aVar = this.Y;
        if (f5aVar != null) {
            try {
                GLES20.glDeleteProgram(f5aVar.a);
                GLES20.glDeleteProgram(f5aVar.b);
            } catch (RuntimeException unused3) {
            }
            this.Y = null;
        }
        oh6 oh6Var = this.Z;
        if (oh6Var != null) {
            try {
                GLES20.glDeleteProgram(oh6Var.a);
                GLES20.glDeleteTextures(1, (int[]) oh6Var.d, 0);
            } catch (RuntimeException unused4) {
            }
            this.Z = null;
            this.k0 = null;
        }
        if (this.V0 == 0) {
            nanoTime = 0;
        } else {
            nanoTime = System.nanoTime() - this.V0;
        }
        StringBuilder sb = new StringBuilder("GL summary: inputFrames=");
        sb.append(this.L0);
        sb.append(", inputFps=");
        long j = this.L0;
        int i2 = (nanoTime > 0L ? 1 : (nanoTime == 0L ? 0 : -1));
        Object obj = "n/a";
        if (i2 <= 0) {
            valueOf = "n/a";
        } else {
            valueOf = String.valueOf((j * 1.0E9d) / nanoTime);
        }
        sb.append(valueOf);
        sb.append(", primaryInputFrames=");
        sb.append(this.M0);
        sb.append(", secondaryInputFrames=");
        sb.append(this.P0);
        sb.append(", preOriginFrames=");
        sb.append(this.Q0);
        sb.append(", submittedFrames=");
        sb.append(this.R0);
        sb.append(", submittedFps=");
        long j2 = this.R0;
        if (i2 <= 0) {
            valueOf2 = "n/a";
        } else {
            valueOf2 = String.valueOf((j2 * 1.0E9d) / nanoTime);
        }
        sb.append(valueOf2);
        sb.append(", syntheticFrames=");
        sb.append(this.S0);
        sb.append(", largeFrameGaps=");
        sb.append(this.T0);
        sb.append(", maxFrameGapMs=");
        sb.append(((float) this.U0) / 1000000.0f);
        sb.append(", gpuSamples=0, gpuAverageMs=n/a, gpuMaxMs=0.0, swapAverageMs=");
        int i3 = this.I0;
        if (i3 != 0) {
            obj = Float.valueOf((((float) this.J0) / i3) / 1000000.0f);
        }
        sb.append(obj);
        sb.append(", swapMaxMs=");
        sb.append(((float) this.K0) / 1000000.0f);
        f4aVar.b(sb.toString());
        Handler handler = this.E;
        if (handler != null) {
            handler.removeCallbacks(this.d1);
        }
        EGLDisplay eGLDisplay = this.J;
        if (eGLDisplay != EGL14.EGL_NO_DISPLAY && (eGLSurface = this.L) != EGL14.EGL_NO_SURFACE && (eGLContext = this.K) != EGL14.EGL_NO_CONTEXT) {
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, eGLContext);
        }
        SurfaceTexture surfaceTexture = this.F;
        if (surfaceTexture != null) {
            surfaceTexture.setOnFrameAvailableListener(null);
        }
        SurfaceTexture surfaceTexture2 = this.H;
        if (surfaceTexture2 != null) {
            surfaceTexture2.setOnFrameAvailableListener(null);
        }
        Surface surface = this.G;
        if (surface != null) {
            surface.release();
            this.G = null;
        }
        SurfaceTexture surfaceTexture3 = this.F;
        if (surfaceTexture3 != null) {
            surfaceTexture3.release();
            this.F = null;
        }
        Surface surface2 = this.I;
        if (surface2 != null) {
            surface2.release();
            this.I = null;
        }
        SurfaceTexture surfaceTexture4 = this.H;
        if (surfaceTexture4 != null) {
            surfaceTexture4.release();
            this.H = null;
        }
        d5a d5aVar = this.X;
        if (d5aVar != null) {
            d5aVar.j.b();
            d5aVar.k.b();
            b5a b5aVar = d5aVar.l;
            if (b5aVar != null) {
                b5aVar.b();
            }
            a5a a5aVar = d5aVar.m;
            if (a5aVar != null) {
                a5aVar.b();
            }
            d5aVar.n.b();
            d5aVar.o.b();
            d5aVar.p.b();
            lf0 lf0Var = d5aVar.H;
            if (lf0Var != null) {
                lf0Var.b();
            }
            lf0 lf0Var2 = d5aVar.q;
            if (lf0Var2 != null) {
                lf0Var2.b();
            }
            int[] iArr = d5aVar.x;
            GLES20.glDeleteTextures(iArr.length, iArr, 0);
            int[] iArr2 = d5aVar.w;
            GLES20.glDeleteFramebuffers(iArr2.length, iArr2, 0);
            this.X = null;
        }
        int i4 = this.N;
        if (i4 != 0) {
            GLES20.glDeleteTextures(1, new int[]{i4}, 0);
            this.N = 0;
        }
        int i5 = this.O;
        if (i5 != 0) {
            GLES20.glDeleteTextures(1, new int[]{i5}, 0);
            this.O = 0;
        }
        EGLDisplay eGLDisplay2 = this.J;
        if (eGLDisplay2 != EGL14.EGL_NO_DISPLAY) {
            EGLSurface eGLSurface2 = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface2, eGLSurface2, EGL14.EGL_NO_CONTEXT);
            EGLSurface eGLSurface3 = this.L;
            if (eGLSurface3 != EGL14.EGL_NO_SURFACE) {
                EGL14.eglDestroySurface(this.J, eGLSurface3);
            }
            EGLSurface eGLSurface4 = this.M;
            if (eGLSurface4 != EGL14.EGL_NO_SURFACE) {
                EGL14.eglDestroySurface(this.J, eGLSurface4);
            }
            EGLContext eGLContext2 = this.K;
            if (eGLContext2 != EGL14.EGL_NO_CONTEXT) {
                EGL14.eglDestroyContext(this.J, eGLContext2);
            }
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(this.J);
        }
        this.J = EGL14.EGL_NO_DISPLAY;
        this.K = EGL14.EGL_NO_CONTEXT;
        EGLSurface eGLSurface5 = EGL14.EGL_NO_SURFACE;
        this.L = eGLSurface5;
        this.M = eGLSurface5;
    }

    public final void w() {
        int[] iArr = new int[1];
        int i = this.e;
        if (i != 0) {
            iArr[0] = i;
            GLES20.glDeleteBuffers(1, iArr, 0);
            this.e = 0;
        }
        int i2 = this.d;
        if (i2 != 0) {
            iArr[0] = i2;
            GLES20.glDeleteFramebuffers(1, iArr, 0);
            this.d = 0;
        }
        int i3 = this.c;
        if (i3 != 0) {
            iArr[0] = i3;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.c = 0;
        }
    }

    public final void x(int i, float[] fArr) {
        if (this.M != EGL14.EGL_NO_SURFACE && this.X != null) {
            if (fArr != this.F1 && this.D1 && t()) {
                this.E1 = i;
                System.arraycopy(fArr, 0, this.F1, 0, 16);
                return;
            }
            float[] fArr2 = this.F1;
            if (fArr != fArr2) {
                this.E1 = i;
                System.arraycopy(fArr, 0, fArr2, 0, 16);
            }
            EGLDisplay eGLDisplay = this.J;
            EGLSurface eGLSurface = this.M;
            if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.K)) {
                k("make current");
                return;
            }
            try {
                h(i, fArr);
                if (!EGL14.eglSwapBuffers(this.J, this.M)) {
                    k("swap");
                }
            } finally {
                r();
            }
        }
    }

    public final void y(int i, float[] fArr) {
        if (this.z0 == 0) {
            x(i, fArr);
        }
        s3a s3aVar = this.a1;
        if (s3aVar != null) {
            this.a1 = null;
            s3aVar.run();
        }
    }

    public final void z(RuntimeException runtimeException) {
        this.s.a("GL error", runtimeException);
        t3a t3aVar = this.C;
        if (t3aVar != null) {
            ap8 ap8Var = t3aVar.b;
            ((f6a) ap8Var.b).i.post(new u5a(ap8Var, runtimeException, (byte) 0));
        }
    }
}
