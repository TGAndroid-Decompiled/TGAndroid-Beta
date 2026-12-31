package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.LaunchActivity;
public class a79 extends BitmapDrawable implements Animatable, xl0 {
    public static final AtomicInteger R0 = new AtomicInteger();
    public static final AtomicInteger S0 = new AtomicInteger();
    public static final ExecutorService T0 = Executors.newFixedThreadPool(4, new u40((byte) 6));
    public static final ExecutorService U0 = Executors.newFixedThreadPool(2, new u40((byte) 7));
    public static volatile uq3 V0;
    public final Runnable A0;
    public final Runnable B0;
    public Runnable C0;
    public zl0 D0;
    public int E0;
    public boolean F0;
    public boolean G0;
    public boolean H;
    public final Runnable H0;
    public boolean I;
    public int I0;
    public float J;
    public WeakReference J0;
    public final boolean K;
    public final ed9 K0;
    public WeakReference L;
    public RLottieNative L0;
    public int M;
    public int M0;
    public byte N;
    public volatile boolean N0;
    public byte O;
    public final sn O0;
    public int P;
    public boolean P0;
    public int Q;
    public boolean Q0;
    public volatile boolean R;
    public sy4 S;
    public Runnable T;
    public volatile Bitmap U;
    public volatile Bitmap V;
    public volatile Bitmap W;
    public boolean X;
    public CountDownLatch Y;
    public boolean Z;
    public boolean a;
    public boolean a0;
    public final int b;
    public boolean b0;
    public final int c;
    public boolean c0;
    public boolean d;
    public boolean d0;
    public final int[] e;
    public int e0;
    public int f;
    public boolean f0;
    public final boolean g0;
    public boolean h;
    public float h0;
    public float i0;
    public boolean j0;
    public boolean k0;
    public final RectF l0;
    public volatile boolean m0;
    public int[] n;
    public volatile boolean n0;
    public volatile RLottieNative o0;
    public final boolean p0;
    public boolean q0;
    public int[] r;
    public boolean r0;
    public final HashMap s;
    public boolean s0;
    public final File t0;
    public final boolean u0;
    public Runnable v0;
    public final HashMap w;
    public final hj7 w0;
    public final HashMap x;
    public final Runnable x0;
    public HashMap y;
    public final Runnable y0;
    public boolean z0;

    public a79(java.io.File r22, java.lang.String r23, int r24, int r25, defpackage.wl0 r26, boolean r27, int r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a79.<init>(java.io.File, java.lang.String, int, int, wl0, boolean, int, boolean):void");
    }

    public static void k() {
        if (V0 != null) {
            return;
        }
        synchronized (a79.class) {
            if (V0 == null) {
                V0 = new uq3("cache generator queue", true);
            }
        }
    }

    public final void A() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.U);
        arrayList.add(this.W);
        arrayList.add(this.V);
        this.V = null;
        this.U = null;
        this.W = null;
        pm.B2(arrayList);
        if (this.v0 != null) {
            this.v0 = null;
        }
    }

    public final void B(ImageReceiver imageReceiver) {
        View view;
        this.K0.remove(imageReceiver);
        if (this.D0 != null && V0 != null && this.S != null) {
            WeakReference weakReference = this.J0;
            if (weakReference != null) {
                view = (View) weakReference.get();
            } else {
                view = null;
            }
            if (this.K0.isEmpty() && getCallback() == null) {
                if (view == null || !view.isAttachedToWindow()) {
                    if (this.S != null) {
                        V0.cancelRunnable(this.S);
                        zl0.d();
                        this.S = null;
                    }
                    this.z0 = false;
                    this.F0 = false;
                }
            }
        }
    }

    public final void C() {
        if (!this.d0 && !this.m0 && this.a0) {
            if (this.e0 <= 2) {
                this.e0 = 0;
            }
            this.R = false;
            this.b0 = false;
            if (!E()) {
                this.c0 = true;
            }
        }
        t();
    }

    public final boolean D(boolean z) {
        if (!z && ((this.O < 2 || this.Q == 0) && this.P < 0)) {
            return false;
        }
        this.Q = 0;
        this.O = (byte) 2;
        start();
        return true;
    }

    public final boolean E() {
        ExecutorService executorService;
        if (this.T == null && this.V == null && f() && !s() && !this.Z && !this.n0) {
            if (this.m0 || (this.a0 && !this.b0)) {
                if (!this.z0 || this.G0) {
                    if (!this.s.isEmpty()) {
                        this.w.putAll(this.s);
                        this.s.clear();
                    }
                    int[] iArr = this.n;
                    if (iArr != null) {
                        this.r = iArr;
                        this.n = null;
                    }
                    Runnable runnable = this.H0;
                    this.T = runnable;
                    if (this.f0) {
                        executorService = U0;
                    } else {
                        executorService = T0;
                    }
                    executorService.execute(runnable);
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void F(boolean z) {
        this.a0 = true;
        E();
    }

    public final void G(int i) {
        if (this.O == 2 && i == 3 && this.e0 != 0) {
            return;
        }
        this.O = i;
    }

    public final void H() {
        J(85, false, false);
    }

    public final void I(int i) {
        J(i, true, false);
    }

    public final void J(int i, boolean z, boolean z2) {
        if (i >= 0 && i <= this.e[0]) {
            if (this.e0 != i || z2) {
                this.e0 = i;
                this.R = false;
                this.b0 = false;
                if (this.q0) {
                    this.r0 = true;
                    if (this.T != null) {
                        this.s0 = true;
                    }
                }
                if ((!z || z2) && this.X && this.V != null) {
                    this.W = this.V;
                    this.V = null;
                    this.T = null;
                    this.X = false;
                }
                if (!z && this.T == null) {
                    this.Y = new CountDownLatch(1);
                }
                if (z2 && !this.m0) {
                    this.m0 = true;
                    g();
                }
                if (E()) {
                    if (!z) {
                        try {
                            this.Y.await();
                        } catch (Exception e) {
                            qe4.g(e, true);
                        }
                        this.Y = null;
                    }
                } else {
                    this.c0 = true;
                }
                invalidateSelf();
            }
        }
    }

    public final void K(boolean z) {
        WeakReference weakReference;
        Runnable runnable;
        WeakReference weakReference2;
        this.W = this.U;
        this.U = this.V;
        this.V = null;
        this.P0 = false;
        if (this.N == 2 && (weakReference2 = this.L) != null && this.e0 - 1 >= this.M) {
            Runnable runnable2 = (Runnable) weakReference2.get();
            if (runnable2 != null) {
                runnable2.run();
            }
            this.L = null;
        }
        if (this.R || (this.P == 0 && this.O == 1)) {
            stop();
        }
        this.T = null;
        if (this.s0) {
            this.s0 = false;
        } else if (this.r0) {
            this.r0 = false;
        }
        this.b0 = true;
        this.X = false;
        if (z && this.c0) {
            this.b0 = false;
            this.c0 = false;
        }
        if (this.N == 0 && (weakReference = this.L) != null && this.e0 >= this.M && (runnable = (Runnable) weakReference.get()) != null) {
            runnable.run();
        }
        E();
    }

    public final boolean L(int i) {
        if (this.f == i || i > this.e[0]) {
            return false;
        }
        this.f = i;
        return true;
    }

    public final void M(int i, String str) {
        this.s.put(str, Integer.valueOf(i));
        C();
    }

    public final void N(View view) {
        this.J0 = new WeakReference(view);
    }

    public final void O(int i, Runnable runnable) {
        if (runnable != null) {
            this.L = new WeakReference(runnable);
            this.M = i;
        } else if (this.L != null) {
            this.L = null;
        }
    }

    public final void P(boolean r3, float r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a79.P(boolean, float):void");
    }

    public final void Q(long j) {
        int i;
        int[] iArr = this.e;
        if (iArr[0] != 0 && (i = iArr[1]) != 0) {
            J(Math.round(((float) Math.max(0L, j)) / (1000.0f / i)) % iArr[0], true, true);
        }
    }

    public final void R(long j) {
        boolean z;
        Integer num;
        int i;
        this.M0 = 0;
        if (this.N0) {
            this.N0 = false;
            g();
        }
        if (!this.P0 && (this.m0 || !this.a0)) {
            z = false;
        } else {
            z = true;
        }
        if (this.m0) {
            if (this.U == null && this.V == null) {
                E();
            } else if (this.V != null) {
                if (this.U == null || (z && !this.a)) {
                    HashMap hashMap = this.y;
                    if (hashMap != null && this.I && (num = (Integer) hashMap.get(Integer.valueOf(this.e0 - 1))) != null) {
                        try {
                            Activity activity = LaunchActivity.N1;
                            if (activity == null) {
                                activity = BubbleActivity.e0;
                            }
                            View decorView = activity.getWindow().getDecorView();
                            if (num.intValue() == 1) {
                                i = 0;
                            } else {
                                i = 3;
                            }
                            decorView.performHapticFeedback(i, 2);
                        } catch (Exception unused) {
                        }
                    }
                    K(false);
                }
            }
        } else if ((this.c0 || (this.a0 && z)) && this.V != null) {
            K(true);
        }
    }

    @Override
    public final int a(Bitmap bitmap) {
        int i;
        RLottieNative rLottieNative = this.L0;
        if (rLottieNative != null) {
            int i2 = this.E0;
            if (i2 >= rLottieNative.a[0]) {
                return 0;
            }
            if (this.f0) {
                i = 2;
            } else {
                i = 1;
            }
            if (rLottieNative.c(i2, bitmap, true) == -5) {
                return -1;
            }
            this.E0 += i;
            return 1;
        }
        return -1;
    }

    @Override
    public final void b() {
        String str;
        File file;
        hj7 hj7Var = this.w0;
        File file2 = (File) hj7Var.e;
        int[] iArr = null;
        if (file2 != null) {
            str = file2.toString();
        } else {
            str = null;
        }
        String str2 = hj7Var.c;
        if (this.g0) {
            iArr = this.e;
        }
        RLottieNative a = RLottieNative.a(str, str2, iArr, (int[]) hj7Var.d, hj7Var.a, this.x);
        this.L0 = a;
        this.E0 = 0;
        if (a == null && (file = this.t0) != null) {
            file.delete();
        }
    }

    @Override
    public final void c() {
        RLottieNative rLottieNative = this.L0;
        if (rLottieNative != null) {
            rLottieNative.d();
            this.L0 = null;
        }
    }

    public void d() {
        int i;
        if (this.f0) {
            i = 2;
        } else {
            i = 1;
        }
        int i2 = this.f;
        if (i2 >= 0 && this.h) {
            int i3 = this.e0;
            if (i3 > i2) {
                int i4 = i3 - i;
                if (i4 >= i2) {
                    this.e0 = i4;
                    this.R = false;
                    return;
                }
                this.R = true;
                Runnable runnable = this.v0;
                if (runnable != null) {
                    runnable.run();
                    this.v0 = null;
                    return;
                }
                return;
            }
            int i5 = i3 + i;
            if (i5 < i2) {
                this.e0 = i5;
                this.R = false;
                return;
            }
            this.R = true;
            Runnable runnable2 = this.v0;
            if (runnable2 != null) {
                runnable2.run();
                this.v0 = null;
                return;
            }
            return;
        }
        int i6 = this.e0 + i;
        if (i2 < 0) {
            i2 = this.e[0];
        }
        byte b = this.O;
        if (i6 < i2) {
            if (b == 3) {
                this.R = true;
                this.Q++;
                return;
            }
            this.e0 = i6;
            this.R = false;
        } else if (b == 1) {
            this.e0 = 0;
            this.R = false;
            if (this.H) {
                this.y = null;
                this.H = false;
            }
            int i7 = this.P;
            if (i7 > 0) {
                this.P = i7 - 1;
            }
        } else if (b == 2) {
            this.e0 = 0;
            this.R = true;
            this.Q++;
            if (this.H) {
                this.y = null;
                this.H = false;
            }
        } else {
            this.R = true;
            Runnable runnable3 = this.v0;
            if (runnable3 != null) {
                runnable3.run();
                this.v0 = null;
            }
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        m(canvas, null, 0L);
    }

    public int e() {
        if (this.n0) {
            return 3;
        }
        if (f()) {
            if (this.o0 == null && this.d) {
                String z2 = pm.z2(null, this.w0.b);
                if (TextUtils.isEmpty(z2)) {
                    return 2;
                }
                this.o0 = RLottieNative.b(z2, this.e, (int[]) this.w0.d, this.x);
                this.d = false;
                return 1;
            }
            return 1;
        }
        return 2;
    }

    public final boolean f() {
        if (this.u0) {
            if (this.D0 == null && !this.p0) {
                return false;
            }
            return true;
        } else if (this.o0 == null && !this.d) {
            return false;
        } else {
            return true;
        }
    }

    public final void finalize() {
        try {
            y(false);
        } finally {
            super.finalize();
        }
    }

    public final void g() {
        sy4 sy4Var = new sy4(this, (byte) 7);
        Typeface typeface = pm.a;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            pm.h3(sy4Var);
        } else {
            sy4Var.run();
        }
    }

    @Override
    public final int getIntrinsicHeight() {
        return this.c;
    }

    @Override
    public final int getIntrinsicWidth() {
        return this.b;
    }

    @Override
    public final int getMinimumHeight() {
        return this.c;
    }

    @Override
    public final int getMinimumWidth() {
        return this.b;
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    public final void h() {
        float f;
        if (this.m0 && !this.N0) {
            if (!this.Q0) {
                float f2 = this.e[1];
                if (this.f0) {
                    f = 2.0f;
                } else {
                    f = 1.0f;
                }
                int round = Math.round((f2 / f) * this.J);
                if (round > 0) {
                    if (this.e[0] != 1 || this.N != 0) {
                        this.Q0 = true;
                        this.M0 = 0;
                        sh2.e().b(this.O0, round);
                        t();
                    }
                }
            }
        } else if (this.Q0) {
            this.Q0 = false;
            this.M0 = 0;
            sh2.e().g(this.O0);
        }
    }

    public final void i() {
        if (this.S != null) {
            V0.cancelRunnable(this.S);
            zl0.d();
            this.S = null;
        }
        if (!r() && this.V != null && this.T != null) {
            this.T = null;
            this.V = null;
        }
    }

    @Override
    public final boolean isRunning() {
        return this.m0;
    }

    public final void j() {
        if (!this.d0) {
            return;
        }
        this.d0 = false;
        if (!this.m0 && this.a0) {
            if (this.e0 <= 2) {
                this.e0 = 0;
            }
            this.R = false;
            this.b0 = false;
            if (!E()) {
                this.c0 = true;
            }
        }
        t();
    }

    public void l() {
        if (this.Z) {
            i();
            if (this.T == null && this.S == null && this.o0 != null) {
                z(true);
            }
        }
        if ((this.o0 == null || this.p0) && this.D0 == null) {
            A();
            return;
        }
        this.X = true;
        if (!r()) {
            stop();
        }
        if (this.m0) {
            E();
        }
    }

    public final void m(Canvas canvas, Paint paint, long j) {
        if (f() && !this.Z) {
            R(j);
            RectF rectF = this.l0;
            if (paint == null) {
                paint = getPaint();
            }
            if (paint.getAlpha() != 0 && !this.r0 && this.U != null) {
                rectF.set(getBounds());
                if (this.j0) {
                    this.h0 = rectF.width() / this.b;
                    this.i0 = rectF.height() / this.c;
                    boolean z = false;
                    this.j0 = false;
                    this.k0 = (Math.abs(rectF.width() - ((float) this.b)) >= ((float) pm.M(1.0f)) || Math.abs(rectF.height() - ((float) this.c)) >= ((float) pm.M(1.0f))) ? true : true;
                }
                if (!this.k0) {
                    canvas.drawBitmap(this.U, rectF.left, rectF.top, paint);
                    return;
                }
                canvas.save();
                canvas.translate(rectF.left, rectF.top);
                canvas.scale(this.h0, this.i0);
                canvas.drawBitmap(this.U, 0.0f, 0.0f, paint);
                canvas.restore();
            }
        }
    }

    public final long n() {
        int[] iArr = this.e;
        return (iArr[0] / iArr[1]) * 1000.0f;
    }

    public final int o() {
        return this.e[0];
    }

    @Override
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.j0 = true;
    }

    public final float p() {
        return this.e0 / this.e[0];
    }

    public final boolean q() {
        if (!this.n0) {
            if ((this.U != null || this.V != null) && !this.r0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean r() {
        if (this.K0.isEmpty()) {
            WeakReference weakReference = this.J0;
            if ((weakReference == null || weakReference.get() == null) && getCallback() == null) {
                return false;
            }
            return true;
        }
        return true;
    }

    public boolean s() {
        if (this.U == null || this.e[0] != 1) {
            return false;
        }
        return true;
    }

    @Override
    public final void start() {
        if (!this.m0) {
            if ((this.O < 2 || this.Q == 0) && this.f != this.e0) {
                this.m0 = true;
                this.N0 = false;
                if (this.q0) {
                    this.r0 = true;
                    if (this.T != null) {
                        this.s0 = true;
                    }
                }
                E();
                t();
                g();
            }
        }
    }

    @Override
    public final void stop() {
        this.m0 = false;
        g();
    }

    public final void t() {
        View view;
        if (!this.n0) {
            Iterator it = this.K0.iterator();
            while (it.hasNext()) {
                ((ImageReceiver) it.next()).invalidate();
            }
            WeakReference weakReference = this.J0;
            if (weakReference != null) {
                view = (View) weakReference.get();
            } else {
                view = null;
            }
            if (view != null) {
                view.invalidate();
            }
            if (getCallback() != null) {
                invalidateSelf();
            }
        }
    }

    public final boolean u() {
        if (this.S != null) {
            return true;
        }
        return false;
    }

    public boolean v() {
        return true;
    }

    public final boolean w() {
        if (this.e0 != this.e[0] - 1) {
            return false;
        }
        return true;
    }

    public int x(Bitmap bitmap, boolean z) {
        RLottieNative b;
        int i;
        int c;
        zl0 zl0Var;
        RLottieNative rLottieNative = this.o0;
        if (rLottieNative != null) {
            try {
                if (!this.w.isEmpty() || this.r != null) {
                    this.x.putAll(this.w);
                    int[] iArr = this.r;
                    if (iArr != null) {
                        this.w0.d = (int[]) iArr.clone();
                    }
                    hj7 hj7Var = this.w0;
                    File file = (File) hj7Var.e;
                    if (file != null) {
                        String absolutePath = file.getAbsolutePath();
                        hj7 hj7Var2 = this.w0;
                        b = RLottieNative.a(absolutePath, hj7Var2.c, this.e, (int[]) hj7Var2.d, hj7Var2.a, this.x);
                    } else {
                        int i2 = hj7Var.b;
                        if (i2 != 0 && hj7Var.c == null) {
                            String z2 = pm.z2(null, i2);
                            if (!TextUtils.isEmpty(z2)) {
                                hj7 hj7Var3 = this.w0;
                                hj7Var3.c = z2;
                                b = RLottieNative.b(z2, this.e, (int[]) hj7Var3.d, this.x);
                            }
                        } else {
                            b = RLottieNative.b(hj7Var.c, this.e, (int[]) hj7Var.d, this.x);
                        }
                    }
                    if (b != null) {
                        this.o0 = b;
                        rLottieNative.d();
                        this.w.clear();
                        this.r = null;
                    }
                }
            } catch (Exception unused) {
            }
        }
        RLottieNative rLottieNative2 = this.o0;
        if (this.f0) {
            i = 2;
        } else {
            i = 1;
        }
        if (this.u0 && (zl0Var = this.D0) != null) {
            c = 0;
            try {
                c = zl0Var.g(this.e0 / i, bitmap);
                if (!this.D0.h() && this.G0 && this.o0 != null) {
                    this.o0.d();
                    this.o0 = null;
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        } else {
            c = rLottieNative2.c(this.e0, bitmap, z);
        }
        zl0 zl0Var2 = this.D0;
        if (zl0Var2 != null && zl0Var2.h()) {
            if (!this.F0) {
                this.F0 = true;
                pm.h3(this.A0);
            }
            c = -1;
            if (this.G0) {
                if (this.o0 == null) {
                    String file2 = ((File) this.w0.e).toString();
                    hj7 hj7Var4 = this.w0;
                    this.o0 = RLottieNative.a(file2, hj7Var4.c, null, (int[]) hj7Var4.d, hj7Var4.a, this.x);
                }
                if (this.o0 != null) {
                    c = this.o0.c(this.e0, bitmap, z);
                }
            }
        }
        if (c < 0) {
            return 2;
        }
        return 1;
    }

    public void y(boolean z) {
        this.m0 = false;
        this.n0 = true;
        g();
        i();
        if (this.T == null && this.S == null && !this.z0) {
            z(z);
            zl0 zl0Var = this.D0;
            if (zl0Var != null) {
                RandomAccessFile randomAccessFile = zl0Var.s;
                if (randomAccessFile != null) {
                    try {
                        randomAccessFile.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    zl0Var.s = null;
                }
                zl0Var.r = true;
                this.D0 = null;
            }
            A();
            return;
        }
        this.Z = true;
    }

    public void z(boolean z) {
        RLottieNative rLottieNative = this.o0;
        this.o0 = null;
        if (rLottieNative != null) {
            nv8 nv8Var = new nv8(rLottieNative, (byte) 15);
            if (z) {
                vq3.a(nv8Var);
            } else {
                Utilities.e.b(nv8Var);
            }
        }
    }

    public a79(int i, int i2) {
        this.e = new int[3];
        this.f = -1;
        this.s = new HashMap();
        this.w = new HashMap();
        this.x = new HashMap();
        this.H = false;
        this.I = true;
        this.J = 1.0f;
        this.O = (byte) 1;
        this.P = -1;
        this.h0 = 1.0f;
        this.i0 = 1.0f;
        this.l0 = new RectF();
        this.x0 = new sy4(this, (byte) 2);
        this.y0 = new sy4(this, (byte) 3);
        this.A0 = new sy4(this, (byte) 4);
        this.B0 = new sy4(this, (byte) 5);
        this.H0 = new sy4(this, (byte) 6);
        this.K0 = new ed9(0, true);
        this.O0 = new sn(this, (byte) 2);
        this.b = i;
        this.c = i2;
        this.K = false;
    }

    public a79(int i, int i2, int i3) {
        this(i, i2, i3, true, null);
    }

    public a79(int i, int i2, int i3, boolean z, int[] iArr) {
        long j;
        this.e = new int[3];
        this.f = -1;
        this.s = new HashMap();
        this.w = new HashMap();
        this.x = new HashMap();
        boolean z2 = false;
        this.H = false;
        this.I = true;
        this.J = 1.0f;
        this.O = (byte) 1;
        this.P = -1;
        this.h0 = 1.0f;
        this.i0 = 1.0f;
        this.l0 = new RectF();
        this.x0 = new sy4(this, (byte) 2);
        this.y0 = new sy4(this, (byte) 3);
        this.A0 = new sy4(this, (byte) 4);
        this.B0 = new sy4(this, (byte) 5);
        this.H0 = new sy4(this, (byte) 6);
        this.K0 = new ed9(0, true);
        this.O0 = new sn(this, (byte) 2);
        this.b = i2;
        this.c = i3;
        this.O = (byte) 0;
        getPaint().setFlags(2);
        ?? obj = new Object();
        this.w0 = obj;
        obj.d = iArr == null ? null : (int[]) iArr.clone();
        long[] jArr = og9.a;
        int length = jArr.length - 1;
        int i4 = 0;
        while (true) {
            if (i4 > length) {
                j = -1;
                break;
            }
            int i5 = (i4 + length) >>> 1;
            j = jArr[i5];
            int i6 = (int) (j >>> 32);
            if (i6 >= i) {
                if (i6 <= i) {
                    break;
                }
                length = i5 - 1;
            } else {
                i4 = i5 + 1;
            }
        }
        if (j != -1) {
            this.d = true;
            this.w0.b = i;
            boolean z3 = (8388608 & j) != 0;
            this.K = z3;
            int[] iArr2 = this.e;
            iArr2[0] = (int) (8388607 & j);
            iArr2[1] = (int) ((j >>> 24) & 255);
            z2 = z3;
        } else {
            this.K = false;
            String z22 = pm.z2(null, i);
            if (TextUtils.isEmpty(z22)) {
                this.w0 = null;
                return;
            }
            hj7 hj7Var = this.w0;
            hj7Var.c = z22;
            this.o0 = RLottieNative.b(z22, this.e, (int[]) hj7Var.d, this.x);
        }
        if (z2) {
            setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        if (z) {
            F(true);
        }
    }
}
