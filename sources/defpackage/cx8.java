package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public abstract class cx8 extends FrameLayout {
    public static final int C0 = 0;
    public final HashSet A0;
    public b63 B0;
    public ctc E;
    public un2 F;
    public m5c G;
    public final an0 H;
    public final v10 I;
    public long J;
    public long K;
    public final bx8 L;
    public final bx8 M;
    public final bx8 N;
    public gmb O;
    public boolean P;
    public final gn Q;
    public final Paint R;
    public Drawable S;
    public Drawable T;
    public final Paint U;
    public int V;
    public int W;
    public Bitmap a;
    public final Matrix a0;
    public final Rect b;
    public final float[] b0;
    public final Rect c;
    public float c0;
    public hkb d;
    public float d0;
    public ctc e;
    public float e0;
    public int f;
    public boolean f0;
    public final gn g0;
    public int h;
    public boolean h0;
    public final Matrix i0;
    public final Matrix j0;
    public final Matrix k0;
    public boolean l0;
    public final PointF m0;
    public bsc n;
    public final PointF n0;
    public float o0;
    public double p0;
    public boolean q0;
    public TextureView r;
    public boolean r0;
    public jj8 s;
    public boolean s0;
    public final Matrix t0;
    public final Matrix u0;
    public float v0;
    public gmb w;
    public boolean w0;
    public k0a x;
    public boolean x0;
    public ctc y;
    public long y0;
    public Runnable z0;

    public cx8(Activity activity, an0 an0Var, v10 v10Var) {
        super(activity);
        this.b = new Rect();
        this.c = new Rect();
        Paint paint = new Paint(1);
        new bx8(this, (byte) 1);
        this.L = new bx8(this, (byte) 2);
        this.M = new bx8(this, (byte) 3);
        this.N = new bx8(this, (byte) 4);
        this.Q = new gn(this, 0L, 350L, a73.h);
        this.R = new Paint(7);
        this.U = new Paint(1);
        this.a0 = new Matrix();
        this.b0 = new float[2];
        this.f0 = true;
        this.g0 = new gn(this, 0L, 320L, a73.g);
        this.h0 = false;
        this.i0 = new Matrix();
        this.j0 = new Matrix();
        this.k0 = new Matrix();
        this.l0 = true;
        this.m0 = new PointF();
        this.n0 = new PointF();
        this.t0 = new Matrix();
        this.u0 = new Matrix();
        this.A0 = new HashSet();
        this.H = an0Var;
        this.I = v10Var;
        paint.setStrokeWidth(bm.M(1.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setShadowLayer(bm.M(3.0f), 0.0f, bm.M(1.0f), 1073741824);
    }

    public static Drawable d(Drawable drawable, int i, long j, boolean z) {
        TLRPC.WallPaper wallPaper = null;
        if (j == Long.MIN_VALUE) {
            return null;
        }
        if (j >= 0) {
            TLRPC.UserFull a2 = pk7.u1(i).a2(j);
            if (a2 != null) {
                wallPaper = a2.wallpaper;
            }
        } else {
            TLRPC.ChatFull N0 = pk7.u1(i).N0(-j);
            if (N0 != null) {
                wallPaper = N0.wallpaper;
            }
        }
        return e(drawable, i, wallPaper, z);
    }

    public static android.graphics.drawable.Drawable e(android.graphics.drawable.Drawable r5, int r6, org.telegram.tgnet.TLRPC.WallPaper r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cx8.e(android.graphics.drawable.Drawable, int, org.telegram.tgnet.TLRPC$WallPaper, boolean):android.graphics.drawable.Drawable");
    }

    public static Drawable f(int i, final e24 e24Var, final boolean z) {
        if (e24Var.l()) {
            p0c.G(e24.d(z), e24Var.g(i, z ? 1 : 0), ((d24) e24Var.f.get(z ? 1 : 0)).g, 0, false);
            return new ColorDrawable(-16777216);
        }
        SparseIntArray g = e24Var.g(i, z ? 1 : 0);
        int i2 = p0c.ye;
        int i3 = g.get(i2, p0c.v0(null, i2, false));
        int i4 = p0c.ze;
        int i5 = g.get(i4, p0c.v0(null, i4, false));
        int i6 = p0c.Ae;
        int i7 = g.get(i6, p0c.v0(null, i6, false));
        int i8 = p0c.Be;
        int i9 = g.get(i8, p0c.v0(null, i8, false));
        final cp7 cp7Var = new cp7();
        cp7Var.v(e24Var.j(z ? 1 : 0).settings.intensity, cp7Var.t);
        cp7Var.q(true, i3, i5, i7, i9);
        cp7Var.x(0);
        final int f = cp7Var.f();
        e24Var.n(z ? 1 : 0, new ResultCallback() {
            @Override
            public final void onComplete(Object obj) {
                Pair pair = (Pair) obj;
                if (pair != null) {
                    long longValue = ((Long) pair.first).longValue();
                    Bitmap bitmap = ((i9d) pair.second).a;
                    e24 e24Var2 = e24.this;
                    if (longValue == e24Var2.h(z ? 1 : 0) && bitmap != null) {
                        int i10 = e24Var2.j(z ? 1 : 0).settings.intensity;
                        cp7 cp7Var2 = cp7Var;
                        cp7Var2.v(i10, bitmap);
                        cp7Var2.w(f);
                        cp7Var2.u(1.0f);
                    }
                }
            }

            @Override
            public final void onError(TLRPC.TL_error tL_error) {
            }

            @Override
            public final void onError(Throwable th) {
            }
        });
        return cp7Var;
    }

    private void setupCollage(hkb hkbVar) {
        ArrayList<hkb> arrayList;
        m5c m5cVar = this.G;
        if (m5cVar != null) {
            if (hkbVar != null) {
                arrayList = hkbVar.T;
            } else {
                arrayList = null;
            }
            m5cVar.setCollage(arrayList);
        }
    }

    private void setupImage(hkb hkbVar) {
        Utilities.g.b(new vk8(this, hkbVar, (byte) 15));
    }

    public abstract void a();

    public final void b() {
        float f;
        float f2;
        ctc ctcVar = this.e;
        float f3 = 0.0f;
        if (ctcVar != null) {
            if (!this.P) {
                hkb hkbVar = this.d;
                if (hkbVar != null) {
                    if (!hkbVar.Y) {
                        f2 = hkbVar.P;
                    }
                } else {
                    f2 = 1.0f;
                }
                ctcVar.A0(f2);
            }
            f2 = 0.0f;
            ctcVar.A0(f2);
        }
        ctc ctcVar2 = this.y;
        if (ctcVar2 != null) {
            if (this.P) {
                f = 0.0f;
            } else {
                hkb hkbVar2 = this.d;
                if (hkbVar2 != null) {
                    f = hkbVar2.u0;
                } else {
                    f = 1.0f;
                }
            }
            ctcVar2.A0(f);
        }
        ctc ctcVar3 = this.E;
        if (ctcVar3 != null) {
            if (!this.P) {
                hkb hkbVar3 = this.d;
                if (hkbVar3 != null) {
                    f3 = hkbVar3.G;
                } else {
                    f3 = 1.0f;
                }
            }
            ctcVar3.A0(f3);
        }
        un2 un2Var = this.F;
        if (un2Var != null) {
            un2Var.setMuted(this.P);
        }
    }

    public final void c(Matrix matrix) {
        hkb hkbVar = this.d;
        if (hkbVar == null) {
            return;
        }
        float[] fArr = this.b0;
        fArr[0] = hkbVar.k0 / 2.0f;
        fArr[1] = hkbVar.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.c0 = fArr[0];
        this.d0 = fArr[1];
        hkb hkbVar2 = this.d;
        fArr[0] = hkbVar2.k0;
        fArr[1] = hkbVar2.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.e0 = (float) Math.toDegrees(Math.atan2(fArr[1] - this.d0, fArr[0] - this.c0));
        float f = fArr[0];
        float f2 = fArr[1];
        hkb hkbVar3 = this.d;
        fArr[0] = hkbVar3.k0 / 2.0f;
        fArr[1] = hkbVar3.l0;
        matrix.mapPoints(fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        boolean z;
        hkb hkbVar;
        ov6 ov6Var;
        if (this.T != null) {
            float f = 0.0f;
            if (this.h0) {
                Path path = new Path();
                RectF rectF = bm.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                path.addRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), Path.Direction.CW);
                canvas.save();
                canvas.clipPath(path);
            }
            Drawable drawable = this.T;
            if (!(drawable instanceof cp7) || ((cp7) drawable).t != null) {
                f = this.Q.f(false, 1.0f);
            }
            Drawable drawable2 = this.S;
            if (drawable2 != null && f < 1.0f) {
                drawable2.setAlpha((int) ((1.0f - f) * 255.0f));
                hkb.j(canvas, this.S, getWidth(), getHeight());
            }
            this.T.setAlpha((int) (f * 255.0f));
            hkb.j(canvas, this.T, getWidth(), getHeight());
            if (this.h0) {
                canvas.restore();
            }
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.U);
        }
        b63 b63Var = this.B0;
        if (b63Var != null) {
            b63Var.d.b(canvas2, true);
        } else if (this.f0 && this.d != null && !i()) {
            if (this.a == null) {
                z = true;
            } else {
                z = false;
            }
            float e = this.g0.e(z);
            if (this.a != null) {
                canvas2.save();
                canvas2.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
                canvas2.concat(this.d.n0);
                if (this.d.m0 != null) {
                    canvas2.translate(hkbVar.k0 / 2.0f, hkbVar.l0 / 2.0f);
                    canvas2.rotate(-this.d.Q);
                    hkb hkbVar2 = this.d;
                    int i = hkbVar2.k0;
                    int i2 = hkbVar2.l0;
                    int i3 = hkbVar2.Q;
                    ov6 ov6Var2 = hkbVar2.m0;
                    if (((i3 + ov6Var2.k) / 90) % 2 == 1) {
                        i2 = i;
                        i = i2;
                    }
                    float f2 = ov6Var2.e;
                    float f3 = ov6Var2.f;
                    float f4 = i;
                    float f5 = i2;
                    canvas2.clipRect(((-i) * f2) / 2.0f, ((-i2) * f3) / 2.0f, (f2 * f4) / 2.0f, (f3 * f5) / 2.0f);
                    float f6 = this.d.m0.c;
                    canvas2.scale(f6, f6);
                    ov6 ov6Var3 = this.d.m0;
                    canvas2.translate(ov6Var3.a * f4, ov6Var3.b * f5);
                    canvas2.rotate(this.d.m0.d + ov6Var.k);
                    if (this.d.m0.l) {
                        canvas2.scale(-1.0f, 1.0f);
                    }
                    canvas2.rotate(this.d.Q);
                    hkb hkbVar3 = this.d;
                    canvas2.translate((-hkbVar3.k0) / 2.0f, (-hkbVar3.l0) / 2.0f);
                }
                Paint paint = this.R;
                paint.setAlpha((int) ((1.0f - e) * 255.0f));
                int width = this.a.getWidth();
                int height = this.a.getHeight();
                Rect rect = this.b;
                rect.set(0, 0, width, height);
                hkb hkbVar4 = this.d;
                int i4 = hkbVar4.k0;
                int i5 = hkbVar4.l0;
                Rect rect2 = this.c;
                rect2.set(0, 0, i4, i5);
                canvas2.drawBitmap(this.a, rect, rect2, paint);
                canvas2.restore();
            }
        }
        super.dispatchDraw(canvas2);
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cx8.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        hkb hkbVar;
        hkb hkbVar2;
        bsc bscVar = this.n;
        if (view == bscVar && (hkbVar2 = this.d) != null && hkbVar2.u) {
            return false;
        }
        if ((view == bscVar || view == this.r) && (hkbVar = this.d) != null && hkbVar.m0 != null) {
            canvas.save();
            canvas.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
            canvas.concat(this.d.n0);
            hkb hkbVar3 = this.d;
            if (hkbVar3.m0 != null) {
                canvas.translate(hkbVar3.k0 / 2.0f, hkbVar3.l0 / 2.0f);
                canvas.rotate(-this.d.Q);
                hkb hkbVar4 = this.d;
                int i = hkbVar4.k0;
                int i2 = hkbVar4.l0;
                int i3 = hkbVar4.Q;
                ov6 ov6Var = hkbVar4.m0;
                if (((i3 + ov6Var.k) / 90) % 2 == 1) {
                    i2 = i;
                    i = i2;
                }
                float f = ov6Var.e;
                float f2 = ov6Var.f;
                canvas.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (i * f) / 2.0f, (i2 * f2) / 2.0f);
                canvas.rotate(this.d.Q);
                hkb hkbVar5 = this.d;
                canvas.translate((-hkbVar5.k0) / 2.0f, (-hkbVar5.l0) / 2.0f);
            }
            canvas.concat(this.i0);
            canvas.scale(1.0f / (getWidth() / this.d.i0), 1.0f / (getHeight() / this.d.j0));
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void g(cqc cqcVar, View... viewArr) {
        bsc bscVar;
        int M = (int) (bm.M(26.0f) * bm.p);
        int M2 = (int) (bm.M(30.33f) * bm.p);
        int M3 = (int) (bm.M(4.0f) * bm.p);
        ?? r5 = new Bitmap[viewArr.length];
        for (int i = 0; i < viewArr.length; i++) {
            View view = viewArr[i];
            if (view != null && view.getWidth() >= 0 && viewArr[i].getHeight() > 0) {
                View view2 = viewArr[i];
                if (view2 == this && (bscVar = this.n) != null) {
                    r5[i] = bscVar.getBitmap();
                } else if (view2 instanceof TextureView) {
                    r5[i] = ((TextureView) view2).getBitmap();
                } else if ((view2 instanceof ViewGroup) && ((ViewGroup) view2).getChildCount() > 0) {
                    r5[i] = Bitmap.createBitmap(M, M2, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(r5[i]);
                    canvas.save();
                    float max = Math.max(M / viewArr[i].getWidth(), M2 / viewArr[i].getHeight());
                    canvas.scale(max, max);
                    viewArr[i].draw(canvas);
                    canvas.restore();
                }
            }
        }
        Utilities.e.b(new wv2(M, M2, M3, r5, cqcVar, (byte) 1));
    }

    public int getContentHeight() {
        hkb hkbVar = this.d;
        if (hkbVar == null) {
            return 1;
        }
        return hkbVar.l0;
    }

    public int getContentWidth() {
        hkb hkbVar = this.d;
        if (hkbVar == null) {
            return 1;
        }
        return hkbVar.k0;
    }

    public long getCurrentPosition() {
        ctc ctcVar = this.e;
        if (ctcVar != null) {
            return ctcVar.S();
        }
        ctc ctcVar2 = this.y;
        if (ctcVar2 != null) {
            return ctcVar2.S();
        }
        ctc ctcVar3 = this.E;
        if (ctcVar3 != null) {
            return ctcVar3.S();
        }
        return 0L;
    }

    public long getDuration() {
        hkb hkbVar = this.d;
        if (hkbVar != null) {
            double d = hkbVar.i;
            if (d >= 0.0d) {
                return (long) (d * 1000.0d);
            }
        }
        ctc ctcVar = this.e;
        if (ctcVar != null && ctcVar.U() != -9223372036854775807L) {
            return this.e.U();
        }
        return 1L;
    }

    public int getOrientation() {
        hkb hkbVar = this.d;
        if (hkbVar == null) {
            return 0;
        }
        return hkbVar.Q;
    }

    public Pair<Integer, Integer> getPaintSize() {
        if (this.d == null) {
            return new Pair<>(1080, 1920);
        }
        return new Pair<>(Integer.valueOf(this.d.i0), Integer.valueOf(this.d.j0));
    }

    public Bitmap getPhotoBitmap() {
        return this.a;
    }

    public bsc getTextureView() {
        return this.n;
    }

    public abstract void h();

    public final boolean i() {
        hkb hkbVar;
        if (this.F != null && (hkbVar = this.d) != null && hkbVar.v()) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        return !this.A0.contains(-9982);
    }

    public final void k(defpackage.hkb r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cx8.k(hkb):void");
    }

    public final void l(hkb hkbVar) {
        this.d = hkbVar;
        if (hkbVar == null) {
            setupImage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (hkbVar.K) {
            setupImage(hkbVar);
            if (hkbVar.A0 == 0 && hkbVar.B0 == 0) {
                hkbVar.y(new zm8((nnb) this, (byte) 16));
            } else {
                r();
            }
        } else {
            setupImage(hkbVar);
            r();
        }
        a();
        u(hkbVar);
        q(hkbVar, false);
        s(hkbVar, null, false);
    }

    public final void m(long j) {
        ctc ctcVar = this.e;
        if (ctcVar != null) {
            ctcVar.p0(j, false);
        } else if (i()) {
            this.F.m(j, false);
        } else {
            ctc ctcVar2 = this.y;
            if (ctcVar2 != null) {
                ctcVar2.p0(j, false);
            } else {
                ctc ctcVar3 = this.E;
                if (ctcVar3 != null) {
                    ctcVar3.p0(j, false);
                }
            }
        }
        w(true);
        y(true);
    }

    public final void n(hkb hkbVar, ijb ijbVar, long j) {
        this.d = hkbVar;
        if (hkbVar == null) {
            t(null, ijbVar, j);
            setupImage(null);
            setupCollage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (hkbVar.v()) {
            setupImage(null);
            t(null, ijbVar, j);
            setupCollage(hkbVar);
        } else if (hkbVar.K) {
            setupImage(hkbVar);
            setupCollage(null);
            t(hkbVar, ijbVar, j);
            if (hkbVar.A0 == 0 && hkbVar.B0 == 0) {
                hkbVar.y(new bx8(this, (byte) 0));
            } else {
                r();
            }
        } else {
            setupCollage(null);
            t(null, ijbVar, 0L);
            setupImage(hkbVar);
            r();
        }
        a();
        u(hkbVar);
        q(hkbVar, false);
        s(hkbVar, null, false);
    }

    public final void o(TextureView textureView, jj8 jj8Var) {
        TextureView textureView2 = this.r;
        if (textureView2 != null) {
            removeView(textureView2);
            this.r = null;
        }
        this.s = jj8Var;
        this.r = textureView;
        if (jj8Var != null) {
            int i = this.V;
            int i2 = this.W;
            oj4 oj4Var = jj8Var.m0;
            if (oj4Var != null) {
                oj4Var.f(i, i2);
            } else {
                jj8Var.K0 = i;
                jj8Var.L0 = i2;
            }
        }
        TextureView textureView3 = this.r;
        if (textureView3 != null) {
            addView(textureView3);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.l0) {
            v(motionEvent);
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public final void p(fc7 fc7Var) {
        long j;
        int maxCount;
        hkb hkbVar = this.d;
        if (hkbVar != null) {
            hkbVar.j = true;
            float f = 1.0f;
            if (fc7Var != null) {
                int i = fc7Var.K1;
                if (fc7Var.k != null) {
                    TLRPC.Document I0 = fc7Var.I0();
                    if (I0 != null && I0.id != 0) {
                        this.d.z = new TLRPC.TL_inputDocument();
                        TLRPC.InputDocument inputDocument = this.d.z;
                        inputDocument.id = I0.id;
                        inputDocument.file_reference = I0.file_reference;
                        inputDocument.access_hash = I0.access_hash;
                    }
                    int i2 = 0;
                    if (!TextUtils.isEmpty(fc7Var.k.attachPath)) {
                        this.d.y = fc7Var.k.attachPath;
                    } else {
                        uf4.I(i);
                        File M = uf4.M(I0, null, false, true);
                        if (M == null || !M.exists()) {
                            uf4.I(i);
                            M = uf4.M(I0, null, true, true);
                            if (M != null && M.exists()) {
                                this.d.y = M.getAbsolutePath();
                            } else {
                                hkb hkbVar2 = this.d;
                                hkbVar2.y = null;
                                hkbVar2.z = null;
                                hkbVar2.A = null;
                                hkbVar2.B = null;
                                hkbVar2.D = 0L;
                                hkbVar2.C = 0L;
                                hkbVar2.E = 0.0f;
                                hkbVar2.F = 1.0f;
                                return;
                            }
                        }
                        this.d.y = M.getAbsolutePath();
                    }
                    hkb hkbVar3 = this.d;
                    hkbVar3.A = null;
                    hkbVar3.B = null;
                    if (I0 != null) {
                        ArrayList<TLRPC.DocumentAttribute> arrayList = I0.attributes;
                        int size = arrayList.size();
                        int i3 = 0;
                        while (true) {
                            if (i3 >= size) {
                                break;
                            }
                            TLRPC.DocumentAttribute documentAttribute = arrayList.get(i3);
                            i3++;
                            TLRPC.DocumentAttribute documentAttribute2 = documentAttribute;
                            if (documentAttribute2 instanceof TLRPC.TL_documentAttributeAudio) {
                                this.d.A = documentAttribute2.performer;
                                if (!TextUtils.isEmpty(documentAttribute2.title)) {
                                    this.d.B = documentAttribute2.title;
                                }
                                this.d.C = (long) (documentAttribute2.duration * 1000.0d);
                            } else if (documentAttribute2 instanceof TLRPC.TL_documentAttributeFilename) {
                                this.d.B = documentAttribute2.file_name;
                            }
                        }
                    }
                    hkb hkbVar4 = this.d;
                    hkbVar4.D = 0L;
                    if (hkbVar4.K) {
                        hkbVar4.D = hkbVar4.Z * ((float) getDuration());
                    }
                    this.d.E = 0.0f;
                    if (i()) {
                        ArrayList arrayList2 = this.F.h;
                        int size2 = arrayList2.size();
                        while (i2 < size2) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            hkb hkbVar5 = ((tn2) obj).n;
                            if (hkbVar5 != null && hkbVar5.K) {
                                j = this.F.getDuration();
                                break;
                            }
                        }
                    }
                    hkb hkbVar6 = this.d;
                    if (hkbVar6.K) {
                        j = getDuration();
                    } else {
                        j = hkbVar6.C;
                    }
                    m5c m5cVar = this.G;
                    if (m5cVar == null) {
                        maxCount = 1;
                    } else {
                        maxCount = m5cVar.getMaxCount();
                    }
                    hkb hkbVar7 = this.d;
                    if (hkbVar7.C != 0) {
                        f = Math.min(1.0f, ((float) Math.min(j, maxCount * 59000)) / ((float) this.d.C));
                    }
                    hkbVar7.F = f;
                }
            }
            hkbVar.y = null;
            hkbVar.z = null;
            hkbVar.A = null;
            hkbVar.B = null;
            hkbVar.D = 0L;
            hkbVar.C = 0L;
            hkbVar.E = 0.0f;
            hkbVar.F = 1.0f;
        }
        q(this.d, true);
    }

    public final void q(hkb hkbVar, boolean z) {
        boolean z2;
        String str;
        float f;
        float f2;
        float f3;
        ctc ctcVar = this.E;
        if (ctcVar != null) {
            ctcVar.f0();
            this.E.l0();
            this.E = null;
        }
        if (hkbVar != null) {
            m5c m5cVar = this.G;
            boolean z3 = false;
            if (m5cVar != null) {
                String str2 = hkbVar.y;
                String str3 = hkbVar.A;
                String str4 = hkbVar.B;
                long j = hkbVar.C;
                long j2 = hkbVar.D;
                float f4 = hkbVar.E;
                float f5 = hkbVar.F;
                float f6 = hkbVar.G;
                if (!TextUtils.equals(m5cVar.P, str2)) {
                    e5c e5cVar = m5cVar.b0;
                    if (e5cVar != null) {
                        e5cVar.a();
                        m5cVar.b0 = null;
                        m5cVar.V = false;
                    }
                    m5cVar.P = str2;
                    m5cVar.v();
                }
                m5cVar.P = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                m5cVar.O = !isEmpty;
                if (isEmpty) {
                    m5cVar.Q = false;
                    str3 = null;
                    str4 = null;
                }
                if (TextUtils.isEmpty(str3)) {
                    str = null;
                } else {
                    str = str3;
                }
                if (TextUtils.isEmpty(str4)) {
                    str4 = null;
                }
                if (m5cVar.O) {
                    m5cVar.S = j;
                    m5cVar.R = j2 - (((float) j) * f4);
                    m5cVar.T = f4;
                    m5cVar.U = f5;
                    m5cVar.W = f6;
                    float f7 = 0.0f;
                    if (str != null) {
                        StaticLayout staticLayout = new StaticLayout(str, m5cVar.M0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        m5cVar.N0 = staticLayout;
                        if (staticLayout.getLineCount() > 0) {
                            f2 = m5cVar.N0.getLineWidth(0);
                        } else {
                            f2 = 0.0f;
                        }
                        m5cVar.O0 = f2;
                        if (m5cVar.N0.getLineCount() > 0) {
                            f3 = m5cVar.N0.getLineLeft(0);
                        } else {
                            f3 = 0.0f;
                        }
                        m5cVar.P0 = f3;
                    } else {
                        m5cVar.O0 = 0.0f;
                        m5cVar.N0 = null;
                    }
                    if (str4 != null) {
                        StaticLayout staticLayout2 = new StaticLayout(str4, m5cVar.Q0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        m5cVar.R0 = staticLayout2;
                        if (staticLayout2.getLineCount() > 0) {
                            f = m5cVar.R0.getLineWidth(0);
                        } else {
                            f = 0.0f;
                        }
                        m5cVar.S0 = f;
                        if (m5cVar.R0.getLineCount() > 0) {
                            f7 = m5cVar.R0.getLineLeft(0);
                        }
                        m5cVar.T0 = f7;
                    } else {
                        m5cVar.S0 = 0.0f;
                        m5cVar.R0 = null;
                    }
                }
                if (!z) {
                    z2 = true;
                    m5cVar.f0.g(m5cVar.O, true);
                } else {
                    z2 = true;
                }
                m5cVar.invalidate();
            } else {
                z2 = true;
            }
            if (hkbVar.y != null) {
                ctc ctcVar2 = new ctc();
                this.E = ctcVar2;
                ctcVar2.E = z2;
                ctcVar2.K = new hm8(this, (byte) 2);
                ctcVar2.i0(Uri.fromFile(new File(hkbVar.y)), "other");
                b();
                if (this.e != null && getDuration() > 0) {
                    long duration = hkbVar.Z * ((float) getDuration());
                    this.e.p0(duration, false);
                    this.G.setProgress(duration);
                }
                z2 = true;
                w(true);
            }
            xnb xnbVar = ((nnb) this).D0;
            bnb bnbVar = xnbVar.w1;
            if (bnbVar != null) {
                hkb hkbVar2 = xnbVar.L1;
                if (hkbVar2 != null && hkbVar2.y != null) {
                    z3 = z2;
                }
                bnbVar.setHasAudio(z3);
            }
        }
    }

    public final void r() {
        int i;
        if (this.d == null) {
            return;
        }
        if (getMeasuredHeight() > 0) {
            i = getMeasuredHeight();
        } else {
            i = bm.q.y;
        }
        hkb hkbVar = this.d;
        int i2 = hkbVar.A0;
        Paint paint = this.U;
        if (i2 != 0 && hkbVar.B0 != 0) {
            float f = i;
            hkb hkbVar2 = this.d;
            int i3 = hkbVar2.A0;
            this.V = i3;
            int i4 = hkbVar2.B0;
            this.W = i4;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{i3, i4}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            bsc bscVar = this.n;
            if (bscVar != null) {
                int i5 = this.V;
                int i6 = this.W;
                oj4 oj4Var = bscVar.b;
                if (oj4Var == null) {
                    bscVar.n = i5;
                    bscVar.r = i6;
                } else {
                    oj4Var.f(i5, i6);
                }
            }
            jj8 jj8Var = this.s;
            if (jj8Var != null) {
                int i7 = this.V;
                int i8 = this.W;
                oj4 oj4Var2 = jj8Var.m0;
                if (oj4Var2 != null) {
                    oj4Var2.f(i7, i8);
                } else {
                    jj8Var.K0 = i7;
                    jj8Var.L0 = i8;
                }
            }
        } else {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                new qr0(this, i, (byte) 3).a(sxe.b(bitmap, true));
            } else {
                paint.setShader(null);
            }
        }
        invalidate();
    }

    public final void s(hkb hkbVar, k0a k0aVar, boolean z) {
        ctc ctcVar;
        if (hkbVar != null && hkbVar.o0 != null) {
            ctc ctcVar2 = this.y;
            if (ctcVar2 != null) {
                ctcVar2.l0();
                this.y = null;
            }
            ctc ctcVar3 = new ctc();
            this.y = ctcVar3;
            ctcVar3.E = true;
            ctcVar3.K = new en4(this, (byte) 23);
            this.y.i0(Uri.fromFile(hkbVar.o0), "other");
            b();
            this.x = k0aVar;
            if (k0aVar != null && (ctcVar = this.y) != null) {
                ctcVar.z0(k0aVar.w0);
            }
            this.G.t(hkbVar.o0.getAbsolutePath(), hkbVar.q0, hkbVar.r0, hkbVar.s0, hkbVar.t0, hkbVar.u0, z);
            y(true);
            return;
        }
        ctc ctcVar4 = this.y;
        if (ctcVar4 != null) {
            ctcVar4.f0();
            this.y.l0();
            this.y = null;
        }
        m5c m5cVar = this.G;
        if (m5cVar != null) {
            m5cVar.setRoundNull(z);
        }
        this.x = null;
        bm.r(this.L);
    }

    public void set(hkb hkbVar) {
        n(hkbVar, null, 0L);
    }

    public void setAllowCropping(boolean z) {
        this.l0 = z;
    }

    public void setCollageView(un2 un2Var) {
        this.F = un2Var;
    }

    public void setCropEditorDrawing(b63 b63Var) {
        if (this.B0 != b63Var) {
            this.B0 = b63Var;
            invalidate();
        }
    }

    public void setDraw(boolean z) {
        this.f0 = z;
        invalidate();
    }

    public void setOnTapListener(Runnable runnable) {
        this.z0 = runnable;
    }

    public void setVideoTimelineView(m5c m5cVar) {
        this.G = m5cVar;
        if (m5cVar != null) {
            m5cVar.setDelegate(new wh8(this, (byte) 3));
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            set(null);
        }
    }

    public final void t(hkb hkbVar, ijb ijbVar, long j) {
        an0 an0Var;
        long j2;
        boolean z;
        ArrayList arrayList;
        fn0 fn0Var;
        float f = 0.0f;
        if (hkbVar != null && !hkbVar.v()) {
            ctc ctcVar = this.e;
            if (ctcVar != null) {
                ctcVar.l0();
                this.e = null;
            }
            ctc ctcVar2 = new ctc();
            this.e = ctcVar2;
            ctcVar2.E = true;
            ctcVar2.K = new ue3(this, hkbVar, new Runnable[]{ijbVar}, (byte) 27, (byte) 0);
            bsc bscVar = this.n;
            if (bscVar != null) {
                bscVar.clearAnimation();
                bsc bscVar2 = this.n;
                oj4 oj4Var = bscVar2.b;
                if (oj4Var != null) {
                    oj4Var.postRunnable(new mj4(oj4Var, (byte) 0));
                }
                bscVar2.a = null;
                removeView(this.n);
                this.n = null;
            }
            this.n = new bsc(this.e, getContext());
            this.H.e();
            bsc bscVar3 = this.n;
            if (hkbVar.u) {
                an0Var = null;
            } else {
                an0Var = this.H;
            }
            bscVar3.s = an0Var;
            oj4 oj4Var2 = bscVar3.b;
            if (oj4Var2 != null && (fn0Var = oj4Var2.J) != null) {
                an0 an0Var2 = fn0Var.t;
                if (an0Var2 != null && an0Var2.m != null) {
                    an0Var2.m = null;
                }
                fn0Var.t = an0Var;
                if (an0Var != null && an0Var.m != fn0Var) {
                    an0Var.m = fn0Var;
                    an0Var.d();
                }
            }
            this.n.setOpaque(false);
            a();
            v10 v10Var = this.I;
            if (v10Var != null && v10Var.g) {
                v10Var.a(this.n);
            } else {
                bsc bscVar4 = this.n;
                if (ijbVar != null) {
                    f = 1.0f;
                }
                bscVar4.setAlpha(f);
                addView(this.n, o6f.e(-2, -2, 51));
            }
            qc7 qc7Var = new qc7(this, (byte) 19);
            gkb gkbVar = hkbVar.d1;
            if (gkbVar != null) {
                qc7Var.a(gkbVar);
            } else if (hkbVar.K && Build.VERSION.SDK_INT >= 24) {
                Utilities.e.b(new dkb(hkbVar, qc7Var, (byte) 1));
            } else {
                ?? obj = new Object();
                hkbVar.d1 = obj;
                qc7Var.a(obj);
            }
            File file = hkbVar.Z0;
            if (file == null) {
                file = hkbVar.L;
            }
            this.e.i0(Uri.fromFile(file), "other");
            this.e.t0(this.A0.isEmpty());
            this.e.r0(true);
            if (hkbVar.h) {
                j2 = (hkbVar.Z * ((float) hkbVar.h0)) + ((float) j);
            } else {
                j2 = j;
            }
            int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i > 0) {
                this.e.p0(j2, false);
            }
            b();
            w(true);
            if (hkbVar.u && (arrayList = hkbVar.v) != null && arrayList.size() == 1 && ((fc7) hkbVar.v.get(0)).D == 5) {
                z = true;
            } else {
                z = false;
            }
            m5c m5cVar = this.G;
            File file2 = hkbVar.Z0;
            if (file2 == null) {
                file2 = hkbVar.L;
            }
            m5cVar.u(z, file2.getAbsolutePath(), getDuration(), hkbVar.P);
            this.G.setVideoLeft(hkbVar.Z);
            this.G.setVideoRight(hkbVar.a0);
            m5c m5cVar2 = this.G;
            if (m5cVar2 != null && i > 0) {
                m5cVar2.setProgress(j2);
                return;
            }
            return;
        }
        ctc ctcVar3 = this.e;
        if (ctcVar3 != null) {
            ctcVar3.f0();
            this.e.l0();
            this.e = null;
        }
        v10 v10Var2 = this.I;
        if (v10Var2 != null && v10Var2.g) {
            v10Var2.a(null);
        } else {
            bsc bscVar5 = this.n;
            if (bscVar5 != null) {
                bscVar5.clearAnimation();
                this.n.animate().alpha(0.0f).withEndAction(new bx8(this, (byte) 5)).start();
            }
        }
        m5c m5cVar3 = this.G;
        if (m5cVar3 != null) {
            m5cVar3.u(false, null, 1L, 0.0f);
        }
        bm.r(this.L);
        if (ijbVar != null) {
            bm.g3(ijbVar);
        }
    }

    public final void u(hkb hkbVar) {
        Drawable drawable = this.T;
        this.S = drawable;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        if (hkbVar == null) {
            this.T = null;
            return;
        }
        long j = hkbVar.z0;
        if (j != Long.MIN_VALUE) {
            Drawable d = d(this.T, hkbVar.a, j, hkbVar.y0);
            hkbVar.x0 = d;
            this.T = d;
            if (this.S != d) {
                this.S = null;
            }
            if (d != null) {
                d.setCallback(this);
            }
            an0 an0Var = this.H;
            if (an0Var != null) {
                Drawable drawable2 = this.T;
                if (drawable2 != null) {
                    if (drawable2 instanceof BitmapDrawable) {
                        an0Var.f(((BitmapDrawable) drawable2).getBitmap(), false);
                    } else {
                        int intrinsicWidth = drawable2.getIntrinsicWidth();
                        int intrinsicHeight = this.T.getIntrinsicHeight();
                        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
                            intrinsicWidth = 1080;
                            intrinsicHeight = 1920;
                        }
                        float f = intrinsicWidth;
                        float f2 = intrinsicHeight;
                        float max = Math.max(100.0f / f, 100.0f / f2);
                        if (max > 1.0f) {
                            intrinsicWidth = (int) (f * max);
                            intrinsicHeight = (int) (f2 * max);
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
                        this.T.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
                        this.T.draw(new Canvas(createBitmap));
                        an0Var.f(createBitmap, true);
                    }
                } else {
                    an0Var.f(null, false);
                }
            }
            invalidate();
            return;
        }
        this.T = null;
    }

    public final boolean v(MotionEvent motionEvent) {
        boolean z;
        double d;
        float f;
        hkb hkbVar;
        PointF pointF;
        boolean z2;
        boolean z3;
        if (this.l0) {
            if (motionEvent.getPointerCount() > 1) {
                z = true;
            } else {
                z = false;
            }
            PointF pointF2 = this.n0;
            if (z) {
                pointF2.x = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                pointF2.y = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                f = t7f.a(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
                d = Math.atan2(motionEvent.getY(1) - motionEvent.getY(0), motionEvent.getX(1) - motionEvent.getX(0));
            } else {
                pointF2.x = motionEvent.getX(0);
                pointF2.y = motionEvent.getY(0);
                d = 0.0d;
                f = 0.0f;
            }
            boolean z4 = this.q0;
            PointF pointF3 = this.m0;
            if (z4 != z) {
                pointF3.x = pointF2.x;
                pointF3.y = pointF2.y;
                this.o0 = f;
                this.p0 = d;
                this.q0 = z;
            }
            if (this.d != null) {
                float width = hkbVar.i0 / getWidth();
                int actionMasked = motionEvent.getActionMasked();
                Matrix matrix = this.t0;
                if (actionMasked == 0) {
                    this.v0 = 0.0f;
                    this.w0 = false;
                    invalidate();
                    this.x0 = true;
                    matrix.set(this.d.n0);
                }
                if (motionEvent.getActionMasked() == 2 && this.x0 && this.d != null) {
                    float f2 = pointF2.x * width;
                    float f3 = pointF2.y * width;
                    float f4 = pointF3.x * width;
                    float f5 = pointF3.y * width;
                    if (motionEvent.getPointerCount() > 1) {
                        float f6 = this.o0;
                        if (f6 != 0.0f) {
                            float f7 = f / f6;
                            matrix.postScale(f7, f7, f2, f3);
                        }
                        pointF = pointF2;
                        float degrees = (float) Math.toDegrees(d - this.p0);
                        float f8 = this.v0 + degrees;
                        this.v0 = f8;
                        if (!this.s0) {
                            if (Math.abs(f8) > 20.0f) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            this.s0 = z2;
                            if (!z2) {
                                c(matrix);
                                if ((Math.round(this.e0 / 90.0f) * 90.0f) - this.e0 > 20.0f) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                this.s0 = z3;
                            }
                            if (!this.w0) {
                                bm.b4(this);
                                this.w0 = true;
                            }
                        }
                        if (this.s0) {
                            matrix.postRotate(degrees, f2, f3);
                        }
                        this.r0 = true;
                    } else {
                        pointF = pointF2;
                    }
                    if (motionEvent.getPointerCount() > 1 || this.r0) {
                        matrix.postTranslate(f2 - f4, f3 - f5);
                    }
                    Matrix matrix2 = this.u0;
                    matrix2.set(matrix);
                    Matrix matrix3 = this.a0;
                    matrix3.set(matrix);
                    c(matrix3);
                    float round = (Math.round(this.e0 / 90.0f) * 90.0f) - this.e0;
                    if (this.s0) {
                        if (Math.abs(round) < 3.5f) {
                            matrix2.postRotate(round, this.c0, this.d0);
                            if (!this.w0) {
                                bm.b4(this);
                                this.w0 = true;
                            }
                        } else {
                            this.w0 = false;
                        }
                    }
                    this.d.n0.set(matrix2);
                    this.d.j = true;
                    a();
                    invalidate();
                } else {
                    pointF = pointF2;
                }
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (motionEvent.getPointerCount() <= 1) {
                        this.r0 = false;
                        xnb xnbVar = ((nnb) this).D0;
                        xnbVar.p1.a(true, false, xnbVar.j0);
                        xnbVar.p1.b(xnbVar.d1.getText());
                    }
                    this.x0 = false;
                    this.s0 = false;
                    this.v0 = 0.0f;
                    this.w0 = false;
                    invalidate();
                }
                PointF pointF4 = pointF;
                pointF3.x = pointF4.x;
                pointF3.y = pointF4.y;
                this.o0 = f;
                this.p0 = d;
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.T != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public final void w(boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cx8.w(boolean):void");
    }

    public final void x(int i, boolean z) {
        HashSet hashSet = this.A0;
        if (z) {
            hashSet.add(Integer.valueOf(i));
        } else {
            hashSet.remove(Integer.valueOf(i));
        }
        ctc ctcVar = this.e;
        if (ctcVar != null) {
            ctcVar.t0(hashSet.isEmpty());
        }
        un2 un2Var = this.F;
        if (un2Var != null) {
            un2Var.setPlaying(hashSet.isEmpty());
        }
        w(true);
        y(true);
    }

    public final void y(boolean z) {
        long S;
        boolean c0;
        float f;
        boolean z2;
        int i;
        if (this.y != null && this.d != null) {
            boolean z3 = true;
            if (this.e == null && !i()) {
                this.y.t0(this.A0.isEmpty());
                this.y.r0(true);
                k0a k0aVar = this.x;
                if (k0aVar != null && !k0aVar.D0) {
                    k0aVar.D0 = true;
                    k0aVar.E0.g(true, true);
                    k0aVar.invalidate();
                }
                long S2 = this.y.S();
                if (z && this.y.U() != -9223372036854775807L) {
                    float U = ((float) S2) / ((float) this.y.U());
                    hkb hkbVar = this.d;
                    if ((U < hkbVar.s0 || U > hkbVar.t0) && System.currentTimeMillis() - this.K > 500) {
                        this.K = System.currentTimeMillis();
                        this.y.p0(-this.d.r0, false);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i()) {
                S = this.F.getPositionWithOffset();
                c0 = this.F.r0;
            } else {
                S = this.e.S();
                c0 = this.e.c0();
            }
            hkb hkbVar2 = this.d;
            float f2 = hkbVar2.t0;
            float f3 = hkbVar2.s0;
            long j = (f2 - f3) * ((float) hkbVar2.q0);
            long j2 = hkbVar2.r0;
            if (S >= j2 && S <= j + j2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!c0 || !z2) {
                z3 = false;
            }
            long j3 = (S - j2) + (f3 * f);
            k0a k0aVar2 = this.x;
            if (k0aVar2 != null && k0aVar2.D0 != z2) {
                k0aVar2.D0 = z2;
                k0aVar2.invalidate();
            }
            if (this.y.c0() != z3) {
                this.y.t0(z3);
                this.y.p0(j3, false);
            } else if (z) {
                long abs = Math.abs(this.y.S() - j3);
                if (i()) {
                    i = 300;
                } else {
                    i = 120;
                }
                if (abs > i) {
                    this.y.p0(j3, false);
                }
            }
        }
    }
}
