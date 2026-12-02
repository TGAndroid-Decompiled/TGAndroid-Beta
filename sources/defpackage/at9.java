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
public final class at9 {
    public CameraCaptureSession A;
    public long A0;
    public CaptureRequest.Builder B;
    public int B0;
    public CaptureRequest.Builder C;
    public long C0;
    public nt9 D;
    public long D0;
    public volatile mu9 E;
    public long E0;
    public mu9 F;
    public long F0;
    public mu9 G;
    public long G0;
    public nu9 H;
    public long H0;
    public ou9 I;
    public long I0;
    public Range J;
    public long J0;
    public wp K;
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
    public final pu5 c;
    public boolean c0;
    public long c1;
    public final ru9 d;
    public boolean d0;
    public long d1;
    public final short e;
    public boolean e0;
    public long e1;
    public final int f;
    public byte f0;
    public long f1;
    public final nu9 g;
    public xs9 g0;
    public long g1;
    public final ou9 h;
    public xs9 h0;
    public long h1;
    public final boolean i;
    public boolean i0;
    public long i1;
    public final et9 j;
    public boolean j0;
    public final ql1 j1;
    public final yc9 k;
    public boolean k0;
    public final ps9 k1;
    public boolean l0;
    public final ps9 l1;
    public HandlerThread m;
    public boolean m0;
    public final rv5 m1;
    public Handler n;
    public boolean n0;
    public final ts9 n1;
    public String o;
    public CameraDevice o0;
    public final ts9 o1;
    public CameraCharacteristics p;
    public xs9 p0;
    public final us9 p1;
    public volatile Size q;
    public mu9 q0;
    public final us9 q1;
    public volatile int r;
    public final vs9 r1;
    public Surface s;
    public Surface t;
    public volatile boolean t0;
    public Surface u;
    public zs9 u0;
    public jt9 v;
    public zs9 v0;
    public dt9 w;
    public int w0;
    public dt9 x;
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

    public at9(Context context, pu5 pu5Var, ru9 ru9Var, int i, nu9 nu9Var, ou9 ou9Var, boolean z, et9 et9Var, yc9 yc9Var) {
        ql1 ql1Var = new ql1(this, (byte) 7);
        this.j1 = ql1Var;
        this.k1 = new ps9(this, (byte) 7);
        this.l1 = new ps9(this, (byte) 8);
        this.m1 = new rv5(this, (byte) 2);
        this.n1 = new ts9(this, (byte) 0);
        this.o1 = new ts9(this, (byte) 1);
        this.p1 = new us9(this, (byte) 0);
        this.q1 = new us9(this, (byte) 1);
        this.r1 = new vs9(this);
        this.a = context.getApplicationContext();
        this.b = (CameraManager) context.getSystemService("camera");
        this.c = pu5Var;
        this.d = ru9Var;
        this.e = ru9Var.a;
        this.f = i;
        this.g = nu9Var;
        this.h = ou9Var;
        this.i = z;
        this.j = et9Var;
        this.k = yc9Var;
        pu5Var.addOnLayoutChangeListener(ql1Var);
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

    public static wp h(Size[] sizeArr, float f, ru9 ru9Var, nu9 nu9Var) {
        short s;
        wp i;
        nu9 nu9Var2;
        wp i2;
        nu9 nu9Var3 = nu9.c;
        if (nu9Var == nu9Var3) {
            s = ru9Var.a;
        } else {
            s = 720;
            ru9 ru9Var2 = ru9.P480;
            nu9 nu9Var4 = nu9.a;
            if (ru9Var == ru9Var2) {
                if (nu9Var == nu9Var4) {
                    s = 960;
                }
            } else if (nu9Var != nu9Var4) {
                s = 540;
            }
        }
        wp i3 = i(sizeArr, f, s, nu9Var);
        if (i3 != null) {
            return i3;
        }
        if (ru9Var == ru9.P360 && nu9Var == (nu9Var2 = nu9.b) && (i2 = i(sizeArr, f, 480, nu9Var2)) != null) {
            return i2;
        }
        short s2 = ru9Var.a;
        if (nu9Var != nu9Var3 && (i = i(sizeArr, f, s2, nu9Var3)) != null) {
            return i;
        }
        short s3 = ru9Var.a;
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
                knb.g("Camera has no output at or below the bandwidth cap");
                return null;
            }
        }
        return new wp(size, nu9Var3, Math.min(Math.min(size.getWidth(), size.getHeight()), 1088), (byte) 13);
    }

    public static wp i(Size[] sizeArr, float f, int i, nu9 nu9Var) {
        int i2;
        wp wpVar = null;
        float f2 = 0.0f;
        for (Size size : sizeArr) {
            int y = ny6.y(i, 15, 100, i);
            int min = Math.min(1920, i << 1);
            int min2 = Math.min(size.getWidth(), size.getHeight());
            int max = Math.max(size.getWidth(), size.getHeight());
            if (min2 >= i && min2 <= y && max <= min) {
                float min3 = (Math.min(1.0f, f / (Math.max(size.getWidth(), size.getHeight()) / Math.min(size.getWidth(), size.getHeight()))) * i) / Math.min(size.getWidth(), size.getHeight());
                if (wpVar == null || min3 > f2 || (i2 == 0 && c(size) < c((Size) wpVar.c))) {
                    wpVar = new wp(size, nu9Var, i, (byte) 13);
                    f2 = min3;
                }
            }
        }
        return wpVar;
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
        et9 et9Var = this.j;
        StringBuilder l = z00.l("camera dual-active fallback: reason=standby device ", str);
        if (illegalStateException == null) {
            str2 = "";
        } else {
            str2 = ", error=" + illegalStateException;
        }
        l.append(str2);
        et9Var.b(l.toString());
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
        if (this.F == mu9.b && (cameraCharacteristics = this.p) != null && Boolean.TRUE.equals(cameraCharacteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE))) {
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
        et9 et9Var = this.j;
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
        et9Var.b(sb.toString());
        if (this.s0.isEmpty()) {
            int i2 = this.s1;
            this.s1 = 1;
            if (this.U && !this.Y && i2 != 1) {
                int F = op8.F(i2);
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
            if (ds.b(this.a, "android.permission.CAMERA") != 0) {
                M(new SecurityException("Camera permission is not granted"));
            } else if (ds.b(this.a, "android.permission.RECORD_AUDIO") != 0) {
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
                        pu5 pu5Var = this.c;
                        int max = Math.max(1, Math.min(720, Math.min(pu5Var.getWidth(), pu5Var.getHeight())));
                        surfaceTexture.setDefaultBufferSize(max, max);
                        if (this.s == null) {
                            this.s = new Surface(surfaceTexture);
                        }
                        if (this.w == null) {
                            t();
                        } else {
                            jt9 jt9Var = this.v;
                            if (jt9Var != null) {
                                jt9Var.n(this.q, this.r, C(this.p));
                                Surface surface = null;
                                if (!this.k0 && this.n0) {
                                    this.n0 = false;
                                    jt9 jt9Var2 = this.v;
                                    Handler handler = jt9Var2.u;
                                    if (jt9Var2.r0 && handler != null) {
                                        handler.post(new sv6((Object) jt9Var2, false, (Object) null, (byte) 19));
                                    }
                                }
                                jt9 jt9Var3 = this.v;
                                Surface surface2 = jt9Var3.w;
                                if (surface2 != null) {
                                    this.t = surface2;
                                    if (this.k0 && (!jt9Var3.f || (surface = jt9Var3.y) == null)) {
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
                        et9 et9Var = this.j;
                        et9Var.b("camera open requested: id=" + this.o + ", recording=" + this.q + ", crop=" + this.r + ", selectionElapsedMs=" + x + ", dualActive=" + this.k0);
                        H(this.o, false);
                    }
                } catch (Exception e) {
                    M(e);
                }
            }
        }
    }

    public final void H(String str, boolean z) {
        ts9 ts9Var;
        if (z) {
            ts9Var = this.o1;
        } else {
            ts9Var = this.n1;
        }
        zs9 zs9Var = new zs9(this, ts9Var, z);
        if (z) {
            this.v0 = zs9Var;
        } else {
            this.u0 = zs9Var;
        }
        try {
            this.b.openCamera(str, zs9Var, this.n);
        } catch (CameraAccessException | RuntimeException e) {
            zs9Var.c();
            if (z) {
                if (this.v0 == zs9Var) {
                    this.v0 = null;
                }
            } else if (this.u0 == zs9Var) {
                this.u0 = null;
            }
            throw e;
        }
    }

    public final void I() {
        mu9 mu9Var;
        xs9 xs9Var;
        if (this.k0 && !this.j0 && this.v0 == null && this.o0 == null) {
            mu9 mu9Var2 = this.G;
            mu9 mu9Var3 = mu9.a;
            if (mu9Var2 == mu9Var3) {
                mu9Var = mu9.b;
            } else {
                mu9Var = mu9Var3;
            }
            if (mu9Var == mu9Var3) {
                xs9Var = this.g0;
            } else {
                xs9Var = this.h0;
            }
            if (xs9Var != null) {
                try {
                    String str = xs9Var.a;
                    this.p0 = xs9Var;
                    this.y0 = SystemClock.elapsedRealtimeNanos();
                    et9 et9Var = this.j;
                    et9Var.b("warm camera open requested: id=" + str + ", facing=" + xs9Var.b);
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
        et9 et9Var = this.j;
        if (i < 30) {
            this.j0 = true;
            et9Var.b("camera dual-active capability: supported=false, reason=API<30");
            return;
        }
        xs9 g = g();
        ou9 ou9Var = g.g;
        String str2 = g.a;
        mu9 mu9Var = g.b;
        mu9 mu9Var2 = mu9.a;
        if (mu9Var == mu9Var2) {
            mu9Var2 = mu9.b;
        }
        try {
            try {
                Q(mu9Var2);
                xs9 g2 = g();
                ou9 ou9Var2 = g2.g;
                String str3 = g2.a;
                boolean D = D(str2, str3);
                this.i0 = D;
                if (D && ou9Var != ou9Var2) {
                    this.i0 = false;
                    et9Var.b("camera dual-active capability rejected: incompatible frame rate, first=" + g.d + "/" + g.e + ", second=" + g2.d + "/" + g2.e + ", firstFps=" + ((int) ou9Var.a) + ", secondFps=" + ((int) ou9Var2.a));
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
                et9Var.b(sb.toString());
            } catch (Exception e) {
                this.j0 = true;
                et9Var.b("camera dual-active capability unavailable: " + e);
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
            handler.post(new ap9(this, handlerThread, (byte) 7));
        }
    }

    public final void L(IllegalStateException illegalStateException) {
        boolean z;
        dt9 dt9Var = this.w;
        if (dt9Var != null) {
            synchronized (dt9Var) {
                z = dt9Var.E;
            }
            if (z) {
                this.j.a("camera lost while recording", illegalStateException);
                yc9 yc9Var = this.k;
                ((tu9) yc9Var.b).i.post(new ju9(yc9Var, illegalStateException, (byte) 1));
                return;
            }
        }
        M(illegalStateException);
    }

    public final void M(Exception exc) {
        this.j.a("camera error", exc);
        yc9 yc9Var = this.k;
        ((tu9) yc9Var.b).i.post(new ju9(yc9Var, exc, (byte) 0));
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

    public final ys9 P(String str, CameraCharacteristics cameraCharacteristics, StreamConfigurationMap streamConfigurationMap, Size[] sizeArr, wp wpVar) {
        String str2;
        Range[] rangeArr = (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
        et9 et9Var = this.j;
        ou9 ou9Var = this.h;
        ou9 ou9Var2 = ou9.FPS_30;
        if (ou9Var != ou9Var2 && !this.e0) {
            byte b = ou9Var.a;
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
                    wp h = h(sizeArr2, R(cameraCharacteristics), this.d, this.g);
                    et9Var.b("fps selection: id=" + str + ", requested=" + ((int) b) + ", mode=REGULAR, range=" + A + ", compatibleSizes=" + Arrays.toString(sizeArr2));
                    return new ys9(ou9.FPS_60, A, h, (byte) 0);
                } catch (RuntimeException unused) {
                    et9Var.b("fps selection: id=" + str + ", regular " + ((int) b) + " fps rejected: no compatible output pair, compatibleSizes=" + Arrays.toString(sizeArr2));
                }
            } else {
                et9Var.b("fps selection: id=" + str + ", regular " + ((int) b) + " fps rejected: advertisedRanges=" + Arrays.toString(rangeArr));
            }
            Range A2 = A(rangeArr, 30);
            et9Var.b("fps selection: id=" + str + ", requested=" + ((int) b) + ", fallback=30, range=" + A2);
            return new ys9(ou9Var2, A2, wpVar, (byte) 0);
        }
        Range A3 = A(rangeArr, 30);
        StringBuilder p = op8.p("fps selection: id=", str, ", requested=");
        p.append((int) ou9Var.a);
        p.append(", mode=REGULAR, range=");
        p.append(A3);
        if (this.e0) {
            str2 = ", reason=session-wide fallback";
        } else {
            str2 = "";
        }
        p.append(str2);
        et9Var.b(p.toString());
        return new ys9(ou9Var2, A3, wpVar, (byte) 0);
    }

    public final void Q(defpackage.mu9 r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.at9.Q(mu9):void");
    }

    public final void S(boolean z) {
        Handler handler = this.n;
        if (this.U && handler != null) {
            handler.post(new r88((byte) 7, this, z));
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

    public final void V(nt9 nt9Var, long j, mu9 mu9Var) {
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
        this.D = nt9Var;
        this.L = j;
        this.E = mu9Var;
        this.U = true;
        this.Y = false;
        this.c0 = false;
        this.x = null;
        this.Z = true;
        this.C0 = SystemClock.elapsedRealtimeNanos();
        O();
        N();
        et9 et9Var = this.j;
        et9Var.b("camera segment start: facing=" + mu9Var + ", timelineOffsetUs=" + j + ", textureAvailable=" + this.c.isAvailable());
        this.c.setSurfaceTextureListener(this.m1);
        Handler handler = this.n;
        if (this.U && handler != null && this.c.isAvailable()) {
            handler.post(new ps9(this, (byte) 1));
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
        handler.post(new ps9(this, (byte) 0));
        return true;
    }

    public final boolean X(mu9 mu9Var) {
        int i;
        at9 at9Var;
        StreamConfigurationMap streamConfigurationMap;
        Size[] outputSizes;
        if (mu9Var == mu9.a) {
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
                    at9Var = this;
                    try {
                    } catch (RuntimeException unused) {
                        continue;
                    }
                } catch (RuntimeException unused2) {
                }
                if (((ou9) at9Var.P(str, cameraCharacteristics, streamConfigurationMap, outputSizes, h(outputSizes, R(cameraCharacteristics), this.d, this.g)).b) == ou9.FPS_60) {
                    return true;
                }
                i2++;
                this = at9Var;
            }
            at9Var = this;
            i2++;
            this = at9Var;
        }
        return false;
    }

    public final void Y(mu9 mu9Var) {
        if (this.U && !this.V && mu9Var != this.F) {
            this.V = true;
            this.W = true;
            this.O = false;
            this.P = false;
            this.M = 0.0f;
            yc9 yc9Var = this.k;
            ((tu9) yc9Var.b).i.post(new ap9(yc9Var, mu9Var, (byte) 10));
            this.F0 = SystemClock.elapsedRealtimeNanos();
            et9 et9Var = this.j;
            et9Var.b("camera device switch started: from=" + this.F + ", to=" + mu9Var);
            if (!Z(mu9Var)) {
                if (this.k0) {
                    this.q0 = mu9Var;
                    this.j.b("camera switch path: waiting for DUAL_ACTIVE standby session");
                    return;
                }
                jt9 jt9Var = this.v;
                if (jt9Var != null) {
                    mu9 mu9Var2 = this.F;
                    Handler handler = jt9Var.u;
                    if (jt9Var.r0 && handler != null) {
                        handler.post(new vu8(jt9Var, mu9Var2, mu9Var, handler, (byte) 12));
                    }
                }
                p();
            }
        }
    }

    public final boolean Z(mu9 mu9Var) {
        CameraDevice cameraDevice;
        CameraDevice cameraDevice2;
        CameraCaptureSession cameraCaptureSession;
        CameraCaptureSession cameraCaptureSession2;
        xs9 xs9Var;
        xs9 xs9Var2;
        at9 at9Var;
        Exception exc;
        CaptureRequest.Builder u;
        if (!this.k0 || !this.l0 || !this.m0 || (cameraDevice = this.y) == null || (cameraDevice2 = this.o0) == null || (cameraCaptureSession = this.z) == null || (cameraCaptureSession2 = this.A) == null || (xs9Var = this.p0) == null || xs9Var.b != mu9Var || this.v == null) {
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
        if (this.F == mu9.a) {
            xs9Var2 = this.g0;
        } else {
            xs9Var2 = this.h0;
        }
        this.p0 = xs9Var2;
        b(xs9Var);
        this.F = mu9Var;
        try {
            try {
                u = u(this.y, this.t, xs9Var, true, false);
            } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e) {
                e = e;
                at9Var = this;
            }
        } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e2) {
            e = e2;
            at9Var = this;
        }
        try {
            this.B = u;
            this.z.setRepeatingRequest(u.build(), this.r1, this.n);
            xs9 xs9Var3 = this.p0;
            if (xs9Var3 != null) {
                try {
                    CaptureRequest.Builder u2 = u(this.o0, this.u, xs9Var3, false, false);
                    this.C = u2;
                    this.A.setRepeatingRequest(u2.build(), this.r1, this.n);
                } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e3) {
                    exc = e3;
                    at9Var = this;
                    at9Var.y("role switch request failed", exc, false);
                    return true;
                }
            }
            boolean z = !this.n0;
            this.n0 = z;
            long j = this.F0;
            jt9 jt9Var = this.v;
            qs9 qs9Var = new qs9(this, mu9Var, j, (byte) 0);
            Handler handler = jt9Var.u;
            if (jt9Var.r0 && handler != null) {
                handler.post(new sv6(jt9Var, z, qs9Var, (byte) 19));
            }
            this.l0 = true;
            this.m0 = true;
            this.W = false;
            this.V = false;
            this.X = false;
            N();
            this.j.b("camera switch path: DUAL_ACTIVE, activeId=" + this.y.getId() + ", standbyId=" + this.o0.getId() + ", input=" + (this.n0 ? 1 : 0) + ", elapsedMs=" + x(this.F0));
            this.c.post(new ps9(this, (byte) 4));
            yc9 yc9Var = this.k;
            ((tu9) yc9Var.b).i.post(new sv6((Object) yc9Var, (Object) new ws9(this.F, this.H, this.I, this.q, this.N, E()), true, (byte) 20));
            return true;
        } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e4) {
            e = e4;
            at9Var = this;
            exc = e;
            at9Var.y("role switch request failed", exc, false);
            return true;
        }
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.at9.a():void");
    }

    public final void a0() {
        if (this.Z) {
            this.c.setTransform(new Matrix());
            if (w() != this.B0) {
                ps9 ps9Var = new ps9(this, (byte) 3);
                Handler handler = this.n;
                if (handler != null) {
                    handler.post(ps9Var);
                }
            }
        }
    }

    public final void b(xs9 xs9Var) {
        this.o = xs9Var.a;
        this.G = xs9Var.b;
        this.p = xs9Var.c;
        this.q = xs9Var.d;
        this.r = xs9Var.e;
        this.H = xs9Var.f;
        this.I = xs9Var.g;
        this.J = xs9Var.h;
        this.K = xs9Var.i;
        this.N = xs9Var.j;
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

    public final xs9 g() {
        return new xs9(this.o, this.G, this.p, this.q, this.r, this.H, this.I, this.J, this.K, this.N);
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
        jt9 jt9Var = this.v;
        if (jt9Var != null) {
            jt9Var.l();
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
        mu9 mu9Var = this.q0;
        if (mu9Var != null && this.k0 && this.l0 && this.m0) {
            this.q0 = null;
            if (!Z(mu9Var)) {
                this.V = false;
                Y(mu9Var);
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
                et9 et9Var = this.j;
                et9Var.b("capture session requested: recording=" + this.q + ", fpsRange=" + this.J);
                cameraDevice.createCaptureSession(Arrays.asList(this.t), this.q1, this.n);
            } catch (CameraAccessException | IllegalArgumentException e) {
                if (this.I == ou9.FPS_60) {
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
                et9 et9Var = this.j;
                et9Var.b("dual capture sessions requested: activeId=" + cameraDevice.getId() + ", standbyId=" + cameraDevice2.getId() + ", input=" + this.q + ", fpsRange=" + this.J);
                cameraDevice.createCaptureSession(Arrays.asList(this.t), this.q1, this.n);
                cameraDevice2.createCaptureSession(Arrays.asList(this.u), this.p1, this.n);
            } catch (CameraAccessException | IllegalArgumentException e) {
                y("session request failed", e, false);
            }
        }
    }

    public final void s() {
        Surface surface;
        mu9 mu9Var;
        xs9 xs9Var;
        Surface surface2;
        String str;
        boolean z;
        nt9 nt9Var = this.D;
        long j = this.L;
        short s = this.e;
        int i = this.f;
        byte b = this.f0;
        if (b <= 0) {
            b = this.I.a;
        }
        et9 et9Var = this.j;
        yc9 yc9Var = this.k;
        Objects.requireNonNull(yc9Var);
        rs9 rs9Var = new rs9(yc9Var, (byte) 0);
        yc9 yc9Var2 = this.k;
        Objects.requireNonNull(yc9Var2);
        dt9 dt9Var = new dt9(nt9Var, j, s, i, b, et9Var, rs9Var, new rs9(yc9Var2, (byte) 1));
        this.w = dt9Var;
        synchronized (dt9Var) {
            if (dt9Var.D) {
                surface = dt9Var.q;
            } else {
                dt9Var.q();
                long nanoTime = System.nanoTime();
                try {
                    dt9Var.b();
                    dt9Var.a();
                    dt9Var.n.start();
                    dt9Var.D = true;
                    dt9Var.f.b("codecs prepared: video=" + dt9Var.n.getName() + ", audio=" + dt9Var.o.getName() + ", elapsedMs=" + ((System.nanoTime() - nanoTime) / 1000000));
                    surface = dt9Var.q;
                } catch (IOException | RuntimeException e) {
                    dt9Var.n();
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
        et9 et9Var2 = this.j;
        dt9 dt9Var2 = this.w;
        yc9 yc9Var3 = this.k;
        Objects.requireNonNull(yc9Var3);
        jt9 jt9Var = new jt9(size, surface3, surface4, z2, s2, i2, C, z3, et9Var2, dt9Var2, new rs9(yc9Var3, (byte) 2));
        this.v = jt9Var;
        jt9Var.u0 = new ps9(this, (byte) 5);
        int w = w();
        this.B0 = w;
        jt9 jt9Var2 = this.v;
        jt9Var2.s0 = w;
        Handler handler = jt9Var2.u;
        if (jt9Var2.r0 && handler != null) {
            handler.post(new ni7(jt9Var2, w, (byte) 16));
        }
        jt9 jt9Var3 = this.v;
        if (!jt9Var3.r0) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            HandlerThread handlerThread = new HandlerThread("RoundVideoGlProcessor");
            jt9Var3.t = handlerThread;
            handlerThread.start();
            jt9Var3.q0 = System.nanoTime();
            et9 et9Var3 = jt9Var3.i;
            StringBuilder sb = new StringBuilder("GL processor start requested: input=");
            sb.append(jt9Var3.a);
            sb.append(", crop=");
            sb.append(jt9Var3.j);
            sb.append(", output=");
            sb.append((int) jt9Var3.g);
            sb.append("x");
            sb.append((int) jt9Var3.g);
            sb.append(", filter=");
            if (jt9Var3.j == jt9Var3.g) {
                str = "NEAREST";
            } else {
                str = "LINEAR";
            }
            sb.append(str);
            sb.append(", composition=");
            sb.append(jt9Var3.h);
            sb.append(", dualInput=");
            sb.append(jt9Var3.f);
            sb.append(", glPreview=");
            if (jt9Var3.e != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            et9Var3.b(sb.toString());
            Handler handler2 = new Handler(jt9Var3.t.getLooper());
            jt9Var3.u = handler2;
            handler2.post(new ap9(jt9Var3, countDownLatch, (byte) 8));
            try {
                countDownLatch.await();
                if (jt9Var3.x0 != null) {
                    RuntimeException runtimeException = jt9Var3.x0;
                    jt9Var3.x0 = null;
                    jt9Var3.l();
                    throw runtimeException;
                }
            } catch (InterruptedException e2) {
                Thread.currentThread().interrupt();
                jt9Var3.l();
                xt3.f("GL initialization was interrupted", e2);
                return;
            }
        }
        this.t = jt9Var3.w;
        if (this.k0) {
            mu9 mu9Var2 = this.G;
            mu9 mu9Var3 = mu9.a;
            if (mu9Var2 == mu9Var3) {
                mu9Var = mu9.b;
            } else {
                mu9Var = mu9Var3;
            }
            if (mu9Var == mu9Var3) {
                xs9Var = this.g0;
            } else {
                xs9Var = this.h0;
            }
            if (xs9Var != null) {
                jt9 jt9Var4 = this.v;
                Size size2 = xs9Var.d;
                int i3 = xs9Var.e;
                boolean C2 = C(xs9Var.c);
                Handler handler3 = jt9Var4.u;
                if (jt9Var4.r0 && jt9Var4.f && handler3 != null) {
                    CountDownLatch countDownLatch2 = new CountDownLatch(1);
                    RuntimeException[] runtimeExceptionArr = new RuntimeException[1];
                    handler3.post(new ht9(jt9Var4, size2, i3, C2, runtimeExceptionArr, countDownLatch2, (byte) 0));
                    try {
                        countDownLatch2.await();
                        RuntimeException runtimeException2 = runtimeExceptionArr[0];
                        if (runtimeException2 != null) {
                            throw runtimeException2;
                        }
                    } catch (InterruptedException e3) {
                        Thread.currentThread().interrupt();
                        xt3.f("Secondary input update was interrupted", e3);
                        return;
                    }
                }
                jt9 jt9Var5 = this.v;
                if (jt9Var5.f && (surface2 = jt9Var5.y) != null) {
                    this.u = surface2;
                    return;
                } else {
                    knb.g("Secondary GL camera surface is unavailable");
                    return;
                }
            }
            knb.g("Secondary camera selection is unavailable");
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
                jt9 jt9Var = this.v;
                if (jt9Var != null) {
                    jt9Var.l();
                    this.v = null;
                }
                dt9 dt9Var = this.w;
                if (dt9Var != null) {
                    dt9Var.u();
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

    public final android.hardware.camera2.CaptureRequest.Builder u(android.hardware.camera2.CameraDevice r7, android.view.Surface r8, defpackage.xs9 r9, boolean r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.at9.u(android.hardware.camera2.CameraDevice, android.view.Surface, xs9, boolean, boolean):android.hardware.camera2.CaptureRequest$Builder");
    }

    public final void v(String str, Exception exc, int i) {
        String str2;
        this.j0 = true;
        this.i0 = false;
        this.k0 = false;
        StringBuilder l = z00.l("camera dual-active disabled: reason=", str);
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
            et9 et9Var = this.j;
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
            et9Var.b(sb.toString());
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
            et9 et9Var2 = this.j;
            StringBuilder p = op8.p("camera recovery: reason=", concat, ", target=");
            p.append(this.E);
            p.append(", devices=");
            p.append(this.r0.size());
            p.append(", switchElapsedMs=");
            p.append(x(this.F0));
            if (exc != null) {
                str3 = ", error=" + exc;
            }
            p.append(str3);
            et9Var2.b(p.toString());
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
        dt9 dt9Var = this.w;
        if (dt9Var != null) {
            synchronized (dt9Var) {
                z = dt9Var.E;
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
        wp wpVar = this.K;
        if (wpVar == null) {
            M(new IllegalStateException("Regular camera fallback is unavailable", exc));
            return;
        }
        this.I = ou9.FPS_30;
        CameraCharacteristics cameraCharacteristics = this.p;
        if (cameraCharacteristics == null) {
            rangeArr = null;
        } else {
            rangeArr = (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
        }
        this.J = A(rangeArr, 30);
        this.q = (Size) wpVar.c;
        this.r = wpVar.b;
        this.H = (nu9) wpVar.d;
        this.g0 = null;
        this.h0 = null;
        v("frame-rate fallback changed stream configuration", exc, 1);
        jt9 jt9Var = this.v;
        if (jt9Var != null) {
            jt9Var.l();
            this.v = null;
        }
        dt9 dt9Var2 = this.w;
        if (dt9Var2 != null) {
            dt9Var2.u();
            this.w = null;
        }
        this.t = null;
        try {
            s();
            N();
            et9 et9Var = this.j;
            StringBuilder l = z00.l("60 fps fallback: reason=", str);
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
            et9Var.b(l.toString());
            Handler handler = this.n;
            if (this.U && handler != null) {
                handler.post(new ps9(this, (byte) 2));
            }
        } catch (Exception e) {
            M(e);
        }
    }
}
