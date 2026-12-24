package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.os.Looper;
import android.view.View;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import org.telegram.messenger.AnimatedFileDrawableStream;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.AnimatedFileNative;
public final class fn extends BitmapDrawable implements Animatable, ll0 {
    public static final float[] U0 = new float[8];
    public static final ScheduledThreadPoolExecutor V0 = new ScheduledThreadPoolExecutor(8, new ThreadPoolExecutor.DiscardPolicy());
    public static final PorterDuffXfermode W0 = new PorterDuffXfermode(PorterDuff.Mode.SRC);
    public final dn A0;
    public boolean B0;
    public dn C0;
    public final dn D0;
    public boolean E;
    public final dn E0;
    public boolean F;
    public int F0;
    public boolean G;
    public final dn G0;
    public final File H;
    public final dn H0;
    public final long I;
    public dn I0;
    public final boolean J;
    public boolean J0;
    public final int K;
    public long K0;
    public boolean L;
    public Bitmap L0;
    public volatile long M;
    public AnimatedFileNative M0;
    public volatile long N;
    public int N0;
    public boolean O;
    public int O0;
    public int P;
    public int P0;
    public boolean Q;
    public volatile boolean Q0;
    public final Object R;
    public final en R0;
    public boolean S;
    public boolean S0;
    public final RectF T;
    public boolean T0;
    public final int[] U;
    public int[] V;
    public final Matrix W;
    private final Path X;
    public float Y;
    public float Z;
    public boolean a;
    public boolean a0;
    public boolean b;
    public final RectF b0;
    public int c;
    public volatile boolean c0;
    public final int[] d;
    public volatile boolean d0;
    public dn e;
    public volatile AnimatedFileNative e0;
    public boolean f;
    public boolean f0;
    public xr3 g0;
    public final ArrayList h;
    public float h0;
    public float i0;
    public int j0;
    public int k0;
    public final boolean l0;
    public final boolean m0;
    public cn n;
    public float n0;
    public boolean o0;
    public final TLRPC.Document p0;
    public WeakReference q0;
    public cn r;
    public final oj9 r0;
    public cn s;
    public final oj9 s0;
    public AnimatedFileDrawableStream t0;
    public boolean u0;
    public boolean v0;
    public cn w;
    public boolean w0;
    public boolean x;
    public int x0;
    public boolean y;
    public final nl0 y0;
    public p40 z0;

    public fn(java.io.File r19, boolean r20, long r21, int r23, org.telegram.tgnet.TLRPC.Document r24, defpackage.gu5 r25, java.lang.Object r26, long r27, int r29, boolean r30, int r31, int r32, defpackage.kl0 r33, int r34, boolean r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fn.<init>(java.io.File, boolean, long, int, org.telegram.tgnet.TLRPC$Document, gu5, java.lang.Object, long, int, boolean, int, int, kl0, int, boolean):void");
    }

    public final void A(boolean z) {
        this.w0 = z;
        if (z) {
            this.b = false;
        }
    }

    public final void B(int[] iArr) {
        boolean isEmpty = this.r0.isEmpty();
        int[] iArr2 = this.U;
        if (!isEmpty) {
            int[] iArr3 = this.V;
            if (iArr3 == null) {
                iArr3 = new int[4];
                this.V = iArr3;
            }
            System.arraycopy(iArr2, 0, iArr3, 0, iArr3.length);
        }
        for (int i = 0; i < 4; i++) {
            if (!this.v0 && iArr[i] != iArr2[i]) {
                this.v0 = true;
            }
            iArr2[i] = iArr[i];
        }
    }

    public final void C(long j, long j2) {
        this.h0 = ((float) j) / 1000.0f;
        this.i0 = ((float) j2) / 1000.0f;
        if (j >= 0 && o() < j) {
            y(j, true, false);
        }
    }

    public final void D(long j) {
        boolean z;
        this.P0 = 0;
        if (this.Q0) {
            this.Q0 = false;
            dn dnVar = new dn(this, (byte) 0);
            Typeface typeface = bm.a;
            if (Looper.myLooper() != Looper.getMainLooper()) {
                bm.g3(dnVar);
            } else {
                dnVar.run();
            }
        }
        if (!this.S0 && (this.c0 || !this.E)) {
            z = false;
        } else {
            z = true;
        }
        if (this.c0) {
            cn cnVar = this.n;
            if (cnVar == null && this.r == null) {
                x(false);
            } else if (this.r != null) {
                if (cnVar == null || (z && !this.a && this.N < 0)) {
                    cn cnVar2 = this.n;
                    if (cnVar2 != null) {
                        this.h.add(cnVar2);
                    }
                    this.n = this.r;
                    this.r = this.s;
                    this.s = null;
                    this.S0 = false;
                    x(false);
                }
            }
        } else if (!this.c0 && this.E && z && this.r != null) {
            cn cnVar3 = this.n;
            if (cnVar3 != null) {
                this.h.add(cnVar3);
            }
            this.n = this.r;
            this.r = this.s;
            this.s = null;
            this.S0 = false;
            x(false);
        }
    }

    public final void E() {
        int i;
        int i2;
        int[] iArr;
        int i3;
        int i4;
        if (!this.o0 && (i = this.j0) > 0 && (i2 = this.k0) > 0 && (i3 = (iArr = this.d)[0]) > 0 && (i4 = iArr[1]) > 0) {
            float max = Math.max(i2 / i3, i / i4);
            this.n0 = max;
            if (max > 0.0f && max <= 0.7d) {
                return;
            }
            this.n0 = 1.0f;
            return;
        }
        this.n0 = 1.0f;
    }

    @Override
    public final int a(android.graphics.Bitmap r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fn.a(android.graphics.Bitmap):int");
    }

    @Override
    public final void b() {
        this.M0 = AnimatedFileNative.a(this.H.getAbsolutePath(), this.d, this.K, this.I, this.t0, false);
    }

    @Override
    public final void c() {
        AnimatedFileNative animatedFileNative = this.M0;
        if (animatedFileNative != null) {
            animatedFileNative.f();
            this.M0 = null;
        }
    }

    public final void d() {
        int i;
        if (this.k0 == 0 && this.j0 == 0) {
            int[] iArr = this.d;
            int i2 = iArr[0];
            if (i2 <= 3000 && (i = iArr[1]) <= 3000) {
                if (i2 > 2200 || i > 2200) {
                    this.k0 = i2 / 2;
                    this.j0 = i / 2;
                    return;
                }
                return;
            }
            this.k0 = i2 / 4;
            this.j0 = iArr[1] / 4;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        l(canvas, System.currentTimeMillis());
    }

    public final void e(ImageReceiver imageReceiver) {
        if (imageReceiver != null && this.s0.add(imageReceiver) && this.c0) {
            x(false);
        }
        h();
    }

    public final void f(View view) {
        if (view != null) {
            this.r0.add(view);
        }
    }

    public final void finalize() {
        try {
            this.r0.clear();
            u();
        } finally {
            super.finalize();
        }
    }

    public final boolean g() {
        if (this.m0) {
            if (this.y0 == null) {
                return false;
            }
            return true;
        } else if (this.e0 == null && this.y) {
            return false;
        } else {
            return true;
        }
    }

    @Override
    public final int getIntrinsicHeight() {
        int i = 0;
        if (this.y) {
            int[] iArr = this.d;
            int i2 = iArr[2];
            if (i2 != 90 && i2 != 270) {
                i = iArr[1];
            } else {
                i = iArr[0];
            }
        }
        if (i == 0) {
            return bm.M(100.0f);
        }
        return (int) (i * this.n0);
    }

    @Override
    public final int getIntrinsicWidth() {
        int i = 0;
        if (this.y) {
            int[] iArr = this.d;
            int i2 = iArr[2];
            if (i2 != 90 && i2 != 270) {
                i = iArr[0];
            } else {
                i = iArr[1];
            }
        }
        if (i == 0) {
            return bm.M(100.0f);
        }
        return (int) (i * this.n0);
    }

    @Override
    public final int getMinimumHeight() {
        int i = 0;
        if (this.y) {
            int[] iArr = this.d;
            int i2 = iArr[2];
            if (i2 != 90 && i2 != 270) {
                i = iArr[1];
            } else {
                i = iArr[0];
            }
        }
        if (i == 0) {
            return bm.M(100.0f);
        }
        return i;
    }

    @Override
    public final int getMinimumWidth() {
        int i = 0;
        if (this.y) {
            int[] iArr = this.d;
            int i2 = iArr[2];
            if (i2 != 90 && i2 != 270) {
                i = iArr[0];
            } else {
                i = iArr[1];
            }
        }
        if (i == 0) {
            return bm.M(100.0f);
        }
        return i;
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    public final void h() {
        if (this.y0 != null) {
            boolean isEmpty = this.s0.isEmpty();
            dn dnVar = this.I0;
            if (isEmpty) {
                if (dnVar == null) {
                    dn dnVar2 = new dn(this, (byte) 3);
                    this.I0 = dnVar2;
                    bm.h3(dnVar2, 600L);
                }
            } else if (dnVar != null) {
                bm.r(dnVar);
                this.I0 = null;
            }
        }
    }

    public final void i() {
        int i;
        if (this.c0 && !this.Q0 && !this.f) {
            if (!this.T0 && (i = this.d[5]) > 0) {
                this.T0 = true;
                this.P0 = 0;
                tj2.e().b(this.R0, i);
            }
        } else if (this.T0) {
            this.T0 = false;
            this.P0 = 0;
            tj2.e().g(this.R0);
        }
    }

    @Override
    public final boolean isRunning() {
        return this.c0;
    }

    public final void j() {
        oj9 oj9Var = this.s0;
        Iterator it = oj9Var.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            ImageReceiver imageReceiver = (ImageReceiver) it.next();
            if (!imageReceiver.x1) {
                oj9Var.remove(imageReceiver);
            } else {
                i++;
            }
            int i3 = imageReceiver.C1;
            if (i3 > 0 && this.x0 >= i3) {
                i2++;
            }
        }
        if (i == i2) {
            stop();
        } else {
            start();
        }
    }

    public final void k() {
        if (!g()) {
            cn cnVar = this.n;
            if (cnVar != null) {
                cnVar.b.recycle();
                cnVar.a = null;
                this.n = null;
            }
            cn cnVar2 = this.w;
            if (cnVar2 != null) {
                cnVar2.b.recycle();
                cnVar2.a = null;
                this.w = null;
            }
            xr3 xr3Var = this.g0;
            if (xr3Var != null) {
                xr3Var.recycle();
                this.g0 = null;
            }
            int i = 0;
            while (true) {
                ArrayList arrayList = this.h;
                if (i < arrayList.size()) {
                    cn cnVar3 = (cn) arrayList.get(i);
                    cnVar3.b.recycle();
                    cnVar3.a = null;
                    i++;
                } else {
                    arrayList.clear();
                    t();
                    return;
                }
            }
        }
    }

    public final void l(Canvas canvas, long j) {
        long j2;
        boolean z;
        PorterDuffXfermode porterDuffXfermode;
        int i;
        float[] fArr;
        if (g() && !this.x) {
            if (j == 0) {
                j2 = System.currentTimeMillis();
            } else {
                j2 = j;
            }
            Paint paint = getPaint();
            D(j2);
            if (this.n != null) {
                int[] iArr = this.U;
                int length = iArr.length;
                int i2 = 0;
                while (true) {
                    if (i2 < length) {
                        if (iArr[i2] != 0) {
                            z = true;
                            break;
                        }
                        i2++;
                    } else {
                        z = false;
                        break;
                    }
                }
                if (!z && this.n.f && paint.getAlpha() == 255) {
                    porterDuffXfermode = W0;
                } else {
                    porterDuffXfermode = null;
                }
                if (paint.getXfermode() != porterDuffXfermode) {
                    paint.setXfermode(porterDuffXfermode);
                }
                float f = this.Y;
                float f2 = this.Z;
                boolean z2 = this.a0;
                int[] iArr2 = this.d;
                RectF rectF = this.b0;
                if (z2) {
                    cn cnVar = this.n;
                    int i3 = cnVar.c;
                    int i4 = cnVar.d;
                    int i5 = iArr2[2];
                    if (i5 == 90 || i5 == 270) {
                        i3 = i4;
                        i4 = i3;
                    }
                    rectF.set(getBounds());
                    float width = rectF.width() / i3;
                    this.Y = width;
                    float height = rectF.height() / i4;
                    this.Z = height;
                    this.a0 = false;
                    f2 = height;
                    f = width;
                }
                if (z) {
                    cn cnVar2 = this.n;
                    BitmapShader bitmapShader = cnVar2.a;
                    if (bitmapShader == null) {
                        Bitmap bitmap = cnVar2.b;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                        cnVar2.a = bitmapShader;
                    }
                    paint.setShader(bitmapShader);
                    Matrix matrix = this.W;
                    matrix.reset();
                    matrix.setTranslate(rectF.left, rectF.top);
                    int i6 = iArr2[2];
                    if (i6 == 90) {
                        matrix.preRotate(90.0f);
                        matrix.preTranslate(0.0f, -rectF.width());
                    } else if (i6 == 180) {
                        matrix.preRotate(180.0f);
                        matrix.preTranslate(-rectF.width(), -rectF.height());
                    } else if (i6 == 270) {
                        matrix.preRotate(270.0f);
                        matrix.preTranslate(-rectF.height(), 0.0f);
                    }
                    matrix.preScale(f, f2);
                    bitmapShader.setLocalMatrix(matrix);
                    Path path = this.X;
                    boolean z3 = this.v0;
                    RectF rectF2 = this.T;
                    if (z3) {
                        this.v0 = false;
                        int i7 = 0;
                        while (true) {
                            int length2 = iArr.length;
                            fArr = U0;
                            if (i7 >= length2) {
                                break;
                            }
                            int i8 = i7 << 1;
                            float f3 = iArr[i7];
                            fArr[i8] = f3;
                            fArr[i8 + 1] = f3;
                            i7++;
                        }
                        path.rewind();
                        path.addRoundRect(rectF2, fArr, Path.Direction.CW);
                    }
                    int i9 = iArr[0];
                    int i10 = iArr[1];
                    if (i9 == i10 && i10 == (i = iArr[2]) && i == iArr[3]) {
                        float f4 = i9;
                        canvas.drawRoundRect(rectF2, f4, f4, paint);
                        return;
                    }
                    canvas.drawPath(path, paint);
                    return;
                }
                canvas.save();
                canvas.translate(rectF.left, rectF.top);
                int i11 = iArr2[2];
                if (i11 == 90) {
                    canvas.rotate(90.0f);
                    canvas.translate(0.0f, -rectF.width());
                } else if (i11 == 180) {
                    canvas.rotate(180.0f);
                    canvas.translate(-rectF.width(), -rectF.height());
                } else if (i11 == 270) {
                    canvas.rotate(270.0f);
                    canvas.translate(-rectF.height(), 0.0f);
                }
                canvas.scale(f, f2);
                canvas.drawBitmap(this.n.b, 0.0f, 0.0f, paint);
                canvas.restore();
            }
        }
    }

    public final Bitmap m() {
        cn cnVar = this.n;
        if (cnVar != null) {
            return cnVar.b;
        }
        cn cnVar2 = this.r;
        if (cnVar2 != null) {
            return cnVar2.b;
        }
        cn cnVar3 = this.s;
        if (cnVar3 != null) {
            return cnVar3.b;
        }
        return null;
    }

    public final float n() {
        float f;
        int i;
        if (this.d[4] == 0) {
            return 0.0f;
        }
        if (this.N >= 0) {
            f = (float) this.N;
            i = this.d[4];
        } else {
            int[] iArr = this.d;
            f = iArr[3];
            i = iArr[4];
        }
        return f / i;
    }

    public final int o() {
        int i;
        if (this.N >= 0) {
            return (int) this.N;
        }
        cn cnVar = this.r;
        if (cnVar != null && (i = cnVar.e) != 0) {
            return i;
        }
        cn cnVar2 = this.n;
        if (cnVar2 != null) {
            return cnVar2.e;
        }
        return 0;
    }

    @Override
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.a0 = true;
    }

    public final Bitmap p() {
        int i = this.k0;
        int i2 = this.j0;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, config);
        Canvas canvas = new Canvas(createBitmap);
        AnimatedFileNative a = AnimatedFileNative.a(this.H.getAbsolutePath(), this.d, this.K, this.I, this.t0, false);
        if (a == null) {
            return createBitmap;
        }
        Bitmap bitmap = this.L0;
        if (bitmap == null) {
            int[] iArr = this.d;
            bitmap = Bitmap.createBitmap(Math.max(1, iArr[0]), Math.max(1, iArr[1]), config);
            this.L0 = bitmap;
        }
        a.c(bitmap, false, this.h0, this.i0, true);
        a.f();
        createBitmap.eraseColor(0);
        canvas.save();
        float width = this.k0 / this.L0.getWidth();
        canvas.scale(width, width);
        canvas.drawBitmap(this.L0, 0.0f, 0.0f, (Paint) null);
        canvas.restore();
        return createBitmap;
    }

    public final Bitmap q(long j, boolean z) {
        int c;
        if (this.y && this.e0 != null) {
            AnimatedFileDrawableStream animatedFileDrawableStream = this.t0;
            if (animatedFileDrawableStream != null) {
                animatedFileDrawableStream.b(false);
                this.t0.d();
            }
            if (!z) {
                this.e0.g(j, z);
            }
            int[] iArr = this.d;
            Bitmap createBitmap = Bitmap.createBitmap(iArr[0], iArr[1], Bitmap.Config.ARGB_8888);
            AnimatedFileNative animatedFileNative = this.e0;
            if (z) {
                c = animatedFileNative.b(j, createBitmap);
            } else {
                c = animatedFileNative.c(createBitmap, true, 0.0f, 0.0f, true);
            }
            if (c != 0) {
                return createBitmap;
            }
            createBitmap.recycle();
        }
        return null;
    }

    public final Bitmap r(boolean z) {
        AnimatedFileNative animatedFileNative = this.e0;
        cn cnVar = this.w;
        if (animatedFileNative == null) {
            if (cnVar != null) {
                return cnVar.b;
            }
            return null;
        }
        if (cnVar == null) {
            if (!this.h.isEmpty()) {
                this.w = (cn) this.h.remove(0);
            } else {
                int[] iArr = this.d;
                float f = this.n0;
                this.w = new cn(Bitmap.createBitmap((int) (iArr[0] * f), (int) (iArr[1] * f), Bitmap.Config.ARGB_8888));
            }
        }
        this.e0.c(this.w.b, false, this.h0, this.i0, z);
        return this.w.b;
    }

    public final boolean s() {
        if (g()) {
            if (this.n != null || this.r != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void start() {
        if (!this.c0 && !this.s0.isEmpty()) {
            this.c0 = true;
            this.Q0 = false;
            x(false);
            bm.g3(this.H0);
            dn dnVar = new dn(this, (byte) 0);
            if (Looper.myLooper() != Looper.getMainLooper()) {
                bm.g3(dnVar);
            } else {
                dnVar.run();
            }
        }
    }

    @Override
    public final void stop() {
        this.c0 = false;
        dn dnVar = new dn(this, (byte) 0);
        Typeface typeface = bm.a;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            bm.g3(dnVar);
        } else {
            dnVar.run();
        }
    }

    public final void t() {
        Iterator it = this.s0.iterator();
        while (it.hasNext()) {
            ((ImageReceiver) it.next()).invalidate();
        }
    }

    public final void u() {
        if (!this.r0.isEmpty()) {
            this.L = true;
            return;
        }
        int i = 0;
        this.c0 = false;
        this.d0 = true;
        dn dnVar = new dn(this, (byte) 0);
        Typeface typeface = bm.a;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            bm.g3(dnVar);
        } else {
            dnVar.run();
        }
        if (this.C0 != null) {
            nl0.d();
            cd9.S0.cancelRunnable(this.C0);
            this.C0 = null;
        }
        if (this.e == null) {
            if (this.e0 != null) {
                this.e0.f();
                this.e0 = null;
            }
            ArrayList arrayList = new ArrayList();
            cn cnVar = this.n;
            if (cnVar != null) {
                arrayList.add(cnVar.b);
            }
            cn cnVar2 = this.r;
            if (cnVar2 != null) {
                arrayList.add(cnVar2.b);
            }
            cn cnVar3 = this.s;
            if (cnVar3 != null) {
                arrayList.add(cnVar3.b);
            }
            cn cnVar4 = this.w;
            if (cnVar4 != null) {
                arrayList.add(cnVar4.b);
            }
            ArrayList arrayList2 = this.h;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                cn cnVar5 = (cn) obj;
                if (cnVar5 != null) {
                    arrayList.add(cnVar5.b);
                }
            }
            this.h.clear();
            this.n = null;
            this.r = null;
            this.s = null;
            this.w = null;
            xr3 xr3Var = this.g0;
            if (xr3Var != null) {
                xr3Var.recycle();
                this.g0 = null;
            }
            getPaint().setShader(null);
            bm.B2(arrayList);
        } else {
            this.x = true;
        }
        AnimatedFileDrawableStream animatedFileDrawableStream = this.t0;
        if (animatedFileDrawableStream != null) {
            animatedFileDrawableStream.b(true);
            this.t0 = null;
        }
        dn dnVar2 = new dn(this, (byte) 2);
        if (Looper.myLooper() != Looper.getMainLooper()) {
            bm.g3(dnVar2);
        } else {
            dnVar2.run();
        }
    }

    public final void v(ImageReceiver imageReceiver) {
        oj9 oj9Var = this.s0;
        oj9Var.remove(imageReceiver);
        if (oj9Var.isEmpty()) {
            this.x0 = 0;
        }
        h();
    }

    public final void w(View view) {
        oj9 oj9Var = this.r0;
        oj9Var.remove(view);
        if (oj9Var.isEmpty()) {
            if (this.L) {
                u();
                return;
            }
            int[] iArr = this.V;
            if (iArr != null) {
                B(iArr);
            }
        }
    }

    public final void x(boolean z) {
        dn dnVar;
        dn dnVar2;
        if (this.e == null || z) {
            if ((this.b && (this.s == null || (!this.J0 && this.N >= 0))) || this.r == null) {
                if ((this.n == null || !this.f) && g() && !this.x) {
                    if ((this.c0 || (this.E && !this.F)) && !this.s0.isEmpty() && !this.B0) {
                        if (this.u0) {
                            if (this.w0) {
                                dn dnVar3 = this.G0;
                                this.e = dnVar3;
                                yr3.a(dnVar3);
                            } else {
                                if (z && (dnVar2 = this.e) != null) {
                                    V0.remove(dnVar2);
                                }
                                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = V0;
                                dn dnVar4 = this.G0;
                                this.e = dnVar4;
                                scheduledThreadPoolExecutor.execute(dnVar4);
                            }
                        } else {
                            xr3 xr3Var = this.g0;
                            if (xr3Var == null) {
                                xr3Var = new xr3("decodeQueue" + this, true);
                                this.g0 = xr3Var;
                            }
                            if (z && (dnVar = this.e) != null) {
                                xr3Var.cancelRunnable(dnVar);
                            }
                            xr3 xr3Var2 = this.g0;
                            dn dnVar5 = this.G0;
                            this.e = dnVar5;
                            xr3Var2.postRunnable(dnVar5, 0L);
                        }
                        this.J0 = true;
                    }
                }
            }
        }
    }

    public final void y(long j, boolean z, boolean z2) {
        AnimatedFileDrawableStream animatedFileDrawableStream;
        int i;
        synchronized (this.R) {
            this.M = j;
            this.N = j;
            this.J0 = false;
            if (this.e0 != null) {
                this.e0.e();
            }
            if (this.y && (animatedFileDrawableStream = this.t0) != null) {
                animatedFileDrawableStream.b(z);
                this.O = z;
                if (z) {
                    i = 0;
                } else {
                    i = 10;
                }
                this.P = i;
            }
            if (z2 && this.E) {
                this.F = false;
                if (this.e == null) {
                    x(true);
                } else {
                    this.G = true;
                }
            }
        }
    }

    public final void z(float f, float f2, float f3, float f4) {
        float f5 = f4 + f2;
        float f6 = f3 + f;
        RectF rectF = this.T;
        if (rectF.left == f && rectF.top == f2 && rectF.right == f6 && rectF.bottom == f5) {
            return;
        }
        rectF.set(f, f2, f6, f5);
        this.v0 = true;
    }

    public fn(File file, boolean z, long j, int i, TLRPC.Document document, gu5 gu5Var, Object obj, long j2, int i2, boolean z2) {
        this(file, z, j, i, document, gu5Var, obj, j2, i2, z2, 0, 0, null, document != null ? 1 : 0, true);
    }
}
