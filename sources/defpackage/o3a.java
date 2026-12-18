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
public final class o3a {
    public CameraCaptureSession A;
    public HandlerThread A0;
    public final k3a A1;
    public CaptureRequest.Builder B;
    public long B0;
    public boolean B1;
    public CaptureRequest.Builder C;
    public long C0;
    public k4a D;
    public long D0;
    public volatile k5a E;
    public int E0;
    public k5a F;
    public long F0;
    public k5a G;
    public long G0;
    public l5a H;
    public long H0;
    public m5a I;
    public long I0;
    public Range J;
    public long J0;
    public lq K;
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
    public final i26 c;
    public boolean c0;
    public long c1;
    public final p5a d;
    public boolean d0;
    public long d1;
    public final short e;
    public volatile boolean e0;
    public double e1;
    public final int f;
    public boolean f0;
    public long f1;
    public final l5a g;
    public boolean g0;
    public long g1;
    public final m5a h;
    public boolean h0;
    public long h1;
    public final boolean i;
    public byte i0;
    public long i1;
    public final r3a j;
    public m3a j0;
    public long j1;
    public final pf9 k;
    public m3a k0;
    public long k1;
    public boolean l0;
    public long l1;
    public HandlerThread m;
    public boolean m0;
    public final xm1 m1;
    public Handler n;
    public boolean n0;
    public final c3a n1;
    public String o;
    public boolean o0;
    public final c3a o1;
    public CameraCharacteristics p;
    public boolean p0;
    public u3a p1;
    public volatile Size q;
    public boolean q0;
    public t3a q1;
    public volatile int r;
    public CameraDevice r0;
    public volatile int r1;
    public Surface s;
    public m3a s0;
    public volatile float[] s1;
    public Surface t;
    public k5a t0;
    public volatile boolean t1;
    public Surface u;
    public final c3a u1;
    public g4a v;
    public final m36 v1;
    public q3a w;
    public volatile boolean w0;
    public final i3a w1;
    public q3a x;
    public n3a x0;
    public final i3a x1;
    public CameraDevice y;
    public n3a y0;
    public final j3a y1;
    public CameraCaptureSession z;
    public int z0;
    public final j3a z1;
    public final Rect l = new Rect();
    public float N = 1.0f;
    public final ArrayList u0 = new ArrayList();
    public final ArrayList v0 = new ArrayList();
    public int C1 = 1;

    public o3a(Context context, i26 i26Var, p5a p5aVar, int i, l5a l5aVar, m5a m5aVar, boolean z, r3a r3aVar, pf9 pf9Var) {
        xm1 xm1Var = new xm1(this, (byte) 9);
        this.m1 = xm1Var;
        this.n1 = new c3a(this, (byte) 7);
        this.o1 = new c3a(this, (byte) 8);
        this.u1 = new c3a(this, (byte) 9);
        this.v1 = new m36(this, (byte) 2);
        this.w1 = new i3a(this, (byte) 0);
        this.x1 = new i3a(this, (byte) 1);
        this.y1 = new j3a(this, (byte) 0);
        this.z1 = new j3a(this, (byte) 1);
        this.A1 = new k3a(this);
        this.a = context.getApplicationContext();
        this.b = (CameraManager) context.getSystemService("camera");
        this.c = i26Var;
        this.d = p5aVar;
        this.e = p5aVar.a;
        this.f = i;
        this.g = l5aVar;
        this.h = m5aVar;
        this.i = z;
        this.j = r3aVar;
        this.k = pf9Var;
        i26Var.addOnLayoutChangeListener(xm1Var);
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

    public static lq h(Size[] sizeArr, float f, p5a p5aVar, l5a l5aVar) {
        short s;
        lq i;
        l5a l5aVar2;
        lq i2;
        l5a l5aVar3 = l5a.c;
        if (l5aVar == l5aVar3) {
            s = p5aVar.a;
        } else {
            s = 720;
            p5a p5aVar2 = p5a.P480;
            l5a l5aVar4 = l5a.a;
            if (p5aVar == p5aVar2) {
                if (l5aVar == l5aVar4) {
                    s = 960;
                }
            } else if (l5aVar != l5aVar4) {
                s = 540;
            }
        }
        lq i3 = i(sizeArr, f, s, l5aVar);
        if (i3 != null) {
            return i3;
        }
        if (p5aVar == p5a.P360 && l5aVar == (l5aVar2 = l5a.b) && (i2 = i(sizeArr, f, 480, l5aVar2)) != null) {
            return i2;
        }
        short s2 = p5aVar.a;
        if (l5aVar != l5aVar3 && (i = i(sizeArr, f, s2, l5aVar3)) != null) {
            return i;
        }
        short s3 = p5aVar.a;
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
                wzb.b("Camera has no output at or below the bandwidth cap");
                return null;
            }
        }
        return new lq(size, l5aVar3, Math.min(Math.min(size.getWidth(), size.getHeight()), 1088), (byte) 14);
    }

    public static lq i(Size[] sizeArr, float f, int i, l5a l5aVar) {
        int i2;
        lq lqVar = null;
        float f2 = 0.0f;
        for (Size size : sizeArr) {
            int z = ny6.z(i, 15, 100, i);
            int min = Math.min(1920, i << 1);
            int min2 = Math.min(size.getWidth(), size.getHeight());
            int max = Math.max(size.getWidth(), size.getHeight());
            if (min2 >= i && min2 <= z && max <= min) {
                float min3 = (Math.min(1.0f, f / (Math.max(size.getWidth(), size.getHeight()) / Math.min(size.getWidth(), size.getHeight()))) * i) / Math.min(size.getWidth(), size.getHeight());
                if (lqVar == null || min3 > f2 || (i2 == 0 && c(size) < c((Size) lqVar.c))) {
                    lqVar = new lq(size, l5aVar, i, (byte) 14);
                    f2 = min3;
                }
            }
        }
        return lqVar;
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
        q3a q3aVar = this.w;
        if (q3aVar != null) {
            synchronized (q3aVar) {
                z = q3aVar.E;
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
        lq lqVar = this.K;
        if (lqVar == null) {
            P(new IllegalStateException("Regular camera fallback is unavailable", exc));
            return;
        }
        this.I = m5a.FPS_30;
        CameraCharacteristics cameraCharacteristics = this.p;
        if (cameraCharacteristics == null) {
            rangeArr = null;
        } else {
            rangeArr = (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
        }
        this.J = B(rangeArr, 30);
        this.q = (Size) lqVar.c;
        this.r = lqVar.b;
        this.H = (l5a) lqVar.d;
        this.j0 = null;
        this.k0 = null;
        w("frame-rate fallback changed stream configuration", exc, 1);
        g4a g4aVar = this.v;
        if (g4aVar != null) {
            g4aVar.B();
            this.v = null;
        }
        q3a q3aVar2 = this.w;
        if (q3aVar2 != null) {
            q3aVar2.w();
            this.w = null;
        }
        this.t = null;
        try {
            t();
            Q();
            r3a r3aVar = this.j;
            StringBuilder l = y40.l("60 fps fallback: reason=", str);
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
            r3aVar.b(l.toString());
            Handler handler = this.n;
            if (this.V && handler != null) {
                handler.post(new c3a(this, (byte) 2));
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
        r3a r3aVar = this.j;
        StringBuilder l = y40.l("camera dual-active fallback: reason=standby device ", str);
        if (illegalStateException == null) {
            str2 = "";
        } else {
            str2 = ", error=" + illegalStateException;
        }
        l.append(str2);
        r3aVar.b(l.toString());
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
        if (this.F == k5a.b && (cameraCharacteristics = this.p) != null && D(cameraCharacteristics)) {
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
        r3a r3aVar = this.j;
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
        r3aVar.b(sb.toString());
        if (this.v0.isEmpty()) {
            int i2 = this.C1;
            this.C1 = 1;
            if (this.V && !this.Z && i2 != 1) {
                int F = wz8.F(i2);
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
            if (ud.b(this.a, "android.permission.CAMERA") != 0) {
                P(new SecurityException("Camera permission is not granted"));
            } else if (ud.b(this.a, "android.permission.RECORD_AUDIO") != 0) {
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
                        i26 i26Var = this.c;
                        int max = Math.max(1, Math.min(1080, Math.min(i26Var.getWidth(), i26Var.getHeight())));
                        surfaceTexture.setDefaultBufferSize(max, max);
                        if (this.s == null) {
                            this.s = new Surface(surfaceTexture);
                        }
                        if (this.w == null) {
                            u();
                        } else {
                            g4a g4aVar = this.v;
                            if (g4aVar != null) {
                                g4aVar.I(this.q, this.r, E(this.p));
                                Surface surface = null;
                                if (!this.n0 && this.q0) {
                                    this.q0 = false;
                                    g4a g4aVar2 = this.v;
                                    Handler handler = g4aVar2.E;
                                    if (g4aVar2.W0 && handler != null) {
                                        handler.post(new w37((Object) g4aVar2, false, (Object) null, (byte) 21));
                                    }
                                }
                                g4a g4aVar3 = this.v;
                                Surface surface2 = g4aVar3.G;
                                if (surface2 != null) {
                                    this.t = surface2;
                                    if (this.n0 && (!g4aVar3.p || (surface = g4aVar3.I) == null)) {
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
                        r3a r3aVar = this.j;
                        r3aVar.b("camera open requested: id=" + this.o + ", recording=" + this.q + ", crop=" + this.r + ", selectionElapsedMs=" + y + ", dualActive=" + this.n0);
                        J(this.o, false);
                    }
                } catch (Exception e) {
                    P(e);
                }
            }
        }
    }

    public final void J(String str, boolean z) {
        i3a i3aVar;
        if (z) {
            i3aVar = this.x1;
        } else {
            i3aVar = this.w1;
        }
        n3a n3aVar = new n3a(this, i3aVar, z);
        if (z) {
            this.y0 = n3aVar;
        } else {
            this.x0 = n3aVar;
        }
        try {
            this.b.openCamera(str, n3aVar, this.n);
        } catch (CameraAccessException | RuntimeException e) {
            n3aVar.c();
            if (z) {
                if (this.y0 == n3aVar) {
                    this.y0 = null;
                }
            } else if (this.x0 == n3aVar) {
                this.x0 = null;
            }
            throw e;
        }
    }

    public final void K() {
        k5a k5aVar;
        m3a m3aVar;
        if (this.n0 && !this.m0 && this.y0 == null && this.r0 == null) {
            k5a k5aVar2 = this.G;
            k5a k5aVar3 = k5a.a;
            if (k5aVar2 == k5aVar3) {
                k5aVar = k5a.b;
            } else {
                k5aVar = k5aVar3;
            }
            if (k5aVar == k5aVar3) {
                m3aVar = this.j0;
            } else {
                m3aVar = this.k0;
            }
            if (m3aVar != null) {
                try {
                    String str = m3aVar.a;
                    this.s0 = m3aVar;
                    this.B0 = SystemClock.elapsedRealtimeNanos();
                    r3a r3aVar = this.j;
                    r3aVar.b("warm camera open requested: id=" + str + ", facing=" + m3aVar.b);
                    J(str, true);
                } catch (Exception e) {
                    w("standby open request failed", e, 1);
                }
            }
        }
    }

    public final void L() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o3a.L():void");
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
            handler.post(new ay9(this, handlerThread, (byte) 8));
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
        g4a g4aVar = this.v;
        if (g4aVar != null) {
            g4aVar.B();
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
        q3a q3aVar = this.w;
        if (q3aVar != null) {
            synchronized (q3aVar) {
                z = q3aVar.E;
            }
            if (z) {
                this.j.a("camera lost while recording", illegalStateException);
                pf9 pf9Var = this.k;
                ((r5a) pf9Var.b).i.post(new g5a(pf9Var, illegalStateException, (byte) 1));
                return;
            }
        }
        P(illegalStateException);
    }

    public final void P(Exception exc) {
        this.j.a("camera error", exc);
        pf9 pf9Var = this.k;
        ((r5a) pf9Var.b).i.post(new g5a(pf9Var, exc, (byte) 0));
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

    public final e29 S(String str, CameraCharacteristics cameraCharacteristics, StreamConfigurationMap streamConfigurationMap, Size[] sizeArr, lq lqVar) {
        String str2;
        Range[] rangeArr = (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
        r3a r3aVar = this.j;
        m5a m5aVar = this.h;
        m5a m5aVar2 = m5a.FPS_30;
        if (m5aVar != m5aVar2 && !this.h0) {
            byte b = m5aVar.a;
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
                    lq h = h(sizeArr2, U(cameraCharacteristics), this.d, this.g);
                    r3aVar.b("fps selection: id=" + str + ", requested=" + ((int) b) + ", mode=REGULAR, range=" + B + ", compatibleSizes=" + Arrays.toString(sizeArr2));
                    return new e29(m5a.FPS_60, B, h, false, (byte) 6);
                } catch (RuntimeException unused) {
                    r3aVar.b("fps selection: id=" + str + ", regular " + ((int) b) + " fps rejected: no compatible output pair, compatibleSizes=" + Arrays.toString(sizeArr2));
                }
            } else {
                r3aVar.b("fps selection: id=" + str + ", regular " + ((int) b) + " fps rejected: advertisedRanges=" + Arrays.toString(rangeArr));
            }
            Range B2 = B(rangeArr, 30);
            r3aVar.b("fps selection: id=" + str + ", requested=" + ((int) b) + ", fallback=30, range=" + B2);
            return new e29(m5aVar2, B2, lqVar, false, (byte) 6);
        }
        Range B3 = B(rangeArr, 30);
        StringBuilder p = wz8.p("fps selection: id=", str, ", requested=");
        p.append((int) m5aVar.a);
        p.append(", mode=REGULAR, range=");
        p.append(B3);
        if (this.h0) {
            str2 = ", reason=session-wide fallback";
        } else {
            str2 = "";
        }
        p.append(str2);
        r3aVar.b(p.toString());
        return new e29(m5aVar2, B3, lqVar, false, (byte) 6);
    }

    public final void T(defpackage.k5a r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o3a.T(k5a):void");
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
        q3a q3aVar;
        boolean z;
        if (this.V && this.z != null && (q3aVar = this.w) != null) {
            synchronized (q3aVar) {
                z = q3aVar.E;
            }
            if (!z) {
                try {
                    q3a q3aVar2 = this.w;
                    this.x = q3aVar2;
                    Handler handler = this.n;
                    if (handler != null) {
                        handler.removeCallbacks(this.n1);
                        handler.postDelayed(this.n1, 3000L);
                    }
                    q3aVar2.v(new h3a(this, q3aVar2, (byte) 0), new h3a(this, q3aVar2, (byte) 1));
                    r3a r3aVar = this.j;
                    r3aVar.b("first camera frame received; audio startup requested: segmentElapsedMs=" + y(this.F0));
                } catch (RuntimeException e) {
                    f();
                    P(e);
                }
            }
        }
    }

    public final void Y(k4a k4aVar, long j, k5a k5aVar) {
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
        this.D = k4aVar;
        this.L = j;
        this.E = k5aVar;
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
        r3a r3aVar = this.j;
        r3aVar.b("camera segment start: facing=" + k5aVar + ", timelineOffsetUs=" + j + ", textureAvailable=" + this.c.isAvailable());
        this.c.setSurfaceTextureListener(this.v1);
        Handler handler = this.n;
        if (this.V && handler != null && this.c.isAvailable()) {
            handler.post(new c3a(this, (byte) 1));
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
        handler.post(new c3a(this, (byte) 0));
        return true;
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o3a.a():void");
    }

    public final boolean a0(k5a k5aVar) {
        int i;
        o3a o3aVar;
        StreamConfigurationMap streamConfigurationMap;
        Size[] outputSizes;
        if (k5aVar == k5a.a) {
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
                    o3aVar = this;
                    try {
                    } catch (RuntimeException unused) {
                        continue;
                    }
                } catch (RuntimeException unused2) {
                }
                if (((m5a) o3aVar.S(str, cameraCharacteristics, streamConfigurationMap, outputSizes, h(outputSizes, U(cameraCharacteristics), this.d, this.g)).b) == m5a.FPS_60) {
                    return true;
                }
                i2++;
                this = o3aVar;
            }
            o3aVar = this;
            i2++;
            this = o3aVar;
        }
        return false;
    }

    public final void b(m3a m3aVar) {
        this.o = m3aVar.a;
        this.G = m3aVar.b;
        this.p = m3aVar.c;
        this.q = m3aVar.d;
        this.r = m3aVar.e;
        this.H = m3aVar.f;
        this.I = m3aVar.g;
        this.J = m3aVar.h;
        this.K = m3aVar.i;
        this.N = m3aVar.j;
        this.d0 = false;
        Q();
    }

    public final void b0(k5a k5aVar) {
        if (this.V && !this.W && k5aVar != this.F) {
            this.W = true;
            this.X = true;
            this.O = false;
            this.P = false;
            this.Q = false;
            this.M = 0.0f;
            pf9 pf9Var = this.k;
            ((r5a) pf9Var.b).i.post(new ay9(pf9Var, k5aVar, (byte) 12));
            this.I0 = SystemClock.elapsedRealtimeNanos();
            r3a r3aVar = this.j;
            r3aVar.b("camera device switch started: from=" + this.F + ", to=" + k5aVar);
            if (!c0(k5aVar)) {
                if (this.n0) {
                    this.t0 = k5aVar;
                    this.j.b("camera switch path: waiting for DUAL_ACTIVE standby session");
                    return;
                }
                g4a g4aVar = this.v;
                if (g4aVar != null) {
                    k5a k5aVar2 = this.F;
                    Handler handler = g4aVar.E;
                    if (g4aVar.W0 && handler != null) {
                        handler.post(new y49(g4aVar, k5aVar2, k5aVar, handler, (byte) 14));
                    }
                }
                q();
            }
        }
    }

    public final boolean c0(k5a k5aVar) {
        CameraDevice cameraDevice;
        CameraDevice cameraDevice2;
        CameraCaptureSession cameraCaptureSession;
        CameraCaptureSession cameraCaptureSession2;
        m3a m3aVar;
        m3a m3aVar2;
        o3a o3aVar;
        Exception exc;
        CaptureRequest.Builder v;
        if (!this.n0 || !this.o0 || !this.p0 || (cameraDevice = this.y) == null || (cameraDevice2 = this.r0) == null || (cameraCaptureSession = this.z) == null || (cameraCaptureSession2 = this.A) == null || (m3aVar = this.s0) == null || m3aVar.b != k5aVar || this.v == null) {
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
        if (this.F == k5a.a) {
            m3aVar2 = this.j0;
        } else {
            m3aVar2 = this.k0;
        }
        this.s0 = m3aVar2;
        b(m3aVar);
        this.F = k5aVar;
        try {
            try {
                v = v(this.y, this.t, m3aVar, true, false);
            } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e) {
                e = e;
                o3aVar = this;
            }
        } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e2) {
            e = e2;
            o3aVar = this;
        }
        try {
            this.B = v;
            this.z.setRepeatingRequest(v.build(), this.A1, this.n);
            m3a m3aVar3 = this.s0;
            if (m3aVar3 != null) {
                try {
                    CaptureRequest.Builder v2 = v(this.r0, this.u, m3aVar3, false, false);
                    this.C = v2;
                    this.A.setRepeatingRequest(v2.build(), this.A1, this.n);
                } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e3) {
                    exc = e3;
                    o3aVar = this;
                    o3aVar.z("role switch request failed", exc, false);
                    return true;
                }
            }
            boolean z = !this.q0;
            this.q0 = z;
            long j = this.I0;
            g4a g4aVar = this.v;
            e3a e3aVar = new e3a(this, k5aVar, j, (byte) 0);
            Handler handler = g4aVar.E;
            if (g4aVar.W0 && handler != null) {
                handler.post(new w37(g4aVar, z, e3aVar, (byte) 21));
            }
            this.o0 = true;
            this.p0 = true;
            this.X = false;
            this.W = false;
            this.Y = false;
            Q();
            this.j.b("camera switch path: DUAL_ACTIVE, activeId=" + this.y.getId() + ", standbyId=" + this.r0.getId() + ", input=" + (this.q0 ? 1 : 0) + ", elapsedMs=" + y(this.I0));
            this.c.post(new c3a(this, (byte) 4));
            pf9 pf9Var = this.k;
            ((r5a) pf9Var.b).i.post(new w37((Object) pf9Var, (Object) new l3a(this.F, this.H, this.I, this.q, this.N, G()), true, (byte) 22));
            return true;
        } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e4) {
            e = e4;
            o3aVar = this;
            exc = e;
            o3aVar.z("role switch request failed", exc, false);
            return true;
        }
    }

    public final void d0() {
        if (this.a0) {
            this.c.setTransform(new Matrix());
            if (x() != this.E0) {
                c3a c3aVar = new c3a(this, (byte) 3);
                Handler handler = this.n;
                if (handler != null) {
                    handler.post(c3aVar);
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

    public final m3a g() {
        return new m3a(this.o, this.G, this.p, this.q, this.r, this.H, this.I, this.J, this.K, this.N);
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
        r3a r3aVar = this.j;
        StringBuilder p = wz8.p("camera recovery: reason=", str, ", target=");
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
        r3aVar.b(p.toString());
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
        k5a k5aVar = this.t0;
        if (k5aVar != null && this.n0 && this.o0 && this.p0) {
            this.t0 = null;
            if (!c0(k5aVar)) {
                this.W = false;
                b0(k5aVar);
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
                r3a r3aVar = this.j;
                r3aVar.b("capture session requested: recording=" + this.q + ", fpsRange=" + this.J);
                cameraDevice.createCaptureSession(Arrays.asList(this.t), this.z1, this.n);
            } catch (CameraAccessException | IllegalArgumentException e) {
                if (this.I == m5a.FPS_60) {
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
                r3a r3aVar = this.j;
                r3aVar.b("dual capture sessions requested: activeId=" + cameraDevice.getId() + ", standbyId=" + cameraDevice2.getId() + ", input=" + this.q + ", fpsRange=" + this.J);
                cameraDevice.createCaptureSession(Arrays.asList(this.t), this.z1, this.n);
                cameraDevice2.createCaptureSession(Arrays.asList(this.u), this.y1, this.n);
            } catch (CameraAccessException | IllegalArgumentException e) {
                z("session request failed", e, false);
            }
        }
    }

    public final void t() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o3a.t():void");
    }

    public final void u() {
        try {
            t();
        } catch (IOException | RuntimeException e) {
            if (this.n0) {
                r3a r3aVar = this.j;
                r3aVar.b("camera dual-active fallback: reason=GL pipeline initialization failed, error=" + e);
                g4a g4aVar = this.v;
                if (g4aVar != null) {
                    g4aVar.B();
                    this.v = null;
                }
                q3a q3aVar = this.w;
                if (q3aVar != null) {
                    q3aVar.w();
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

    public final android.hardware.camera2.CaptureRequest.Builder v(android.hardware.camera2.CameraDevice r8, android.view.Surface r9, defpackage.m3a r10, boolean r11, boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o3a.v(android.hardware.camera2.CameraDevice, android.view.Surface, m3a, boolean, boolean):android.hardware.camera2.CaptureRequest$Builder");
    }

    public final void w(String str, Exception exc, int i) {
        String str2;
        this.m0 = true;
        this.l0 = false;
        this.n0 = false;
        StringBuilder l = y40.l("camera dual-active disabled: reason=", str);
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
