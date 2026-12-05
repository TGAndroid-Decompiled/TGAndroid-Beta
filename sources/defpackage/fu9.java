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
public final class fu9 {
    public CameraCaptureSession A;
    public long A0;
    public CaptureRequest.Builder B;
    public long B0;
    public CaptureRequest.Builder C;
    public long C0;
    public su9 D;
    public int D0;
    public volatile rv9 E;
    public long E0;
    public rv9 F;
    public long F0;
    public rv9 G;
    public long G0;
    public sv9 H;
    public long H0;
    public tv9 I;
    public long I0;
    public Range J;
    public long J0;
    public xp K;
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
    public final yu5 c;
    public boolean c0;
    public long c1;
    public final wv9 d;
    public volatile boolean d0;
    public double d1;
    public final short e;
    public boolean e0;
    public long e1;
    public final int f;
    public boolean f0;
    public long f1;
    public final sv9 g;
    public boolean g0;
    public long g1;
    public final tv9 h;
    public byte h0;
    public long h1;
    public final boolean i;
    public cu9 i0;
    public long i1;
    public final ju9 j;
    public cu9 j0;
    public long j1;
    public final mc9 k;
    public boolean k0;
    public long k1;
    public boolean l0;
    public final ql1 l1;
    public HandlerThread m;
    public boolean m0;
    public final ut9 m1;
    public Handler n;
    public boolean n0;
    public final ut9 n1;
    public String o;
    public boolean o0;
    public final ut9 o1;
    public CameraCharacteristics p;
    public boolean p0;
    public final aw5 p1;
    public volatile Size q;
    public CameraDevice q0;
    public final yt9 q1;
    public volatile int r;
    public cu9 r0;
    public final yt9 r1;
    public Surface s;
    public rv9 s0;
    public final zt9 s1;
    public Surface t;
    public final zt9 t1;
    public Surface u;
    public final au9 u1;
    public ou9 v;
    public volatile boolean v0;
    public iu9 w;
    public eu9 w0;
    public iu9 x;
    public eu9 x0;
    public CameraDevice y;
    public int y0;
    public CameraCaptureSession z;
    public HandlerThread z0;
    public final Rect l = new Rect();
    public float N = 1.0f;
    public final ArrayList t0 = new ArrayList();
    public final ArrayList u0 = new ArrayList();
    public int v1 = 1;

    public fu9(Context context, yu5 yu5Var, wv9 wv9Var, int i, sv9 sv9Var, tv9 tv9Var, boolean z, ju9 ju9Var, mc9 mc9Var) {
        ql1 ql1Var = new ql1(this, (byte) 8);
        this.l1 = ql1Var;
        this.m1 = new ut9(this, (byte) 7);
        this.n1 = new ut9(this, (byte) 8);
        this.o1 = new ut9(this, (byte) 9);
        this.p1 = new aw5(this, (byte) 2);
        this.q1 = new yt9(this, (byte) 0);
        this.r1 = new yt9(this, (byte) 1);
        this.s1 = new zt9(this, (byte) 0);
        this.t1 = new zt9(this, (byte) 1);
        this.u1 = new au9(this);
        this.a = context.getApplicationContext();
        this.b = (CameraManager) context.getSystemService("camera");
        this.c = yu5Var;
        this.d = wv9Var;
        this.e = wv9Var.a;
        this.f = i;
        this.g = sv9Var;
        this.h = tv9Var;
        this.i = z;
        this.j = ju9Var;
        this.k = mc9Var;
        yu5Var.addOnLayoutChangeListener(ql1Var);
    }

    public static Range B(Range[] rangeArr, int i) {
        Range range = null;
        if (rangeArr == null) {
            return null;
        }
        int i2 = i / 2;
        Range range2 = null;
        Range range3 = null;
        for (Range range4 : rangeArr) {
            if (range4.contains((Range) Integer.valueOf(i))) {
                if (((Integer) range4.getUpper()).intValue() == i && ((Integer) range4.getLower()).intValue() >= i2 && (range == null || ((Integer) range4.getLower()).intValue() < ((Integer) range.getLower()).intValue())) {
                    range = range4;
                }
                if (i <= 30 && ((Integer) range4.getUpper()).intValue() == i && ((Integer) range4.getLower()).intValue() < i2 && (range3 == null || ((Integer) range4.getLower()).intValue() > ((Integer) range3.getLower()).intValue())) {
                    range3 = range4;
                }
                if (range2 == null || ((Integer) range4.getLower()).intValue() > ((Integer) range2.getLower()).intValue() || (((Integer) range4.getLower()).equals(range2.getLower()) && ((Integer) range4.getUpper()).intValue() < ((Integer) range2.getUpper()).intValue())) {
                    range2 = range4;
                }
            }
        }
        if (range != null) {
            return range;
        }
        if (range3 != null) {
            return range3;
        }
        return range2;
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

    public static xp h(Size[] sizeArr, float f, wv9 wv9Var, sv9 sv9Var) {
        short s;
        xp i;
        sv9 sv9Var2;
        xp i2;
        sv9 sv9Var3 = sv9.c;
        if (sv9Var == sv9Var3) {
            s = wv9Var.a;
        } else {
            s = 720;
            wv9 wv9Var2 = wv9.P480;
            sv9 sv9Var4 = sv9.a;
            if (wv9Var == wv9Var2) {
                if (sv9Var == sv9Var4) {
                    s = 960;
                }
            } else if (sv9Var != sv9Var4) {
                s = 540;
            }
        }
        xp i3 = i(sizeArr, f, s, sv9Var);
        if (i3 != null) {
            return i3;
        }
        if (wv9Var == wv9.P360 && sv9Var == (sv9Var2 = sv9.b) && (i2 = i(sizeArr, f, 480, sv9Var2)) != null) {
            return i2;
        }
        short s2 = wv9Var.a;
        if (sv9Var != sv9Var3 && (i = i(sizeArr, f, s2, sv9Var3)) != null) {
            return i;
        }
        short s3 = wv9Var.a;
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
                xob.c("Camera has no output at or below the bandwidth cap");
                return null;
            }
        }
        return new xp(size, sv9Var3, Math.min(Math.min(size.getWidth(), size.getHeight()), 1088), (byte) 13);
    }

    public static xp i(Size[] sizeArr, float f, int i, sv9 sv9Var) {
        int i2;
        xp xpVar = null;
        float f2 = 0.0f;
        for (Size size : sizeArr) {
            int z = wx6.z(i, 15, 100, i);
            int min = Math.min(1920, i << 1);
            int min2 = Math.min(size.getWidth(), size.getHeight());
            int max = Math.max(size.getWidth(), size.getHeight());
            if (min2 >= i && min2 <= z && max <= min) {
                float min3 = (Math.min(1.0f, f / (Math.max(size.getWidth(), size.getHeight()) / Math.min(size.getWidth(), size.getHeight()))) * i) / Math.min(size.getWidth(), size.getHeight());
                if (xpVar == null || min3 > f2 || (i2 == 0 && c(size) < c((Size) xpVar.c))) {
                    xpVar = new xp(size, sv9Var, i, (byte) 13);
                    f2 = min3;
                }
            }
        }
        return xpVar;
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
        iu9 iu9Var = this.w;
        if (iu9Var != null) {
            synchronized (iu9Var) {
                z = iu9Var.E;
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
        xp xpVar = this.K;
        if (xpVar == null) {
            N(new IllegalStateException("Regular camera fallback is unavailable", exc));
            return;
        }
        this.I = tv9.FPS_30;
        CameraCharacteristics cameraCharacteristics = this.p;
        if (cameraCharacteristics == null) {
            rangeArr = null;
        } else {
            rangeArr = (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
        }
        this.J = B(rangeArr, 30);
        this.q = (Size) xpVar.c;
        this.r = xpVar.b;
        this.H = (sv9) xpVar.d;
        this.i0 = null;
        this.j0 = null;
        w("frame-rate fallback changed stream configuration", exc, 1);
        ou9 ou9Var = this.v;
        if (ou9Var != null) {
            ou9Var.l();
            this.v = null;
        }
        iu9 iu9Var2 = this.w;
        if (iu9Var2 != null) {
            iu9Var2.u();
            this.w = null;
        }
        this.t = null;
        try {
            t();
            O();
            ju9 ju9Var = this.j;
            StringBuilder l = a10.l("60 fps fallback: reason=", str);
            if (exc == null) {
                str2 = "";
            } else {
                str2 = ", error=" + exc;
            }
            l.append(str2);
            l.append(", recording=");
            l.append(this.q);
            l.append(", crop=");
            l.append(this.r);
            l.append(", fpsRange=");
            l.append(this.J);
            ju9Var.b(l.toString());
            Handler handler = this.n;
            if (this.U && handler != null) {
                handler.post(new ut9(this, (byte) 2));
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
        ju9 ju9Var = this.j;
        StringBuilder l = a10.l("camera dual-active fallback: reason=standby device ", str);
        if (illegalStateException == null) {
            str2 = "";
        } else {
            str2 = ", error=" + illegalStateException;
        }
        l.append(str2);
        ju9Var.b(l.toString());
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
        if (this.F == rv9.b && (cameraCharacteristics = this.p) != null && Boolean.TRUE.equals(cameraCharacteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE))) {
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
        ju9 ju9Var = this.j;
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
        ju9Var.b(sb.toString());
        if (this.u0.isEmpty()) {
            int i2 = this.v1;
            this.v1 = 1;
            if (this.U && !this.Y && i2 != 1) {
                int F = xq8.F(i2);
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
            if (es.b(this.a, "android.permission.CAMERA") != 0) {
                N(new SecurityException("Camera permission is not granted"));
            } else if (es.b(this.a, "android.permission.RECORD_AUDIO") != 0) {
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
                        yu5 yu5Var = this.c;
                        int max = Math.max(1, Math.min(720, Math.min(yu5Var.getWidth(), yu5Var.getHeight())));
                        surfaceTexture.setDefaultBufferSize(max, max);
                        if (this.s == null) {
                            this.s = new Surface(surfaceTexture);
                        }
                        if (this.w == null) {
                            u();
                        } else {
                            ou9 ou9Var = this.v;
                            if (ou9Var != null) {
                                ou9Var.n(this.q, this.r, D(this.p));
                                Surface surface = null;
                                if (!this.m0 && this.p0) {
                                    this.p0 = false;
                                    ou9 ou9Var2 = this.v;
                                    Handler handler = ou9Var2.u;
                                    if (ou9Var2.r0 && handler != null) {
                                        handler.post(new dw6((Object) ou9Var2, false, (Object) null, (byte) 19));
                                    }
                                }
                                ou9 ou9Var3 = this.v;
                                Surface surface2 = ou9Var3.w;
                                if (surface2 != null) {
                                    this.t = surface2;
                                    if (this.m0 && (!ou9Var3.f || (surface = ou9Var3.y) == null)) {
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
                        ju9 ju9Var = this.j;
                        ju9Var.b("camera open requested: id=" + this.o + ", recording=" + this.q + ", crop=" + this.r + ", selectionElapsedMs=" + y + ", dualActive=" + this.m0);
                        I(this.o, false);
                    }
                } catch (Exception e) {
                    N(e);
                }
            }
        }
    }

    public final void I(String str, boolean z) {
        yt9 yt9Var;
        if (z) {
            yt9Var = this.r1;
        } else {
            yt9Var = this.q1;
        }
        eu9 eu9Var = new eu9(this, yt9Var, z);
        if (z) {
            this.x0 = eu9Var;
        } else {
            this.w0 = eu9Var;
        }
        try {
            this.b.openCamera(str, eu9Var, this.n);
        } catch (CameraAccessException | RuntimeException e) {
            eu9Var.c();
            if (z) {
                if (this.x0 == eu9Var) {
                    this.x0 = null;
                }
            } else if (this.w0 == eu9Var) {
                this.w0 = null;
            }
            throw e;
        }
    }

    public final void J() {
        rv9 rv9Var;
        cu9 cu9Var;
        if (this.m0 && !this.l0 && this.x0 == null && this.q0 == null) {
            rv9 rv9Var2 = this.G;
            rv9 rv9Var3 = rv9.a;
            if (rv9Var2 == rv9Var3) {
                rv9Var = rv9.b;
            } else {
                rv9Var = rv9Var3;
            }
            if (rv9Var == rv9Var3) {
                cu9Var = this.i0;
            } else {
                cu9Var = this.j0;
            }
            if (cu9Var != null) {
                try {
                    String str = cu9Var.a;
                    this.r0 = cu9Var;
                    this.A0 = SystemClock.elapsedRealtimeNanos();
                    ju9 ju9Var = this.j;
                    ju9Var.b("warm camera open requested: id=" + str + ", facing=" + cu9Var.b);
                    I(str, true);
                } catch (Exception e) {
                    w("standby open request failed", e, 1);
                }
            }
        }
    }

    public final void K() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fu9.K():void");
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
            handler.post(new hi9(this, handlerThread, (byte) 16));
        }
    }

    public final void M(IllegalStateException illegalStateException) {
        boolean z;
        iu9 iu9Var = this.w;
        if (iu9Var != null) {
            synchronized (iu9Var) {
                z = iu9Var.E;
            }
            if (z) {
                this.j.a("camera lost while recording", illegalStateException);
                mc9 mc9Var = this.k;
                ((yv9) mc9Var.b).i.post(new ov9(mc9Var, illegalStateException, (byte) 1));
                return;
            }
        }
        N(illegalStateException);
    }

    public final void N(Exception exc) {
        this.j.a("camera error", exc);
        mc9 mc9Var = this.k;
        ((yv9) mc9Var.b).i.post(new ov9(mc9Var, exc, (byte) 0));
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

    public final du9 Q(String str, CameraCharacteristics cameraCharacteristics, StreamConfigurationMap streamConfigurationMap, Size[] sizeArr, xp xpVar) {
        String str2;
        Range[] rangeArr = (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
        ju9 ju9Var = this.j;
        tv9 tv9Var = this.h;
        tv9 tv9Var2 = tv9.FPS_30;
        if (tv9Var != tv9Var2 && !this.g0) {
            byte b = tv9Var.a;
            Range B = B(rangeArr, b);
            if (B != null) {
                ArrayList arrayList = new ArrayList(sizeArr.length);
                int length = sizeArr.length;
                int i = 0;
                while (i < length) {
                    int i2 = i;
                    Size size = sizeArr[i2];
                    int i3 = length;
                    long outputMinFrameDuration = streamConfigurationMap.getOutputMinFrameDuration(SurfaceTexture.class, size);
                    if (outputMinFrameDuration <= 0 || outputMinFrameDuration <= 1000000000 / b) {
                        arrayList.add(size);
                    }
                    i = i2 + 1;
                    length = i3;
                }
                Size[] sizeArr2 = (Size[]) arrayList.toArray(new Size[0]);
                try {
                    xp h = h(sizeArr2, S(cameraCharacteristics), this.d, this.g);
                    ju9Var.b("fps selection: id=" + str + ", requested=" + ((int) b) + ", mode=REGULAR, range=" + B + ", compatibleSizes=" + Arrays.toString(sizeArr2));
                    return new du9(tv9.FPS_60, B, h, (byte) 0);
                } catch (RuntimeException unused) {
                    ju9Var.b("fps selection: id=" + str + ", regular " + ((int) b) + " fps rejected: no compatible output pair, compatibleSizes=" + Arrays.toString(sizeArr2));
                }
            } else {
                ju9Var.b("fps selection: id=" + str + ", regular " + ((int) b) + " fps rejected: advertisedRanges=" + Arrays.toString(rangeArr));
            }
            Range B2 = B(rangeArr, 30);
            ju9Var.b("fps selection: id=" + str + ", requested=" + ((int) b) + ", fallback=30, range=" + B2);
            return new du9(tv9Var2, B2, xpVar, (byte) 0);
        }
        Range B3 = B(rangeArr, 30);
        StringBuilder p = xq8.p("fps selection: id=", str, ", requested=");
        p.append((int) tv9Var.a);
        p.append(", mode=REGULAR, range=");
        p.append(B3);
        if (this.g0) {
            str2 = ", reason=session-wide fallback";
        } else {
            str2 = "";
        }
        p.append(str2);
        ju9Var.b(p.toString());
        return new du9(tv9Var2, B3, xpVar, (byte) 0);
    }

    public final void R(defpackage.rv9 r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fu9.R(rv9):void");
    }

    public final void T(boolean z) {
        Handler handler = this.n;
        if (this.U && handler != null) {
            handler.post(new z98((byte) 7, this, z));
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
        iu9 iu9Var;
        boolean z;
        if (this.U && this.z != null && (iu9Var = this.w) != null) {
            synchronized (iu9Var) {
                z = iu9Var.E;
            }
            if (!z) {
                try {
                    iu9 iu9Var2 = this.w;
                    this.x = iu9Var2;
                    Handler handler = this.n;
                    if (handler != null) {
                        handler.removeCallbacks(this.m1);
                        handler.postDelayed(this.m1, 3000L);
                    }
                    iu9Var2.t(new xt9(this, iu9Var2, (byte) 0), new xt9(this, iu9Var2, (byte) 1));
                    ju9 ju9Var = this.j;
                    ju9Var.b("first camera frame received; audio startup requested: segmentElapsedMs=" + y(this.E0));
                } catch (RuntimeException e) {
                    f();
                    N(e);
                }
            }
        }
    }

    public final void X(su9 su9Var, long j, rv9 rv9Var) {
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
        this.D = su9Var;
        this.L = j;
        this.E = rv9Var;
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
        ju9 ju9Var = this.j;
        ju9Var.b("camera segment start: facing=" + rv9Var + ", timelineOffsetUs=" + j + ", textureAvailable=" + this.c.isAvailable());
        this.c.setSurfaceTextureListener(this.p1);
        Handler handler = this.n;
        if (this.U && handler != null && this.c.isAvailable()) {
            handler.post(new ut9(this, (byte) 1));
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
        handler.post(new ut9(this, (byte) 0));
        return true;
    }

    public final boolean Z(rv9 rv9Var) {
        int i;
        fu9 fu9Var;
        StreamConfigurationMap streamConfigurationMap;
        Size[] outputSizes;
        if (rv9Var == rv9.a) {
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
                    fu9Var = this;
                    try {
                    } catch (RuntimeException unused) {
                        continue;
                    }
                } catch (RuntimeException unused2) {
                }
                if (((tv9) fu9Var.Q(str, cameraCharacteristics, streamConfigurationMap, outputSizes, h(outputSizes, S(cameraCharacteristics), this.d, this.g)).b) == tv9.FPS_60) {
                    return true;
                }
                i2++;
                this = fu9Var;
            }
            fu9Var = this;
            i2++;
            this = fu9Var;
        }
        return false;
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fu9.a():void");
    }

    public final void a0(rv9 rv9Var) {
        if (this.U && !this.V && rv9Var != this.F) {
            this.V = true;
            this.W = true;
            this.O = false;
            this.P = false;
            this.M = 0.0f;
            mc9 mc9Var = this.k;
            ((yv9) mc9Var.b).i.post(new hi9(mc9Var, rv9Var, (byte) 20));
            this.H0 = SystemClock.elapsedRealtimeNanos();
            ju9 ju9Var = this.j;
            ju9Var.b("camera device switch started: from=" + this.F + ", to=" + rv9Var);
            if (!b0(rv9Var)) {
                if (this.m0) {
                    this.s0 = rv9Var;
                    this.j.b("camera switch path: waiting for DUAL_ACTIVE standby session");
                    return;
                }
                ou9 ou9Var = this.v;
                if (ou9Var != null) {
                    rv9 rv9Var2 = this.F;
                    Handler handler = ou9Var.u;
                    if (ou9Var.r0 && handler != null) {
                        handler.post(new bw8(ou9Var, rv9Var2, rv9Var, handler, (byte) 12));
                    }
                }
                q();
            }
        }
    }

    public final void b(cu9 cu9Var) {
        this.o = cu9Var.a;
        this.G = cu9Var.b;
        this.p = cu9Var.c;
        this.q = cu9Var.d;
        this.r = cu9Var.e;
        this.H = cu9Var.f;
        this.I = cu9Var.g;
        this.J = cu9Var.h;
        this.K = cu9Var.i;
        this.N = cu9Var.j;
        this.c0 = false;
        O();
    }

    public final boolean b0(rv9 rv9Var) {
        CameraDevice cameraDevice;
        CameraDevice cameraDevice2;
        CameraCaptureSession cameraCaptureSession;
        CameraCaptureSession cameraCaptureSession2;
        cu9 cu9Var;
        cu9 cu9Var2;
        fu9 fu9Var;
        Exception exc;
        CaptureRequest.Builder v;
        if (!this.m0 || !this.n0 || !this.o0 || (cameraDevice = this.y) == null || (cameraDevice2 = this.q0) == null || (cameraCaptureSession = this.z) == null || (cameraCaptureSession2 = this.A) == null || (cu9Var = this.r0) == null || cu9Var.b != rv9Var || this.v == null) {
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
        if (this.F == rv9.a) {
            cu9Var2 = this.i0;
        } else {
            cu9Var2 = this.j0;
        }
        this.r0 = cu9Var2;
        b(cu9Var);
        this.F = rv9Var;
        try {
            try {
                v = v(this.y, this.t, cu9Var, true, false);
            } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e) {
                e = e;
                fu9Var = this;
            }
        } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e2) {
            e = e2;
            fu9Var = this;
        }
        try {
            this.B = v;
            this.z.setRepeatingRequest(v.build(), this.u1, this.n);
            cu9 cu9Var3 = this.r0;
            if (cu9Var3 != null) {
                try {
                    CaptureRequest.Builder v2 = v(this.q0, this.u, cu9Var3, false, false);
                    this.C = v2;
                    this.A.setRepeatingRequest(v2.build(), this.u1, this.n);
                } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e3) {
                    exc = e3;
                    fu9Var = this;
                    fu9Var.z("role switch request failed", exc, false);
                    return true;
                }
            }
            boolean z = !this.p0;
            this.p0 = z;
            long j = this.H0;
            ou9 ou9Var = this.v;
            vt9 vt9Var = new vt9(this, rv9Var, j, (byte) 0);
            Handler handler = ou9Var.u;
            if (ou9Var.r0 && handler != null) {
                handler.post(new dw6(ou9Var, z, vt9Var, (byte) 19));
            }
            this.n0 = true;
            this.o0 = true;
            this.W = false;
            this.V = false;
            this.X = false;
            O();
            this.j.b("camera switch path: DUAL_ACTIVE, activeId=" + this.y.getId() + ", standbyId=" + this.q0.getId() + ", input=" + (this.p0 ? 1 : 0) + ", elapsedMs=" + y(this.H0));
            this.c.post(new ut9(this, (byte) 4));
            mc9 mc9Var = this.k;
            ((yv9) mc9Var.b).i.post(new dw6((Object) mc9Var, (Object) new bu9(this.F, this.H, this.I, this.q, this.N, F()), true, (byte) 20));
            return true;
        } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e4) {
            e = e4;
            fu9Var = this;
            exc = e;
            fu9Var.z("role switch request failed", exc, false);
            return true;
        }
    }

    public final void c0() {
        if (this.Z) {
            this.c.setTransform(new Matrix());
            if (x() != this.D0) {
                ut9 ut9Var = new ut9(this, (byte) 3);
                Handler handler = this.n;
                if (handler != null) {
                    handler.post(ut9Var);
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

    public final cu9 g() {
        return new cu9(this.o, this.G, this.p, this.q, this.r, this.H, this.I, this.J, this.K, this.N);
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
        ju9 ju9Var = this.j;
        StringBuilder p = xq8.p("camera recovery: reason=", str, ", target=");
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
        ju9Var.b(p.toString());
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
        ou9 ou9Var = this.v;
        if (ou9Var != null) {
            ou9Var.l();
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
        rv9 rv9Var = this.s0;
        if (rv9Var != null && this.m0 && this.n0 && this.o0) {
            this.s0 = null;
            if (!b0(rv9Var)) {
                this.V = false;
                a0(rv9Var);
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
                ju9 ju9Var = this.j;
                ju9Var.b("capture session requested: recording=" + this.q + ", fpsRange=" + this.J);
                cameraDevice.createCaptureSession(Arrays.asList(this.t), this.t1, this.n);
            } catch (CameraAccessException | IllegalArgumentException e) {
                if (this.I == tv9.FPS_60) {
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
                ju9 ju9Var = this.j;
                ju9Var.b("dual capture sessions requested: activeId=" + cameraDevice.getId() + ", standbyId=" + cameraDevice2.getId() + ", input=" + this.q + ", fpsRange=" + this.J);
                cameraDevice.createCaptureSession(Arrays.asList(this.t), this.t1, this.n);
                cameraDevice2.createCaptureSession(Arrays.asList(this.u), this.s1, this.n);
            } catch (CameraAccessException | IllegalArgumentException e) {
                z("session request failed", e, false);
            }
        }
    }

    public final void t() {
        Surface surface;
        rv9 rv9Var;
        cu9 cu9Var;
        Surface surface2;
        String str;
        boolean z;
        su9 su9Var = this.D;
        long j = this.L;
        short s = this.e;
        int i = this.f;
        byte b = this.h0;
        if (b <= 0) {
            b = this.I.a;
        }
        ju9 ju9Var = this.j;
        mc9 mc9Var = this.k;
        Objects.requireNonNull(mc9Var);
        wt9 wt9Var = new wt9(mc9Var, (byte) 0);
        mc9 mc9Var2 = this.k;
        Objects.requireNonNull(mc9Var2);
        iu9 iu9Var = new iu9(su9Var, j, s, i, b, ju9Var, wt9Var, new wt9(mc9Var2, (byte) 1));
        this.w = iu9Var;
        synchronized (iu9Var) {
            if (iu9Var.D) {
                surface = iu9Var.q;
            } else {
                iu9Var.q();
                long nanoTime = System.nanoTime();
                try {
                    iu9Var.b();
                    iu9Var.a();
                    iu9Var.n.start();
                    iu9Var.D = true;
                    iu9Var.f.b("codecs prepared: video=" + iu9Var.n.getName() + ", audio=" + iu9Var.o.getName() + ", elapsedMs=" + ((System.nanoTime() - nanoTime) / 1000000));
                    surface = iu9Var.q;
                } catch (IOException | RuntimeException e) {
                    iu9Var.n();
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
        ju9 ju9Var2 = this.j;
        iu9 iu9Var2 = this.w;
        mc9 mc9Var3 = this.k;
        Objects.requireNonNull(mc9Var3);
        ou9 ou9Var = new ou9(size, surface3, surface4, z2, s2, i2, D, z3, ju9Var2, iu9Var2, new wt9(mc9Var3, (byte) 2));
        this.v = ou9Var;
        ou9Var.u0 = new ut9(this, (byte) 5);
        int x = x();
        this.D0 = x;
        ou9 ou9Var2 = this.v;
        ou9Var2.s0 = x;
        Handler handler = ou9Var2.u;
        if (ou9Var2.r0 && handler != null) {
            handler.post(new yi7(ou9Var2, x, (byte) 18));
        }
        ou9 ou9Var3 = this.v;
        if (!ou9Var3.r0) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            HandlerThread handlerThread = new HandlerThread("RoundVideoGlProcessor");
            ou9Var3.t = handlerThread;
            handlerThread.start();
            ou9Var3.q0 = System.nanoTime();
            ju9 ju9Var3 = ou9Var3.i;
            StringBuilder sb = new StringBuilder("GL processor start requested: input=");
            sb.append(ou9Var3.a);
            sb.append(", crop=");
            sb.append(ou9Var3.j);
            sb.append(", output=");
            sb.append((int) ou9Var3.g);
            sb.append("x");
            sb.append((int) ou9Var3.g);
            sb.append(", filter=");
            if (ou9Var3.j == ou9Var3.g) {
                str = "NEAREST";
            } else {
                str = "LINEAR";
            }
            sb.append(str);
            sb.append(", composition=");
            sb.append(ou9Var3.h);
            sb.append(", dualInput=");
            sb.append(ou9Var3.f);
            sb.append(", glPreview=");
            if (ou9Var3.e != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            ju9Var3.b(sb.toString());
            Handler handler2 = new Handler(ou9Var3.t.getLooper());
            ou9Var3.u = handler2;
            handler2.post(new hi9(ou9Var3, countDownLatch, (byte) 18));
            try {
                countDownLatch.await();
                if (ou9Var3.x0 != null) {
                    RuntimeException runtimeException = ou9Var3.x0;
                    ou9Var3.x0 = null;
                    ou9Var3.l();
                    throw runtimeException;
                }
            } catch (InterruptedException e2) {
                Thread.currentThread().interrupt();
                ou9Var3.l();
                zt3.f("GL initialization was interrupted", e2);
                return;
            }
        }
        this.t = ou9Var3.w;
        if (this.m0) {
            rv9 rv9Var2 = this.G;
            rv9 rv9Var3 = rv9.a;
            if (rv9Var2 == rv9Var3) {
                rv9Var = rv9.b;
            } else {
                rv9Var = rv9Var3;
            }
            if (rv9Var == rv9Var3) {
                cu9Var = this.i0;
            } else {
                cu9Var = this.j0;
            }
            if (cu9Var != null) {
                ou9 ou9Var4 = this.v;
                Size size2 = cu9Var.d;
                int i3 = cu9Var.e;
                boolean D2 = D(cu9Var.c);
                Handler handler3 = ou9Var4.u;
                if (ou9Var4.r0 && ou9Var4.f && handler3 != null) {
                    CountDownLatch countDownLatch2 = new CountDownLatch(1);
                    RuntimeException[] runtimeExceptionArr = new RuntimeException[1];
                    handler3.post(new mu9(ou9Var4, size2, i3, D2, runtimeExceptionArr, countDownLatch2, (byte) 0));
                    try {
                        countDownLatch2.await();
                        RuntimeException runtimeException2 = runtimeExceptionArr[0];
                        if (runtimeException2 != null) {
                            throw runtimeException2;
                        }
                    } catch (InterruptedException e3) {
                        Thread.currentThread().interrupt();
                        zt3.f("Secondary input update was interrupted", e3);
                        return;
                    }
                }
                ou9 ou9Var5 = this.v;
                if (ou9Var5.f && (surface2 = ou9Var5.y) != null) {
                    this.u = surface2;
                    return;
                } else {
                    xob.c("Secondary GL camera surface is unavailable");
                    return;
                }
            }
            xob.c("Secondary camera selection is unavailable");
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
                ou9 ou9Var = this.v;
                if (ou9Var != null) {
                    ou9Var.l();
                    this.v = null;
                }
                iu9 iu9Var = this.w;
                if (iu9Var != null) {
                    iu9Var.u();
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

    public final android.hardware.camera2.CaptureRequest.Builder v(android.hardware.camera2.CameraDevice r7, android.view.Surface r8, defpackage.cu9 r9, boolean r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fu9.v(android.hardware.camera2.CameraDevice, android.view.Surface, cu9, boolean, boolean):android.hardware.camera2.CaptureRequest$Builder");
    }

    public final void w(String str, Exception exc, int i) {
        String str2;
        this.l0 = true;
        this.k0 = false;
        this.m0 = false;
        StringBuilder l = a10.l("camera dual-active disabled: reason=", str);
        if (exc == null) {
            str2 = "";
        } else {
            str2 = ", error=" + exc;
        }
        l.append(str2);
        this.j.b(l.toString());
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
