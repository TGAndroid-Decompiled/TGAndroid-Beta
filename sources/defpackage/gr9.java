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
public final class gr9 {
    public CameraCaptureSession A;
    public long A0;
    public CaptureRequest.Builder B;
    public int B0;
    public CaptureRequest.Builder C;
    public long C0;
    public tr9 D;
    public long D0;
    public volatile ts9 E;
    public long E0;
    public ts9 F;
    public long F0;
    public ts9 G;
    public long G0;
    public us9 H;
    public long H0;
    public vs9 I;
    public long I0;
    public Range J;
    public long J0;
    public kp K;
    public long K0;
    public long L;
    public long L0;
    public volatile float M;
    public double M0;
    public long N0;
    public boolean O;
    public long O0;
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
    public double b1;
    public final xs5 c;
    public boolean c0;
    public long c1;
    public final ys9 d;
    public boolean d0;
    public long d1;
    public final short e;
    public boolean e0;
    public long e1;
    public final int f;
    public byte f0;
    public long f1;
    public final us9 g;
    public dr9 g0;
    public long g1;
    public final vs9 h;
    public dr9 h0;
    public long h1;
    public final boolean i;
    public boolean i0;
    public long i1;
    public final kr9 j;
    public boolean j0;
    public final rk1 j1;
    public final du8 k;
    public boolean k0;
    public final vq9 k1;
    public boolean l0;
    public final vq9 l1;
    public HandlerThread m;
    public boolean m0;
    public final zt5 m1;
    public Handler n;
    public boolean n0;
    public final zq9 n1;
    public String o;
    public CameraDevice o0;
    public final zq9 o1;
    public CameraCharacteristics p;
    public dr9 p0;
    public final ar9 p1;
    public volatile Size q;
    public ts9 q0;
    public final ar9 q1;
    public volatile int r;
    public final br9 r1;
    public Surface s;
    public Surface t;
    public volatile boolean t0;
    public Surface u;
    public fr9 u0;
    public pr9 v;
    public fr9 v0;
    public jr9 w;
    public int w0;
    public jr9 x;
    public HandlerThread x0;
    public CameraDevice y;
    public long y0;
    public CameraCaptureSession z;
    public long z0;
    public final Rect l = new Rect();
    public float N = 1.0f;
    public final ArrayList r0 = new ArrayList();
    public final ArrayList s0 = new ArrayList();
    public int s1 = 1;

    public gr9(Context context, xs5 xs5Var, ys9 ys9Var, int i, us9 us9Var, vs9 vs9Var, boolean z, kr9 kr9Var, du8 du8Var) {
        rk1 rk1Var = new rk1(this, (byte) 6);
        this.j1 = rk1Var;
        this.k1 = new vq9(this, (byte) 7);
        this.l1 = new vq9(this, (byte) 8);
        this.m1 = new zt5(this, (byte) 2);
        this.n1 = new zq9(this, (byte) 0);
        this.o1 = new zq9(this, (byte) 1);
        this.p1 = new ar9(this, (byte) 0);
        this.q1 = new ar9(this, (byte) 1);
        this.r1 = new br9(this);
        this.a = context.getApplicationContext();
        this.b = (CameraManager) context.getSystemService("camera");
        this.c = xs5Var;
        this.d = ys9Var;
        this.e = ys9Var.a;
        this.f = i;
        this.g = us9Var;
        this.h = vs9Var;
        this.i = z;
        this.j = kr9Var;
        this.k = du8Var;
        xs5Var.addOnLayoutChangeListener(rk1Var);
    }

    public static Range A(Range[] rangeArr, int i) {
        int i2;
        Range range = null;
        if (rangeArr == null) {
            return null;
        }
        if (i > 30) {
            i2 = i / 2;
        } else {
            i2 = 1;
        }
        Range range2 = null;
        for (Range range3 : rangeArr) {
            if (range3.contains((Range) Integer.valueOf(i))) {
                if (((Integer) range3.getUpper()).intValue() == i && ((Integer) range3.getLower()).intValue() >= i2 && (range == null || ((Integer) range3.getLower()).intValue() < ((Integer) range.getLower()).intValue())) {
                    range = range3;
                }
                if (range2 == null || ((Integer) range3.getLower()).intValue() > ((Integer) range2.getLower()).intValue() || (((Integer) range3.getLower()).equals(range2.getLower()) && ((Integer) range3.getUpper()).intValue() < ((Integer) range2.getUpper()).intValue())) {
                    range2 = range3;
                }
            }
        }
        if (range != null) {
            return range;
        }
        return range2;
    }

    public static boolean C(CameraCharacteristics cameraCharacteristics) {
        Integer num;
        if (cameraCharacteristics == null || (num = (Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_TIMESTAMP_SOURCE)) == null || num.intValue() != 1) {
            return false;
        }
        return true;
    }

    public static float R(CameraCharacteristics cameraCharacteristics) {
        Rect rect = (Rect) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        if (rect != null && rect.width() > 0 && rect.height() > 0) {
            return Math.max(rect.width(), rect.height()) / Math.min(rect.width(), rect.height());
        }
        return 1.3333334f;
    }

    public static float U(double d, long j, long j2) {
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

    public static kp h(Size[] sizeArr, float f, ys9 ys9Var, us9 us9Var) {
        short s;
        kp i;
        us9 us9Var2;
        kp i2;
        us9 us9Var3 = us9.c;
        if (us9Var == us9Var3) {
            s = ys9Var.a;
        } else {
            s = 720;
            ys9 ys9Var2 = ys9.P480;
            us9 us9Var4 = us9.a;
            if (ys9Var == ys9Var2) {
                if (us9Var == us9Var4) {
                    s = 960;
                }
            } else if (us9Var != us9Var4) {
                s = 540;
            }
        }
        kp i3 = i(sizeArr, f, s, us9Var);
        if (i3 != null) {
            return i3;
        }
        if (ys9Var == ys9.P360 && us9Var == (us9Var2 = us9.b) && (i2 = i(sizeArr, f, 480, us9Var2)) != null) {
            return i2;
        }
        short s2 = ys9Var.a;
        if (us9Var != us9Var3 && (i = i(sizeArr, f, s2, us9Var3)) != null) {
            return i;
        }
        short s3 = ys9Var.a;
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
                llb.g("Camera has no output at or below the bandwidth cap");
                return null;
            }
        }
        return new kp(size, us9Var3, Math.min(Math.min(size.getWidth(), size.getHeight()), 1088), (byte) 14);
    }

    public static kp i(Size[] sizeArr, float f, int i, us9 us9Var) {
        int i2;
        kp kpVar = null;
        float f2 = 0.0f;
        for (Size size : sizeArr) {
            int z = uv6.z(i, 15, 100, i);
            int min = Math.min(1920, i << 1);
            int min2 = Math.min(size.getWidth(), size.getHeight());
            int max = Math.max(size.getWidth(), size.getHeight());
            if (min2 >= i && min2 <= z && max <= min) {
                float min3 = (Math.min(1.0f, f / (Math.max(size.getWidth(), size.getHeight()) / Math.min(size.getWidth(), size.getHeight()))) * i) / Math.min(size.getWidth(), size.getHeight());
                if (kpVar == null || min3 > f2 || (i2 == 0 && c(size) < c((Size) kpVar.c))) {
                    kpVar = new kp(size, us9Var, i, (byte) 14);
                    f2 = min3;
                }
            }
        }
        return kpVar;
    }

    public static boolean o(int[] iArr, int i) {
        if (iArr != null) {
            for (int i2 : iArr) {
                if (i2 == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public static long x(long j) {
        if (j == 0) {
            return -1L;
        }
        return (SystemClock.elapsedRealtimeNanos() - j) / 1000000;
    }

    public final void B(CameraDevice cameraDevice, String str, IllegalStateException illegalStateException) {
        String str2;
        boolean z;
        int i = 1;
        if (cameraDevice == this.y) {
            k();
            this.y = null;
            l(cameraDevice, 1);
            if (illegalStateException == null) {
                illegalStateException = new IllegalStateException("Active camera ".concat(str));
            }
            L(illegalStateException);
            return;
        }
        if (cameraDevice == this.o0) {
            this.o0 = null;
        }
        if (!this.k0) {
            l(cameraDevice, 1);
            return;
        }
        kr9 kr9Var = this.j;
        StringBuilder l = b00.l("camera dual-active fallback: reason=standby device ", str);
        if (illegalStateException == null) {
            str2 = "";
        } else {
            str2 = ", error=" + illegalStateException;
        }
        l.append(str2);
        kr9Var.b(l.toString());
        boolean z2 = false;
        this.k0 = false;
        this.i0 = false;
        this.j0 = true;
        this.p0 = null;
        m();
        if (this.U && this.y != null && this.z == null && !this.V) {
            z = true;
        } else {
            z = false;
        }
        if (this.V && this.q0 != null) {
            z2 = true;
        }
        if (z) {
            i = 3;
        } else if (z2) {
            i = 4;
        }
        l(cameraDevice, i);
    }

    public final boolean D(String str, String str2) {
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

    public final boolean E() {
        CameraCharacteristics cameraCharacteristics;
        if (this.F == ts9.b && (cameraCharacteristics = this.p) != null && Boolean.TRUE.equals(cameraCharacteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE))) {
            return true;
        }
        return false;
    }

    public final void F(CameraDevice cameraDevice) {
        String str;
        this.r0.remove(cameraDevice);
        this.s0.remove(cameraDevice);
        if (cameraDevice == this.y) {
            this.y = null;
        }
        if (cameraDevice == this.o0) {
            this.o0 = null;
        }
        kr9 kr9Var = this.j;
        StringBuilder sb = new StringBuilder("camera device closed: id=");
        sb.append(cameraDevice.getId());
        sb.append(", owned=");
        sb.append(this.r0.size());
        sb.append(", closing=");
        sb.append(this.s0.size());
        sb.append(", afterClose=");
        int i = this.s1;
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
        sb.append(x(this.z0));
        kr9Var.b(sb.toString());
        if (this.s0.isEmpty()) {
            int i2 = this.s1;
            this.s1 = 1;
            if (this.U && !this.Y && i2 != 1) {
                int F = tn8.F(i2);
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
                        p();
                        return;
                    } else if (this.y != null && this.z == null) {
                        this.j.b("retrying capture session after standby camera closed");
                        q();
                        return;
                    } else {
                        return;
                    }
                }
                this.V = false;
                G();
            }
        }
    }

    public final void G() {
        if (this.U && this.u0 == null && this.y == null) {
            if (rr.b(this.a, "android.permission.CAMERA") != 0) {
                M(new SecurityException("Camera permission is not granted"));
            } else if (rr.b(this.a, "android.permission.RECORD_AUDIO") != 0) {
                M(new SecurityException("Audio recording permission is not granted"));
            } else {
                try {
                    this.A0 = SystemClock.elapsedRealtimeNanos();
                    Q(this.E);
                    long x = x(this.A0);
                    if (this.y == null && this.w == null) {
                        J();
                    }
                    SurfaceTexture surfaceTexture = this.c.getSurfaceTexture();
                    if (surfaceTexture != null) {
                        xs5 xs5Var = this.c;
                        int max = Math.max(1, Math.min(720, Math.min(xs5Var.getWidth(), xs5Var.getHeight())));
                        surfaceTexture.setDefaultBufferSize(max, max);
                        if (this.s == null) {
                            this.s = new Surface(surfaceTexture);
                        }
                        if (this.w == null) {
                            t();
                        } else {
                            pr9 pr9Var = this.v;
                            if (pr9Var != null) {
                                pr9Var.n(this.q, this.r, C(this.p));
                                Surface surface = null;
                                if (!this.k0 && this.n0) {
                                    this.n0 = false;
                                    pr9 pr9Var2 = this.v;
                                    Handler handler = pr9Var2.u;
                                    if (pr9Var2.r0 && handler != null) {
                                        handler.post(new bu6((Object) pr9Var2, false, (Object) null, (byte) 19));
                                    }
                                }
                                pr9 pr9Var3 = this.v;
                                Surface surface2 = pr9Var3.w;
                                if (surface2 != null) {
                                    this.t = surface2;
                                    if (this.k0 && (!pr9Var3.f || (surface = pr9Var3.y) == null)) {
                                        throw new IllegalStateException("Secondary GL camera surface is unavailable");
                                    }
                                    this.u = surface;
                                } else {
                                    throw new IllegalStateException("GL processor is not started");
                                }
                            }
                        }
                        I();
                        this.D0 = SystemClock.elapsedRealtimeNanos();
                        kr9 kr9Var = this.j;
                        kr9Var.b("camera open requested: id=" + this.o + ", recording=" + this.q + ", crop=" + this.r + ", selectionElapsedMs=" + x + ", dualActive=" + this.k0);
                        H(this.o, false);
                    }
                } catch (Exception e) {
                    M(e);
                }
            }
        }
    }

    public final void H(String str, boolean z) {
        zq9 zq9Var;
        if (z) {
            zq9Var = this.o1;
        } else {
            zq9Var = this.n1;
        }
        fr9 fr9Var = new fr9(this, zq9Var, z);
        if (z) {
            this.v0 = fr9Var;
        } else {
            this.u0 = fr9Var;
        }
        try {
            this.b.openCamera(str, fr9Var, this.n);
        } catch (CameraAccessException | RuntimeException e) {
            fr9Var.c();
            if (z) {
                if (this.v0 == fr9Var) {
                    this.v0 = null;
                }
            } else if (this.u0 == fr9Var) {
                this.u0 = null;
            }
            throw e;
        }
    }

    public final void I() {
        ts9 ts9Var;
        dr9 dr9Var;
        if (this.k0 && !this.j0 && this.v0 == null && this.o0 == null) {
            ts9 ts9Var2 = this.G;
            ts9 ts9Var3 = ts9.a;
            if (ts9Var2 == ts9Var3) {
                ts9Var = ts9.b;
            } else {
                ts9Var = ts9Var3;
            }
            if (ts9Var == ts9Var3) {
                dr9Var = this.g0;
            } else {
                dr9Var = this.h0;
            }
            if (dr9Var != null) {
                try {
                    String str = dr9Var.a;
                    this.p0 = dr9Var;
                    this.y0 = SystemClock.elapsedRealtimeNanos();
                    kr9 kr9Var = this.j;
                    kr9Var.b("warm camera open requested: id=" + str + ", facing=" + dr9Var.b);
                    H(str, true);
                } catch (Exception e) {
                    v("standby open request failed", e, 1);
                }
            }
        }
    }

    public final void J() {
        String str;
        if (this.j0) {
            return;
        }
        if (this.i0) {
            this.k0 = true;
            return;
        }
        int i = Build.VERSION.SDK_INT;
        kr9 kr9Var = this.j;
        if (i < 30) {
            this.j0 = true;
            kr9Var.b("camera dual-active capability: supported=false, reason=API<30");
            return;
        }
        dr9 g = g();
        vs9 vs9Var = g.g;
        String str2 = g.a;
        ts9 ts9Var = g.b;
        ts9 ts9Var2 = ts9.a;
        if (ts9Var == ts9Var2) {
            ts9Var2 = ts9.b;
        }
        try {
            try {
                Q(ts9Var2);
                dr9 g2 = g();
                vs9 vs9Var2 = g2.g;
                String str3 = g2.a;
                boolean D = D(str2, str3);
                this.i0 = D;
                if (D && vs9Var != vs9Var2) {
                    this.i0 = false;
                    kr9Var.b("camera dual-active capability rejected: incompatible frame rate, first=" + g.d + "/" + g.e + ", second=" + g2.d + "/" + g2.e + ", firstFps=" + ((int) vs9Var.a) + ", secondFps=" + ((int) vs9Var2.a));
                }
                boolean z = this.i0;
                if (!z) {
                    this.j0 = true;
                }
                this.k0 = z;
                StringBuilder sb = new StringBuilder("camera dual-active capability: supported=");
                sb.append(this.i0);
                sb.append(", pair=");
                sb.append(str2);
                sb.append("+");
                sb.append(str3);
                if (this.i0) {
                    str = "";
                } else {
                    str = ", reason=pair not advertised";
                }
                sb.append(str);
                kr9Var.b(sb.toString());
            } catch (Exception e) {
                this.j0 = true;
                kr9Var.b("camera dual-active capability unavailable: " + e);
            }
        } finally {
            b(g);
        }
    }

    public final void K() {
        this.t0 = true;
        this.U = false;
        this.c.setSurfaceTextureListener(null);
        this.c.removeOnLayoutChangeListener(this.j1);
        Handler handler = this.n;
        HandlerThread handlerThread = this.m;
        this.n = null;
        this.m = null;
        if (handler != null && handlerThread != null) {
            handler.post(new fp9(this, handlerThread, (byte) 6));
        }
    }

    public final void L(IllegalStateException illegalStateException) {
        boolean z;
        jr9 jr9Var = this.w;
        if (jr9Var != null) {
            synchronized (jr9Var) {
                z = jr9Var.E;
            }
            if (z) {
                this.j.a("camera lost while recording", illegalStateException);
                du8 du8Var = this.k;
                ((at9) du8Var.b).i.post(new qs9(du8Var, illegalStateException, (byte) 1));
                return;
            }
        }
        M(illegalStateException);
    }

    public final void M(Exception exc) {
        this.j.a("camera error", exc);
        du8 du8Var = this.k;
        ((at9) du8Var.b).i.post(new qs9(du8Var, exc, (byte) 0));
    }

    public final void N() {
        this.V0 = 0L;
        this.W0 = 0L;
        this.X0 = 0L;
        this.Y0 = 0L;
        this.Z0 = 0L;
        this.a1 = 0L;
        this.b1 = 0.0d;
        this.c1 = 0L;
        this.d1 = 0L;
        this.e1 = 0L;
        this.f1 = 0L;
        this.g1 = 0L;
        this.h1 = 0L;
        this.i1 = 0L;
    }

    public final void O() {
        this.G0 = 0L;
        this.H0 = 0L;
        this.I0 = 0L;
        this.J0 = 0L;
        this.K0 = 0L;
        this.L0 = 0L;
        this.M0 = 0.0d;
        this.N0 = 0L;
        this.O0 = 0L;
        this.P0 = 0L;
        this.Q0 = 0L;
        this.R0 = 0L;
        this.S0 = 0L;
        this.T0 = 0L;
        this.U0 = 0L;
    }

    public final er9 P(String str, CameraCharacteristics cameraCharacteristics, StreamConfigurationMap streamConfigurationMap, Size[] sizeArr, kp kpVar) {
        String str2;
        Range[] rangeArr = (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
        kr9 kr9Var = this.j;
        vs9 vs9Var = this.h;
        vs9 vs9Var2 = vs9.FPS_30;
        if (vs9Var != vs9Var2 && !this.e0) {
            byte b = vs9Var.a;
            Range A = A(rangeArr, b);
            if (A != null) {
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
                    kp h = h(sizeArr2, R(cameraCharacteristics), this.d, this.g);
                    kr9Var.b("fps selection: id=" + str + ", requested=" + ((int) b) + ", mode=REGULAR, range=" + A + ", compatibleSizes=" + Arrays.toString(sizeArr2));
                    return new er9(vs9.FPS_60, A, h, (byte) 0);
                } catch (RuntimeException unused) {
                    kr9Var.b("fps selection: id=" + str + ", regular " + ((int) b) + " fps rejected: no compatible output pair, compatibleSizes=" + Arrays.toString(sizeArr2));
                }
            } else {
                kr9Var.b("fps selection: id=" + str + ", regular " + ((int) b) + " fps rejected: advertisedRanges=" + Arrays.toString(rangeArr));
            }
            Range A2 = A(rangeArr, 30);
            kr9Var.b("fps selection: id=" + str + ", requested=" + ((int) b) + ", fallback=30, range=" + A2);
            return new er9(vs9Var2, A2, kpVar, (byte) 0);
        }
        Range A3 = A(rangeArr, 30);
        StringBuilder p = tn8.p("fps selection: id=", str, ", requested=");
        p.append((int) vs9Var.a);
        p.append(", mode=REGULAR, range=");
        p.append(A3);
        if (this.e0) {
            str2 = ", reason=session-wide fallback";
        } else {
            str2 = "";
        }
        p.append(str2);
        kr9Var.b(p.toString());
        return new er9(vs9Var2, A3, kpVar, (byte) 0);
    }

    public final void Q(defpackage.ts9 r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gr9.Q(ts9):void");
    }

    public final void S(boolean z) {
        Handler handler = this.n;
        if (this.U && handler != null) {
            handler.post(new x68((byte) 7, this, z));
        }
    }

    public final boolean T(float f) {
        this.M = Math.max(0.0f, Math.min(1.0f, f));
        Handler handler = this.n;
        if (this.U && handler != null) {
            handler.removeCallbacks(this.l1);
            handler.post(this.l1);
            return true;
        }
        return false;
    }

    public final void V(tr9 tr9Var, long j, ts9 ts9Var) {
        if (this.t0) {
            this.j.b("camera segment start ignored: controller released");
            return;
        }
        if (this.m == null) {
            HandlerThread handlerThread = new HandlerThread("RoundVideoCamera2");
            this.m = handlerThread;
            handlerThread.start();
            this.n = new Handler(this.m.getLooper());
        }
        this.D = tr9Var;
        this.L = j;
        this.E = ts9Var;
        this.U = true;
        this.Y = false;
        this.c0 = false;
        this.x = null;
        this.Z = true;
        this.C0 = SystemClock.elapsedRealtimeNanos();
        O();
        N();
        kr9 kr9Var = this.j;
        kr9Var.b("camera segment start: facing=" + ts9Var + ", timelineOffsetUs=" + j + ", textureAvailable=" + this.c.isAvailable());
        this.c.setSurfaceTextureListener(this.m1);
        Handler handler = this.n;
        if (this.U && handler != null && this.c.isAvailable()) {
            handler.post(new vq9(this, (byte) 1));
        }
    }

    public final boolean W() {
        Handler handler = this.n;
        if (!this.U || this.Y || handler == null) {
            return false;
        }
        this.Y = true;
        this.Z = false;
        this.j.b("camera segment stop requested");
        handler.post(new vq9(this, (byte) 0));
        return true;
    }

    public final boolean X(ts9 ts9Var) {
        int i;
        gr9 gr9Var;
        StreamConfigurationMap streamConfigurationMap;
        Size[] outputSizes;
        if (ts9Var == ts9.a) {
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
                    gr9Var = this;
                    try {
                    } catch (RuntimeException unused) {
                        continue;
                    }
                } catch (RuntimeException unused2) {
                }
                if (((vs9) gr9Var.P(str, cameraCharacteristics, streamConfigurationMap, outputSizes, h(outputSizes, R(cameraCharacteristics), this.d, this.g)).b) == vs9.FPS_60) {
                    return true;
                }
                i2++;
                this = gr9Var;
            }
            gr9Var = this;
            i2++;
            this = gr9Var;
        }
        return false;
    }

    public final void Y(ts9 ts9Var) {
        if (this.U && !this.V && ts9Var != this.F) {
            this.V = true;
            this.W = true;
            this.O = false;
            this.P = false;
            this.M = 0.0f;
            du8 du8Var = this.k;
            ((at9) du8Var.b).i.post(new fp9(du8Var, ts9Var, (byte) 9));
            this.F0 = SystemClock.elapsedRealtimeNanos();
            kr9 kr9Var = this.j;
            kr9Var.b("camera device switch started: from=" + this.F + ", to=" + ts9Var);
            if (!Z(ts9Var)) {
                if (this.k0) {
                    this.q0 = ts9Var;
                    this.j.b("camera switch path: waiting for DUAL_ACTIVE standby session");
                    return;
                }
                pr9 pr9Var = this.v;
                if (pr9Var != null) {
                    ts9 ts9Var2 = this.F;
                    Handler handler = pr9Var.u;
                    if (pr9Var.r0 && handler != null) {
                        handler.post(new at8(pr9Var, ts9Var2, ts9Var, handler, (byte) 12));
                    }
                }
                p();
            }
        }
    }

    public final boolean Z(ts9 ts9Var) {
        CameraDevice cameraDevice;
        CameraDevice cameraDevice2;
        CameraCaptureSession cameraCaptureSession;
        CameraCaptureSession cameraCaptureSession2;
        dr9 dr9Var;
        dr9 dr9Var2;
        gr9 gr9Var;
        Exception exc;
        CaptureRequest.Builder u;
        if (!this.k0 || !this.l0 || !this.m0 || (cameraDevice = this.y) == null || (cameraDevice2 = this.o0) == null || (cameraCaptureSession = this.z) == null || (cameraCaptureSession2 = this.A) == null || (dr9Var = this.p0) == null || dr9Var.b != ts9Var || this.v == null) {
            return false;
        }
        this.y = cameraDevice2;
        this.o0 = cameraDevice;
        this.z = cameraCaptureSession2;
        this.A = cameraCaptureSession;
        CaptureRequest.Builder builder = this.B;
        this.B = this.C;
        this.C = builder;
        Surface surface = this.t;
        this.t = this.u;
        this.u = surface;
        if (this.F == ts9.a) {
            dr9Var2 = this.g0;
        } else {
            dr9Var2 = this.h0;
        }
        this.p0 = dr9Var2;
        b(dr9Var);
        this.F = ts9Var;
        try {
            try {
                u = u(this.y, this.t, dr9Var, true, false);
            } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e) {
                e = e;
                gr9Var = this;
            }
        } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e2) {
            e = e2;
            gr9Var = this;
        }
        try {
            this.B = u;
            this.z.setRepeatingRequest(u.build(), this.r1, this.n);
            dr9 dr9Var3 = this.p0;
            if (dr9Var3 != null) {
                try {
                    CaptureRequest.Builder u2 = u(this.o0, this.u, dr9Var3, false, false);
                    this.C = u2;
                    this.A.setRepeatingRequest(u2.build(), this.r1, this.n);
                } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e3) {
                    exc = e3;
                    gr9Var = this;
                    gr9Var.y("role switch request failed", exc, false);
                    return true;
                }
            }
            boolean z = !this.n0;
            this.n0 = z;
            long j = this.F0;
            pr9 pr9Var = this.v;
            wq9 wq9Var = new wq9(this, ts9Var, j, (byte) 0);
            Handler handler = pr9Var.u;
            if (pr9Var.r0 && handler != null) {
                handler.post(new bu6(pr9Var, z, wq9Var, (byte) 19));
            }
            this.l0 = true;
            this.m0 = true;
            this.W = false;
            this.V = false;
            this.X = false;
            N();
            this.j.b("camera switch path: DUAL_ACTIVE, activeId=" + this.y.getId() + ", standbyId=" + this.o0.getId() + ", input=" + (this.n0 ? 1 : 0) + ", elapsedMs=" + x(this.F0));
            this.c.post(new vq9(this, (byte) 4));
            du8 du8Var = this.k;
            ((at9) du8Var.b).i.post(new bu6((Object) du8Var, (Object) new cr9(this.F, this.H, this.I, this.q, this.N, E()), true, (byte) 20));
            return true;
        } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e4) {
            e = e4;
            gr9Var = this;
            exc = e;
            gr9Var.y("role switch request failed", exc, false);
            return true;
        }
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gr9.a():void");
    }

    public final void a0() {
        if (this.Z) {
            this.c.setTransform(new Matrix());
            if (w() != this.B0) {
                vq9 vq9Var = new vq9(this, (byte) 3);
                Handler handler = this.n;
                if (handler != null) {
                    handler.post(vq9Var);
                }
            }
        }
    }

    public final void b(dr9 dr9Var) {
        this.o = dr9Var.a;
        this.G = dr9Var.b;
        this.p = dr9Var.c;
        this.q = dr9Var.d;
        this.r = dr9Var.e;
        this.H = dr9Var.f;
        this.I = dr9Var.g;
        this.J = dr9Var.h;
        this.K = dr9Var.i;
        this.N = dr9Var.j;
        this.c0 = false;
        N();
    }

    public final void f() {
        Handler handler = this.n;
        if (handler != null) {
            handler.removeCallbacks(this.k1);
        }
        this.x = null;
    }

    public final dr9 g() {
        return new dr9(this.o, this.G, this.p, this.q, this.r, this.H, this.I, this.J, this.K, this.N);
    }

    public final void j() {
        f();
        this.V = false;
        this.s1 = 1;
        this.u0 = null;
        this.v0 = null;
        this.Z = false;
        this.W = false;
        this.X = false;
        this.B = null;
        this.P = false;
        this.q0 = null;
        k();
        m();
        this.y = null;
        this.o0 = null;
        this.p0 = null;
        if (!this.r0.isEmpty()) {
            this.z0 = SystemClock.elapsedRealtimeNanos();
            this.j.b("closing camera devices: count=" + this.r0.size());
            ArrayList arrayList = new ArrayList(this.r0);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                l((CameraDevice) obj, 1);
            }
        }
        pr9 pr9Var = this.v;
        if (pr9Var != null) {
            pr9Var.l();
            this.v = null;
        }
        Surface surface = this.s;
        if (surface != null) {
            surface.release();
            this.s = null;
        }
        this.t = null;
        this.u = null;
        this.k0 = false;
        this.l0 = false;
        this.m0 = false;
        this.n0 = false;
    }

    public final void k() {
        CameraCaptureSession cameraCaptureSession = this.z;
        if (cameraCaptureSession != null) {
            cameraCaptureSession.close();
            this.z = null;
        }
        this.B = null;
    }

    public final void l(CameraDevice cameraDevice, int i) {
        ArrayList arrayList = this.s0;
        if (!arrayList.contains(cameraDevice)) {
            arrayList.add(cameraDevice);
        }
        if (i != 1) {
            this.s1 = i;
        }
        cameraDevice.close();
    }

    public final void m() {
        CameraCaptureSession cameraCaptureSession = this.A;
        if (cameraCaptureSession != null) {
            cameraCaptureSession.close();
            this.A = null;
        }
        this.C = null;
        this.m0 = false;
    }

    public final void n() {
        ts9 ts9Var = this.q0;
        if (ts9Var != null && this.k0 && this.l0 && this.m0) {
            this.q0 = null;
            if (!Z(ts9Var)) {
                this.V = false;
                Y(ts9Var);
            }
        }
    }

    public final void p() {
        String str;
        this.q0 = null;
        if (this.i0) {
            str = ", reason=standby session not ready";
        } else {
            str = ", reason=concurrent pair unavailable";
        }
        this.j.b("camera switch path: sequential".concat(str));
        k();
        CameraDevice cameraDevice = this.y;
        if (cameraDevice != null) {
            this.y = null;
            this.z0 = SystemClock.elapsedRealtimeNanos();
            l(cameraDevice, 2);
        } else if (this.u0 != null) {
        } else {
            this.V = false;
            G();
        }
    }

    public final void q() {
        CameraDevice cameraDevice = this.y;
        if (cameraDevice != null && this.s != null && this.t != null) {
            try {
                this.E0 = SystemClock.elapsedRealtimeNanos();
                kr9 kr9Var = this.j;
                kr9Var.b("capture session requested: recording=" + this.q + ", fpsRange=" + this.J);
                cameraDevice.createCaptureSession(Arrays.asList(this.t), this.q1, this.n);
            } catch (CameraAccessException | IllegalArgumentException e) {
                if (this.I == vs9.FPS_60) {
                    z("60 fps session creation rejected", e);
                } else {
                    M(e);
                }
            }
        }
    }

    public final void r() {
        CameraDevice cameraDevice = this.y;
        CameraDevice cameraDevice2 = this.o0;
        if (this.k0 && cameraDevice != null && cameraDevice2 != null && this.t != null && this.u != null && this.z == null && this.A == null) {
            this.l0 = false;
            this.m0 = false;
            try {
                this.E0 = SystemClock.elapsedRealtimeNanos();
                kr9 kr9Var = this.j;
                kr9Var.b("dual capture sessions requested: activeId=" + cameraDevice.getId() + ", standbyId=" + cameraDevice2.getId() + ", input=" + this.q + ", fpsRange=" + this.J);
                cameraDevice.createCaptureSession(Arrays.asList(this.t), this.q1, this.n);
                cameraDevice2.createCaptureSession(Arrays.asList(this.u), this.p1, this.n);
            } catch (CameraAccessException | IllegalArgumentException e) {
                y("session request failed", e, false);
            }
        }
    }

    public final void s() {
        Surface surface;
        ts9 ts9Var;
        dr9 dr9Var;
        Surface surface2;
        String str;
        boolean z;
        tr9 tr9Var = this.D;
        long j = this.L;
        short s = this.e;
        int i = this.f;
        byte b = this.f0;
        if (b <= 0) {
            b = this.I.a;
        }
        kr9 kr9Var = this.j;
        du8 du8Var = this.k;
        Objects.requireNonNull(du8Var);
        xq9 xq9Var = new xq9(du8Var, (byte) 0);
        du8 du8Var2 = this.k;
        Objects.requireNonNull(du8Var2);
        jr9 jr9Var = new jr9(tr9Var, j, s, i, b, kr9Var, xq9Var, new xq9(du8Var2, (byte) 1));
        this.w = jr9Var;
        synchronized (jr9Var) {
            if (jr9Var.D) {
                surface = jr9Var.q;
            } else {
                jr9Var.q();
                long nanoTime = System.nanoTime();
                try {
                    jr9Var.b();
                    jr9Var.a();
                    jr9Var.n.start();
                    jr9Var.D = true;
                    jr9Var.f.b("codecs prepared: video=" + jr9Var.n.getName() + ", audio=" + jr9Var.o.getName() + ", elapsedMs=" + ((System.nanoTime() - nanoTime) / 1000000));
                    surface = jr9Var.q;
                } catch (IOException | RuntimeException e) {
                    jr9Var.n();
                    throw e;
                }
            }
        }
        Surface surface3 = surface;
        Size size = this.q;
        Surface surface4 = this.s;
        boolean z2 = this.k0;
        short s2 = this.e;
        int i2 = this.r;
        boolean C = C(this.p);
        boolean z3 = this.i;
        kr9 kr9Var2 = this.j;
        jr9 jr9Var2 = this.w;
        du8 du8Var3 = this.k;
        Objects.requireNonNull(du8Var3);
        pr9 pr9Var = new pr9(size, surface3, surface4, z2, s2, i2, C, z3, kr9Var2, jr9Var2, new xq9(du8Var3, (byte) 2));
        this.v = pr9Var;
        pr9Var.u0 = new vq9(this, (byte) 5);
        int w = w();
        this.B0 = w;
        pr9 pr9Var2 = this.v;
        pr9Var2.s0 = w;
        Handler handler = pr9Var2.u;
        if (pr9Var2.r0 && handler != null) {
            handler.post(new yg7(pr9Var2, w, (byte) 15));
        }
        pr9 pr9Var3 = this.v;
        if (!pr9Var3.r0) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            HandlerThread handlerThread = new HandlerThread("RoundVideoGlProcessor");
            pr9Var3.t = handlerThread;
            handlerThread.start();
            pr9Var3.q0 = System.nanoTime();
            kr9 kr9Var3 = pr9Var3.i;
            StringBuilder sb = new StringBuilder("GL processor start requested: input=");
            sb.append(pr9Var3.a);
            sb.append(", crop=");
            sb.append(pr9Var3.j);
            sb.append(", output=");
            sb.append((int) pr9Var3.g);
            sb.append("x");
            sb.append((int) pr9Var3.g);
            sb.append(", filter=");
            if (pr9Var3.j == pr9Var3.g) {
                str = "NEAREST";
            } else {
                str = "LINEAR";
            }
            sb.append(str);
            sb.append(", composition=");
            sb.append(pr9Var3.h);
            sb.append(", dualInput=");
            sb.append(pr9Var3.f);
            sb.append(", glPreview=");
            if (pr9Var3.e != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            kr9Var3.b(sb.toString());
            Handler handler2 = new Handler(pr9Var3.t.getLooper());
            pr9Var3.u = handler2;
            handler2.post(new fp9(pr9Var3, countDownLatch, (byte) 7));
            try {
                countDownLatch.await();
                if (pr9Var3.x0 != null) {
                    RuntimeException runtimeException = pr9Var3.x0;
                    pr9Var3.x0 = null;
                    pr9Var3.l();
                    throw runtimeException;
                }
            } catch (InterruptedException e2) {
                Thread.currentThread().interrupt();
                pr9Var3.l();
                js3.f("GL initialization was interrupted", e2);
                return;
            }
        }
        this.t = pr9Var3.w;
        if (this.k0) {
            ts9 ts9Var2 = this.G;
            ts9 ts9Var3 = ts9.a;
            if (ts9Var2 == ts9Var3) {
                ts9Var = ts9.b;
            } else {
                ts9Var = ts9Var3;
            }
            if (ts9Var == ts9Var3) {
                dr9Var = this.g0;
            } else {
                dr9Var = this.h0;
            }
            if (dr9Var != null) {
                pr9 pr9Var4 = this.v;
                Size size2 = dr9Var.d;
                int i3 = dr9Var.e;
                boolean C2 = C(dr9Var.c);
                Handler handler3 = pr9Var4.u;
                if (pr9Var4.r0 && pr9Var4.f && handler3 != null) {
                    CountDownLatch countDownLatch2 = new CountDownLatch(1);
                    RuntimeException[] runtimeExceptionArr = new RuntimeException[1];
                    handler3.post(new nr9(pr9Var4, size2, i3, C2, runtimeExceptionArr, countDownLatch2, (byte) 0));
                    try {
                        countDownLatch2.await();
                        RuntimeException runtimeException2 = runtimeExceptionArr[0];
                        if (runtimeException2 != null) {
                            throw runtimeException2;
                        }
                    } catch (InterruptedException e3) {
                        Thread.currentThread().interrupt();
                        js3.f("Secondary input update was interrupted", e3);
                        return;
                    }
                }
                pr9 pr9Var5 = this.v;
                if (pr9Var5.f && (surface2 = pr9Var5.y) != null) {
                    this.u = surface2;
                    return;
                } else {
                    llb.g("Secondary GL camera surface is unavailable");
                    return;
                }
            }
            llb.g("Secondary camera selection is unavailable");
            return;
        }
        this.u = null;
    }

    public final void t() {
        try {
            s();
        } catch (IOException | RuntimeException e) {
            if (this.k0) {
                this.j.b("camera dual-active fallback: reason=GL pipeline initialization failed, error=" + e);
                pr9 pr9Var = this.v;
                if (pr9Var != null) {
                    pr9Var.l();
                    this.v = null;
                }
                jr9 jr9Var = this.w;
                if (jr9Var != null) {
                    jr9Var.u();
                    this.w = null;
                }
                this.t = null;
                this.u = null;
                this.k0 = false;
                this.i0 = false;
                this.j0 = true;
                s();
                return;
            }
            throw e;
        }
    }

    public final android.hardware.camera2.CaptureRequest.Builder u(android.hardware.camera2.CameraDevice r7, android.view.Surface r8, defpackage.dr9 r9, boolean r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gr9.u(android.hardware.camera2.CameraDevice, android.view.Surface, dr9, boolean, boolean):android.hardware.camera2.CaptureRequest$Builder");
    }

    public final void v(String str, Exception exc, int i) {
        String str2;
        this.j0 = true;
        this.i0 = false;
        this.k0 = false;
        StringBuilder l = b00.l("camera dual-active disabled: reason=", str);
        if (exc == null) {
            str2 = "";
        } else {
            str2 = ", error=" + exc;
        }
        l.append(str2);
        this.j.b(l.toString());
        m();
        CameraDevice cameraDevice = this.o0;
        this.o0 = null;
        this.p0 = null;
        this.v0 = null;
        if (cameraDevice != null && cameraDevice != this.y) {
            l(cameraDevice, i);
        } else if (i == 5) {
            a();
        }
    }

    public final int w() {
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

    public final void y(String str, Exception exc, boolean z) {
        String str2;
        if (this.k0) {
            kr9 kr9Var = this.j;
            StringBuilder sb = new StringBuilder("camera dual-active fallback: reason=");
            sb.append(str);
            sb.append(", keepActive=");
            sb.append(z);
            String str3 = "";
            if (exc == null) {
                str2 = "";
            } else {
                str2 = ", error=" + exc;
            }
            sb.append(str2);
            kr9Var.b(sb.toString());
            int i = 0;
            this.k0 = false;
            this.i0 = false;
            int i2 = 1;
            this.j0 = true;
            this.l0 = false;
            this.m0 = false;
            if (z && this.z != null) {
                m();
                CameraDevice cameraDevice = this.o0;
                this.o0 = null;
                this.p0 = null;
                if (this.V && this.q0 != null) {
                    i = 1;
                }
                if (cameraDevice != null) {
                    if (i != 0) {
                        i2 = 4;
                    }
                    l(cameraDevice, i2);
                    return;
                } else if (i != 0) {
                    p();
                    return;
                } else {
                    return;
                }
            }
            String concat = "DUAL_ACTIVE ".concat(str);
            this.j0 = true;
            this.i0 = false;
            this.k0 = false;
            this.q0 = null;
            k();
            m();
            this.y = null;
            this.o0 = null;
            this.p0 = null;
            this.u0 = null;
            this.v0 = null;
            kr9 kr9Var2 = this.j;
            StringBuilder p = tn8.p("camera recovery: reason=", concat, ", target=");
            p.append(this.E);
            p.append(", devices=");
            p.append(this.r0.size());
            p.append(", switchElapsedMs=");
            p.append(x(this.F0));
            if (exc != null) {
                str3 = ", error=" + exc;
            }
            p.append(str3);
            kr9Var2.b(p.toString());
            if (this.r0.isEmpty()) {
                this.V = false;
                if (this.U && !this.Y) {
                    G();
                    return;
                }
                return;
            }
            this.z0 = SystemClock.elapsedRealtimeNanos();
            ArrayList arrayList = new ArrayList(this.r0);
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                l((CameraDevice) obj, 2);
            }
        }
    }

    public final void z(String str, Exception exc) {
        Range[] rangeArr;
        String str2;
        boolean z;
        jr9 jr9Var = this.w;
        if (jr9Var != null) {
            synchronized (jr9Var) {
                z = jr9Var.E;
            }
            if (z) {
                M(new IllegalStateException("Unable to apply 30 fps fallback after recording started: ".concat(str), exc));
                return;
            }
        }
        if (this.c0) {
            if (exc == null) {
                exc = new IllegalStateException("30 fps fallback session failed");
            }
            M(exc);
            return;
        }
        this.c0 = true;
        this.e0 = true;
        k();
        kp kpVar = this.K;
        if (kpVar == null) {
            M(new IllegalStateException("Regular camera fallback is unavailable", exc));
            return;
        }
        this.I = vs9.FPS_30;
        CameraCharacteristics cameraCharacteristics = this.p;
        if (cameraCharacteristics == null) {
            rangeArr = null;
        } else {
            rangeArr = (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
        }
        this.J = A(rangeArr, 30);
        this.q = (Size) kpVar.c;
        this.r = kpVar.b;
        this.H = (us9) kpVar.d;
        this.g0 = null;
        this.h0 = null;
        v("frame-rate fallback changed stream configuration", exc, 1);
        pr9 pr9Var = this.v;
        if (pr9Var != null) {
            pr9Var.l();
            this.v = null;
        }
        jr9 jr9Var2 = this.w;
        if (jr9Var2 != null) {
            jr9Var2.u();
            this.w = null;
        }
        this.t = null;
        try {
            s();
            N();
            kr9 kr9Var = this.j;
            StringBuilder l = b00.l("60 fps fallback: reason=", str);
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
            kr9Var.b(l.toString());
            Handler handler = this.n;
            if (this.U && handler != null) {
                handler.post(new vq9(this, (byte) 2));
            }
        } catch (Exception e) {
            M(e);
        }
    }
}
