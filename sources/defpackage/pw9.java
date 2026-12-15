package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.Range;
import android.util.Size;
import android.view.Display;
import android.view.Surface;
import j$.util.Objects;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
public final class pw9 {
    public CameraCaptureSession A;
    public long A0;
    public CaptureRequest.Builder B;
    public long B0;
    public CaptureRequest.Builder C;
    public long C0;
    public cx9 D;
    public int D0;
    public volatile by9 E;
    public long E0;
    public by9 F;
    public long F0;
    public by9 G;
    public long G0;
    public cy9 H;
    public long H0;
    public dy9 I;
    public long I0;
    public Range J;
    public long J0;
    public kq K;
    public long K0;
    public long L;
    public long L0;
    public volatile float M;
    public long M0;
    public long N0;
    public boolean O;
    public double O0;
    public boolean P;
    public long P0;
    public int Q;
    public long Q0;
    public int R;
    public long R0;
    public int S;
    public long S0;
    public int T;
    public long T0;
    public volatile boolean U;
    public long U0;
    public boolean V;
    public long V0;
    public boolean W;
    public long W0;
    public volatile boolean X;
    public long X0;
    public volatile boolean Y;
    public long Y0;
    public volatile boolean Z;
    public long Z0;
    public final Context a;
    public boolean a0;
    public long a1;
    public final CameraManager b;
    public boolean b0;
    public long b1;
    public final gx5 c;
    public boolean c0;
    public long c1;
    public final gy9 d;
    public volatile boolean d0;
    public double d1;
    public final short e;
    public boolean e0;
    public long e1;
    public final int f;
    public boolean f0;
    public long f1;
    public final cy9 g;
    public boolean g0;
    public long g1;
    public final dy9 h;
    public byte h0;
    public long h1;
    public final boolean i;
    public nw9 i0;
    public long i1;
    public final tw9 j;
    public nw9 j0;
    public long j1;
    public final u89 k;
    public boolean k0;
    public long k1;
    public boolean l0;
    public final bm1 l1;
    public HandlerThread m;
    public boolean m0;
    public final fw9 m1;
    public Handler n;
    public boolean n0;
    public final fw9 n1;
    public String o;
    public boolean o0;
    public final fw9 o1;
    public CameraCharacteristics p;
    public boolean p0;
    public final jy5 p1;
    public volatile Size q;
    public CameraDevice q0;
    public final jw9 q1;
    public volatile int r;
    public nw9 r0;
    public final jw9 r1;
    public Surface s;
    public by9 s0;
    public final kw9 s1;
    public Surface t;
    public final kw9 t1;
    public Surface u;
    public final lw9 u1;
    public yw9 v;
    public volatile boolean v0;
    public sw9 w;
    public ow9 w0;
    public sw9 x;
    public ow9 x0;
    public CameraDevice y;
    public int y0;
    public CameraCaptureSession z;
    public HandlerThread z0;
    public final Rect l = new Rect();
    public float N = 1.0f;
    public final ArrayList t0 = new ArrayList();
    public final ArrayList u0 = new ArrayList();
    public int v1 = 1;

    public pw9(Context context, gx5 gx5Var, gy9 gy9Var, int i, cy9 cy9Var, dy9 dy9Var, boolean z, tw9 tw9Var, u89 u89Var) {
        bm1 bm1Var = new bm1(this, (byte) 9);
        this.l1 = bm1Var;
        this.m1 = new fw9(this, (byte) 7);
        this.n1 = new fw9(this, (byte) 8);
        this.o1 = new fw9(this, (byte) 9);
        this.p1 = new jy5(this, (byte) 2);
        this.q1 = new jw9(this, (byte) 0);
        this.r1 = new jw9(this, (byte) 1);
        this.s1 = new kw9(this, (byte) 0);
        this.t1 = new kw9(this, (byte) 1);
        this.u1 = new lw9(this);
        this.a = context.getApplicationContext();
        this.b = (CameraManager) context.getSystemService("camera");
        this.c = gx5Var;
        this.d = gy9Var;
        this.e = gy9Var.a;
        this.f = i;
        this.g = cy9Var;
        this.h = dy9Var;
        this.i = z;
        this.j = tw9Var;
        this.k = u89Var;
        gx5Var.addOnLayoutChangeListener(bm1Var);
    }

    public static Range B(Range[] rangeArr, int i) {
        Range range = null;
        if (rangeArr == null) {
            return null;
        }
        boolean equalsIgnoreCase = "samsung".equalsIgnoreCase(Build.MANUFACTURER);
        int i2 = i / 2;
        Range range2 = null;
        Range range3 = null;
        for (Range range4 : rangeArr) {
            if (range4.contains((Range) Integer.valueOf(i))) {
                if (((Integer) range4.getUpper()).intValue() == i && ((Integer) range4.getLower()).intValue() >= i2 && (range3 == null || ((Integer) range4.getLower()).intValue() < ((Integer) range3.getLower()).intValue())) {
                    range3 = range4;
                }
                if (i <= 30 && ((Integer) range4.getUpper()).intValue() == i && ((Integer) range4.getLower()).intValue() < i2 && (range2 == null || ((Integer) range4.getLower()).intValue() > ((Integer) range2.getLower()).intValue())) {
                    range2 = range4;
                }
                if (range == null || ((Integer) range4.getLower()).intValue() > ((Integer) range.getLower()).intValue() || (((Integer) range4.getLower()).equals(range.getLower()) && ((Integer) range4.getUpper()).intValue() < ((Integer) range.getUpper()).intValue())) {
                    range = range4;
                }
            }
        }
        if (equalsIgnoreCase && range != null) {
            return range;
        }
        if (range3 != null) {
            return range3;
        }
        if (range2 != null) {
            return range2;
        }
        return range;
    }

    public static boolean D(CameraCharacteristics cameraCharacteristics) {
        Integer num;
        if (cameraCharacteristics == null || (num = (Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_TIMESTAMP_SOURCE)) == null || num.intValue() != 1) {
            return false;
        }
        return true;
    }

    public static float S(CameraCharacteristics cameraCharacteristics) {
        Rect rect = (Rect) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        if (rect != null && rect.width() > 0 && rect.height() > 0) {
            return Math.max(rect.width(), rect.height()) / Math.min(rect.width(), rect.height());
        }
        return 1.3333334f;
    }

    public static float V(double d, long j, long j2) {
        if (j2 == 0) {
            return 0.0f;
        }
        double d2 = j2;
        double d3 = j / d2;
        return (float) (Math.sqrt(Math.max(0.0d, (d / d2) - (d3 * d3))) / 1000000.0d);
    }

    public static long c(Size size) {
        return size.getWidth() * size.getHeight();
    }

    public static float d(long j, long j2) {
        if (j2 == 0) {
            return 0.0f;
        }
        return (((float) j) / ((float) j2)) / 1000000.0f;
    }

    public static String e(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return "UNKNOWN";
                        }
                        return "CAMERA_SERVICE";
                    }
                    return "CAMERA_DEVICE";
                }
                return "CAMERA_DISABLED";
            }
            return "MAX_CAMERAS_IN_USE";
        }
        return "CAMERA_IN_USE";
    }

    public static kq h(Size[] sizeArr, float f, gy9 gy9Var, cy9 cy9Var) {
        short s;
        kq i;
        cy9 cy9Var2;
        kq i2;
        cy9 cy9Var3 = cy9.c;
        if (cy9Var == cy9Var3) {
            s = gy9Var.a;
        } else {
            s = 720;
            gy9 gy9Var2 = gy9.P480;
            cy9 cy9Var4 = cy9.a;
            if (gy9Var == gy9Var2) {
                if (cy9Var == cy9Var4) {
                    s = 960;
                }
            } else if (cy9Var != cy9Var4) {
                s = 540;
            }
        }
        kq i3 = i(sizeArr, f, s, cy9Var);
        if (i3 != null) {
            return i3;
        }
        if (gy9Var == gy9.P360 && cy9Var == (cy9Var2 = cy9.b) && (i2 = i(sizeArr, f, 480, cy9Var2)) != null) {
            return i2;
        }
        short s2 = gy9Var.a;
        if (cy9Var != cy9Var3 && (i = i(sizeArr, f, s2, cy9Var3)) != null) {
            return i;
        }
        short s3 = gy9Var.a;
        Size size = null;
        for (Size size2 : sizeArr) {
            if (Math.min(size2.getWidth(), size2.getHeight()) <= 1088 && Math.max(size2.getWidth(), size2.getHeight()) <= 1920 && Math.min(size2.getWidth(), size2.getHeight()) >= s3 && (size == null || c(size2) < c(size))) {
                size = size2;
            }
        }
        if (size == null) {
            for (Size size3 : sizeArr) {
                if (Math.min(size3.getWidth(), size3.getHeight()) <= 1088 && Math.max(size3.getWidth(), size3.getHeight()) <= 1920 && (size == null || Math.min(size3.getWidth(), size3.getHeight()) > Math.min(size.getWidth(), size.getHeight()) || (Math.min(size3.getWidth(), size3.getHeight()) == Math.min(size.getWidth(), size.getHeight()) && c(size3) < c(size)))) {
                    size = size3;
                }
            }
            if (size == null) {
                vrb.b("Camera has no output at or below the bandwidth cap");
                return null;
            }
        }
        return new kq(size, cy9Var3, Math.min(Math.min(size.getWidth(), size.getHeight()), 1088), (byte) 13);
    }

    public static kq i(Size[] sizeArr, float f, int i, cy9 cy9Var) {
        int i2;
        kq kqVar = null;
        float f2 = 0.0f;
        for (Size size : sizeArr) {
            int y = g37.y(i, 15, 100, i);
            int min = Math.min(1920, i << 1);
            int min2 = Math.min(size.getWidth(), size.getHeight());
            int max = Math.max(size.getWidth(), size.getHeight());
            if (min2 >= i && min2 <= y && max <= min) {
                float min3 = (Math.min(1.0f, f / (Math.max(size.getWidth(), size.getHeight()) / Math.min(size.getWidth(), size.getHeight()))) * i) / Math.min(size.getWidth(), size.getHeight());
                if (kqVar == null || min3 > f2 || (i2 == 0 && c(size) < c((Size) kqVar.c))) {
                    kqVar = new kq(size, cy9Var, i, (byte) 13);
                    f2 = min3;
                }
            }
        }
        return kqVar;
    }

    public static boolean p(int[] iArr, int i) {
        if (iArr != null) {
            for (int i2 : iArr) {
                if (i2 == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public static long y(long j) {
        if (j == 0) {
            return -1L;
        }
        return (SystemClock.elapsedRealtimeNanos() - j) / 1000000;
    }

    public final void A(String str, Exception exc) {
        Range[] rangeArr;
        String str2;
        boolean z;
        sw9 sw9Var = this.w;
        if (sw9Var != null) {
            synchronized (sw9Var) {
                z = sw9Var.E;
            }
            if (z) {
                N(new IllegalStateException("Unable to apply 30 fps fallback after recording started: ".concat(str), exc));
                return;
            }
        }
        if (this.c0) {
            if (exc == null) {
                exc = new IllegalStateException("30 fps fallback session failed");
            }
            N(exc);
            return;
        }
        this.c0 = true;
        this.g0 = true;
        l();
        kq kqVar = this.K;
        if (kqVar == null) {
            N(new IllegalStateException("Regular camera fallback is unavailable", exc));
            return;
        }
        this.I = dy9.FPS_30;
        CameraCharacteristics cameraCharacteristics = this.p;
        if (cameraCharacteristics == null) {
            rangeArr = null;
        } else {
            rangeArr = (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
        }
        this.J = B(rangeArr, 30);
        this.q = (Size) kqVar.c;
        this.r = kqVar.b;
        this.H = (cy9) kqVar.d;
        this.i0 = null;
        this.j0 = null;
        w("frame-rate fallback changed stream configuration", exc, 1);
        yw9 yw9Var = this.v;
        if (yw9Var != null) {
            yw9Var.l();
            this.v = null;
        }
        sw9 sw9Var2 = this.w;
        if (sw9Var2 != null) {
            sw9Var2.u();
            this.w = null;
        }
        this.t = null;
        try {
            t();
            O();
            tw9 tw9Var = this.j;
            StringBuilder m = o40.m("60 fps fallback: reason=", str);
            if (exc == null) {
                str2 = "";
            } else {
                str2 = ", error=" + exc;
            }
            m.append(str2);
            m.append(", recording=");
            m.append(this.q);
            m.append(", crop=");
            m.append(this.r);
            m.append(", fpsRange=");
            m.append(this.J);
            tw9Var.b(m.toString());
            Handler handler = this.n;
            if (this.U && handler != null) {
                handler.post(new fw9(this, (byte) 2));
            }
        } catch (Exception e) {
            N(e);
        }
    }

    public final void C(CameraDevice cameraDevice, String str, IllegalStateException illegalStateException) {
        String str2;
        boolean z;
        int i = 1;
        if (cameraDevice == this.y) {
            l();
            this.y = null;
            m(cameraDevice, 1);
            if (illegalStateException == null) {
                illegalStateException = new IllegalStateException("Active camera ".concat(str));
            }
            M(illegalStateException);
            return;
        }
        if (cameraDevice == this.q0) {
            this.q0 = null;
        }
        if (!this.m0) {
            m(cameraDevice, 1);
            return;
        }
        tw9 tw9Var = this.j;
        StringBuilder m = o40.m("camera dual-active fallback: reason=standby device ", str);
        if (illegalStateException == null) {
            str2 = "";
        } else {
            str2 = ", error=" + illegalStateException;
        }
        m.append(str2);
        tw9Var.b(m.toString());
        boolean z2 = false;
        this.m0 = false;
        this.k0 = false;
        this.l0 = true;
        this.r0 = null;
        n();
        if (this.U && this.y != null && this.z == null && !this.V) {
            z = true;
        } else {
            z = false;
        }
        if (this.V && this.s0 != null) {
            z2 = true;
        }
        if (z) {
            i = 3;
        } else if (z2) {
            i = 4;
        }
        m(cameraDevice, i);
    }

    public final boolean E(String str, String str2) {
        if (Build.VERSION.SDK_INT < 30) {
            return false;
        }
        for (Set<String> set : this.b.getConcurrentCameraIds()) {
            if (set.contains(str) && set.contains(str2)) {
                return true;
            }
        }
        return false;
    }

    public final boolean F() {
        CameraCharacteristics cameraCharacteristics;
        if (this.F == by9.b && (cameraCharacteristics = this.p) != null && Boolean.TRUE.equals(cameraCharacteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE))) {
            return true;
        }
        return false;
    }

    public final void G(CameraDevice cameraDevice) {
        String str;
        this.t0.remove(cameraDevice);
        this.u0.remove(cameraDevice);
        if (cameraDevice == this.y) {
            this.y = null;
        }
        if (cameraDevice == this.q0) {
            this.q0 = null;
        }
        tw9 tw9Var = this.j;
        StringBuilder sb = new StringBuilder("camera device closed: id=");
        sb.append(cameraDevice.getId());
        sb.append(", owned=");
        sb.append(this.t0.size());
        sb.append(", closing=");
        sb.append(this.u0.size());
        sb.append(", afterClose=");
        int i = this.v1;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            str = "null";
                        } else {
                            str = "APPLY_REQUEST";
                        }
                    } else {
                        str = "CONTINUE_SWITCH";
                    }
                } else {
                    str = "RETRY_SESSION";
                }
            } else {
                str = "REOPEN";
            }
        } else {
            str = "NONE";
        }
        sb.append(str);
        sb.append(", closeElapsedMs=");
        sb.append(y(this.B0));
        tw9Var.b(sb.toString());
        if (this.u0.isEmpty()) {
            int i2 = this.v1;
            this.v1 = 1;
            if (this.U && !this.Y && i2 != 1) {
                int F = ft8.F(i2);
                if (F != 1) {
                    if (F != 2) {
                        if (F != 3) {
                            if (F == 4) {
                                a();
                                return;
                            }
                            return;
                        }
                        this.j.b("continuing pending switch after DUAL_ACTIVE fallback");
                        q();
                        return;
                    } else if (this.y != null && this.z == null) {
                        this.j.b("retrying capture session after standby camera closed");
                        r();
                        return;
                    } else {
                        return;
                    }
                }
                this.V = false;
                H();
            }
        }
    }

    public final void H() {
        if (this.U && this.w0 == null && this.y == null) {
            if (td.b(this.a, "android.permission.CAMERA") != 0) {
                N(new SecurityException("Camera permission is not granted"));
            } else if (td.b(this.a, "android.permission.RECORD_AUDIO") != 0) {
                N(new SecurityException("Audio recording permission is not granted"));
            } else {
                try {
                    this.C0 = SystemClock.elapsedRealtimeNanos();
                    R(this.E);
                    long y = y(this.C0);
                    if (this.y == null && this.w == null) {
                        K();
                    }
                    SurfaceTexture surfaceTexture = this.c.getSurfaceTexture();
                    if (surfaceTexture != null) {
                        gx5 gx5Var = this.c;
                        int max = Math.max(1, Math.min(720, Math.min(gx5Var.getWidth(), gx5Var.getHeight())));
                        surfaceTexture.setDefaultBufferSize(max, max);
                        if (this.s == null) {
                            this.s = new Surface(surfaceTexture);
                        }
                        if (this.w == null) {
                            u();
                        } else {
                            yw9 yw9Var = this.v;
                            if (yw9Var != null) {
                                yw9Var.n(this.q, this.r, D(this.p));
                                Surface surface = null;
                                if (!this.m0 && this.p0) {
                                    this.p0 = false;
                                    yw9 yw9Var2 = this.v;
                                    Handler handler = yw9Var2.u;
                                    if (yw9Var2.r0 && handler != null) {
                                        handler.post(new ky6((Object) yw9Var2, false, (Object) null, (byte) 20));
                                    }
                                }
                                yw9 yw9Var3 = this.v;
                                Surface surface2 = yw9Var3.w;
                                if (surface2 != null) {
                                    this.t = surface2;
                                    if (this.m0 && (!yw9Var3.f || (surface = yw9Var3.y) == null)) {
                                        throw new IllegalStateException("Secondary GL camera surface is unavailable");
                                    }
                                    this.u = surface;
                                } else {
                                    throw new IllegalStateException("GL processor is not started");
                                }
                            }
                        }
                        J();
                        this.F0 = SystemClock.elapsedRealtimeNanos();
                        tw9 tw9Var = this.j;
                        tw9Var.b("camera open requested: id=" + this.o + ", recording=" + this.q + ", crop=" + this.r + ", selectionElapsedMs=" + y + ", dualActive=" + this.m0);
                        I(this.o, false);
                    }
                } catch (Exception e) {
                    N(e);
                }
            }
        }
    }

    public final void I(String str, boolean z) {
        jw9 jw9Var;
        if (z) {
            jw9Var = this.r1;
        } else {
            jw9Var = this.q1;
        }
        ow9 ow9Var = new ow9(this, jw9Var, z);
        if (z) {
            this.x0 = ow9Var;
        } else {
            this.w0 = ow9Var;
        }
        try {
            this.b.openCamera(str, ow9Var, this.n);
        } catch (CameraAccessException | RuntimeException e) {
            ow9Var.c();
            if (z) {
                if (this.x0 == ow9Var) {
                    this.x0 = null;
                }
            } else if (this.w0 == ow9Var) {
                this.w0 = null;
            }
            throw e;
        }
    }

    public final void J() {
        by9 by9Var;
        nw9 nw9Var;
        if (this.m0 && !this.l0 && this.x0 == null && this.q0 == null) {
            by9 by9Var2 = this.G;
            by9 by9Var3 = by9.a;
            if (by9Var2 == by9Var3) {
                by9Var = by9.b;
            } else {
                by9Var = by9Var3;
            }
            if (by9Var == by9Var3) {
                nw9Var = this.i0;
            } else {
                nw9Var = this.j0;
            }
            if (nw9Var != null) {
                try {
                    String str = nw9Var.a;
                    this.r0 = nw9Var;
                    this.A0 = SystemClock.elapsedRealtimeNanos();
                    tw9 tw9Var = this.j;
                    tw9Var.b("warm camera open requested: id=" + str + ", facing=" + nw9Var.b);
                    I(str, true);
                } catch (Exception e) {
                    w("standby open request failed", e, 1);
                }
            }
        }
    }

    public final void K() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pw9.K():void");
    }

    public final void L() {
        this.v0 = true;
        this.U = false;
        this.c.setSurfaceTextureListener(null);
        this.c.removeOnLayoutChangeListener(this.l1);
        Handler handler = this.n;
        HandlerThread handlerThread = this.m;
        this.n = null;
        this.m = null;
        if (handler != null && handlerThread != null) {
            handler.post(new gk9(this, handlerThread, (byte) 25));
        }
    }

    public final void M(IllegalStateException illegalStateException) {
        boolean z;
        sw9 sw9Var = this.w;
        if (sw9Var != null) {
            synchronized (sw9Var) {
                z = sw9Var.E;
            }
            if (z) {
                this.j.a("camera lost while recording", illegalStateException);
                u89 u89Var = this.k;
                ((iy9) u89Var.b).i.post(new yx9(u89Var, illegalStateException, (byte) 1));
                return;
            }
        }
        N(illegalStateException);
    }

    public final void N(Exception exc) {
        this.j.a("camera error", exc);
        u89 u89Var = this.k;
        ((iy9) u89Var.b).i.post(new yx9(u89Var, exc, (byte) 0));
    }

    public final void O() {
        this.X0 = 0L;
        this.Y0 = 0L;
        this.Z0 = 0L;
        this.a1 = 0L;
        this.b1 = 0L;
        this.c1 = 0L;
        this.d1 = 0.0d;
        this.e1 = 0L;
        this.f1 = 0L;
        this.g1 = 0L;
        this.h1 = 0L;
        this.i1 = 0L;
        this.j1 = 0L;
        this.k1 = 0L;
    }

    public final void P() {
        this.I0 = 0L;
        this.J0 = 0L;
        this.K0 = 0L;
        this.L0 = 0L;
        this.M0 = 0L;
        this.N0 = 0L;
        this.O0 = 0.0d;
        this.P0 = 0L;
        this.Q0 = 0L;
        this.R0 = 0L;
        this.S0 = 0L;
        this.T0 = 0L;
        this.U0 = 0L;
        this.V0 = 0L;
        this.W0 = 0L;
    }

    public final en9 Q(String str, CameraCharacteristics cameraCharacteristics, StreamConfigurationMap streamConfigurationMap, Size[] sizeArr, kq kqVar) {
        String str2;
        Range[] rangeArr = (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
        tw9 tw9Var = this.j;
        dy9 dy9Var = this.h;
        dy9 dy9Var2 = dy9.FPS_30;
        if (dy9Var != dy9Var2 && !this.g0) {
            byte b = dy9Var.a;
            Range B = B(rangeArr, b);
            if (B != null) {
                ArrayList arrayList = new ArrayList(sizeArr.length);
                int length = sizeArr.length;
                int i = 0;
                while (i < length) {
                    Size size = sizeArr[i];
                    int i2 = i;
                    long outputMinFrameDuration = streamConfigurationMap.getOutputMinFrameDuration(SurfaceTexture.class, size);
                    if (outputMinFrameDuration <= 0 || outputMinFrameDuration <= 1000000000 / b) {
                        arrayList.add(size);
                    }
                    i = i2 + 1;
                }
                Size[] sizeArr2 = (Size[]) arrayList.toArray(new Size[0]);
                try {
                    kq h = h(sizeArr2, S(cameraCharacteristics), this.d, this.g);
                    tw9Var.b("fps selection: id=" + str + ", requested=" + ((int) b) + ", mode=REGULAR, range=" + B + ", compatibleSizes=" + Arrays.toString(sizeArr2));
                    return new en9(dy9.FPS_60, B, h, false, (byte) 2);
                } catch (RuntimeException unused) {
                    tw9Var.b("fps selection: id=" + str + ", regular " + ((int) b) + " fps rejected: no compatible output pair, compatibleSizes=" + Arrays.toString(sizeArr2));
                }
            } else {
                tw9Var.b("fps selection: id=" + str + ", regular " + ((int) b) + " fps rejected: advertisedRanges=" + Arrays.toString(rangeArr));
            }
            Range B2 = B(rangeArr, 30);
            tw9Var.b("fps selection: id=" + str + ", requested=" + ((int) b) + ", fallback=30, range=" + B2);
            return new en9(dy9Var2, B2, kqVar, false, (byte) 2);
        }
        Range B3 = B(rangeArr, 30);
        StringBuilder p = ft8.p("fps selection: id=", str, ", requested=");
        p.append((int) dy9Var.a);
        p.append(", mode=REGULAR, range=");
        p.append(B3);
        if (this.g0) {
            str2 = ", reason=session-wide fallback";
        } else {
            str2 = "";
        }
        p.append(str2);
        tw9Var.b(p.toString());
        return new en9(dy9Var2, B3, kqVar, false, (byte) 2);
    }

    public final void R(defpackage.by9 r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pw9.R(by9):void");
    }

    public final void T(boolean z) {
        Handler handler = this.n;
        if (this.U && handler != null) {
            handler.post(new kc8((byte) 7, this, z));
        }
    }

    public final boolean U(float f) {
        this.M = Math.max(0.0f, Math.min(1.0f, f));
        Handler handler = this.n;
        if (this.U && handler != null) {
            handler.removeCallbacks(this.o1);
            handler.post(this.o1);
            return true;
        }
        return false;
    }

    public final void W() {
        sw9 sw9Var;
        boolean z;
        if (this.U && this.z != null && (sw9Var = this.w) != null) {
            synchronized (sw9Var) {
                z = sw9Var.E;
            }
            if (!z) {
                try {
                    sw9 sw9Var2 = this.w;
                    this.x = sw9Var2;
                    Handler handler = this.n;
                    if (handler != null) {
                        handler.removeCallbacks(this.m1);
                        handler.postDelayed(this.m1, 3000L);
                    }
                    sw9Var2.t(new iw9(this, sw9Var2, (byte) 0), new iw9(this, sw9Var2, (byte) 1));
                    tw9 tw9Var = this.j;
                    tw9Var.b("first camera frame received; audio startup requested: segmentElapsedMs=" + y(this.E0));
                } catch (RuntimeException e) {
                    f();
                    N(e);
                }
            }
        }
    }

    public final void X(cx9 cx9Var, long j, by9 by9Var) {
        if (this.v0) {
            this.j.b("camera segment start ignored: controller released");
            return;
        }
        if (this.m == null) {
            HandlerThread handlerThread = new HandlerThread("RoundVideoCamera2");
            this.m = handlerThread;
            handlerThread.start();
            this.n = new Handler(this.m.getLooper());
        }
        this.D = cx9Var;
        this.L = j;
        this.E = by9Var;
        this.U = true;
        this.Y = false;
        this.c0 = false;
        this.d0 = false;
        this.e0 = false;
        this.x = null;
        this.Z = true;
        this.E0 = SystemClock.elapsedRealtimeNanos();
        P();
        O();
        tw9 tw9Var = this.j;
        tw9Var.b("camera segment start: facing=" + by9Var + ", timelineOffsetUs=" + j + ", textureAvailable=" + this.c.isAvailable());
        this.c.setSurfaceTextureListener(this.p1);
        Handler handler = this.n;
        if (this.U && handler != null && this.c.isAvailable()) {
            handler.post(new fw9(this, (byte) 1));
        }
    }

    public final boolean Y() {
        Handler handler = this.n;
        if (!this.U || this.Y || handler == null) {
            return false;
        }
        this.Y = true;
        this.Z = false;
        this.j.b("camera segment stop requested");
        handler.post(new fw9(this, (byte) 0));
        return true;
    }

    public final boolean Z(by9 by9Var) {
        int i;
        pw9 pw9Var;
        StreamConfigurationMap streamConfigurationMap;
        Size[] outputSizes;
        if (by9Var == by9.a) {
            i = 0;
        } else {
            i = 1;
        }
        CameraManager cameraManager = this.b;
        String[] cameraIdList = cameraManager.getCameraIdList();
        int length = cameraIdList.length;
        int i2 = 0;
        while (i2 < length) {
            String str = cameraIdList[i2];
            CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str);
            Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
            if (num != null && num.intValue() == i && (streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)) != null && (outputSizes = streamConfigurationMap.getOutputSizes(SurfaceTexture.class)) != null && outputSizes.length != 0) {
                try {
                    pw9Var = this;
                    try {
                    } catch (RuntimeException unused) {
                        continue;
                    }
                } catch (RuntimeException unused2) {
                }
                if (((dy9) pw9Var.Q(str, cameraCharacteristics, streamConfigurationMap, outputSizes, h(outputSizes, S(cameraCharacteristics), this.d, this.g)).b) == dy9.FPS_60) {
                    return true;
                }
                i2++;
                this = pw9Var;
            }
            pw9Var = this;
            i2++;
            this = pw9Var;
        }
        return false;
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pw9.a():void");
    }

    public final void a0(by9 by9Var) {
        if (this.U && !this.V && by9Var != this.F) {
            this.V = true;
            this.W = true;
            this.O = false;
            this.P = false;
            this.M = 0.0f;
            u89 u89Var = this.k;
            ((iy9) u89Var.b).i.post(new gk9(u89Var, by9Var, (byte) 29));
            this.H0 = SystemClock.elapsedRealtimeNanos();
            tw9 tw9Var = this.j;
            tw9Var.b("camera device switch started: from=" + this.F + ", to=" + by9Var);
            if (!b0(by9Var)) {
                if (this.m0) {
                    this.s0 = by9Var;
                    this.j.b("camera switch path: waiting for DUAL_ACTIVE standby session");
                    return;
                }
                yw9 yw9Var = this.v;
                if (yw9Var != null) {
                    by9 by9Var2 = this.F;
                    Handler handler = yw9Var.u;
                    if (yw9Var.r0 && handler != null) {
                        handler.post(new iy8(yw9Var, by9Var2, by9Var, handler, (byte) 13));
                    }
                }
                q();
            }
        }
    }

    public final void b(nw9 nw9Var) {
        this.o = nw9Var.a;
        this.G = nw9Var.b;
        this.p = nw9Var.c;
        this.q = nw9Var.d;
        this.r = nw9Var.e;
        this.H = nw9Var.f;
        this.I = nw9Var.g;
        this.J = nw9Var.h;
        this.K = nw9Var.i;
        this.N = nw9Var.j;
        this.c0 = false;
        O();
    }

    public final boolean b0(by9 by9Var) {
        CameraDevice cameraDevice;
        CameraDevice cameraDevice2;
        CameraCaptureSession cameraCaptureSession;
        CameraCaptureSession cameraCaptureSession2;
        nw9 nw9Var;
        nw9 nw9Var2;
        pw9 pw9Var;
        Exception exc;
        CaptureRequest.Builder v;
        if (!this.m0 || !this.n0 || !this.o0 || (cameraDevice = this.y) == null || (cameraDevice2 = this.q0) == null || (cameraCaptureSession = this.z) == null || (cameraCaptureSession2 = this.A) == null || (nw9Var = this.r0) == null || nw9Var.b != by9Var || this.v == null) {
            return false;
        }
        this.y = cameraDevice2;
        this.q0 = cameraDevice;
        this.z = cameraCaptureSession2;
        this.A = cameraCaptureSession;
        CaptureRequest.Builder builder = this.B;
        this.B = this.C;
        this.C = builder;
        Surface surface = this.t;
        this.t = this.u;
        this.u = surface;
        if (this.F == by9.a) {
            nw9Var2 = this.i0;
        } else {
            nw9Var2 = this.j0;
        }
        this.r0 = nw9Var2;
        b(nw9Var);
        this.F = by9Var;
        try {
            try {
                v = v(this.y, this.t, nw9Var, true, false);
            } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e) {
                e = e;
                pw9Var = this;
            }
        } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e2) {
            e = e2;
            pw9Var = this;
        }
        try {
            this.B = v;
            this.z.setRepeatingRequest(v.build(), this.u1, this.n);
            nw9 nw9Var3 = this.r0;
            if (nw9Var3 != null) {
                try {
                    CaptureRequest.Builder v2 = v(this.q0, this.u, nw9Var3, false, false);
                    this.C = v2;
                    this.A.setRepeatingRequest(v2.build(), this.u1, this.n);
                } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e3) {
                    exc = e3;
                    pw9Var = this;
                    pw9Var.z("role switch request failed", exc, false);
                    return true;
                }
            }
            boolean z = !this.p0;
            this.p0 = z;
            long j = this.H0;
            yw9 yw9Var = this.v;
            gw9 gw9Var = new gw9(this, by9Var, j, (byte) 0);
            Handler handler = yw9Var.u;
            if (yw9Var.r0 && handler != null) {
                handler.post(new ky6(yw9Var, z, gw9Var, (byte) 20));
            }
            this.n0 = true;
            this.o0 = true;
            this.W = false;
            this.V = false;
            this.X = false;
            O();
            this.j.b("camera switch path: DUAL_ACTIVE, activeId=" + this.y.getId() + ", standbyId=" + this.q0.getId() + ", input=" + (this.p0 ? 1 : 0) + ", elapsedMs=" + y(this.H0));
            this.c.post(new fw9(this, (byte) 4));
            u89 u89Var = this.k;
            ((iy9) u89Var.b).i.post(new ky6((Object) u89Var, (Object) new mw9(this.F, this.H, this.I, this.q, this.N, F()), true, (byte) 21));
            return true;
        } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e4) {
            e = e4;
            pw9Var = this;
            exc = e;
            pw9Var.z("role switch request failed", exc, false);
            return true;
        }
    }

    public final void c0() {
        if (this.Z) {
            this.c.setTransform(new Matrix());
            if (x() != this.D0) {
                fw9 fw9Var = new fw9(this, (byte) 3);
                Handler handler = this.n;
                if (handler != null) {
                    handler.post(fw9Var);
                }
            }
        }
    }

    public final void f() {
        Handler handler = this.n;
        if (handler != null) {
            handler.removeCallbacks(this.m1);
        }
        this.x = null;
    }

    public final nw9 g() {
        return new nw9(this.o, this.G, this.p, this.q, this.r, this.H, this.I, this.J, this.K, this.N);
    }

    public final void j(String str, Exception exc) {
        String str2;
        this.l0 = true;
        int i = 0;
        this.k0 = false;
        this.m0 = false;
        this.s0 = null;
        l();
        n();
        this.y = null;
        this.q0 = null;
        this.r0 = null;
        this.w0 = null;
        this.x0 = null;
        tw9 tw9Var = this.j;
        StringBuilder p = ft8.p("camera recovery: reason=", str, ", target=");
        p.append(this.E);
        p.append(", devices=");
        p.append(this.t0.size());
        p.append(", switchElapsedMs=");
        p.append(y(this.H0));
        if (exc == null) {
            str2 = "";
        } else {
            str2 = ", error=" + exc;
        }
        p.append(str2);
        tw9Var.b(p.toString());
        if (this.t0.isEmpty()) {
            this.V = false;
            if (this.U && !this.Y) {
                H();
                return;
            }
            return;
        }
        this.B0 = SystemClock.elapsedRealtimeNanos();
        ArrayList arrayList = new ArrayList(this.t0);
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            m((CameraDevice) obj, 2);
        }
    }

    public final void k() {
        f();
        Handler handler = this.n;
        if (handler != null) {
            handler.removeCallbacks(this.n1);
        }
        this.V = false;
        this.v1 = 1;
        this.w0 = null;
        this.x0 = null;
        this.Z = false;
        this.W = false;
        this.X = false;
        this.B = null;
        this.P = false;
        this.s0 = null;
        l();
        n();
        this.y = null;
        this.q0 = null;
        this.r0 = null;
        if (!this.t0.isEmpty()) {
            this.B0 = SystemClock.elapsedRealtimeNanos();
            this.j.b("closing camera devices: count=" + this.t0.size());
            ArrayList arrayList = new ArrayList(this.t0);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                m((CameraDevice) obj, 1);
            }
        }
        yw9 yw9Var = this.v;
        if (yw9Var != null) {
            yw9Var.l();
            this.v = null;
        }
        Surface surface = this.s;
        if (surface != null) {
            surface.release();
            this.s = null;
        }
        this.t = null;
        this.u = null;
        this.m0 = false;
        this.n0 = false;
        this.o0 = false;
        this.p0 = false;
    }

    public final void l() {
        CameraCaptureSession cameraCaptureSession = this.z;
        if (cameraCaptureSession != null) {
            cameraCaptureSession.close();
            this.z = null;
        }
        this.B = null;
    }

    public final void m(CameraDevice cameraDevice, int i) {
        ArrayList arrayList = this.u0;
        if (!arrayList.contains(cameraDevice)) {
            arrayList.add(cameraDevice);
        }
        if (i != 1) {
            this.v1 = i;
        }
        cameraDevice.close();
    }

    public final void n() {
        CameraCaptureSession cameraCaptureSession = this.A;
        if (cameraCaptureSession != null) {
            cameraCaptureSession.close();
            this.A = null;
        }
        this.C = null;
        this.o0 = false;
    }

    public final void o() {
        by9 by9Var = this.s0;
        if (by9Var != null && this.m0 && this.n0 && this.o0) {
            this.s0 = null;
            if (!b0(by9Var)) {
                this.V = false;
                a0(by9Var);
            }
        }
    }

    public final void q() {
        String str;
        this.s0 = null;
        if (this.k0) {
            str = ", reason=standby session not ready";
        } else {
            str = ", reason=concurrent pair unavailable";
        }
        this.j.b("camera switch path: sequential".concat(str));
        l();
        CameraDevice cameraDevice = this.y;
        if (cameraDevice != null) {
            this.y = null;
            this.B0 = SystemClock.elapsedRealtimeNanos();
            m(cameraDevice, 2);
        } else if (this.w0 != null) {
        } else {
            this.V = false;
            H();
        }
    }

    public final void r() {
        CameraDevice cameraDevice = this.y;
        if (cameraDevice != null && this.s != null && this.t != null) {
            try {
                this.G0 = SystemClock.elapsedRealtimeNanos();
                tw9 tw9Var = this.j;
                tw9Var.b("capture session requested: recording=" + this.q + ", fpsRange=" + this.J);
                cameraDevice.createCaptureSession(Arrays.asList(this.t), this.t1, this.n);
            } catch (CameraAccessException | IllegalArgumentException e) {
                if (this.I == dy9.FPS_60) {
                    A("60 fps session creation rejected", e);
                } else {
                    N(e);
                }
            }
        }
    }

    public final void s() {
        CameraDevice cameraDevice = this.y;
        CameraDevice cameraDevice2 = this.q0;
        if (this.m0 && cameraDevice != null && cameraDevice2 != null && this.t != null && this.u != null && this.z == null && this.A == null) {
            this.n0 = false;
            this.o0 = false;
            try {
                this.G0 = SystemClock.elapsedRealtimeNanos();
                tw9 tw9Var = this.j;
                tw9Var.b("dual capture sessions requested: activeId=" + cameraDevice.getId() + ", standbyId=" + cameraDevice2.getId() + ", input=" + this.q + ", fpsRange=" + this.J);
                cameraDevice.createCaptureSession(Arrays.asList(this.t), this.t1, this.n);
                cameraDevice2.createCaptureSession(Arrays.asList(this.u), this.s1, this.n);
            } catch (CameraAccessException | IllegalArgumentException e) {
                z("session request failed", e, false);
            }
        }
    }

    public final void t() {
        Surface surface;
        by9 by9Var;
        nw9 nw9Var;
        Surface surface2;
        String str;
        boolean z;
        cx9 cx9Var = this.D;
        long j = this.L;
        short s = this.e;
        int i = this.f;
        byte b = this.h0;
        if (b <= 0) {
            b = this.I.a;
        }
        tw9 tw9Var = this.j;
        u89 u89Var = this.k;
        Objects.requireNonNull(u89Var);
        hw9 hw9Var = new hw9(u89Var, (byte) 0);
        u89 u89Var2 = this.k;
        Objects.requireNonNull(u89Var2);
        sw9 sw9Var = new sw9(cx9Var, j, s, i, b, tw9Var, hw9Var, new hw9(u89Var2, (byte) 1));
        this.w = sw9Var;
        synchronized (sw9Var) {
            if (sw9Var.D) {
                surface = sw9Var.q;
            } else {
                sw9Var.q();
                long nanoTime = System.nanoTime();
                try {
                    sw9Var.b();
                    sw9Var.a();
                    sw9Var.n.start();
                    sw9Var.D = true;
                    sw9Var.f.b("codecs prepared: video=" + sw9Var.n.getName() + ", audio=" + sw9Var.o.getName() + ", elapsedMs=" + ((System.nanoTime() - nanoTime) / 1000000));
                    surface = sw9Var.q;
                } catch (IOException | RuntimeException e) {
                    sw9Var.n();
                    throw e;
                }
            }
        }
        Surface surface3 = surface;
        Size size = this.q;
        Surface surface4 = this.s;
        boolean z2 = this.m0;
        short s2 = this.e;
        int i2 = this.r;
        boolean D = D(this.p);
        boolean z3 = this.i;
        tw9 tw9Var2 = this.j;
        sw9 sw9Var2 = this.w;
        u89 u89Var3 = this.k;
        Objects.requireNonNull(u89Var3);
        yw9 yw9Var = new yw9(size, surface3, surface4, z2, s2, i2, D, z3, tw9Var2, sw9Var2, new hw9(u89Var3, (byte) 2));
        this.v = yw9Var;
        yw9Var.u0 = new fw9(this, (byte) 5);
        int x = x();
        this.D0 = x;
        yw9 yw9Var2 = this.v;
        yw9Var2.s0 = x;
        Handler handler = yw9Var2.u;
        if (yw9Var2.r0 && handler != null) {
            handler.post(new mi7(yw9Var2, x, (byte) 19));
        }
        yw9 yw9Var3 = this.v;
        if (!yw9Var3.r0) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            HandlerThread handlerThread = new HandlerThread("RoundVideoGlProcessor");
            yw9Var3.t = handlerThread;
            handlerThread.start();
            yw9Var3.q0 = System.nanoTime();
            tw9 tw9Var3 = yw9Var3.i;
            StringBuilder sb = new StringBuilder("GL processor start requested: input=");
            sb.append(yw9Var3.a);
            sb.append(", crop=");
            sb.append(yw9Var3.j);
            sb.append(", output=");
            sb.append((int) yw9Var3.g);
            sb.append("x");
            sb.append((int) yw9Var3.g);
            sb.append(", filter=");
            if (yw9Var3.j == yw9Var3.g) {
                str = "NEAREST";
            } else {
                str = "LINEAR";
            }
            sb.append(str);
            sb.append(", composition=");
            sb.append(yw9Var3.h);
            sb.append(", dualInput=");
            sb.append(yw9Var3.f);
            sb.append(", glPreview=");
            if (yw9Var3.e != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            tw9Var3.b(sb.toString());
            Handler handler2 = new Handler(yw9Var3.t.getLooper());
            yw9Var3.u = handler2;
            handler2.post(new gk9(yw9Var3, countDownLatch, (byte) 27));
            try {
                countDownLatch.await();
                if (yw9Var3.x0 != null) {
                    RuntimeException runtimeException = yw9Var3.x0;
                    yw9Var3.x0 = null;
                    yw9Var3.l();
                    throw runtimeException;
                }
            } catch (InterruptedException e2) {
                Thread.currentThread().interrupt();
                yw9Var3.l();
                wu3.f("GL initialization was interrupted", e2);
                return;
            }
        }
        this.t = yw9Var3.w;
        if (this.m0) {
            by9 by9Var2 = this.G;
            by9 by9Var3 = by9.a;
            if (by9Var2 == by9Var3) {
                by9Var = by9.b;
            } else {
                by9Var = by9Var3;
            }
            if (by9Var == by9Var3) {
                nw9Var = this.i0;
            } else {
                nw9Var = this.j0;
            }
            if (nw9Var != null) {
                yw9 yw9Var4 = this.v;
                Size size2 = nw9Var.d;
                int i3 = nw9Var.e;
                boolean D2 = D(nw9Var.c);
                Handler handler3 = yw9Var4.u;
                if (yw9Var4.r0 && yw9Var4.f && handler3 != null) {
                    CountDownLatch countDownLatch2 = new CountDownLatch(1);
                    RuntimeException[] runtimeExceptionArr = new RuntimeException[1];
                    handler3.post(new ww9(yw9Var4, size2, i3, D2, runtimeExceptionArr, countDownLatch2, (byte) 0));
                    try {
                        countDownLatch2.await();
                        RuntimeException runtimeException2 = runtimeExceptionArr[0];
                        if (runtimeException2 != null) {
                            throw runtimeException2;
                        }
                    } catch (InterruptedException e3) {
                        Thread.currentThread().interrupt();
                        wu3.f("Secondary input update was interrupted", e3);
                        return;
                    }
                }
                yw9 yw9Var5 = this.v;
                if (yw9Var5.f && (surface2 = yw9Var5.y) != null) {
                    this.u = surface2;
                    return;
                } else {
                    vrb.b("Secondary GL camera surface is unavailable");
                    return;
                }
            }
            vrb.b("Secondary camera selection is unavailable");
            return;
        }
        this.u = null;
    }

    public final void u() {
        try {
            t();
        } catch (IOException | RuntimeException e) {
            if (this.m0) {
                this.j.b("camera dual-active fallback: reason=GL pipeline initialization failed, error=" + e);
                yw9 yw9Var = this.v;
                if (yw9Var != null) {
                    yw9Var.l();
                    this.v = null;
                }
                sw9 sw9Var = this.w;
                if (sw9Var != null) {
                    sw9Var.u();
                    this.w = null;
                }
                this.t = null;
                this.u = null;
                this.m0 = false;
                this.k0 = false;
                this.l0 = true;
                t();
                return;
            }
            throw e;
        }
    }

    public final android.hardware.camera2.CaptureRequest.Builder v(android.hardware.camera2.CameraDevice r7, android.view.Surface r8, defpackage.nw9 r9, boolean r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pw9.v(android.hardware.camera2.CameraDevice, android.view.Surface, nw9, boolean, boolean):android.hardware.camera2.CaptureRequest$Builder");
    }

    public final void w(String str, Exception exc, int i) {
        String str2;
        this.l0 = true;
        this.k0 = false;
        this.m0 = false;
        StringBuilder m = o40.m("camera dual-active disabled: reason=", str);
        if (exc == null) {
            str2 = "";
        } else {
            str2 = ", error=" + exc;
        }
        m.append(str2);
        this.j.b(m.toString());
        n();
        CameraDevice cameraDevice = this.q0;
        this.q0 = null;
        this.r0 = null;
        this.x0 = null;
        if (cameraDevice != null && cameraDevice != this.y) {
            m(cameraDevice, i);
        } else if (i == 5) {
            a();
        }
    }

    public final int x() {
        Display display = this.c.getDisplay();
        if (display != null) {
            int rotation = display.getRotation();
            if (rotation != 1) {
                if (rotation != 2) {
                    if (rotation != 3) {
                        return 0;
                    }
                    return 270;
                }
                return 180;
            }
            return 90;
        }
        return 0;
    }

    public final void z(String str, Exception exc, boolean z) {
        String str2;
        if (this.m0) {
            StringBuilder sb = new StringBuilder("camera dual-active fallback: reason=");
            sb.append(str);
            sb.append(", keepActive=");
            sb.append(z);
            if (exc == null) {
                str2 = "";
            } else {
                str2 = ", error=" + exc;
            }
            sb.append(str2);
            this.j.b(sb.toString());
            boolean z2 = false;
            this.m0 = false;
            this.k0 = false;
            int i = 1;
            this.l0 = true;
            this.n0 = false;
            this.o0 = false;
            if (z && this.z != null) {
                n();
                CameraDevice cameraDevice = this.q0;
                this.q0 = null;
                this.r0 = null;
                if (this.V && this.s0 != null) {
                    z2 = true;
                }
                if (cameraDevice != null) {
                    if (z2) {
                        i = 4;
                    }
                    m(cameraDevice, i);
                    return;
                } else if (z2) {
                    q();
                    return;
                } else {
                    return;
                }
            }
            j("DUAL_ACTIVE ".concat(str), exc);
        }
    }
}
