package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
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
public final class ho extends BitmapDrawable implements Animatable, cn0 {
    public static final float[] Y0 = new float[8];
    public static final ScheduledThreadPoolExecutor Z0 = new ScheduledThreadPoolExecutor(8, new ThreadPoolExecutor.DiscardPolicy());
    public static final PorterDuffXfermode a1 = new PorterDuffXfermode(PorterDuff.Mode.SRC);
    public int A0;
    public final en0 B0;
    public z50 C0;
    public final fo D0;
    public boolean E0;
    public fo F0;
    public final fo G0;
    public boolean H;
    public final fo H0;
    public boolean I;
    public int I0;
    public boolean J;
    public final fo J0;
    public final File K;
    public final fo K0;
    public final long L;
    public fo L0;
    public final boolean M;
    public boolean M0;
    public final int N;
    public w55 N0;
    public boolean O;
    public long O0;
    public volatile long P;
    public Bitmap P0;
    public volatile long Q;
    public AnimatedFileNative Q0;
    public boolean R;
    public int R0;
    public int S;
    public int S0;
    public boolean T;
    public int T0;
    public final Object U;
    public volatile boolean U0;
    public boolean V;
    public final go V0;
    public final RectF W;
    public boolean W0;
    public final int[] X;
    public boolean X0;
    public int[] Y;
    public final Matrix Z;
    public boolean a;
    private final Path a0;
    public boolean b;
    public float b0;
    public int c;
    public float c0;
    public final int[] d;
    public boolean d0;
    public fo e;
    public final RectF e0;
    public boolean f;
    public volatile boolean f0;
    public volatile boolean g0;
    public final ArrayList h;
    public volatile AnimatedFileNative h0;
    public boolean i0;
    public ov3 j0;
    public float k0;
    public float l0;
    public int m0;
    public eo n;
    public int n0;
    public final boolean o0;
    public final boolean p0;
    public float q0;
    public eo r;
    public boolean r0;
    public eo s;
    public final TLRPC.Document s0;
    public WeakReference t0;
    public final hp9 u0;
    public final hp9 v0;
    public eo w;
    public AnimatedFileDrawableStream w0;
    public boolean x;
    public boolean x0;
    public boolean y;
    public boolean y0;
    public boolean z0;

    public ho(java.io.File r19, boolean r20, long r21, int r23, org.telegram.tgnet.TLRPC.Document r24, defpackage.tz5 r25, java.lang.Object r26, long r27, int r29, boolean r30, int r31, int r32, defpackage.bn0 r33, int r34, boolean r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ho.<init>(java.io.File, boolean, long, int, org.telegram.tgnet.TLRPC$Document, tz5, java.lang.Object, long, int, boolean, int, int, bn0, int, boolean):void");
    }

    public final void A(boolean z) {
        this.z0 = z;
        if (z) {
            this.b = false;
        }
    }

    public final void B(int[] iArr) {
        boolean isEmpty = this.u0.isEmpty();
        int[] iArr2 = this.X;
        if (!isEmpty) {
            int[] iArr3 = this.Y;
            if (iArr3 == null) {
                iArr3 = new int[4];
                this.Y = iArr3;
            }
            System.arraycopy(iArr2, 0, iArr3, 0, iArr3.length);
        }
        for (int i = 0; i < 4; i++) {
            if (!this.y0 && iArr[i] != iArr2[i]) {
                this.y0 = true;
            }
            iArr2[i] = iArr[i];
        }
    }

    public final void C(long j, long j2) {
        this.k0 = ((float) j) / 1000.0f;
        this.l0 = ((float) j2) / 1000.0f;
        if (j >= 0 && o() < j) {
            y(j, true, false);
        }
    }

    public final void D(long j) {
        boolean z;
        this.T0 = 0;
        if (this.U0) {
            this.U0 = false;
            fo foVar = new fo(this, (byte) 0);
            Typeface typeface = cn.a;
            if (Looper.myLooper() != Looper.getMainLooper()) {
                cn.g3(foVar);
            } else {
                foVar.run();
            }
        }
        if (!this.W0 && (this.f0 || !this.H)) {
            z = false;
        } else {
            z = true;
        }
        if (this.f0) {
            eo eoVar = this.n;
            if (eoVar == null && this.r == null) {
                x(false);
            } else if (this.r != null) {
                if (eoVar == null || (z && !this.a && this.Q < 0)) {
                    eo eoVar2 = this.n;
                    if (eoVar2 != null) {
                        this.h.add(eoVar2);
                    }
                    this.n = this.r;
                    this.r = this.s;
                    this.s = null;
                    this.W0 = false;
                    x(false);
                }
            }
        } else if (!this.f0 && this.H && z && this.r != null) {
            eo eoVar3 = this.n;
            if (eoVar3 != null) {
                this.h.add(eoVar3);
            }
            this.n = this.r;
            this.r = this.s;
            this.s = null;
            this.W0 = false;
            x(false);
        }
    }

    public final void E() {
        int i;
        int i2;
        int[] iArr;
        int i3;
        int i4;
        if (!this.r0 && (i = this.m0) > 0 && (i2 = this.n0) > 0 && (i3 = (iArr = this.d)[0]) > 0 && (i4 = iArr[1]) > 0) {
            float max = Math.max(i2 / i3, i / i4);
            this.q0 = max;
            if (max > 0.0f && max <= 0.7d) {
                return;
            }
            this.q0 = 1.0f;
            return;
        }
        this.q0 = 1.0f;
    }

    @Override
    public final int a(android.graphics.Bitmap r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ho.a(android.graphics.Bitmap):int");
    }

    @Override
    public final void b() {
        this.Q0 = AnimatedFileNative.a(this.K.getAbsolutePath(), this.d, this.N, this.L, this.w0, false);
    }

    @Override
    public final void c() {
        AnimatedFileNative animatedFileNative = this.Q0;
        if (animatedFileNative != null) {
            animatedFileNative.f();
            this.Q0 = null;
        }
    }

    public final void d() {
        int i;
        if (this.n0 == 0 && this.m0 == 0) {
            int[] iArr = this.d;
            int i2 = iArr[0];
            if (i2 <= 3000 && (i = iArr[1]) <= 3000) {
                if (i2 > 2200 || i > 2200) {
                    this.n0 = i2 / 2;
                    this.m0 = i / 2;
                    return;
                }
                return;
            }
            this.n0 = i2 / 4;
            this.m0 = iArr[1] / 4;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        l(canvas, System.currentTimeMillis());
    }

    public final void e(ImageReceiver imageReceiver) {
        if (imageReceiver != null && this.v0.add(imageReceiver) && this.f0) {
            x(false);
        }
        h();
    }

    public final void f(View view) {
        if (view != null) {
            this.u0.add(view);
        }
    }

    public final void finalize() {
        try {
            this.u0.clear();
            u();
        } finally {
            super.finalize();
        }
    }

    public final boolean g() {
        if (this.p0) {
            if (this.B0 == null) {
                return false;
            }
            return true;
        } else if (this.h0 == null && this.y) {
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
            return cn.M(100.0f);
        }
        return (int) (i * this.q0);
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
            return cn.M(100.0f);
        }
        return (int) (i * this.q0);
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
            return cn.M(100.0f);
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
            return cn.M(100.0f);
        }
        return i;
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    public final void h() {
        if (this.B0 != null) {
            boolean isEmpty = this.v0.isEmpty();
            fo foVar = this.L0;
            if (isEmpty) {
                if (foVar == null) {
                    fo foVar2 = new fo(this, (byte) 3);
                    this.L0 = foVar2;
                    cn.h3(foVar2, 600L);
                }
            } else if (foVar != null) {
                cn.r(foVar);
                this.L0 = null;
            }
        }
    }

    public final void i() {
        int i;
        if (this.f0 && !this.U0 && !this.f) {
            if (!this.X0 && (i = this.d[5]) > 0) {
                this.X0 = true;
                this.T0 = 0;
                xl2.e().b(this.V0, i);
            }
        } else if (this.X0) {
            this.X0 = false;
            this.T0 = 0;
            xl2.e().g(this.V0);
        }
    }

    @Override
    public final boolean isRunning() {
        return this.f0;
    }

    public final void j() {
        hp9 hp9Var = this.v0;
        Iterator it = hp9Var.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            ImageReceiver imageReceiver = (ImageReceiver) it.next();
            if (!imageReceiver.A1) {
                hp9Var.remove(imageReceiver);
            } else {
                i++;
            }
            int i3 = imageReceiver.F1;
            if (i3 > 0 && this.A0 >= i3) {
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
            eo eoVar = this.n;
            if (eoVar != null) {
                eoVar.b.recycle();
                eoVar.a = null;
                this.n = null;
            }
            eo eoVar2 = this.w;
            if (eoVar2 != null) {
                eoVar2.b.recycle();
                eoVar2.a = null;
                this.w = null;
            }
            ov3 ov3Var = this.j0;
            if (ov3Var != null) {
                ov3Var.recycle();
                this.j0 = null;
            }
            int i = 0;
            while (true) {
                ArrayList arrayList = this.h;
                if (i < arrayList.size()) {
                    eo eoVar3 = (eo) arrayList.get(i);
                    eoVar3.b.recycle();
                    eoVar3.a = null;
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
            eo eoVar = this.n;
            if (eoVar != null) {
                w55 w55Var = this.N0;
                if (w55Var != null) {
                    Bitmap bitmap = eoVar.b;
                    BitmapShader bitmapShader = eoVar.a;
                    if (bitmapShader == null) {
                        Bitmap bitmap2 = eoVar.b;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                        eoVar.a = bitmapShader;
                    }
                    int i2 = this.n.e;
                    ImageReceiver imageReceiver = (ImageReceiver) w55Var.b;
                    PorterDuffColorFilter porterDuffColorFilter = ImageReceiver.N1;
                    of2 of2Var = imageReceiver.H1;
                    if (of2Var != null) {
                        of2Var.a.d3(canvas, bitmap, bitmapShader, i2, imageReceiver.I1, imageReceiver.J1, 0);
                        return;
                    }
                    return;
                }
                int[] iArr = this.X;
                int length = iArr.length;
                int i3 = 0;
                while (true) {
                    if (i3 < length) {
                        if (iArr[i3] != 0) {
                            z = true;
                            break;
                        }
                        i3++;
                    } else {
                        z = false;
                        break;
                    }
                }
                if (!z && this.n.f && paint.getAlpha() == 255) {
                    porterDuffXfermode = a1;
                } else {
                    porterDuffXfermode = null;
                }
                if (paint.getXfermode() != porterDuffXfermode) {
                    paint.setXfermode(porterDuffXfermode);
                }
                float f = this.b0;
                float f2 = this.c0;
                boolean z2 = this.d0;
                int[] iArr2 = this.d;
                RectF rectF = this.e0;
                if (z2) {
                    eo eoVar2 = this.n;
                    int i4 = eoVar2.c;
                    int i5 = eoVar2.d;
                    int i6 = iArr2[2];
                    if (i6 == 90 || i6 == 270) {
                        i4 = i5;
                        i5 = i4;
                    }
                    rectF.set(getBounds());
                    float width = rectF.width() / i4;
                    this.b0 = width;
                    float height = rectF.height() / i5;
                    this.c0 = height;
                    this.d0 = false;
                    f2 = height;
                    f = width;
                }
                if (z) {
                    eo eoVar3 = this.n;
                    BitmapShader bitmapShader2 = eoVar3.a;
                    if (bitmapShader2 == null) {
                        Bitmap bitmap3 = eoVar3.b;
                        Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                        bitmapShader2 = new BitmapShader(bitmap3, tileMode2, tileMode2);
                        eoVar3.a = bitmapShader2;
                    }
                    paint.setShader(bitmapShader2);
                    Matrix matrix = this.Z;
                    matrix.reset();
                    matrix.setTranslate(rectF.left, rectF.top);
                    int i7 = iArr2[2];
                    if (i7 == 90) {
                        matrix.preRotate(90.0f);
                        matrix.preTranslate(0.0f, -rectF.width());
                    } else if (i7 == 180) {
                        matrix.preRotate(180.0f);
                        matrix.preTranslate(-rectF.width(), -rectF.height());
                    } else if (i7 == 270) {
                        matrix.preRotate(270.0f);
                        matrix.preTranslate(-rectF.height(), 0.0f);
                    }
                    matrix.preScale(f, f2);
                    bitmapShader2.setLocalMatrix(matrix);
                    Path path = this.a0;
                    boolean z3 = this.y0;
                    RectF rectF2 = this.W;
                    if (z3) {
                        this.y0 = false;
                        int i8 = 0;
                        while (true) {
                            int length2 = iArr.length;
                            fArr = Y0;
                            if (i8 >= length2) {
                                break;
                            }
                            int i9 = i8 << 1;
                            float f3 = iArr[i8];
                            fArr[i9] = f3;
                            fArr[i9 + 1] = f3;
                            i8++;
                        }
                        path.rewind();
                        path.addRoundRect(rectF2, fArr, Path.Direction.CW);
                    }
                    int i10 = iArr[0];
                    int i11 = iArr[1];
                    if (i10 == i11 && i11 == (i = iArr[2]) && i == iArr[3]) {
                        float f4 = i10;
                        canvas.drawRoundRect(rectF2, f4, f4, paint);
                        return;
                    }
                    canvas.drawPath(path, paint);
                    return;
                }
                canvas.save();
                canvas.translate(rectF.left, rectF.top);
                int i12 = iArr2[2];
                if (i12 == 90) {
                    canvas.rotate(90.0f);
                    canvas.translate(0.0f, -rectF.width());
                } else if (i12 == 180) {
                    canvas.rotate(180.0f);
                    canvas.translate(-rectF.width(), -rectF.height());
                } else if (i12 == 270) {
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
        eo eoVar = this.n;
        if (eoVar != null) {
            return eoVar.b;
        }
        eo eoVar2 = this.r;
        if (eoVar2 != null) {
            return eoVar2.b;
        }
        eo eoVar3 = this.s;
        if (eoVar3 != null) {
            return eoVar3.b;
        }
        return null;
    }

    public final float n() {
        float f;
        int i;
        if (this.d[4] == 0) {
            return 0.0f;
        }
        if (this.Q >= 0) {
            f = (float) this.Q;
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
        if (this.Q >= 0) {
            return (int) this.Q;
        }
        eo eoVar = this.r;
        if (eoVar != null && (i = eoVar.e) != 0) {
            return i;
        }
        eo eoVar2 = this.n;
        if (eoVar2 != null) {
            return eoVar2.e;
        }
        return 0;
    }

    @Override
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.d0 = true;
    }

    public final Bitmap p() {
        int i = this.n0;
        int i2 = this.m0;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, config);
        Canvas canvas = new Canvas(createBitmap);
        AnimatedFileNative a = AnimatedFileNative.a(this.K.getAbsolutePath(), this.d, this.N, this.L, this.w0, false);
        if (a == null) {
            return createBitmap;
        }
        Bitmap bitmap = this.P0;
        if (bitmap == null) {
            int[] iArr = this.d;
            bitmap = Bitmap.createBitmap(Math.max(1, iArr[0]), Math.max(1, iArr[1]), config);
            this.P0 = bitmap;
        }
        a.c(bitmap, false, this.k0, this.l0, true);
        a.f();
        createBitmap.eraseColor(0);
        canvas.save();
        float width = this.n0 / this.P0.getWidth();
        canvas.scale(width, width);
        canvas.drawBitmap(this.P0, 0.0f, 0.0f, (Paint) null);
        canvas.restore();
        return createBitmap;
    }

    public final Bitmap q(long j, boolean z) {
        int c;
        if (this.y && this.h0 != null) {
            AnimatedFileDrawableStream animatedFileDrawableStream = this.w0;
            if (animatedFileDrawableStream != null) {
                animatedFileDrawableStream.b(false);
                this.w0.d();
            }
            if (!z) {
                this.h0.g(j, z);
            }
            int[] iArr = this.d;
            Bitmap createBitmap = Bitmap.createBitmap(iArr[0], iArr[1], Bitmap.Config.ARGB_8888);
            AnimatedFileNative animatedFileNative = this.h0;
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
        AnimatedFileNative animatedFileNative = this.h0;
        eo eoVar = this.w;
        if (animatedFileNative == null) {
            if (eoVar != null) {
                return eoVar.b;
            }
            return null;
        }
        if (eoVar == null) {
            if (!this.h.isEmpty()) {
                this.w = (eo) this.h.remove(0);
            } else {
                int[] iArr = this.d;
                float f = this.q0;
                this.w = new eo(Bitmap.createBitmap((int) (iArr[0] * f), (int) (iArr[1] * f), Bitmap.Config.ARGB_8888));
            }
        }
        this.h0.c(this.w.b, false, this.k0, this.l0, z);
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
        if (!this.f0 && !this.v0.isEmpty()) {
            this.f0 = true;
            this.U0 = false;
            x(false);
            cn.g3(this.K0);
            fo foVar = new fo(this, (byte) 0);
            if (Looper.myLooper() != Looper.getMainLooper()) {
                cn.g3(foVar);
            } else {
                foVar.run();
            }
        }
    }

    @Override
    public final void stop() {
        this.f0 = false;
        fo foVar = new fo(this, (byte) 0);
        Typeface typeface = cn.a;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            cn.g3(foVar);
        } else {
            foVar.run();
        }
    }

    public final void t() {
        Iterator it = this.v0.iterator();
        while (it.hasNext()) {
            ((ImageReceiver) it.next()).invalidate();
        }
    }

    public final void u() {
        if (!this.u0.isEmpty()) {
            this.O = true;
            return;
        }
        int i = 0;
        this.f0 = false;
        this.g0 = true;
        fo foVar = new fo(this, (byte) 0);
        Typeface typeface = cn.a;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            cn.g3(foVar);
        } else {
            foVar.run();
        }
        if (this.F0 != null) {
            en0.d();
            vi9.V0.cancelRunnable(this.F0);
            this.F0 = null;
        }
        if (this.e == null) {
            if (this.h0 != null) {
                this.h0.f();
                this.h0 = null;
            }
            ArrayList arrayList = new ArrayList();
            eo eoVar = this.n;
            if (eoVar != null) {
                arrayList.add(eoVar.b);
            }
            eo eoVar2 = this.r;
            if (eoVar2 != null) {
                arrayList.add(eoVar2.b);
            }
            eo eoVar3 = this.s;
            if (eoVar3 != null) {
                arrayList.add(eoVar3.b);
            }
            eo eoVar4 = this.w;
            if (eoVar4 != null) {
                arrayList.add(eoVar4.b);
            }
            ArrayList arrayList2 = this.h;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                eo eoVar5 = (eo) obj;
                if (eoVar5 != null) {
                    arrayList.add(eoVar5.b);
                }
            }
            this.h.clear();
            this.n = null;
            this.r = null;
            this.s = null;
            this.w = null;
            ov3 ov3Var = this.j0;
            if (ov3Var != null) {
                ov3Var.recycle();
                this.j0 = null;
            }
            getPaint().setShader(null);
            cn.B2(arrayList);
        } else {
            this.x = true;
        }
        AnimatedFileDrawableStream animatedFileDrawableStream = this.w0;
        if (animatedFileDrawableStream != null) {
            animatedFileDrawableStream.b(true);
            this.w0 = null;
        }
        fo foVar2 = new fo(this, (byte) 2);
        if (Looper.myLooper() != Looper.getMainLooper()) {
            cn.g3(foVar2);
        } else {
            foVar2.run();
        }
    }

    public final void v(ImageReceiver imageReceiver) {
        hp9 hp9Var = this.v0;
        hp9Var.remove(imageReceiver);
        if (hp9Var.isEmpty()) {
            this.A0 = 0;
        }
        h();
    }

    public final void w(View view) {
        hp9 hp9Var = this.u0;
        hp9Var.remove(view);
        if (hp9Var.isEmpty()) {
            if (this.O) {
                u();
                return;
            }
            int[] iArr = this.Y;
            if (iArr != null) {
                B(iArr);
            }
        }
    }

    public final void x(boolean z) {
        fo foVar;
        fo foVar2;
        if (this.e == null || z) {
            if ((this.b && (this.s == null || (!this.M0 && this.Q >= 0))) || this.r == null) {
                if ((this.n == null || !this.f) && g() && !this.x) {
                    if ((this.f0 || (this.H && !this.I)) && !this.v0.isEmpty() && !this.E0) {
                        if (this.x0) {
                            if (this.z0) {
                                fo foVar3 = this.J0;
                                this.e = foVar3;
                                pv3.a(foVar3);
                            } else {
                                if (z && (foVar2 = this.e) != null) {
                                    Z0.remove(foVar2);
                                }
                                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = Z0;
                                fo foVar4 = this.J0;
                                this.e = foVar4;
                                scheduledThreadPoolExecutor.execute(foVar4);
                            }
                        } else {
                            ov3 ov3Var = this.j0;
                            if (ov3Var == null) {
                                ov3Var = new ov3("decodeQueue" + this, true);
                                this.j0 = ov3Var;
                            }
                            if (z && (foVar = this.e) != null) {
                                ov3Var.cancelRunnable(foVar);
                            }
                            ov3 ov3Var2 = this.j0;
                            fo foVar5 = this.J0;
                            this.e = foVar5;
                            ov3Var2.postRunnable(foVar5, 0L);
                        }
                        this.M0 = true;
                    }
                }
            }
        }
    }

    public final void y(long j, boolean z, boolean z2) {
        AnimatedFileDrawableStream animatedFileDrawableStream;
        int i;
        synchronized (this.U) {
            this.P = j;
            this.Q = j;
            this.M0 = false;
            if (this.h0 != null) {
                this.h0.e();
            }
            if (this.y && (animatedFileDrawableStream = this.w0) != null) {
                animatedFileDrawableStream.b(z);
                this.R = z;
                if (z) {
                    i = 0;
                } else {
                    i = 10;
                }
                this.S = i;
            }
            if (z2 && this.H) {
                this.I = false;
                if (this.e == null) {
                    x(true);
                } else {
                    this.J = true;
                }
            }
        }
    }

    public final void z(float f, float f2, float f3, float f4) {
        float f5 = f4 + f2;
        float f6 = f3 + f;
        RectF rectF = this.W;
        if (rectF.left == f && rectF.top == f2 && rectF.right == f6 && rectF.bottom == f5) {
            return;
        }
        rectF.set(f, f2, f6, f5);
        this.y0 = true;
    }

    public ho(File file, boolean z, long j, int i, TLRPC.Document document, tz5 tz5Var, Object obj, long j2, int i2, boolean z2) {
        this(file, z, j, i, document, tz5Var, obj, j2, i2, z2, 0, 0, null, document != null ? 1 : 0, true);
    }
}
