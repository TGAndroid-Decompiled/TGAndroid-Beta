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
public final class g4a {
    public long A0;
    public long A1;
    public final f4a B;
    public long B0;
    public long B1;
    public final f3a C;
    public long C0;
    public volatile boolean C1;
    public HandlerThread D;
    public long D0;
    public int D1;
    public Handler E;
    public int E0;
    public final float[] E1;
    public SurfaceTexture F;
    public float F0;
    public final d4a F1;
    public Surface G;
    public k5a G0;
    public long G1;
    public SurfaceTexture H;
    public k5a H0;
    public volatile long H1;
    public Surface I;
    public int I0;
    public volatile boolean I1;
    public long J0;
    public final c4a J1;
    public long K0;
    public long K1;
    public EGLSurface L;
    public long L0;
    public volatile long L1;
    public EGLSurface M;
    public long M0;
    public volatile float M1;
    public int N;
    public boolean N0;
    public volatile float N1;
    public int O;
    public volatile boolean O0;
    public int O1;
    public volatile boolean P;
    public long P0;
    public volatile int P1;
    public int Q;
    public long Q0;
    public volatile int Q1;
    public int R;
    public long R0;
    public long R1;
    public int S;
    public int S0;
    public long S1;
    public int T;
    public int T0;
    public long T1;
    public final int[] U;
    public long U0;
    public float U1;
    public final float[] V;
    public long V0;
    public float V1;
    public final float[] W;
    public volatile boolean W0;
    public float W1;
    public p4a X;
    public volatile int X0;
    public volatile long X1;
    public r4a Y;
    public volatile boolean Y0;
    public volatile boolean Y1;
    public hg6 Z;
    public volatile c3a Z0;
    public volatile int Z1;
    public volatile o22 a;
    public c6a a0;
    public e3a a1;
    public final float[] a2;
    public int b;
    public volatile long b0;
    public boolean b1;
    public final float[] b2;
    public int c;
    public volatile long c0;
    public volatile RuntimeException c1;
    public boolean c2;
    public int d;
    public long d0;
    public final c4a d1;
    public boolean d2;
    public int e;
    public long e0;
    public u3a e1;
    public final d4a e2;
    public ByteBuffer f;
    public long f0;
    public t3a f1;
    public boolean g;
    public int g0;
    public g3a g1;
    public long h0;
    public final ArrayList h1;
    public boolean i0;
    public final int[] i1;
    public int j;
    public volatile float[] j0;
    public final FloatBuffer[] j1;
    public Size k;
    public float[] k0;
    public final int[] k1;
    public Size l;
    public volatile boolean l0;
    public long l1;
    public Size m;
    public volatile float m0;
    public long m1;
    public final Surface n;
    public volatile float n0;
    public boolean n1;
    public final Surface o;
    public volatile float o0;
    public boolean o1;
    public final boolean p;
    public volatile float p0;
    public boolean p1;
    public final short q;
    public volatile float q0;
    public int q1;
    public final boolean r;
    public int r0;
    public int r1;
    public final r3a s;
    public long s0;
    public boolean s1;
    public int t;
    public long t0;
    public boolean t1;
    public int u;
    public long u0;
    public boolean u1;
    public int v;
    public long v0;
    public int v1;
    public boolean w;
    public boolean w0;
    public byte w1;
    public boolean x;
    public boolean x0;
    public float x1;
    public boolean y;
    public boolean y0;
    public float y1;
    public volatile long z;
    public byte z0;
    public long z1;
    public long h = Long.MIN_VALUE;
    public long i = -1;
    public volatile long A = Long.MAX_VALUE;
    public EGLDisplay J = EGL14.EGL_NO_DISPLAY;
    public EGLContext K = EGL14.EGL_NO_CONTEXT;

    public g4a(Size size, Surface surface, Surface surface2, boolean z, int i, int i2, boolean z2, boolean z3, r3a r3aVar, f4a f4aVar, f3a f3aVar) {
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        this.L = eGLSurface;
        this.M = eGLSurface;
        this.U = new int[1];
        this.V = new float[16];
        this.W = new float[16];
        this.p0 = 1.0f;
        this.t0 = -1L;
        this.v0 = -1L;
        this.d1 = new c4a(this, (byte) 1);
        this.h1 = new ArrayList();
        this.i1 = new int[3];
        this.j1 = new FloatBuffer[2];
        this.k1 = new int[2];
        this.E1 = new float[16];
        this.F1 = new Choreographer.FrameCallback(this) {
            public final g4a b;

            {
                this.b = this;
            }

            @Override
            public final void doFrame(long j) {
                switch (r2) {
                    case 0:
                        g4a g4aVar = this.b;
                        g4aVar.K1 = j;
                        c4a c4aVar = new c4a(g4aVar, (byte) 4);
                        Handler handler = g4aVar.E;
                        if (handler != null) {
                            handler.postAtTime(new xn6(g4aVar, j, c4aVar, (byte) 27), (j / 1000000) + 8);
                            return;
                        }
                        return;
                    default:
                        g4a g4aVar2 = this.b;
                        c4a c4aVar2 = new c4a(g4aVar2, (byte) 3);
                        Handler handler2 = g4aVar2.E;
                        if (handler2 != null) {
                            handler2.postAtTime(new xn6(g4aVar2, j, c4aVar2, (byte) 27), (j / 1000000) + 8);
                            return;
                        }
                        return;
                }
            }
        };
        this.J1 = new c4a(this, (byte) 2);
        this.a2 = new float[3];
        this.b2 = new float[3];
        this.e2 = new Choreographer.FrameCallback(this) {
            public final g4a b;

            {
                this.b = this;
            }

            @Override
            public final void doFrame(long j) {
                switch (r2) {
                    case 0:
                        g4a g4aVar = this.b;
                        g4aVar.K1 = j;
                        c4a c4aVar = new c4a(g4aVar, (byte) 4);
                        Handler handler = g4aVar.E;
                        if (handler != null) {
                            handler.postAtTime(new xn6(g4aVar, j, c4aVar, (byte) 27), (j / 1000000) + 8);
                            return;
                        }
                        return;
                    default:
                        g4a g4aVar2 = this.b;
                        c4a c4aVar2 = new c4a(g4aVar2, (byte) 3);
                        Handler handler2 = g4aVar2.E;
                        if (handler2 != null) {
                            handler2.postAtTime(new xn6(g4aVar2, j, c4aVar2, (byte) 27), (j / 1000000) + 8);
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
        this.s = r3aVar;
        this.Q = i;
        this.R = i;
        this.z = 0L;
        this.Y0 = false;
        this.B = f4aVar;
        this.C = f3aVar;
    }

    public static void a(String str, boolean z) {
        if (z) {
            return;
        }
        nhc.l(y40.l(str, ": 0x"), Integer.toHexString(EGL14.eglGetError()));
    }

    public final void A() {
        long j = this.G1;
        if (j == 0) {
            j = System.nanoTime();
        }
        EGLExt.eglPresentationTimeANDROID(this.J, this.M, j);
        if (!this.l0) {
            this.H1 = 0L;
            this.I1 = false;
        } else if (this.H1 == 0) {
            this.H1 = j;
        }
    }

    public final void B() {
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
            handler.post(new es9(this, handlerThread, countDownLatch, (byte) 8));
            try {
                countDownLatch.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public final void C(long j) {
        long j2;
        ArrayList arrayList;
        boolean z;
        long j3;
        this.v0 = j;
        boolean z2 = true;
        try {
            b();
            x(j);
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
            t3a t3aVar = this.f1;
            long j4 = 1000;
            if (t3aVar != null && !this.h1.isEmpty()) {
                int i = 0;
                while (true) {
                    int size = this.h1.size();
                    arrayList = this.h1;
                    if (i >= size) {
                        break;
                    }
                    TL_videomessage.TL_videoMessageTrackEvent tL_videoMessageTrackEvent = (TL_videomessage.TL_videoMessageTrackEvent) arrayList.get(i);
                    long j5 = j / j4;
                    boolean z3 = tL_videoMessageTrackEvent.instant;
                    TL_videomessage.VideoMessageTrackEventData videoMessageTrackEventData = tL_videoMessageTrackEvent.data;
                    synchronized (t3aVar) {
                        z = z2;
                        j3 = j4;
                        t3aVar.a.add(new s3a(j5, z3, videoMessageTrackEventData));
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
            f4a f4aVar = this.B;
            if (f4aVar != null) {
                ((q3a) f4aVar).j(j / j2, nanoTime2);
                return;
            }
            return;
        }
        wd5.q(Integer.toHexString(EGL14.eglGetError()), "Unable to swap EGL buffers: 0x");
    }

    public final float D() {
        long uptimeMillis;
        long j = this.L1;
        if (j == 0) {
            return this.q0;
        }
        long j2 = this.K1;
        if (j2 != 0 && this.c2) {
            uptimeMillis = (j2 / 1000) - (j * 1000);
        } else {
            uptimeMillis = (SystemClock.uptimeMillis() - j) * 1000;
        }
        float max = Math.max(0.0f, Math.min(1.0f, (((float) uptimeMillis) / 1000.0f) / 460.0f));
        if (max >= 1.0f) {
            return this.N1;
        }
        return (z5a.d(max, 0.3f, 0.0f, 0.2f) * (this.N1 - this.M1)) + this.M1;
    }

    public final void E() {
        if (this.W0 && q() && this.D1 != 0) {
            try {
                long nanoTime = System.nanoTime();
                u(this.D1, this.E1);
                long nanoTime2 = System.nanoTime() - nanoTime;
                this.O1++;
                this.S1 += nanoTime2;
                this.T1 = Math.max(this.T1, nanoTime2);
                try {
                    Choreographer.getInstance().postFrameCallback(this.F1);
                    return;
                } catch (RuntimeException unused) {
                    Handler handler = this.E;
                    if (handler != null) {
                        handler.postDelayed(this.J1, 8L);
                        return;
                    } else {
                        this.C1 = false;
                        return;
                    }
                }
            } catch (RuntimeException e) {
                this.C1 = false;
                w(e);
                return;
            }
        }
        if (this.O1 > 0) {
            this.s.b("swap ticks=" + this.O1 + ", shown=" + this.P1 + ", distinct=" + this.Q1 + ", renderAvgMs=" + (((float) (this.S1 / this.O1)) / 1000000.0f) + ", renderMaxMs=" + (((float) this.T1) / 1000000.0f));
        }
        this.P1 = 0;
        this.Q1 = 0;
        this.O1 = 0;
        this.T1 = 0L;
        this.S1 = 0L;
        if (this.L1 != 0 && SystemClock.uptimeMillis() - this.L1 > 460) {
            this.L1 = 0L;
        }
        this.C1 = false;
    }

    public final TL_videomessage.TL_videoMessageTrackEventDataTrackMap F() {
        int i;
        int i2;
        TL_videomessage.TL_videoMessageTrackEventDataTrackMap tL_videoMessageTrackEventDataTrackMap = new TL_videomessage.TL_videoMessageTrackEventDataTrackMap();
        if (!this.p1) {
            tL_videoMessageTrackEventDataTrackMap.primary = a4a.b(0, 0, this.Q);
            return tL_videoMessageTrackEventDataTrackMap;
        }
        if (this.r1 == this.q1) {
            i = 0;
        } else {
            i = 1;
        }
        int i3 = this.Q;
        short s = this.q;
        int[] iArr = this.i1;
        a4a.a(i, s, i3, iArr);
        tL_videoMessageTrackEventDataTrackMap.primary = a4a.b(iArr[0], iArr[1], iArr[2]);
        if (this.r1 == this.q1) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        a4a.a(i2, s, this.Q, iArr);
        tL_videoMessageTrackEventDataTrackMap.secondary = a4a.b(iArr[0], iArr[1], iArr[2]);
        return tL_videoMessageTrackEventDataTrackMap;
    }

    public final void G() {
        if (this.p1 && this.f1 != null) {
            this.p1 = false;
            this.A1 = 0L;
            i(true, F());
            if (this.s1 || this.t1) {
                this.s1 = false;
                this.t1 = false;
                i(true, new TL_videomessage.TL_videoMessageTrackEventDataLayout());
            }
            g3a g3aVar = this.g1;
            if (g3aVar != null) {
                g3aVar.run();
            }
        }
    }

    public final void H(long r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g4a.H(long):void");
    }

    public final void I(Size size, int i, boolean z) {
        Handler handler = this.E;
        if (this.W0 && handler != null) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            RuntimeException[] runtimeExceptionArr = new RuntimeException[1];
            handler.post(new e4a(this, size, i, z, runtimeExceptionArr, countDownLatch, (byte) 1));
            try {
                countDownLatch.await();
                RuntimeException runtimeException = runtimeExceptionArr[0];
                if (runtimeException != null) {
                    throw runtimeException;
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                au3.f("Input size update was interrupted", e);
            }
        }
    }

    public final void J() {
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
                    this.S = r(eGLSurface2, 12375);
                    this.T = r(this.M, 12374);
                }
            }
        }
    }

    public final void b() {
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
                    o22 o22Var = this.a;
                    if (byteBuffer != null && o22Var != null) {
                        Bitmap createBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
                        createBitmap.copyPixelsFromBuffer(byteBuffer);
                        createBitmap.setHasAlpha(false);
                        this.j++;
                        o22Var.o(j, createBitmap);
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

    public final void c(int i, float[] fArr, int i2, int i3, boolean z) {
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
                    this.Y = new r4a();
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
                    float max = Math.max(0.0f, Math.min(1.0f, D()));
                    float f3 = this.p0;
                    if (max > 0.001f && max < 0.999f) {
                        if (!z) {
                            GLES20.glBindFramebuffer(36160, 0);
                            GLES20.glViewport(0, 0, i2, i3);
                            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                            GLES20.glClear(16384);
                            int z4 = z();
                            bkf.e(max, this.m0, this.n0, this.o0, this.a2, this.b2);
                            float f4 = bkf.f(max);
                            if (f4 > 0.0f) {
                                r4a r4aVar = this.Y;
                                int i9 = this.X0;
                                float[] fArr4 = this.a2;
                                f2 = 0.0f;
                                r4aVar.c(i6, fArr3, size2, i7, i9, fArr4[0], fArr4[1], fArr4[2], f3, true, i2, i3, z4, max);
                                f = f3;
                            } else {
                                f = f3;
                                f2 = 0.0f;
                            }
                            r4a r4aVar2 = this.Y;
                            int i10 = this.X0;
                            float[] fArr5 = this.b2;
                            r4aVar2.c(i, fArr, size3, i8, i10, fArr5[0], fArr5[1], fArr5[2], 1.0f, true, i2, i3, z4, 1.0f - max);
                            if (f4 < 1.0f) {
                                r4a r4aVar3 = this.Y;
                                int i11 = this.X0;
                                float[] fArr6 = this.a2;
                                float f5 = fArr6[0];
                                float f6 = fArr6[1];
                                float f7 = fArr6[2];
                                float f8 = (1.0f - f4) * f;
                                if (f4 <= f2) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                r4aVar3.c(i6, fArr3, size2, i7, i11, f5, f6, f7, f8, z2, i2, i3, z4, max);
                            }
                        }
                    } else if (max >= 0.999f) {
                        r4a r4aVar4 = this.Y;
                        int i12 = this.X0;
                        if (!z) {
                            r4aVar4.c(i6, fArr3, size2, i7, i12, 0.5f, 0.5f, 1.5f, 1.0f, false, i2, i3, 0, 0.0f);
                        } else {
                            r4aVar4.c(i, fArr, size3, i8, i12, this.m0, this.n0, this.o0, f3, true, i2, i3, 0, 0.0f);
                        }
                    } else if (z) {
                        this.Y.c(i6, fArr3, size2, i7, this.X0, this.m0, this.n0, this.o0, f3, true, i2, i3, 0, 0.0f);
                    }
                }
            }
        }
    }

    public final void d(boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g4a.d(boolean):void");
    }

    public final void e(int i, long j, float[] fArr) {
        Size size;
        int i2;
        boolean z;
        int i3;
        float[] fArr2;
        G();
        long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        float min = Math.min(1.0f, ((float) (elapsedRealtimeNanos - this.d0)) / 4.6E8f);
        if (this.a0 == null) {
            this.a0 = new c6a();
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
        p4a p4aVar = this.X;
        if (z2) {
            i3 = this.O;
            fArr2 = this.W;
        } else {
            i3 = this.N;
            fArr2 = this.V;
        }
        p4aVar.f(fArr2, i3, false);
        if (!z && size != null) {
            this.X.D(this.k, this.t);
        }
        this.X.f(fArr, i, true);
        this.X.w(this.a0, min, 0.0f, true, 0, this.Q, this.R, true);
        long j2 = j(j);
        if (j2 < this.A) {
            C(j2);
        }
        if (!this.d2) {
            f();
            p();
        }
        e3a e3aVar = this.a1;
        if (e3aVar != null) {
            this.a1 = null;
            e3aVar.run();
        }
        if (min >= 1.0f) {
            this.d0 = 0L;
            this.Z1 = 0;
            this.b0 = 150000000 + elapsedRealtimeNanos;
            this.c0 = elapsedRealtimeNanos + 400000000;
        }
    }

    public final void f() {
        if (this.a0 != null && this.M != EGL14.EGL_NO_SURFACE) {
            float min = Math.min(1.0f, ((float) (SystemClock.elapsedRealtimeNanos() - this.d0)) / 4.6E8f);
            EGLDisplay eGLDisplay = this.J;
            EGLSurface eGLSurface = this.M;
            if (EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.K)) {
                this.X.w(this.a0, min, 0.0f, true, z(), this.S, this.T, false);
                A();
                EGL14.eglSwapBuffers(this.J, this.M);
                this.Z1++;
                o();
            }
        }
    }

    public final void g(int i, int i2) {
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
                boolean B = p4a.B(fArr);
                int height = ((((size.getHeight() + (size.getWidth() * 31)) * 31) + i3) * 31) + (this.X0 << 1) + (B ? 1 : 0);
                FloatBuffer[] floatBufferArr = this.j1;
                if (floatBufferArr[i] == null || this.k1[i] != height) {
                    floatBufferArr[i] = p4a.j(i3, this.X0, size, B);
                    this.k1[i] = height;
                }
                a4a.a(i2, this.q, this.Q, this.i1);
                p4a p4aVar = this.X;
                if (i == 1) {
                    i4 = this.O;
                } else {
                    i4 = this.N;
                }
                FloatBuffer floatBuffer = this.j1[i];
                int[] iArr = this.i1;
                int i5 = iArr[0];
                int i6 = iArr[2];
                p4aVar.getClass();
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glViewport(i5, (this.R - iArr[1]) - i6, i6, i6);
                GLES20.glDisable(3042);
                l4a l4aVar = p4aVar.g;
                GLES20.glUseProgram(l4aVar.a);
                p4aVar.o.position(0);
                GLES20.glVertexAttribPointer(0, 3, 5126, false, 12, (Buffer) p4aVar.o);
                floatBuffer.position(0);
                GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) floatBuffer);
                GLES20.glUniformMatrix4fv(l4aVar.d, 1, false, fArr, 0);
                p4a.c(i4);
                GLES20.glDrawArrays(5, 0, 4);
            }
        }
    }

    public final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g4a.h():void");
    }

    public final void i(boolean z, TL_videomessage.VideoMessageTrackEventData videoMessageTrackEventData) {
        TL_videomessage.TL_videoMessageTrackEvent tL_videoMessageTrackEvent = new TL_videomessage.TL_videoMessageTrackEvent();
        tL_videoMessageTrackEvent.instant = z;
        tL_videoMessageTrackEvent.data = videoMessageTrackEventData;
        this.h1.add(tL_videoMessageTrackEvent);
    }

    public final long j(long j) {
        if (this.z != 0) {
            if (this.w) {
                j = Math.max(0L, j - this.z);
            } else {
                if (this.t0 < 0) {
                    this.t0 = j;
                    this.u0 = k();
                }
                j = Math.max(0L, j - this.t0) + this.u0;
            }
        }
        return Math.max(j, this.v0 + 1);
    }

    public final long k() {
        long max;
        if (this.z == 0) {
            max = this.v0 + 33333333;
        } else {
            max = Math.max(0L, SystemClock.elapsedRealtimeNanos() - this.z);
        }
        return Math.max(max, this.v0 + 1);
    }

    public final float l(long j) {
        long max = Math.max(0L, j - this.B0);
        long max2 = Math.max(33L, this.E0) * 1000000;
        float f = ((this.X.a * 4.0f) / 48.0f) * 1.15f;
        if (max <= max2) {
            float max3 = 1.0f - Math.max(0.0f, Math.min(1.0f, ((float) max) / ((float) max2)));
            return (1.0f - (((max3 * max3) * max3) * max3)) * f;
        }
        return f * ((float) Math.sqrt((Math.log1p(((float) (max - max2)) / ((float) max2)) * 0.3499999940395355d) + 1.0d));
    }

    public final void m() {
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
                        this.S = r(this.M, 12375);
                        this.T = r(this.M, 12374);
                    }
                    o();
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
                    y(i2, this.t);
                    GLES20.glTexParameteri(36197, 10242, 33071);
                    GLES20.glTexParameteri(36197, 10243, 33071);
                    SurfaceTexture surfaceTexture = new SurfaceTexture(this.N);
                    this.F = surfaceTexture;
                    surfaceTexture.setDefaultBufferSize(this.k.getWidth(), this.k.getHeight());
                    this.F.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener(this) {
                        public final g4a b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                            byte b = r2;
                            g4a g4aVar = this.b;
                            switch (b) {
                                case 0:
                                    g4aVar.d(false);
                                    return;
                                default:
                                    g4aVar.d(true);
                                    return;
                            }
                        }
                    }, this.E);
                    this.G = new Surface(this.F);
                    if (z4) {
                        int i3 = iArr4[1];
                        this.O = i3;
                        GLES20.glBindTexture(36197, i3);
                        y(i3, this.t);
                        GLES20.glTexParameteri(36197, 10242, 33071);
                        GLES20.glTexParameteri(36197, 10243, 33071);
                        SurfaceTexture surfaceTexture2 = new SurfaceTexture(this.O);
                        this.H = surfaceTexture2;
                        surfaceTexture2.setDefaultBufferSize(this.k.getWidth(), this.k.getHeight());
                        this.H.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener(this) {
                            public final g4a b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onFrameAvailable(SurfaceTexture surfaceTexture22) {
                                byte b = r2;
                                g4a g4aVar = this.b;
                                switch (b) {
                                    case 0:
                                        g4aVar.d(false);
                                        return;
                                    default:
                                        g4aVar.d(true);
                                        return;
                                }
                            }
                        }, this.E);
                        this.I = new Surface(this.H);
                    }
                    p4a p4aVar = new p4a(this.q, this.t, this.k, this.r);
                    this.X = p4aVar;
                    int i4 = ((this.X0 % 360) + 360) % 360;
                    if (p4aVar.s != i4) {
                        p4aVar.s = i4;
                        p4aVar.C();
                    }
                    short s = this.q;
                    GLES20.glViewport(0, 0, s, s);
                    return;
                }
                wzb.b("Unable to choose EGL config");
                return;
            }
            wzb.b("Unable to initialize EGL");
            return;
        }
        wzb.b("Unable to get EGL display");
    }

    public final boolean n(int i, float[] fArr) {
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

    public final void o() {
        EGLDisplay eGLDisplay = this.J;
        EGLSurface eGLSurface = this.L;
        if (EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.K)) {
            return;
        }
        wd5.q(Integer.toHexString(EGL14.eglGetError()), "Unable to make EGL context current: 0x");
    }

    public final void p() {
        if (!this.d2) {
            this.d2 = true;
            try {
                Choreographer.getInstance().postFrameCallback(this.e2);
            } catch (RuntimeException unused) {
                this.d2 = false;
                Handler handler = this.E;
                if (handler != null) {
                    handler.postDelayed(this.d1, 16L);
                }
            }
        }
    }

    public final boolean q() {
        if (this.l0 && this.p && this.O != 0) {
            long j = this.L1;
            if (j == 0 || SystemClock.uptimeMillis() - j >= 460) {
                float D = D();
                if (D > 0.001f && D < 0.999f) {
                    return true;
                }
            } else {
                return true;
            }
        }
        if (this.l0 && this.p && this.O != 0 && SystemClock.uptimeMillis() < this.X1) {
            return true;
        }
        return false;
    }

    public final int r(EGLSurface eGLSurface, int i) {
        EGLDisplay eGLDisplay = this.J;
        int[] iArr = this.U;
        if (!EGL14.eglQuerySurface(eGLDisplay, eGLSurface, i, iArr, 0)) {
            return this.q;
        }
        return Math.max(1, iArr[0]);
    }

    public final void s() {
        long nanoTime;
        String valueOf;
        String valueOf2;
        EGLSurface eGLSurface;
        EGLContext eGLContext;
        int i = this.d;
        r3a r3aVar = this.s;
        if (i != 0) {
            try {
                b();
                t();
            } catch (RuntimeException unused) {
            }
            r3aVar.b("keyframes captured: " + this.j);
        }
        c6a c6aVar = this.a0;
        if (c6aVar != null) {
            try {
                GLES20.glDeleteProgram(c6aVar.a);
            } catch (RuntimeException unused2) {
            }
            this.a0 = null;
        }
        r4a r4aVar = this.Y;
        if (r4aVar != null) {
            try {
                GLES20.glDeleteProgram(r4aVar.a);
                GLES20.glDeleteProgram(r4aVar.b);
            } catch (RuntimeException unused3) {
            }
            this.Y = null;
        }
        hg6 hg6Var = this.Z;
        if (hg6Var != null) {
            try {
                GLES20.glDeleteProgram(hg6Var.a);
                GLES20.glDeleteTextures(1, (int[]) hg6Var.d, 0);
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
        r3aVar.b(sb.toString());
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
        p4a p4aVar = this.X;
        if (p4aVar != null) {
            p4aVar.g.b();
            p4aVar.h.b();
            n4a n4aVar = p4aVar.i;
            if (n4aVar != null) {
                n4aVar.b();
            }
            m4a m4aVar = p4aVar.j;
            if (m4aVar != null) {
                m4aVar.b();
            }
            p4aVar.k.b();
            p4aVar.l.b();
            p4aVar.m.b();
            le0 le0Var = p4aVar.E;
            if (le0Var != null) {
                le0Var.b();
            }
            le0 le0Var2 = p4aVar.n;
            if (le0Var2 != null) {
                le0Var2.b();
            }
            int[] iArr = p4aVar.u;
            GLES20.glDeleteTextures(iArr.length, iArr, 0);
            int[] iArr2 = p4aVar.t;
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

    public final void t() {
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

    public final void u(int r24, float[] r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g4a.u(int, float[]):void");
    }

    public final void v(int i, float[] fArr) {
        if (this.z0 == 0) {
            u(i, fArr);
        }
        e3a e3aVar = this.a1;
        if (e3aVar != null) {
            this.a1 = null;
            e3aVar.run();
        }
    }

    public final void w(RuntimeException runtimeException) {
        this.s.a("GL error", runtimeException);
        f3a f3aVar = this.C;
        if (f3aVar != null) {
            pf9 pf9Var = f3aVar.b;
            ((r5a) pf9Var.b).i.post(new g5a(pf9Var, runtimeException, (byte) 0));
        }
    }

    public final void x(long j) {
        int i;
        int glGetError;
        if (this.a != null && !this.g && this.b > 0 && this.i < 0) {
            long j2 = this.h;
            if (j2 == Long.MIN_VALUE || j - j2 >= 250000000) {
                if (this.d == 0) {
                    r3a r3aVar = this.s;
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
                            r3aVar.b("keyframes unavailable: framebuffer status=0x" + Integer.toHexString(glCheckFramebufferStatus));
                            t();
                        }
                    } else {
                        r3aVar.b("keyframes unavailable: " + glGetString);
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
                if (this.p1) {
                    a4a.a(0, this.q, this.Q, this.i1);
                    int i7 = this.R;
                    int[] iArr2 = this.i1;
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

    public final void y(int i, int i2) {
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

    public final int z() {
        float[] fArr = this.j0;
        if (fArr == null) {
            return 0;
        }
        hg6 hg6Var = this.Z;
        if (hg6Var == null) {
            hg6Var = new hg6();
            this.Z = hg6Var;
        }
        if (fArr != this.k0) {
            hg6Var.a(fArr);
            this.k0 = fArr;
        }
        return ((int[]) this.Z.d)[0];
    }
}
