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
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
public final class d5a {
    public CameraCaptureSession A;
    public HandlerThread A0;
    public final z4a A1;
    public CaptureRequest.Builder B;
    public long B0;
    public boolean B1;
    public CaptureRequest.Builder C;
    public long C0;
    public z5a D;
    public long D0;
    public volatile y6a E;
    public int E0;
    public y6a F;
    public long F0;
    public y6a G;
    public long G0;
    public z6a H;
    public long H0;
    public a7a I;
    public long I0;
    public Range J;
    public long J0;
    public lr K;
    public long K0;
    public long L;
    public long L0;
    public volatile float M;
    public long M0;
    public long N0;
    public boolean O;
    public long O0;
    public boolean P;
    public double P0;
    public boolean Q;
    public long Q0;
    public int R;
    public long R0;
    public int S;
    public long S0;
    public int T;
    public long T0;
    public int U;
    public long U0;
    public volatile boolean V;
    public long V0;
    public boolean W;
    public long W0;
    public boolean X;
    public long X0;
    public volatile boolean Y;
    public long Y0;
    public volatile boolean Z;
    public long Z0;
    public final Context a;
    public volatile boolean a0;
    public long a1;
    public final CameraManager b;
    public boolean b0;
    public long b1;
    public final p36 c;
    public boolean c0;
    public long c1;
    public final d7a d;
    public boolean d0;
    public long d1;
    public final short e;
    public volatile boolean e0;
    public double e1;
    public final int f;
    public boolean f0;
    public long f1;
    public final z6a g;
    public boolean g0;
    public long g1;
    public final a7a h;
    public boolean h0;
    public long h1;
    public final boolean i;
    public byte i0;
    public long i1;
    public final g5a j;
    public b5a j0;
    public long j1;
    public final zp8 k;
    public b5a k0;
    public long k1;
    public boolean l0;
    public long l1;
    public HandlerThread m;
    public boolean m0;
    public final vn1 m1;
    public Handler n;
    public boolean n0;
    public final r4a n1;
    public String o;
    public boolean o0;
    public final r4a o1;
    public CameraCharacteristics p;
    public boolean p0;
    public j5a p1;
    public volatile Size q;
    public boolean q0;
    public i5a q1;
    public volatile int r;
    public CameraDevice r0;
    public volatile int r1;
    public Surface s;
    public b5a s0;
    public volatile float[] s1;
    public Surface t;
    public y6a t0;
    public volatile boolean t1;
    public Surface u;
    public final r4a u1;
    public v5a v;
    public final t46 v1;
    public f5a w;
    public volatile boolean w0;
    public final x4a w1;
    public f5a x;
    public c5a x0;
    public final x4a x1;
    public CameraDevice y;
    public c5a y0;
    public final y4a y1;
    public CameraCaptureSession z;
    public int z0;
    public final y4a z1;
    public final Rect l = new Rect();
    public float N = 1.0f;
    public final ArrayList u0 = new ArrayList();
    public final ArrayList v0 = new ArrayList();
    public int C1 = 1;

    public d5a(Context context, p36 p36Var, d7a d7aVar, int i, z6a z6aVar, a7a a7aVar, boolean z, g5a g5aVar, zp8 zp8Var) {
        vn1 vn1Var = new vn1(this, (byte) 9);
        this.m1 = vn1Var;
        this.n1 = new r4a(this, (byte) 7);
        this.o1 = new r4a(this, (byte) 8);
        this.u1 = new r4a(this, (byte) 9);
        this.v1 = new t46(this, (byte) 2);
        this.w1 = new x4a(this, (byte) 0);
        this.x1 = new x4a(this, (byte) 1);
        this.y1 = new y4a(this, (byte) 0);
        this.z1 = new y4a(this, (byte) 1);
        this.A1 = new z4a(this);
        this.a = context.getApplicationContext();
        this.b = (CameraManager) context.getSystemService("camera");
        this.c = p36Var;
        this.d = d7aVar;
        this.e = d7aVar.a;
        this.f = i;
        this.g = z6aVar;
        this.h = a7aVar;
        this.i = z;
        this.j = g5aVar;
        this.k = zp8Var;
        p36Var.addOnLayoutChangeListener(vn1Var);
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
                if (((Integer) range4.getUpper()).intValue() == i && ((Integer) range4.getLower()).intValue() >= i2 && ((Integer) range4.getLower()).intValue() < i && (range3 == null || ((Integer) range4.getLower()).intValue() < ((Integer) range3.getLower()).intValue())) {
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
        return Boolean.TRUE.equals(cameraCharacteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE));
    }

    public static boolean E(CameraCharacteristics cameraCharacteristics) {
        Integer num;
        if (cameraCharacteristics == null || (num = (Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_TIMESTAMP_SOURCE)) == null || num.intValue() != 1) {
            return false;
        }
        return true;
    }

    public static float U(CameraCharacteristics cameraCharacteristics) {
        Rect rect = (Rect) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        if (rect != null && rect.width() > 0 && rect.height() > 0) {
            return Math.max(rect.width(), rect.height()) / Math.min(rect.width(), rect.height());
        }
        return 1.3333334f;
    }

    public static float W(double d, long j, long j2) {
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

    public static lr h(Size[] sizeArr, float f, d7a d7aVar, z6a z6aVar) {
        short s;
        lr i;
        z6a z6aVar2;
        lr i2;
        z6a z6aVar3 = z6a.c;
        if (z6aVar == z6aVar3) {
            s = d7aVar.a;
        } else {
            s = 720;
            d7a d7aVar2 = d7a.P480;
            z6a z6aVar4 = z6a.a;
            if (d7aVar == d7aVar2) {
                if (z6aVar == z6aVar4) {
                    s = 960;
                }
            } else if (z6aVar != z6aVar4) {
                s = 540;
            }
        }
        lr i3 = i(sizeArr, f, s, z6aVar);
        if (i3 != null) {
            return i3;
        }
        if (d7aVar == d7a.P360 && z6aVar == (z6aVar2 = z6a.b) && (i2 = i(sizeArr, f, 480, z6aVar2)) != null) {
            return i2;
        }
        short s2 = d7aVar.a;
        if (z6aVar != z6aVar3 && (i = i(sizeArr, f, s2, z6aVar3)) != null) {
            return i;
        }
        short s3 = d7aVar.a;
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
                w5c.h("Camera has no output at or below the bandwidth cap");
                return null;
            }
        }
        return new lr(size, z6aVar3, Math.min(Math.min(size.getWidth(), size.getHeight()), 1088), (byte) 14);
    }

    public static lr i(Size[] sizeArr, float f, int i, z6a z6aVar) {
        int i2;
        lr lrVar = null;
        float f2 = 0.0f;
        for (Size size : sizeArr) {
            int z = yz6.z(i, 15, 100, i);
            int min = Math.min(1920, i << 1);
            int min2 = Math.min(size.getWidth(), size.getHeight());
            int max = Math.max(size.getWidth(), size.getHeight());
            if (min2 >= i && min2 <= z && max <= min) {
                float min3 = (Math.min(1.0f, f / (Math.max(size.getWidth(), size.getHeight()) / Math.min(size.getWidth(), size.getHeight()))) * i) / Math.min(size.getWidth(), size.getHeight());
                if (lrVar == null || min3 > f2 || (i2 == 0 && c(size) < c((Size) lrVar.c))) {
                    lrVar = new lr(size, z6aVar, i, (byte) 14);
                    f2 = min3;
                }
            }
        }
        return lrVar;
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
        f5a f5aVar = this.w;
        if (f5aVar != null) {
            synchronized (f5aVar) {
                z = f5aVar.F;
            }
            if (z) {
                P(new IllegalStateException("Unable to apply 30 fps fallback after recording started: ".concat(str), exc));
                return;
            }
        }
        if (this.d0) {
            if (exc == null) {
                exc = new IllegalStateException("30 fps fallback session failed");
            }
            P(exc);
            return;
        }
        this.d0 = true;
        this.h0 = true;
        k();
        lr lrVar = this.K;
        if (lrVar == null) {
            P(new IllegalStateException("Regular camera fallback is unavailable", exc));
            return;
        }
        this.I = a7a.FPS_30;
        CameraCharacteristics cameraCharacteristics = this.p;
        if (cameraCharacteristics == null) {
            rangeArr = null;
        } else {
            rangeArr = (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
        }
        this.J = B(rangeArr, 30);
        this.q = (Size) lrVar.c;
        this.r = lrVar.b;
        this.H = (z6a) lrVar.d;
        this.j0 = null;
        this.k0 = null;
        w("frame-rate fallback changed stream configuration", exc, 1);
        v5a v5aVar = this.v;
        if (v5aVar != null) {
            v5aVar.C();
            this.v = null;
        }
        f5a f5aVar2 = this.w;
        if (f5aVar2 != null) {
            f5aVar2.w();
            this.w = null;
        }
        this.t = null;
        try {
            t();
            Q();
            g5a g5aVar = this.j;
            StringBuilder l = y50.l("60 fps fallback: reason=", str);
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
            g5aVar.b(l.toString());
            Handler handler = this.n;
            if (this.V && handler != null) {
                handler.post(new r4a(this, (byte) 2));
            }
        } catch (Exception e) {
            P(e);
        }
    }

    public final void C(CameraDevice cameraDevice, String str, IllegalStateException illegalStateException) {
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
            O(illegalStateException);
            return;
        }
        if (cameraDevice == this.r0) {
            this.r0 = null;
        }
        if (!this.n0) {
            l(cameraDevice, 1);
            return;
        }
        g5a g5aVar = this.j;
        StringBuilder l = y50.l("camera dual-active fallback: reason=standby device ", str);
        if (illegalStateException == null) {
            str2 = "";
        } else {
            str2 = ", error=" + illegalStateException;
        }
        l.append(str2);
        g5aVar.b(l.toString());
        boolean z2 = false;
        this.n0 = false;
        this.l0 = false;
        this.m0 = true;
        this.s0 = null;
        n();
        if (this.V && this.y != null && this.z == null && !this.W) {
            z = true;
        } else {
            z = false;
        }
        if (this.W && this.t0 != null) {
            z2 = true;
        }
        if (z) {
            i = 3;
        } else if (z2) {
            i = 4;
        }
        l(cameraDevice, i);
    }

    public final boolean F(String str, String str2) {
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

    public final boolean G() {
        CameraCharacteristics cameraCharacteristics;
        if (this.F == y6a.b && (cameraCharacteristics = this.p) != null && D(cameraCharacteristics)) {
            return true;
        }
        return false;
    }

    public final void H(CameraDevice cameraDevice) {
        String str;
        this.u0.remove(cameraDevice);
        this.v0.remove(cameraDevice);
        if (cameraDevice == this.y) {
            this.y = null;
        }
        if (cameraDevice == this.r0) {
            this.r0 = null;
        }
        g5a g5aVar = this.j;
        StringBuilder sb = new StringBuilder("camera device closed: id=");
        sb.append(cameraDevice.getId());
        sb.append(", owned=");
        sb.append(this.u0.size());
        sb.append(", closing=");
        sb.append(this.v0.size());
        sb.append(", afterClose=");
        int i = this.C1;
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
        sb.append(y(this.C0));
        g5aVar.b(sb.toString());
        if (this.v0.isEmpty()) {
            int i2 = this.C1;
            this.C1 = 1;
            if (this.V && !this.Z && i2 != 1) {
                int F = j19.F(i2);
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
                this.W = false;
                I();
            }
        }
    }

    public final void I() {
        if (this.V && this.x0 == null && this.y == null) {
            if (ue.b(this.a, "android.permission.CAMERA") != 0) {
                P(new SecurityException("Camera permission is not granted"));
            } else if (ue.b(this.a, "android.permission.RECORD_AUDIO") != 0) {
                P(new SecurityException("Audio recording permission is not granted"));
            } else {
                try {
                    this.D0 = SystemClock.elapsedRealtimeNanos();
                    T(this.E);
                    long y = y(this.D0);
                    if (this.y == null && this.w == null) {
                        L();
                    }
                    SurfaceTexture surfaceTexture = this.c.getSurfaceTexture();
                    if (surfaceTexture != null) {
                        p36 p36Var = this.c;
                        int max = Math.max(1, Math.min(1080, Math.min(p36Var.getWidth(), p36Var.getHeight())));
                        surfaceTexture.setDefaultBufferSize(max, max);
                        if (this.s == null) {
                            this.s = new Surface(surfaceTexture);
                        }
                        if (this.w == null) {
                            u();
                        } else {
                            v5a v5aVar = this.v;
                            if (v5aVar != null) {
                                v5aVar.J(this.q, this.r, E(this.p));
                                Surface surface = null;
                                if (!this.n0 && this.q0) {
                                    this.q0 = false;
                                    v5a v5aVar2 = this.v;
                                    Handler handler = v5aVar2.E;
                                    if (v5aVar2.W0 && handler != null) {
                                        handler.post(new f57((Object) v5aVar2, false, (Object) null, (byte) 21));
                                    }
                                }
                                v5a v5aVar3 = this.v;
                                Surface surface2 = v5aVar3.G;
                                if (surface2 != null) {
                                    this.t = surface2;
                                    if (this.n0 && (!v5aVar3.p || (surface = v5aVar3.I) == null)) {
                                        throw new IllegalStateException("Secondary GL camera surface is unavailable");
                                    }
                                    this.u = surface;
                                } else {
                                    throw new IllegalStateException("GL processor is not started");
                                }
                            }
                        }
                        K();
                        this.G0 = SystemClock.elapsedRealtimeNanos();
                        g5a g5aVar = this.j;
                        g5aVar.b("camera open requested: id=" + this.o + ", recording=" + this.q + ", crop=" + this.r + ", selectionElapsedMs=" + y + ", dualActive=" + this.n0);
                        J(this.o, false);
                    }
                } catch (Exception e) {
                    P(e);
                }
            }
        }
    }

    public final void J(String str, boolean z) {
        x4a x4aVar;
        if (z) {
            x4aVar = this.x1;
        } else {
            x4aVar = this.w1;
        }
        c5a c5aVar = new c5a(this, x4aVar, z);
        if (z) {
            this.y0 = c5aVar;
        } else {
            this.x0 = c5aVar;
        }
        try {
            this.b.openCamera(str, c5aVar, this.n);
        } catch (CameraAccessException | RuntimeException e) {
            c5aVar.c();
            if (z) {
                if (this.y0 == c5aVar) {
                    this.y0 = null;
                }
            } else if (this.x0 == c5aVar) {
                this.x0 = null;
            }
            throw e;
        }
    }

    public final void K() {
        y6a y6aVar;
        b5a b5aVar;
        if (this.n0 && !this.m0 && this.y0 == null && this.r0 == null) {
            y6a y6aVar2 = this.G;
            y6a y6aVar3 = y6a.a;
            if (y6aVar2 == y6aVar3) {
                y6aVar = y6a.b;
            } else {
                y6aVar = y6aVar3;
            }
            if (y6aVar == y6aVar3) {
                b5aVar = this.j0;
            } else {
                b5aVar = this.k0;
            }
            if (b5aVar != null) {
                try {
                    String str = b5aVar.a;
                    this.s0 = b5aVar;
                    this.B0 = SystemClock.elapsedRealtimeNanos();
                    g5a g5aVar = this.j;
                    g5aVar.b("warm camera open requested: id=" + str + ", facing=" + b5aVar.b);
                    J(str, true);
                } catch (Exception e) {
                    w("standby open request failed", e, 1);
                }
            }
        }
    }

    public final void L() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d5a.L():void");
    }

    public final void M() {
        this.w0 = true;
        this.V = false;
        this.c.setSurfaceTextureListener(null);
        this.c.removeOnLayoutChangeListener(this.m1);
        Handler handler = this.n;
        HandlerThread handlerThread = this.m;
        this.n = null;
        this.m = null;
        if (handler != null && handlerThread != null) {
            handler.post(new hw9(this, handlerThread, (byte) 12));
        }
    }

    public final ArrayList N() {
        f();
        Handler handler = this.n;
        if (handler != null) {
            handler.removeCallbacks(this.o1);
        }
        this.W = false;
        this.C1 = 1;
        this.x0 = null;
        this.y0 = null;
        this.a0 = false;
        this.X = false;
        this.Y = false;
        this.B = null;
        this.Q = false;
        this.t0 = null;
        k();
        n();
        this.y = null;
        this.r0 = null;
        this.s0 = null;
        ArrayList arrayList = new ArrayList(this.u0);
        v5a v5aVar = this.v;
        if (v5aVar != null) {
            v5aVar.C();
            this.v = null;
        }
        Surface surface = this.s;
        if (surface != null) {
            surface.release();
            this.s = null;
        }
        this.t = null;
        this.u = null;
        this.n0 = false;
        this.o0 = false;
        this.p0 = false;
        this.q0 = false;
        return arrayList;
    }

    public final void O(IllegalStateException illegalStateException) {
        boolean z;
        f5a f5aVar = this.w;
        if (f5aVar != null) {
            synchronized (f5aVar) {
                z = f5aVar.F;
            }
            if (z) {
                this.j.a("camera lost while recording", illegalStateException);
                zp8 zp8Var = this.k;
                ((f7a) zp8Var.b).i.post(new u6a(zp8Var, illegalStateException, (byte) 1));
                return;
            }
        }
        P(illegalStateException);
    }

    public final void P(Exception exc) {
        this.j.a("camera error", exc);
        zp8 zp8Var = this.k;
        ((f7a) zp8Var.b).i.post(new u6a(zp8Var, exc, (byte) 0));
    }

    public final void Q() {
        this.Y0 = 0L;
        this.Z0 = 0L;
        this.a1 = 0L;
        this.b1 = 0L;
        this.c1 = 0L;
        this.d1 = 0L;
        this.e1 = 0.0d;
        this.f1 = 0L;
        this.g1 = 0L;
        this.h1 = 0L;
        this.i1 = 0L;
        this.j1 = 0L;
        this.k1 = 0L;
        this.l1 = 0L;
    }

    public final void R() {
        this.B1 = false;
        this.J0 = 0L;
        this.K0 = 0L;
        this.L0 = 0L;
        this.M0 = 0L;
        this.N0 = 0L;
        this.O0 = 0L;
        this.P0 = 0.0d;
        this.Q0 = 0L;
        this.R0 = 0L;
        this.S0 = 0L;
        this.T0 = 0L;
        this.U0 = 0L;
        this.V0 = 0L;
        this.W0 = 0L;
        this.X0 = 0L;
    }

    public final xh8 S(String str, CameraCharacteristics cameraCharacteristics, StreamConfigurationMap streamConfigurationMap, Size[] sizeArr, lr lrVar) {
        String str2;
        Range[] rangeArr = (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
        g5a g5aVar = this.j;
        a7a a7aVar = this.h;
        a7a a7aVar2 = a7a.FPS_30;
        if (a7aVar != a7aVar2 && !this.h0) {
            byte b = a7aVar.a;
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
                    lr h = h(sizeArr2, U(cameraCharacteristics), this.d, this.g);
                    g5aVar.b("fps selection: id=" + str + ", requested=" + ((int) b) + ", mode=REGULAR, range=" + B + ", compatibleSizes=" + Arrays.toString(sizeArr2));
                    return new xh8(a7a.FPS_60, B, h, false, (byte) 7);
                } catch (RuntimeException unused) {
                    g5aVar.b("fps selection: id=" + str + ", regular " + ((int) b) + " fps rejected: no compatible output pair, compatibleSizes=" + Arrays.toString(sizeArr2));
                }
            } else {
                g5aVar.b("fps selection: id=" + str + ", regular " + ((int) b) + " fps rejected: advertisedRanges=" + Arrays.toString(rangeArr));
            }
            Range B2 = B(rangeArr, 30);
            g5aVar.b("fps selection: id=" + str + ", requested=" + ((int) b) + ", fallback=30, range=" + B2);
            return new xh8(a7aVar2, B2, lrVar, false, (byte) 7);
        }
        Range B3 = B(rangeArr, 30);
        StringBuilder p = j19.p("fps selection: id=", str, ", requested=");
        p.append((int) a7aVar.a);
        p.append(", mode=REGULAR, range=");
        p.append(B3);
        if (this.h0) {
            str2 = ", reason=session-wide fallback";
        } else {
            str2 = "";
        }
        p.append(str2);
        g5aVar.b(p.toString());
        return new xh8(a7aVar2, B3, lrVar, false, (byte) 7);
    }

    public final void T(defpackage.y6a r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d5a.T(y6a):void");
    }

    public final boolean V(float f) {
        this.M = Math.max(0.0f, Math.min(1.0f, f));
        Handler handler = this.n;
        if (this.V && handler != null) {
            handler.removeCallbacks(this.u1);
            handler.post(this.u1);
            return true;
        }
        return false;
    }

    public final void X() {
        f5a f5aVar;
        boolean z;
        if (this.V && this.z != null && (f5aVar = this.w) != null) {
            synchronized (f5aVar) {
                z = f5aVar.F;
            }
            if (!z) {
                try {
                    f5a f5aVar2 = this.w;
                    this.x = f5aVar2;
                    Handler handler = this.n;
                    if (handler != null) {
                        handler.removeCallbacks(this.n1);
                        handler.postDelayed(this.n1, 3000L);
                    }
                    f5aVar2.v(new w4a(this, f5aVar2, (byte) 0), new w4a(this, f5aVar2, (byte) 1));
                    g5a g5aVar = this.j;
                    g5aVar.b("first camera frame received; audio startup requested: segmentElapsedMs=" + y(this.F0));
                } catch (RuntimeException e) {
                    f();
                    P(e);
                }
            }
        }
    }

    public final void Y(z5a z5aVar, long j, y6a y6aVar) {
        if (this.w0) {
            this.j.b("camera segment start ignored: controller released");
            return;
        }
        if (this.m == null) {
            HandlerThread handlerThread = new HandlerThread("RoundVideoCamera2");
            this.m = handlerThread;
            handlerThread.start();
            this.n = new Handler(this.m.getLooper());
        }
        this.D = z5aVar;
        this.L = j;
        this.E = y6aVar;
        this.V = true;
        this.Z = false;
        this.d0 = false;
        this.e0 = false;
        this.f0 = false;
        this.x = null;
        this.a0 = true;
        this.F0 = SystemClock.elapsedRealtimeNanos();
        R();
        Q();
        g5a g5aVar = this.j;
        g5aVar.b("camera segment start: facing=" + y6aVar + ", timelineOffsetUs=" + j + ", textureAvailable=" + this.c.isAvailable());
        this.c.setSurfaceTextureListener(this.v1);
        Handler handler = this.n;
        if (this.V && handler != null && this.c.isAvailable()) {
            handler.post(new r4a(this, (byte) 1));
        }
    }

    public final boolean Z() {
        Handler handler = this.n;
        if (!this.V || this.Z || handler == null) {
            return false;
        }
        this.Z = true;
        this.a0 = false;
        this.j.b("camera segment stop requested");
        handler.post(new r4a(this, (byte) 0));
        return true;
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d5a.a():void");
    }

    public final boolean a0(y6a y6aVar) {
        int i;
        d5a d5aVar;
        StreamConfigurationMap streamConfigurationMap;
        Size[] outputSizes;
        if (y6aVar == y6a.a) {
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
                    d5aVar = this;
                    try {
                    } catch (RuntimeException unused) {
                        continue;
                    }
                } catch (RuntimeException unused2) {
                }
                if (((a7a) d5aVar.S(str, cameraCharacteristics, streamConfigurationMap, outputSizes, h(outputSizes, U(cameraCharacteristics), this.d, this.g)).b) == a7a.FPS_60) {
                    return true;
                }
                i2++;
                this = d5aVar;
            }
            d5aVar = this;
            i2++;
            this = d5aVar;
        }
        return false;
    }

    public final void b(b5a b5aVar) {
        this.o = b5aVar.a;
        this.G = b5aVar.b;
        this.p = b5aVar.c;
        this.q = b5aVar.d;
        this.r = b5aVar.e;
        this.H = b5aVar.f;
        this.I = b5aVar.g;
        this.J = b5aVar.h;
        this.K = b5aVar.i;
        this.N = b5aVar.j;
        this.d0 = false;
        Q();
    }

    public final void b0(y6a y6aVar) {
        if (this.V && !this.W && y6aVar != this.F) {
            this.W = true;
            this.X = true;
            this.O = false;
            this.P = false;
            this.Q = false;
            this.M = 0.0f;
            zp8 zp8Var = this.k;
            ((f7a) zp8Var.b).i.post(new hw9(zp8Var, y6aVar, (byte) 16));
            this.I0 = SystemClock.elapsedRealtimeNanos();
            g5a g5aVar = this.j;
            g5aVar.b("camera device switch started: from=" + this.F + ", to=" + y6aVar);
            if (!c0(y6aVar)) {
                if (this.n0) {
                    this.t0 = y6aVar;
                    this.j.b("camera switch path: waiting for DUAL_ACTIVE standby session");
                    return;
                }
                v5a v5aVar = this.v;
                if (v5aVar != null) {
                    y6a y6aVar2 = this.F;
                    Handler handler = v5aVar.E;
                    if (v5aVar.W0 && handler != null) {
                        handler.post(new q69(v5aVar, y6aVar2, y6aVar, handler, (byte) 12));
                    }
                }
                q();
            }
        }
    }

    public final boolean c0(y6a y6aVar) {
        CameraDevice cameraDevice;
        CameraDevice cameraDevice2;
        CameraCaptureSession cameraCaptureSession;
        CameraCaptureSession cameraCaptureSession2;
        b5a b5aVar;
        b5a b5aVar2;
        d5a d5aVar;
        Exception exc;
        CaptureRequest.Builder v;
        if (!this.n0 || !this.o0 || !this.p0 || (cameraDevice = this.y) == null || (cameraDevice2 = this.r0) == null || (cameraCaptureSession = this.z) == null || (cameraCaptureSession2 = this.A) == null || (b5aVar = this.s0) == null || b5aVar.b != y6aVar || this.v == null) {
            return false;
        }
        this.y = cameraDevice2;
        this.r0 = cameraDevice;
        this.z = cameraCaptureSession2;
        this.A = cameraCaptureSession;
        CaptureRequest.Builder builder = this.B;
        this.B = this.C;
        this.C = builder;
        Surface surface = this.t;
        this.t = this.u;
        this.u = surface;
        if (this.F == y6a.a) {
            b5aVar2 = this.j0;
        } else {
            b5aVar2 = this.k0;
        }
        this.s0 = b5aVar2;
        b(b5aVar);
        this.F = y6aVar;
        try {
            try {
                v = v(this.y, this.t, b5aVar, true, false);
            } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e) {
                e = e;
                d5aVar = this;
            }
        } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e2) {
            e = e2;
            d5aVar = this;
        }
        try {
            this.B = v;
            this.z.setRepeatingRequest(v.build(), this.A1, this.n);
            b5a b5aVar3 = this.s0;
            if (b5aVar3 != null) {
                try {
                    CaptureRequest.Builder v2 = v(this.r0, this.u, b5aVar3, false, false);
                    this.C = v2;
                    this.A.setRepeatingRequest(v2.build(), this.A1, this.n);
                } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e3) {
                    exc = e3;
                    d5aVar = this;
                    d5aVar.z("role switch request failed", exc, false);
                    return true;
                }
            }
            boolean z = !this.q0;
            this.q0 = z;
            long j = this.I0;
            v5a v5aVar = this.v;
            t4a t4aVar = new t4a(this, y6aVar, j, (byte) 0);
            Handler handler = v5aVar.E;
            if (v5aVar.W0 && handler != null) {
                handler.post(new f57(v5aVar, z, t4aVar, (byte) 21));
            }
            this.o0 = true;
            this.p0 = true;
            this.X = false;
            this.W = false;
            this.Y = false;
            Q();
            this.j.b("camera switch path: DUAL_ACTIVE, activeId=" + this.y.getId() + ", standbyId=" + this.r0.getId() + ", input=" + (this.q0 ? 1 : 0) + ", elapsedMs=" + y(this.I0));
            this.c.post(new r4a(this, (byte) 4));
            zp8 zp8Var = this.k;
            ((f7a) zp8Var.b).i.post(new f57((Object) zp8Var, (Object) new a5a(this.F, this.H, this.I, this.q, this.N, G()), true, (byte) 22));
            return true;
        } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e4) {
            e = e4;
            d5aVar = this;
            exc = e;
            d5aVar.z("role switch request failed", exc, false);
            return true;
        }
    }

    public final void d0() {
        if (this.a0) {
            this.c.setTransform(new Matrix());
            if (x() != this.E0) {
                r4a r4aVar = new r4a(this, (byte) 3);
                Handler handler = this.n;
                if (handler != null) {
                    handler.post(r4aVar);
                }
            }
        }
    }

    public final void f() {
        Handler handler = this.n;
        if (handler != null) {
            handler.removeCallbacks(this.n1);
        }
        this.x = null;
    }

    public final b5a g() {
        return new b5a(this.o, this.G, this.p, this.q, this.r, this.H, this.I, this.J, this.K, this.N);
    }

    public final void j(String str, Exception exc) {
        String str2;
        this.m0 = true;
        int i = 0;
        this.l0 = false;
        this.n0 = false;
        this.t0 = null;
        k();
        n();
        this.y = null;
        this.r0 = null;
        this.s0 = null;
        this.x0 = null;
        this.y0 = null;
        g5a g5aVar = this.j;
        StringBuilder p = j19.p("camera recovery: reason=", str, ", target=");
        p.append(this.E);
        p.append(", devices=");
        p.append(this.u0.size());
        p.append(", switchElapsedMs=");
        p.append(y(this.I0));
        if (exc == null) {
            str2 = "";
        } else {
            str2 = ", error=" + exc;
        }
        p.append(str2);
        g5aVar.b(p.toString());
        if (this.u0.isEmpty()) {
            this.W = false;
            if (this.V && !this.Z) {
                I();
                return;
            }
            return;
        }
        this.C0 = SystemClock.elapsedRealtimeNanos();
        ArrayList arrayList = new ArrayList(this.u0);
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            l((CameraDevice) obj, 2);
        }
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
        ArrayList arrayList = this.v0;
        if (!arrayList.contains(cameraDevice)) {
            arrayList.add(cameraDevice);
        }
        if (i != 1) {
            this.C1 = i;
        }
        cameraDevice.close();
    }

    public final void m(ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            this.C0 = SystemClock.elapsedRealtimeNanos();
            this.j.b("closing camera devices: count=" + arrayList.size());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                l((CameraDevice) obj, 1);
            }
        }
    }

    public final void n() {
        CameraCaptureSession cameraCaptureSession = this.A;
        if (cameraCaptureSession != null) {
            cameraCaptureSession.close();
            this.A = null;
        }
        this.C = null;
        this.p0 = false;
    }

    public final void o() {
        y6a y6aVar = this.t0;
        if (y6aVar != null && this.n0 && this.o0 && this.p0) {
            this.t0 = null;
            if (!c0(y6aVar)) {
                this.W = false;
                b0(y6aVar);
            }
        }
    }

    public final void q() {
        String str;
        this.t0 = null;
        if (this.l0) {
            str = ", reason=standby session not ready";
        } else {
            str = ", reason=concurrent pair unavailable";
        }
        this.j.b("camera switch path: sequential".concat(str));
        k();
        CameraDevice cameraDevice = this.y;
        if (cameraDevice != null) {
            this.y = null;
            this.C0 = SystemClock.elapsedRealtimeNanos();
            l(cameraDevice, 2);
        } else if (this.x0 != null) {
        } else {
            this.W = false;
            I();
        }
    }

    public final void r() {
        CameraDevice cameraDevice = this.y;
        if (cameraDevice != null && this.s != null && this.t != null) {
            try {
                this.H0 = SystemClock.elapsedRealtimeNanos();
                g5a g5aVar = this.j;
                g5aVar.b("capture session requested: recording=" + this.q + ", fpsRange=" + this.J);
                cameraDevice.createCaptureSession(Arrays.asList(this.t), this.z1, this.n);
            } catch (CameraAccessException | IllegalArgumentException e) {
                if (this.I == a7a.FPS_60) {
                    A("60 fps session creation rejected", e);
                } else {
                    P(e);
                }
            }
        }
    }

    public final void s() {
        CameraDevice cameraDevice = this.y;
        CameraDevice cameraDevice2 = this.r0;
        if (this.n0 && cameraDevice != null && cameraDevice2 != null && this.t != null && this.u != null && this.z == null && this.A == null) {
            this.o0 = false;
            this.p0 = false;
            try {
                this.H0 = SystemClock.elapsedRealtimeNanos();
                g5a g5aVar = this.j;
                g5aVar.b("dual capture sessions requested: activeId=" + cameraDevice.getId() + ", standbyId=" + cameraDevice2.getId() + ", input=" + this.q + ", fpsRange=" + this.J);
                cameraDevice.createCaptureSession(Arrays.asList(this.t), this.z1, this.n);
                cameraDevice2.createCaptureSession(Arrays.asList(this.u), this.y1, this.n);
            } catch (CameraAccessException | IllegalArgumentException e) {
                z("session request failed", e, false);
            }
        }
    }

    public final void t() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d5a.t():void");
    }

    public final void u() {
        try {
            t();
        } catch (IOException | RuntimeException e) {
            if (this.n0) {
                g5a g5aVar = this.j;
                g5aVar.b("camera dual-active fallback: reason=GL pipeline initialization failed, error=" + e);
                v5a v5aVar = this.v;
                if (v5aVar != null) {
                    v5aVar.C();
                    this.v = null;
                }
                f5a f5aVar = this.w;
                if (f5aVar != null) {
                    f5aVar.w();
                    this.w = null;
                }
                this.t = null;
                this.u = null;
                this.n0 = false;
                this.l0 = false;
                this.m0 = true;
                if (this.L == 0) {
                    this.r1 = 0;
                }
                t();
                return;
            }
            throw e;
        }
    }

    public final android.hardware.camera2.CaptureRequest.Builder v(android.hardware.camera2.CameraDevice r8, android.view.Surface r9, defpackage.b5a r10, boolean r11, boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d5a.v(android.hardware.camera2.CameraDevice, android.view.Surface, b5a, boolean, boolean):android.hardware.camera2.CaptureRequest$Builder");
    }

    public final void w(String str, Exception exc, int i) {
        String str2;
        this.m0 = true;
        this.l0 = false;
        this.n0 = false;
        StringBuilder l = y50.l("camera dual-active disabled: reason=", str);
        if (exc == null) {
            str2 = "";
        } else {
            str2 = ", error=" + exc;
        }
        l.append(str2);
        this.j.b(l.toString());
        n();
        CameraDevice cameraDevice = this.r0;
        this.r0 = null;
        this.s0 = null;
        this.y0 = null;
        if (cameraDevice != null && cameraDevice != this.y) {
            l(cameraDevice, i);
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
        if (this.n0) {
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
            this.n0 = false;
            this.l0 = false;
            int i = 1;
            this.m0 = true;
            this.o0 = false;
            this.p0 = false;
            if (z && this.z != null) {
                n();
                CameraDevice cameraDevice = this.r0;
                this.r0 = null;
                this.s0 = null;
                if (this.W && this.t0 != null) {
                    z2 = true;
                }
                if (cameraDevice != null) {
                    if (z2) {
                        i = 4;
                    }
                    l(cameraDevice, i);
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
