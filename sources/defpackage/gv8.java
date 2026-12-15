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
public abstract class gv8 extends FrameLayout {
    public static final int C0 = 0;
    public final HashSet A0;
    public g63 B0;
    public mpc E;
    public wn2 F;
    public k2c G;
    public final cn0 H;
    public final v10 I;
    public long J;
    public long K;
    public final ev8 L;
    public final ev8 M;
    public final ev8 N;
    public wjb O;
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
    public whb d;
    public float d0;
    public mpc e;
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
    public moc n;
    public final PointF n0;
    public float o0;
    public double p0;
    public boolean q0;
    public TextureView r;
    public boolean r0;
    public oh8 s;
    public boolean s0;
    public final Matrix t0;
    public final Matrix u0;
    public float v0;
    public wjb w;
    public boolean w0;
    public ky9 x;
    public boolean x0;
    public mpc y;
    public long y0;
    public Runnable z0;

    public gv8(Activity activity, cn0 cn0Var, v10 v10Var) {
        super(activity);
        this.b = new Rect();
        this.c = new Rect();
        Paint paint = new Paint(1);
        new ev8(this, (byte) 1);
        this.L = new ev8(this, (byte) 2);
        this.M = new ev8(this, (byte) 3);
        this.N = new ev8(this, (byte) 4);
        this.Q = new gn(this, 0L, 350L, f73.h);
        this.R = new Paint(7);
        this.U = new Paint(1);
        this.a0 = new Matrix();
        this.b0 = new float[2];
        this.f0 = true;
        this.g0 = new gn(this, 0L, 320L, f73.g);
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
        this.H = cn0Var;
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
            TLRPC.UserFull Y1 = ij7.s1(i).Y1(j);
            if (Y1 != null) {
                wallPaper = Y1.wallpaper;
            }
        } else {
            TLRPC.ChatFull N0 = ij7.s1(i).N0(-j);
            if (N0 != null) {
                wallPaper = N0.wallpaper;
            }
        }
        return e(drawable, i, wallPaper, z);
    }

    public static android.graphics.drawable.Drawable e(android.graphics.drawable.Drawable r5, int r6, org.telegram.tgnet.TLRPC.WallPaper r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gv8.e(android.graphics.drawable.Drawable, int, org.telegram.tgnet.TLRPC$WallPaper, boolean):android.graphics.drawable.Drawable");
    }

    public static Drawable f(int i, final c24 c24Var, final boolean z) {
        if (c24Var.l()) {
            vxb.F(c24.d(z), c24Var.g(i, z ? 1 : 0), ((b24) c24Var.f.get(z ? 1 : 0)).g, 0, false);
            return new ColorDrawable(-16777216);
        }
        SparseIntArray g = c24Var.g(i, z ? 1 : 0);
        int i2 = vxb.ye;
        int i3 = g.get(i2, vxb.v0(null, i2, false));
        int i4 = vxb.ze;
        int i5 = g.get(i4, vxb.v0(null, i4, false));
        int i6 = vxb.Ae;
        int i7 = g.get(i6, vxb.v0(null, i6, false));
        int i8 = vxb.Be;
        int i9 = g.get(i8, vxb.v0(null, i8, false));
        final un7 un7Var = new un7();
        un7Var.v(c24Var.j(z ? 1 : 0).settings.intensity, un7Var.t);
        un7Var.q(true, i3, i5, i7, i9);
        un7Var.x(0);
        final int f = un7Var.f();
        c24Var.n(z ? 1 : 0, new ResultCallback() {
            @Override
            public final void onComplete(Object obj) {
                Pair pair = (Pair) obj;
                if (pair != null) {
                    long longValue = ((Long) pair.first).longValue();
                    Bitmap bitmap = ((n5d) pair.second).a;
                    c24 c24Var2 = c24.this;
                    if (longValue == c24Var2.h(z ? 1 : 0) && bitmap != null) {
                        int i10 = c24Var2.j(z ? 1 : 0).settings.intensity;
                        un7 un7Var2 = un7Var;
                        un7Var2.v(i10, bitmap);
                        un7Var2.w(f);
                        un7Var2.u(1.0f);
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
        return un7Var;
    }

    private void setupCollage(whb whbVar) {
        ArrayList<whb> arrayList;
        k2c k2cVar = this.G;
        if (k2cVar != null) {
            if (whbVar != null) {
                arrayList = whbVar.T;
            } else {
                arrayList = null;
            }
            k2cVar.setCollage(arrayList);
        }
    }

    private void setupImage(whb whbVar) {
        Utilities.g.b(new bl8(this, whbVar, (byte) 9));
    }

    public abstract void a();

    public final void b() {
        float f;
        float f2;
        mpc mpcVar = this.e;
        float f3 = 0.0f;
        if (mpcVar != null) {
            if (!this.P) {
                whb whbVar = this.d;
                if (whbVar != null) {
                    if (!whbVar.Y) {
                        f2 = whbVar.P;
                    }
                } else {
                    f2 = 1.0f;
                }
                mpcVar.A0(f2);
            }
            f2 = 0.0f;
            mpcVar.A0(f2);
        }
        mpc mpcVar2 = this.y;
        if (mpcVar2 != null) {
            if (this.P) {
                f = 0.0f;
            } else {
                whb whbVar2 = this.d;
                if (whbVar2 != null) {
                    f = whbVar2.u0;
                } else {
                    f = 1.0f;
                }
            }
            mpcVar2.A0(f);
        }
        mpc mpcVar3 = this.E;
        if (mpcVar3 != null) {
            if (!this.P) {
                whb whbVar3 = this.d;
                if (whbVar3 != null) {
                    f3 = whbVar3.G;
                } else {
                    f3 = 1.0f;
                }
            }
            mpcVar3.A0(f3);
        }
        wn2 wn2Var = this.F;
        if (wn2Var != null) {
            wn2Var.setMuted(this.P);
        }
    }

    public final void c(Matrix matrix) {
        whb whbVar = this.d;
        if (whbVar == null) {
            return;
        }
        float[] fArr = this.b0;
        fArr[0] = whbVar.k0 / 2.0f;
        fArr[1] = whbVar.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.c0 = fArr[0];
        this.d0 = fArr[1];
        whb whbVar2 = this.d;
        fArr[0] = whbVar2.k0;
        fArr[1] = whbVar2.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.e0 = (float) Math.toDegrees(Math.atan2(fArr[1] - this.d0, fArr[0] - this.c0));
        float f = fArr[0];
        float f2 = fArr[1];
        whb whbVar3 = this.d;
        fArr[0] = whbVar3.k0 / 2.0f;
        fArr[1] = whbVar3.l0;
        matrix.mapPoints(fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        boolean z;
        whb whbVar;
        iu6 iu6Var;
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
            if (!(drawable instanceof un7) || ((un7) drawable).t != null) {
                f = this.Q.e(false, 1.0f);
            }
            Drawable drawable2 = this.S;
            if (drawable2 != null && f < 1.0f) {
                drawable2.setAlpha((int) ((1.0f - f) * 255.0f));
                whb.j(canvas, this.S, getWidth(), getHeight());
            }
            this.T.setAlpha((int) (f * 255.0f));
            whb.j(canvas, this.T, getWidth(), getHeight());
            if (this.h0) {
                canvas.restore();
            }
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.U);
        }
        g63 g63Var = this.B0;
        if (g63Var != null) {
            g63Var.d.b(canvas2, true);
        } else if (this.f0 && this.d != null && !i()) {
            if (this.a == null) {
                z = true;
            } else {
                z = false;
            }
            float d = this.g0.d(z);
            if (this.a != null) {
                canvas2.save();
                canvas2.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
                canvas2.concat(this.d.n0);
                if (this.d.m0 != null) {
                    canvas2.translate(whbVar.k0 / 2.0f, whbVar.l0 / 2.0f);
                    canvas2.rotate(-this.d.Q);
                    whb whbVar2 = this.d;
                    int i = whbVar2.k0;
                    int i2 = whbVar2.l0;
                    int i3 = whbVar2.Q;
                    iu6 iu6Var2 = whbVar2.m0;
                    if (((i3 + iu6Var2.k) / 90) % 2 == 1) {
                        i2 = i;
                        i = i2;
                    }
                    float f2 = iu6Var2.e;
                    float f3 = iu6Var2.f;
                    float f4 = i;
                    float f5 = i2;
                    canvas2.clipRect(((-i) * f2) / 2.0f, ((-i2) * f3) / 2.0f, (f2 * f4) / 2.0f, (f3 * f5) / 2.0f);
                    float f6 = this.d.m0.c;
                    canvas2.scale(f6, f6);
                    iu6 iu6Var3 = this.d.m0;
                    canvas2.translate(iu6Var3.a * f4, iu6Var3.b * f5);
                    canvas2.rotate(this.d.m0.d + iu6Var.k);
                    if (this.d.m0.l) {
                        canvas2.scale(-1.0f, 1.0f);
                    }
                    canvas2.rotate(this.d.Q);
                    whb whbVar3 = this.d;
                    canvas2.translate((-whbVar3.k0) / 2.0f, (-whbVar3.l0) / 2.0f);
                }
                Paint paint = this.R;
                paint.setAlpha((int) ((1.0f - d) * 255.0f));
                int width = this.a.getWidth();
                int height = this.a.getHeight();
                Rect rect = this.b;
                rect.set(0, 0, width, height);
                whb whbVar4 = this.d;
                int i4 = whbVar4.k0;
                int i5 = whbVar4.l0;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gv8.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        whb whbVar;
        whb whbVar2;
        moc mocVar = this.n;
        if (view == mocVar && (whbVar2 = this.d) != null && whbVar2.u) {
            return false;
        }
        if ((view == mocVar || view == this.r) && (whbVar = this.d) != null && whbVar.m0 != null) {
            canvas.save();
            canvas.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
            canvas.concat(this.d.n0);
            whb whbVar3 = this.d;
            if (whbVar3.m0 != null) {
                canvas.translate(whbVar3.k0 / 2.0f, whbVar3.l0 / 2.0f);
                canvas.rotate(-this.d.Q);
                whb whbVar4 = this.d;
                int i = whbVar4.k0;
                int i2 = whbVar4.l0;
                int i3 = whbVar4.Q;
                iu6 iu6Var = whbVar4.m0;
                if (((i3 + iu6Var.k) / 90) % 2 == 1) {
                    i2 = i;
                    i = i2;
                }
                float f = iu6Var.e;
                float f2 = iu6Var.f;
                canvas.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (i * f) / 2.0f, (i2 * f2) / 2.0f);
                canvas.rotate(this.d.Q);
                whb whbVar5 = this.d;
                canvas.translate((-whbVar5.k0) / 2.0f, (-whbVar5.l0) / 2.0f);
            }
            canvas.concat(this.i0);
            canvas.scale(1.0f / (getWidth() / this.d.i0), 1.0f / (getHeight() / this.d.j0));
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void g(qmc qmcVar, View... viewArr) {
        moc mocVar;
        int M = (int) (bm.M(26.0f) * bm.p);
        int M2 = (int) (bm.M(30.33f) * bm.p);
        int M3 = (int) (bm.M(4.0f) * bm.p);
        ?? r5 = new Bitmap[viewArr.length];
        for (int i = 0; i < viewArr.length; i++) {
            View view = viewArr[i];
            if (view != null && view.getWidth() >= 0 && viewArr[i].getHeight() > 0) {
                View view2 = viewArr[i];
                if (view2 == this && (mocVar = this.n) != null) {
                    r5[i] = mocVar.getBitmap();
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
        Utilities.e.b(new yv2(M, M2, M3, r5, qmcVar, (byte) 1));
    }

    public int getContentHeight() {
        whb whbVar = this.d;
        if (whbVar == null) {
            return 1;
        }
        return whbVar.l0;
    }

    public int getContentWidth() {
        whb whbVar = this.d;
        if (whbVar == null) {
            return 1;
        }
        return whbVar.k0;
    }

    public long getCurrentPosition() {
        mpc mpcVar = this.e;
        if (mpcVar != null) {
            return mpcVar.S();
        }
        mpc mpcVar2 = this.y;
        if (mpcVar2 != null) {
            return mpcVar2.S();
        }
        mpc mpcVar3 = this.E;
        if (mpcVar3 != null) {
            return mpcVar3.S();
        }
        return 0L;
    }

    public long getDuration() {
        whb whbVar = this.d;
        if (whbVar != null) {
            double d = whbVar.i;
            if (d >= 0.0d) {
                return (long) (d * 1000.0d);
            }
        }
        mpc mpcVar = this.e;
        if (mpcVar != null && mpcVar.U() != -9223372036854775807L) {
            return this.e.U();
        }
        return 1L;
    }

    public int getOrientation() {
        whb whbVar = this.d;
        if (whbVar == null) {
            return 0;
        }
        return whbVar.Q;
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

    public moc getTextureView() {
        return this.n;
    }

    public abstract void h();

    public final boolean i() {
        whb whbVar;
        if (this.F != null && (whbVar = this.d) != null && whbVar.v()) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        return !this.A0.contains(-9982);
    }

    public final void k(defpackage.whb r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gv8.k(whb):void");
    }

    public final void l(whb whbVar) {
        this.d = whbVar;
        if (whbVar == null) {
            setupImage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (whbVar.K) {
            setupImage(whbVar);
            if (whbVar.A0 == 0 && whbVar.B0 == 0) {
                whbVar.y(new dl8((clb) this, (byte) 17));
            } else {
                r();
            }
        } else {
            setupImage(whbVar);
            r();
        }
        a();
        u(whbVar);
        q(whbVar, false);
        s(whbVar, null, false);
    }

    public final void m(long j) {
        mpc mpcVar = this.e;
        if (mpcVar != null) {
            mpcVar.p0(j, false);
        } else if (i()) {
            this.F.m(j, false);
        } else {
            mpc mpcVar2 = this.y;
            if (mpcVar2 != null) {
                mpcVar2.p0(j, false);
            } else {
                mpc mpcVar3 = this.E;
                if (mpcVar3 != null) {
                    mpcVar3.p0(j, false);
                }
            }
        }
        w(true);
        y(true);
    }

    public final void n(whb whbVar, efb efbVar, long j) {
        this.d = whbVar;
        if (whbVar == null) {
            t(null, efbVar, j);
            setupImage(null);
            setupCollage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (whbVar.v()) {
            setupImage(null);
            t(null, efbVar, j);
            setupCollage(whbVar);
        } else if (whbVar.K) {
            setupImage(whbVar);
            setupCollage(null);
            t(whbVar, efbVar, j);
            if (whbVar.A0 == 0 && whbVar.B0 == 0) {
                whbVar.y(new ev8(this, (byte) 0));
            } else {
                r();
            }
        } else {
            setupCollage(null);
            t(null, efbVar, 0L);
            setupImage(whbVar);
            r();
        }
        a();
        u(whbVar);
        q(whbVar, false);
        s(whbVar, null, false);
    }

    public final void o(TextureView textureView, oh8 oh8Var) {
        TextureView textureView2 = this.r;
        if (textureView2 != null) {
            removeView(textureView2);
            this.r = null;
        }
        this.s = oh8Var;
        this.r = textureView;
        if (oh8Var != null) {
            int i = this.V;
            int i2 = this.W;
            pj4 pj4Var = oh8Var.m0;
            if (pj4Var != null) {
                pj4Var.f(i, i2);
            } else {
                oh8Var.K0 = i;
                oh8Var.L0 = i2;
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

    public final void p(xa7 xa7Var) {
        long j;
        int maxCount;
        whb whbVar = this.d;
        if (whbVar != null) {
            whbVar.j = true;
            float f = 1.0f;
            if (xa7Var != null) {
                int i = xa7Var.K1;
                if (xa7Var.k != null) {
                    TLRPC.Document F0 = xa7Var.F0();
                    if (F0 != null && F0.id != 0) {
                        this.d.z = new TLRPC.TL_inputDocument();
                        TLRPC.InputDocument inputDocument = this.d.z;
                        inputDocument.id = F0.id;
                        inputDocument.file_reference = F0.file_reference;
                        inputDocument.access_hash = F0.access_hash;
                    }
                    int i2 = 0;
                    if (!TextUtils.isEmpty(xa7Var.k.attachPath)) {
                        this.d.y = xa7Var.k.attachPath;
                    } else {
                        uf4.H(i);
                        File L = uf4.L(F0, null, false, true);
                        if (L == null || !L.exists()) {
                            uf4.H(i);
                            L = uf4.L(F0, null, true, true);
                            if (L != null && L.exists()) {
                                this.d.y = L.getAbsolutePath();
                            } else {
                                whb whbVar2 = this.d;
                                whbVar2.y = null;
                                whbVar2.z = null;
                                whbVar2.A = null;
                                whbVar2.B = null;
                                whbVar2.D = 0L;
                                whbVar2.C = 0L;
                                whbVar2.E = 0.0f;
                                whbVar2.F = 1.0f;
                                return;
                            }
                        }
                        this.d.y = L.getAbsolutePath();
                    }
                    whb whbVar3 = this.d;
                    whbVar3.A = null;
                    whbVar3.B = null;
                    if (F0 != null) {
                        ArrayList<TLRPC.DocumentAttribute> arrayList = F0.attributes;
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
                    whb whbVar4 = this.d;
                    whbVar4.D = 0L;
                    if (whbVar4.K) {
                        whbVar4.D = whbVar4.Z * ((float) getDuration());
                    }
                    this.d.E = 0.0f;
                    if (i()) {
                        ArrayList arrayList2 = this.F.h;
                        int size2 = arrayList2.size();
                        while (i2 < size2) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            whb whbVar5 = ((vn2) obj).n;
                            if (whbVar5 != null && whbVar5.K) {
                                j = this.F.getDuration();
                                break;
                            }
                        }
                    }
                    whb whbVar6 = this.d;
                    if (whbVar6.K) {
                        j = getDuration();
                    } else {
                        j = whbVar6.C;
                    }
                    k2c k2cVar = this.G;
                    if (k2cVar == null) {
                        maxCount = 1;
                    } else {
                        maxCount = k2cVar.getMaxCount();
                    }
                    whb whbVar7 = this.d;
                    if (whbVar7.C != 0) {
                        f = Math.min(1.0f, ((float) Math.min(j, maxCount * 59000)) / ((float) this.d.C));
                    }
                    whbVar7.F = f;
                }
            }
            whbVar.y = null;
            whbVar.z = null;
            whbVar.A = null;
            whbVar.B = null;
            whbVar.D = 0L;
            whbVar.C = 0L;
            whbVar.E = 0.0f;
            whbVar.F = 1.0f;
        }
        q(this.d, true);
    }

    public final void q(whb whbVar, boolean z) {
        boolean z2;
        String str;
        float f;
        float f2;
        float f3;
        mpc mpcVar = this.E;
        if (mpcVar != null) {
            mpcVar.f0();
            this.E.l0();
            this.E = null;
        }
        if (whbVar != null) {
            k2c k2cVar = this.G;
            boolean z3 = false;
            if (k2cVar != null) {
                String str2 = whbVar.y;
                String str3 = whbVar.A;
                String str4 = whbVar.B;
                long j = whbVar.C;
                long j2 = whbVar.D;
                float f4 = whbVar.E;
                float f5 = whbVar.F;
                float f6 = whbVar.G;
                if (!TextUtils.equals(k2cVar.P, str2)) {
                    d2c d2cVar = k2cVar.b0;
                    if (d2cVar != null) {
                        d2cVar.a();
                        k2cVar.b0 = null;
                        k2cVar.V = false;
                    }
                    k2cVar.P = str2;
                    k2cVar.p();
                }
                k2cVar.P = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                k2cVar.O = !isEmpty;
                if (isEmpty) {
                    k2cVar.Q = false;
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
                if (k2cVar.O) {
                    k2cVar.S = j;
                    k2cVar.R = j2 - (((float) j) * f4);
                    k2cVar.T = f4;
                    k2cVar.U = f5;
                    k2cVar.W = f6;
                    float f7 = 0.0f;
                    if (str != null) {
                        StaticLayout staticLayout = new StaticLayout(str, k2cVar.M0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        k2cVar.N0 = staticLayout;
                        if (staticLayout.getLineCount() > 0) {
                            f2 = k2cVar.N0.getLineWidth(0);
                        } else {
                            f2 = 0.0f;
                        }
                        k2cVar.O0 = f2;
                        if (k2cVar.N0.getLineCount() > 0) {
                            f3 = k2cVar.N0.getLineLeft(0);
                        } else {
                            f3 = 0.0f;
                        }
                        k2cVar.P0 = f3;
                    } else {
                        k2cVar.O0 = 0.0f;
                        k2cVar.N0 = null;
                    }
                    if (str4 != null) {
                        StaticLayout staticLayout2 = new StaticLayout(str4, k2cVar.Q0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        k2cVar.R0 = staticLayout2;
                        if (staticLayout2.getLineCount() > 0) {
                            f = k2cVar.R0.getLineWidth(0);
                        } else {
                            f = 0.0f;
                        }
                        k2cVar.S0 = f;
                        if (k2cVar.R0.getLineCount() > 0) {
                            f7 = k2cVar.R0.getLineLeft(0);
                        }
                        k2cVar.T0 = f7;
                    } else {
                        k2cVar.S0 = 0.0f;
                        k2cVar.R0 = null;
                    }
                }
                if (!z) {
                    z2 = true;
                    k2cVar.f0.f(k2cVar.O, true);
                } else {
                    z2 = true;
                }
                k2cVar.invalidate();
            } else {
                z2 = true;
            }
            if (whbVar.y != null) {
                mpc mpcVar2 = new mpc();
                this.E = mpcVar2;
                mpcVar2.E = z2;
                mpcVar2.K = new vl4(this, (byte) 29);
                mpcVar2.i0(Uri.fromFile(new File(whbVar.y)), "other");
                b();
                if (this.e != null && getDuration() > 0) {
                    long duration = whbVar.Z * ((float) getDuration());
                    this.e.p0(duration, false);
                    this.G.setProgress(duration);
                }
                z2 = true;
                w(true);
            }
            nlb nlbVar = ((clb) this).D0;
            rkb rkbVar = nlbVar.w1;
            if (rkbVar != null) {
                whb whbVar2 = nlbVar.L1;
                if (whbVar2 != null && whbVar2.y != null) {
                    z3 = z2;
                }
                rkbVar.setHasAudio(z3);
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
        whb whbVar = this.d;
        int i2 = whbVar.A0;
        Paint paint = this.U;
        if (i2 != 0 && whbVar.B0 != 0) {
            float f = i;
            whb whbVar2 = this.d;
            int i3 = whbVar2.A0;
            this.V = i3;
            int i4 = whbVar2.B0;
            this.W = i4;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{i3, i4}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            moc mocVar = this.n;
            if (mocVar != null) {
                int i5 = this.V;
                int i6 = this.W;
                pj4 pj4Var = mocVar.b;
                if (pj4Var == null) {
                    mocVar.n = i5;
                    mocVar.r = i6;
                } else {
                    pj4Var.f(i5, i6);
                }
            }
            oh8 oh8Var = this.s;
            if (oh8Var != null) {
                int i7 = this.V;
                int i8 = this.W;
                pj4 pj4Var2 = oh8Var.m0;
                if (pj4Var2 != null) {
                    pj4Var2.f(i7, i8);
                } else {
                    oh8Var.K0 = i7;
                    oh8Var.L0 = i8;
                }
            }
        } else {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                new sr0(this, i, (byte) 4).a(bue.b(bitmap, true));
            } else {
                paint.setShader(null);
            }
        }
        invalidate();
    }

    public final void s(whb whbVar, ky9 ky9Var, boolean z) {
        mpc mpcVar;
        if (whbVar != null && whbVar.o0 != null) {
            mpc mpcVar2 = this.y;
            if (mpcVar2 != null) {
                mpcVar2.l0();
                this.y = null;
            }
            mpc mpcVar3 = new mpc();
            this.y = mpcVar3;
            mpcVar3.E = true;
            mpcVar3.K = new fv8(this, (byte) 0);
            this.y.i0(Uri.fromFile(whbVar.o0), "other");
            b();
            this.x = ky9Var;
            if (ky9Var != null && (mpcVar = this.y) != null) {
                mpcVar.z0(ky9Var.w0);
            }
            this.G.n(whbVar.o0.getAbsolutePath(), whbVar.q0, whbVar.r0, whbVar.s0, whbVar.t0, whbVar.u0, z);
            y(true);
            return;
        }
        mpc mpcVar4 = this.y;
        if (mpcVar4 != null) {
            mpcVar4.f0();
            this.y.l0();
            this.y = null;
        }
        k2c k2cVar = this.G;
        if (k2cVar != null) {
            k2cVar.setRoundNull(z);
        }
        this.x = null;
        bm.r(this.L);
    }

    public void set(whb whbVar) {
        n(whbVar, null, 0L);
    }

    public void setAllowCropping(boolean z) {
        this.l0 = z;
    }

    public void setCollageView(wn2 wn2Var) {
        this.F = wn2Var;
    }

    public void setCropEditorDrawing(g63 g63Var) {
        if (this.B0 != g63Var) {
            this.B0 = g63Var;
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

    public void setVideoTimelineView(k2c k2cVar) {
        this.G = k2cVar;
        if (k2cVar != null) {
            k2cVar.setDelegate(new t64(this));
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            set(null);
        }
    }

    public final void t(whb whbVar, efb efbVar, long j) {
        cn0 cn0Var;
        long j2;
        boolean z;
        ArrayList arrayList;
        hn0 hn0Var;
        float f = 0.0f;
        if (whbVar != null && !whbVar.v()) {
            mpc mpcVar = this.e;
            if (mpcVar != null) {
                mpcVar.l0();
                this.e = null;
            }
            mpc mpcVar2 = new mpc();
            this.e = mpcVar2;
            mpcVar2.E = true;
            mpcVar2.K = new jp3(this, whbVar, new Runnable[]{efbVar}, false, (byte) 26);
            moc mocVar = this.n;
            if (mocVar != null) {
                mocVar.clearAnimation();
                moc mocVar2 = this.n;
                pj4 pj4Var = mocVar2.b;
                if (pj4Var != null) {
                    pj4Var.postRunnable(new nj4(pj4Var, (byte) 0));
                }
                mocVar2.a = null;
                removeView(this.n);
                this.n = null;
            }
            this.n = new moc(this.e, getContext());
            this.H.e();
            moc mocVar3 = this.n;
            if (whbVar.u) {
                cn0Var = null;
            } else {
                cn0Var = this.H;
            }
            mocVar3.s = cn0Var;
            pj4 pj4Var2 = mocVar3.b;
            if (pj4Var2 != null && (hn0Var = pj4Var2.J) != null) {
                cn0 cn0Var2 = hn0Var.t;
                if (cn0Var2 != null && cn0Var2.m != null) {
                    cn0Var2.m = null;
                }
                hn0Var.t = cn0Var;
                if (cn0Var != null && cn0Var.m != hn0Var) {
                    cn0Var.m = hn0Var;
                    cn0Var.d();
                }
            }
            this.n.setOpaque(false);
            a();
            v10 v10Var = this.I;
            if (v10Var != null && v10Var.g) {
                v10Var.a(this.n);
            } else {
                moc mocVar4 = this.n;
                if (efbVar != null) {
                    f = 1.0f;
                }
                mocVar4.setAlpha(f);
                addView(this.n, x2f.e(-2, -2, 51));
            }
            lc7 lc7Var = new lc7(this, (byte) 18);
            vhb vhbVar = whbVar.d1;
            if (vhbVar != null) {
                lc7Var.a(vhbVar);
            } else if (whbVar.K && Build.VERSION.SDK_INT >= 24) {
                Utilities.e.b(new shb(whbVar, lc7Var, (byte) 1));
            } else {
                ?? obj = new Object();
                whbVar.d1 = obj;
                lc7Var.a(obj);
            }
            File file = whbVar.Z0;
            if (file == null) {
                file = whbVar.L;
            }
            this.e.i0(Uri.fromFile(file), "other");
            this.e.t0(this.A0.isEmpty());
            this.e.r0(true);
            if (whbVar.h) {
                j2 = (whbVar.Z * ((float) whbVar.h0)) + ((float) j);
            } else {
                j2 = j;
            }
            int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i > 0) {
                this.e.p0(j2, false);
            }
            b();
            w(true);
            if (whbVar.u && (arrayList = whbVar.v) != null && arrayList.size() == 1 && ((xa7) whbVar.v.get(0)).D == 5) {
                z = true;
            } else {
                z = false;
            }
            k2c k2cVar = this.G;
            File file2 = whbVar.Z0;
            if (file2 == null) {
                file2 = whbVar.L;
            }
            k2cVar.o(z, file2.getAbsolutePath(), getDuration(), whbVar.P);
            this.G.setVideoLeft(whbVar.Z);
            this.G.setVideoRight(whbVar.a0);
            k2c k2cVar2 = this.G;
            if (k2cVar2 != null && i > 0) {
                k2cVar2.setProgress(j2);
                return;
            }
            return;
        }
        mpc mpcVar3 = this.e;
        if (mpcVar3 != null) {
            mpcVar3.f0();
            this.e.l0();
            this.e = null;
        }
        v10 v10Var2 = this.I;
        if (v10Var2 != null && v10Var2.g) {
            v10Var2.a(null);
        } else {
            moc mocVar5 = this.n;
            if (mocVar5 != null) {
                mocVar5.clearAnimation();
                this.n.animate().alpha(0.0f).withEndAction(new ev8(this, (byte) 5)).start();
            }
        }
        k2c k2cVar3 = this.G;
        if (k2cVar3 != null) {
            k2cVar3.o(false, null, 1L, 0.0f);
        }
        bm.r(this.L);
        if (efbVar != null) {
            bm.f3(efbVar);
        }
    }

    public final void u(whb whbVar) {
        Drawable drawable = this.T;
        this.S = drawable;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        if (whbVar == null) {
            this.T = null;
            return;
        }
        long j = whbVar.z0;
        if (j != Long.MIN_VALUE) {
            Drawable d = d(this.T, whbVar.a, j, whbVar.y0);
            whbVar.x0 = d;
            this.T = d;
            if (this.S != d) {
                this.S = null;
            }
            if (d != null) {
                d.setCallback(this);
            }
            cn0 cn0Var = this.H;
            if (cn0Var != null) {
                Drawable drawable2 = this.T;
                if (drawable2 != null) {
                    if (drawable2 instanceof BitmapDrawable) {
                        cn0Var.f(((BitmapDrawable) drawable2).getBitmap(), false);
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
                        cn0Var.f(createBitmap, true);
                    }
                } else {
                    cn0Var.f(null, false);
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
        whb whbVar;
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
                f = b4f.a(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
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
                float width = whbVar.i0 / getWidth();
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
                                bm.Z3(this);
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
                                bm.Z3(this);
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
                        nlb nlbVar = ((clb) this).D0;
                        nlbVar.p1.a(true, false, nlbVar.j0);
                        nlbVar.p1.b(nlbVar.d1.getText());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gv8.w(boolean):void");
    }

    public final void x(int i, boolean z) {
        HashSet hashSet = this.A0;
        if (z) {
            hashSet.add(Integer.valueOf(i));
        } else {
            hashSet.remove(Integer.valueOf(i));
        }
        mpc mpcVar = this.e;
        if (mpcVar != null) {
            mpcVar.t0(hashSet.isEmpty());
        }
        wn2 wn2Var = this.F;
        if (wn2Var != null) {
            wn2Var.setPlaying(hashSet.isEmpty());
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
                ky9 ky9Var = this.x;
                if (ky9Var != null && !ky9Var.D0) {
                    ky9Var.D0 = true;
                    ky9Var.E0.f(true, true);
                    ky9Var.invalidate();
                }
                long S2 = this.y.S();
                if (z && this.y.U() != -9223372036854775807L) {
                    float U = ((float) S2) / ((float) this.y.U());
                    whb whbVar = this.d;
                    if ((U < whbVar.s0 || U > whbVar.t0) && System.currentTimeMillis() - this.K > 500) {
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
            whb whbVar2 = this.d;
            float f2 = whbVar2.t0;
            float f3 = whbVar2.s0;
            long j = (f2 - f3) * ((float) whbVar2.q0);
            long j2 = whbVar2.r0;
            if (S >= j2 && S <= j + j2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!c0 || !z2) {
                z3 = false;
            }
            long j3 = (S - j2) + (f3 * f);
            ky9 ky9Var2 = this.x;
            if (ky9Var2 != null && ky9Var2.D0 != z2) {
                ky9Var2.D0 = z2;
                ky9Var2.invalidate();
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
