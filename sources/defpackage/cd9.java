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
public class cd9 extends BitmapDrawable implements Animatable, ll0 {
    public static final AtomicInteger O0 = new AtomicInteger();
    public static final AtomicInteger P0 = new AtomicInteger();
    public static final ExecutorService Q0 = Executors.newFixedThreadPool(4, new g40((byte) 5));
    public static final ExecutorService R0 = Executors.newFixedThreadPool(2, new g40((byte) 6));
    public static volatile xr3 S0;
    public nl0 A0;
    public int B0;
    public boolean C0;
    public boolean D0;
    public boolean E;
    public final Runnable E0;
    public boolean F;
    public int F0;
    public float G;
    public WeakReference G0;
    public final boolean H;
    public final oj9 H0;
    public WeakReference I;
    public RLottieNative I0;
    public int J;
    public int J0;
    public byte K;
    public volatile boolean K0;
    public byte L;
    public final en L0;
    public int M;
    public boolean M0;
    public int N;
    public boolean N0;
    public volatile boolean O;
    public m05 P;
    public Runnable Q;
    public volatile Bitmap R;
    public volatile Bitmap S;
    public volatile Bitmap T;
    public boolean U;
    public CountDownLatch V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public boolean a;
    public boolean a0;
    public final int b;
    public int b0;
    public final int c;
    public boolean c0;
    public boolean d;
    public final boolean d0;
    public final int[] e;
    public float e0;
    public int f;
    public float f0;
    public boolean g0;
    public boolean h;
    public boolean h0;
    public final RectF i0;
    public volatile boolean j0;
    public volatile boolean k0;
    public volatile RLottieNative l0;
    public final boolean m0;
    public int[] n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public final File q0;
    public int[] r;
    public final boolean r0;
    public final HashMap s;
    public Runnable s0;
    public final on7 t0;
    public final Runnable u0;
    public final Runnable v0;
    public final HashMap w;
    public boolean w0;
    public final HashMap x;
    public final Runnable x0;
    public HashMap y;
    public final Runnable y0;
    public Runnable z0;

    public cd9(java.io.File r22, java.lang.String r23, int r24, int r25, defpackage.kl0 r26, boolean r27, int r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cd9.<init>(java.io.File, java.lang.String, int, int, kl0, boolean, int, boolean):void");
    }

    public static void k() {
        if (S0 != null) {
            return;
        }
        synchronized (cd9.class) {
            if (S0 == null) {
                S0 = new xr3("cache generator queue", true);
            }
        }
    }

    public final void A() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.R);
        arrayList.add(this.T);
        arrayList.add(this.S);
        this.S = null;
        this.R = null;
        this.T = null;
        bm.B2(arrayList);
        if (this.s0 != null) {
            this.s0 = null;
        }
    }

    public final void B(ImageReceiver imageReceiver) {
        View view;
        this.H0.remove(imageReceiver);
        if (this.A0 != null && S0 != null && this.P != null) {
            WeakReference weakReference = this.G0;
            if (weakReference != null) {
                view = (View) weakReference.get();
            } else {
                view = null;
            }
            if (this.H0.isEmpty() && getCallback() == null) {
                if (view == null || !view.isAttachedToWindow()) {
                    if (this.P != null) {
                        S0.cancelRunnable(this.P);
                        nl0.d();
                        this.P = null;
                    }
                    this.w0 = false;
                    this.C0 = false;
                }
            }
        }
    }

    public final void C() {
        if (!this.a0 && !this.j0 && this.X) {
            if (this.b0 <= 2) {
                this.b0 = 0;
            }
            this.O = false;
            this.Y = false;
            if (!E()) {
                this.Z = true;
            }
        }
        t();
    }

    public final boolean D(boolean z) {
        if (!z && ((this.L < 2 || this.N == 0) && this.M < 0)) {
            return false;
        }
        this.N = 0;
        this.L = (byte) 2;
        start();
        return true;
    }

    public final boolean E() {
        ExecutorService executorService;
        if (this.Q == null && this.S == null && f() && !s() && !this.W && !this.k0) {
            if (this.j0 || (this.X && !this.Y)) {
                if (!this.w0 || this.D0) {
                    if (!this.s.isEmpty()) {
                        this.w.putAll(this.s);
                        this.s.clear();
                    }
                    int[] iArr = this.n;
                    if (iArr != null) {
                        this.r = iArr;
                        this.n = null;
                    }
                    Runnable runnable = this.E0;
                    this.Q = runnable;
                    if (this.c0) {
                        executorService = R0;
                    } else {
                        executorService = Q0;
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
        this.X = true;
        E();
    }

    public final void G(int i) {
        if (this.L == 2 && i == 3 && this.b0 != 0) {
            return;
        }
        this.L = i;
    }

    public final void H() {
        J(85, false, false);
    }

    public final void I(int i) {
        J(i, true, false);
    }

    public final void J(int i, boolean z, boolean z2) {
        if (i >= 0 && i <= this.e[0]) {
            if (this.b0 != i || z2) {
                this.b0 = i;
                this.O = false;
                this.Y = false;
                if (this.n0) {
                    this.o0 = true;
                    if (this.Q != null) {
                        this.p0 = true;
                    }
                }
                if ((!z || z2) && this.U && this.S != null) {
                    this.T = this.S;
                    this.S = null;
                    this.Q = null;
                    this.U = false;
                }
                if (!z && this.Q == null) {
                    this.V = new CountDownLatch(1);
                }
                if (z2 && !this.j0) {
                    this.j0 = true;
                    g();
                }
                if (E()) {
                    if (!z) {
                        try {
                            this.V.await();
                        } catch (Exception e) {
                            zf4.g(e, true);
                        }
                        this.V = null;
                    }
                } else {
                    this.Z = true;
                }
                invalidateSelf();
            }
        }
    }

    public final void K(boolean z) {
        WeakReference weakReference;
        Runnable runnable;
        WeakReference weakReference2;
        this.T = this.R;
        this.R = this.S;
        this.S = null;
        this.M0 = false;
        if (this.K == 2 && (weakReference2 = this.I) != null && this.b0 - 1 >= this.J) {
            Runnable runnable2 = (Runnable) weakReference2.get();
            if (runnable2 != null) {
                runnable2.run();
            }
            this.I = null;
        }
        if (this.O || (this.M == 0 && this.L == 1)) {
            stop();
        }
        this.Q = null;
        if (this.p0) {
            this.p0 = false;
        } else if (this.o0) {
            this.o0 = false;
        }
        this.Y = true;
        this.U = false;
        if (z && this.Z) {
            this.Y = false;
            this.Z = false;
        }
        if (this.K == 0 && (weakReference = this.I) != null && this.b0 >= this.J && (runnable = (Runnable) weakReference.get()) != null) {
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
        this.G0 = new WeakReference(view);
    }

    public final void O(int i, Runnable runnable) {
        if (runnable != null) {
            this.I = new WeakReference(runnable);
            this.J = i;
        } else if (this.I != null) {
            this.I = null;
        }
    }

    public final void P(boolean r3, float r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cd9.P(boolean, float):void");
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
        this.J0 = 0;
        if (this.K0) {
            this.K0 = false;
            g();
        }
        if (!this.M0 && (this.j0 || !this.X)) {
            z = false;
        } else {
            z = true;
        }
        if (this.j0) {
            if (this.R == null && this.S == null) {
                E();
            } else if (this.S != null) {
                if (this.R == null || (z && !this.a)) {
                    HashMap hashMap = this.y;
                    if (hashMap != null && this.F && (num = (Integer) hashMap.get(Integer.valueOf(this.b0 - 1))) != null) {
                        try {
                            Activity activity = LaunchActivity.L1;
                            if (activity == null) {
                                activity = BubbleActivity.b0;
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
        } else if ((this.Z || (this.X && z)) && this.S != null) {
            K(true);
        }
    }

    @Override
    public final int a(Bitmap bitmap) {
        int i;
        RLottieNative rLottieNative = this.I0;
        if (rLottieNative != null) {
            int i2 = this.B0;
            if (i2 >= rLottieNative.a[0]) {
                return 0;
            }
            if (this.c0) {
                i = 2;
            } else {
                i = 1;
            }
            if (rLottieNative.c(i2, bitmap, true) == -5) {
                return -1;
            }
            this.B0 += i;
            return 1;
        }
        return -1;
    }

    @Override
    public final void b() {
        String str;
        File file;
        on7 on7Var = this.t0;
        File file2 = (File) on7Var.e;
        int[] iArr = null;
        if (file2 != null) {
            str = file2.toString();
        } else {
            str = null;
        }
        String str2 = on7Var.c;
        if (this.d0) {
            iArr = this.e;
        }
        RLottieNative a = RLottieNative.a(str, str2, iArr, (int[]) on7Var.d, on7Var.a, this.x);
        this.I0 = a;
        this.B0 = 0;
        if (a == null && (file = this.q0) != null) {
            file.delete();
        }
    }

    @Override
    public final void c() {
        RLottieNative rLottieNative = this.I0;
        if (rLottieNative != null) {
            rLottieNative.d();
            this.I0 = null;
        }
    }

    public void d() {
        int i;
        if (this.c0) {
            i = 2;
        } else {
            i = 1;
        }
        int i2 = this.f;
        if (i2 >= 0 && this.h) {
            int i3 = this.b0;
            if (i3 > i2) {
                int i4 = i3 - i;
                if (i4 >= i2) {
                    this.b0 = i4;
                    this.O = false;
                    return;
                }
                this.O = true;
                Runnable runnable = this.s0;
                if (runnable != null) {
                    runnable.run();
                    this.s0 = null;
                    return;
                }
                return;
            }
            int i5 = i3 + i;
            if (i5 < i2) {
                this.b0 = i5;
                this.O = false;
                return;
            }
            this.O = true;
            Runnable runnable2 = this.s0;
            if (runnable2 != null) {
                runnable2.run();
                this.s0 = null;
                return;
            }
            return;
        }
        int i6 = this.b0 + i;
        if (i2 < 0) {
            i2 = this.e[0];
        }
        byte b = this.L;
        if (i6 < i2) {
            if (b == 3) {
                this.O = true;
                this.N++;
                return;
            }
            this.b0 = i6;
            this.O = false;
        } else if (b == 1) {
            this.b0 = 0;
            this.O = false;
            if (this.E) {
                this.y = null;
                this.E = false;
            }
            int i7 = this.M;
            if (i7 > 0) {
                this.M = i7 - 1;
            }
        } else if (b == 2) {
            this.b0 = 0;
            this.O = true;
            this.N++;
            if (this.E) {
                this.y = null;
                this.E = false;
            }
        } else {
            this.O = true;
            Runnable runnable3 = this.s0;
            if (runnable3 != null) {
                runnable3.run();
                this.s0 = null;
            }
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        m(canvas, null, 0L);
    }

    public int e() {
        if (this.k0) {
            return 3;
        }
        if (f()) {
            if (this.l0 == null && this.d) {
                String z2 = bm.z2(null, this.t0.b);
                if (TextUtils.isEmpty(z2)) {
                    return 2;
                }
                this.l0 = RLottieNative.b(z2, this.e, (int[]) this.t0.d, this.x);
                this.d = false;
                return 1;
            }
            return 1;
        }
        return 2;
    }

    public final boolean f() {
        if (this.r0) {
            if (this.A0 == null && !this.m0) {
                return false;
            }
            return true;
        } else if (this.l0 == null && !this.d) {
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
        m05 m05Var = new m05(this, (byte) 7);
        Typeface typeface = bm.a;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            bm.g3(m05Var);
        } else {
            m05Var.run();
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
        if (this.j0 && !this.K0) {
            if (!this.N0) {
                float f2 = this.e[1];
                if (this.c0) {
                    f = 2.0f;
                } else {
                    f = 1.0f;
                }
                int round = Math.round((f2 / f) * this.G);
                if (round > 0) {
                    if (this.e[0] != 1 || this.K != 0) {
                        this.N0 = true;
                        this.J0 = 0;
                        tj2.e().b(this.L0, round);
                        t();
                    }
                }
            }
        } else if (this.N0) {
            this.N0 = false;
            this.J0 = 0;
            tj2.e().g(this.L0);
        }
    }

    public final void i() {
        if (this.P != null) {
            S0.cancelRunnable(this.P);
            nl0.d();
            this.P = null;
        }
        if (!r() && this.S != null && this.Q != null) {
            this.Q = null;
            this.S = null;
        }
    }

    @Override
    public final boolean isRunning() {
        return this.j0;
    }

    public final void j() {
        if (!this.a0) {
            return;
        }
        this.a0 = false;
        if (!this.j0 && this.X) {
            if (this.b0 <= 2) {
                this.b0 = 0;
            }
            this.O = false;
            this.Y = false;
            if (!E()) {
                this.Z = true;
            }
        }
        t();
    }

    public void l() {
        if (this.W) {
            i();
            if (this.Q == null && this.P == null && this.l0 != null) {
                z(true);
            }
        }
        if ((this.l0 == null || this.m0) && this.A0 == null) {
            A();
            return;
        }
        this.U = true;
        if (!r()) {
            stop();
        }
        if (this.j0) {
            E();
        }
    }

    public final void m(Canvas canvas, Paint paint, long j) {
        if (f() && !this.W) {
            R(j);
            RectF rectF = this.i0;
            if (paint == null) {
                paint = getPaint();
            }
            if (paint.getAlpha() != 0 && !this.o0 && this.R != null) {
                rectF.set(getBounds());
                if (this.g0) {
                    this.e0 = rectF.width() / this.b;
                    this.f0 = rectF.height() / this.c;
                    boolean z = false;
                    this.g0 = false;
                    this.h0 = (Math.abs(rectF.width() - ((float) this.b)) >= ((float) bm.M(1.0f)) || Math.abs(rectF.height() - ((float) this.c)) >= ((float) bm.M(1.0f))) ? true : true;
                }
                if (!this.h0) {
                    canvas.drawBitmap(this.R, rectF.left, rectF.top, paint);
                    return;
                }
                canvas.save();
                canvas.translate(rectF.left, rectF.top);
                canvas.scale(this.e0, this.f0);
                canvas.drawBitmap(this.R, 0.0f, 0.0f, paint);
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
        this.g0 = true;
    }

    public final float p() {
        return this.b0 / this.e[0];
    }

    public final boolean q() {
        if (!this.k0) {
            if ((this.R != null || this.S != null) && !this.o0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean r() {
        if (this.H0.isEmpty()) {
            WeakReference weakReference = this.G0;
            if ((weakReference == null || weakReference.get() == null) && getCallback() == null) {
                return false;
            }
            return true;
        }
        return true;
    }

    public boolean s() {
        if (this.R == null || this.e[0] != 1) {
            return false;
        }
        return true;
    }

    @Override
    public final void start() {
        if (!this.j0) {
            if ((this.L < 2 || this.N == 0) && this.f != this.b0) {
                this.j0 = true;
                this.K0 = false;
                if (this.n0) {
                    this.o0 = true;
                    if (this.Q != null) {
                        this.p0 = true;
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
        this.j0 = false;
        g();
    }

    public final void t() {
        View view;
        if (!this.k0) {
            Iterator it = this.H0.iterator();
            while (it.hasNext()) {
                ((ImageReceiver) it.next()).invalidate();
            }
            WeakReference weakReference = this.G0;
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
        if (this.P != null) {
            return true;
        }
        return false;
    }

    public boolean v() {
        return true;
    }

    public final boolean w() {
        if (this.b0 != this.e[0] - 1) {
            return false;
        }
        return true;
    }

    public int x(Bitmap bitmap, boolean z) {
        RLottieNative b;
        int i;
        int c;
        nl0 nl0Var;
        RLottieNative rLottieNative = this.l0;
        if (rLottieNative != null) {
            try {
                if (!this.w.isEmpty() || this.r != null) {
                    this.x.putAll(this.w);
                    int[] iArr = this.r;
                    if (iArr != null) {
                        this.t0.d = (int[]) iArr.clone();
                    }
                    on7 on7Var = this.t0;
                    File file = (File) on7Var.e;
                    if (file != null) {
                        String absolutePath = file.getAbsolutePath();
                        on7 on7Var2 = this.t0;
                        b = RLottieNative.a(absolutePath, on7Var2.c, this.e, (int[]) on7Var2.d, on7Var2.a, this.x);
                    } else {
                        int i2 = on7Var.b;
                        if (i2 != 0 && on7Var.c == null) {
                            String z2 = bm.z2(null, i2);
                            if (!TextUtils.isEmpty(z2)) {
                                on7 on7Var3 = this.t0;
                                on7Var3.c = z2;
                                b = RLottieNative.b(z2, this.e, (int[]) on7Var3.d, this.x);
                            }
                        } else {
                            b = RLottieNative.b(on7Var.c, this.e, (int[]) on7Var.d, this.x);
                        }
                    }
                    if (b != null) {
                        this.l0 = b;
                        rLottieNative.d();
                        this.w.clear();
                        this.r = null;
                    }
                }
            } catch (Exception unused) {
            }
        }
        RLottieNative rLottieNative2 = this.l0;
        if (this.c0) {
            i = 2;
        } else {
            i = 1;
        }
        if (this.r0 && (nl0Var = this.A0) != null) {
            c = 0;
            try {
                c = nl0Var.g(this.b0 / i, bitmap);
                if (!this.A0.h() && this.D0 && this.l0 != null) {
                    this.l0.d();
                    this.l0 = null;
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        } else {
            c = rLottieNative2.c(this.b0, bitmap, z);
        }
        nl0 nl0Var2 = this.A0;
        if (nl0Var2 != null && nl0Var2.h()) {
            if (!this.C0) {
                this.C0 = true;
                bm.g3(this.x0);
            }
            c = -1;
            if (this.D0) {
                if (this.l0 == null) {
                    String file2 = ((File) this.t0.e).toString();
                    on7 on7Var4 = this.t0;
                    this.l0 = RLottieNative.a(file2, on7Var4.c, null, (int[]) on7Var4.d, on7Var4.a, this.x);
                }
                if (this.l0 != null) {
                    c = this.l0.c(this.b0, bitmap, z);
                }
            }
        }
        if (c < 0) {
            return 2;
        }
        return 1;
    }

    public void y(boolean z) {
        this.j0 = false;
        this.k0 = true;
        g();
        i();
        if (this.Q == null && this.P == null && !this.w0) {
            z(z);
            nl0 nl0Var = this.A0;
            if (nl0Var != null) {
                RandomAccessFile randomAccessFile = nl0Var.s;
                if (randomAccessFile != null) {
                    try {
                        randomAccessFile.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    nl0Var.s = null;
                }
                nl0Var.r = true;
                this.A0 = null;
            }
            A();
            return;
        }
        this.W = true;
    }

    public void z(boolean z) {
        RLottieNative rLottieNative = this.l0;
        this.l0 = null;
        if (rLottieNative != null) {
            j69 j69Var = new j69(rLottieNative, (byte) 6);
            if (z) {
                yr3.a(j69Var);
            } else {
                Utilities.e.b(j69Var);
            }
        }
    }

    public cd9(int i, int i2) {
        this.e = new int[3];
        this.f = -1;
        this.s = new HashMap();
        this.w = new HashMap();
        this.x = new HashMap();
        this.E = false;
        this.F = true;
        this.G = 1.0f;
        this.L = (byte) 1;
        this.M = -1;
        this.e0 = 1.0f;
        this.f0 = 1.0f;
        this.i0 = new RectF();
        this.u0 = new m05(this, (byte) 2);
        this.v0 = new m05(this, (byte) 3);
        this.x0 = new m05(this, (byte) 4);
        this.y0 = new m05(this, (byte) 5);
        this.E0 = new m05(this, (byte) 6);
        this.H0 = new oj9(0, true);
        this.L0 = new en(this, (byte) 2);
        this.b = i;
        this.c = i2;
        this.H = false;
    }

    public cd9(int i, int i2, int i3) {
        this(i, i2, i3, true, null);
    }

    public cd9(int i, int i2, int i3, boolean z, int[] iArr) {
        long j;
        this.e = new int[3];
        this.f = -1;
        this.s = new HashMap();
        this.w = new HashMap();
        this.x = new HashMap();
        boolean z2 = false;
        this.E = false;
        this.F = true;
        this.G = 1.0f;
        this.L = (byte) 1;
        this.M = -1;
        this.e0 = 1.0f;
        this.f0 = 1.0f;
        this.i0 = new RectF();
        this.u0 = new m05(this, (byte) 2);
        this.v0 = new m05(this, (byte) 3);
        this.x0 = new m05(this, (byte) 4);
        this.y0 = new m05(this, (byte) 5);
        this.E0 = new m05(this, (byte) 6);
        this.H0 = new oj9(0, true);
        this.L0 = new en(this, (byte) 2);
        this.b = i2;
        this.c = i3;
        this.L = (byte) 0;
        getPaint().setFlags(2);
        ?? obj = new Object();
        this.t0 = obj;
        obj.d = iArr == null ? null : (int[]) iArr.clone();
        long[] jArr = zm9.a;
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
            this.t0.b = i;
            boolean z3 = (8388608 & j) != 0;
            this.H = z3;
            int[] iArr2 = this.e;
            iArr2[0] = (int) (8388607 & j);
            iArr2[1] = (int) ((j >>> 24) & 255);
            z2 = z3;
        } else {
            this.H = false;
            String z22 = bm.z2(null, i);
            if (TextUtils.isEmpty(z22)) {
                this.t0 = null;
                return;
            }
            on7 on7Var = this.t0;
            on7Var.c = z22;
            this.l0 = RLottieNative.b(z22, this.e, (int[]) on7Var.d, this.x);
        }
        if (z2) {
            setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        if (z) {
            F(true);
        }
    }
}
