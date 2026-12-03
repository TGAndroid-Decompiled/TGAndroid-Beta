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
public abstract class tr8 extends FrameLayout {
    public static final int C0 = 0;
    public final HashSet A0;
    public l53 B0;
    public mlc E;
    public cn2 F;
    public hyb G;
    public final rm0 H;
    public final m10 I;
    public long J;
    public long K;
    public final sr8 L;
    public final sr8 M;
    public final sr8 N;
    public xfb O;
    public boolean P;
    public final um Q;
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
    public wdb d;
    public float d0;
    public mlc e;
    public float e0;
    public int f;
    public boolean f0;
    public final um g0;
    public int h;
    public boolean h0;
    public final Matrix i0;
    public final Matrix j0;
    public final Matrix k0;
    public boolean l0;
    public final PointF m0;
    public lkc n;
    public final PointF n0;
    public float o0;
    public double p0;
    public boolean q0;
    public TextureView r;
    public boolean r0;
    public ce8 s;
    public boolean s0;
    public final Matrix t0;
    public final Matrix u0;
    public float v0;
    public xfb w;
    public boolean w0;
    public zu9 x;
    public boolean x0;
    public mlc y;
    public long y0;
    public Runnable z0;

    public tr8(Activity activity, rm0 rm0Var, m10 m10Var) {
        super(activity);
        this.b = new Rect();
        this.c = new Rect();
        Paint paint = new Paint(1);
        new sr8(this, (byte) 1);
        this.L = new sr8(this, (byte) 2);
        this.M = new sr8(this, (byte) 3);
        this.N = new sr8(this, (byte) 4);
        this.Q = new um(this, 0L, 350L, k63.h);
        this.R = new Paint(7);
        this.U = new Paint(1);
        this.a0 = new Matrix();
        this.b0 = new float[2];
        this.f0 = true;
        this.g0 = new um(this, 0L, 320L, k63.g);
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
        this.H = rm0Var;
        this.I = m10Var;
        paint.setStrokeWidth(pl.M(1.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setShadowLayer(pl.M(3.0f), 0.0f, pl.M(1.0f), 1073741824);
    }

    public static Drawable d(Drawable drawable, int i, long j, boolean z) {
        TLRPC.WallPaper wallPaper = null;
        if (j == Long.MIN_VALUE) {
            return null;
        }
        if (j >= 0) {
            TLRPC.UserFull Y1 = ah7.s1(i).Y1(j);
            if (Y1 != null) {
                wallPaper = Y1.wallpaper;
            }
        } else {
            TLRPC.ChatFull N0 = ah7.s1(i).N0(-j);
            if (N0 != null) {
                wallPaper = N0.wallpaper;
            }
        }
        return e(drawable, i, wallPaper, z);
    }

    public static android.graphics.drawable.Drawable e(android.graphics.drawable.Drawable r5, int r6, org.telegram.tgnet.TLRPC.WallPaper r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tr8.e(android.graphics.drawable.Drawable, int, org.telegram.tgnet.TLRPC$WallPaper, boolean):android.graphics.drawable.Drawable");
    }

    public static Drawable f(int i, final i14 i14Var, final boolean z) {
        if (i14Var.l()) {
            wtb.I(i14.d(z), i14Var.g(i, z ? 1 : 0), ((h14) i14Var.f.get(z ? 1 : 0)).g, 0, false);
            return new ColorDrawable(-16777216);
        }
        SparseIntArray g = i14Var.g(i, z ? 1 : 0);
        int i2 = wtb.Ee;
        int i3 = g.get(i2, wtb.w0(null, i2, false));
        int i4 = wtb.Fe;
        int i5 = g.get(i4, wtb.w0(null, i4, false));
        int i6 = wtb.Ge;
        int i7 = g.get(i6, wtb.w0(null, i6, false));
        int i8 = wtb.He;
        int i9 = g.get(i8, wtb.w0(null, i8, false));
        final nl7 nl7Var = new nl7();
        nl7Var.u(i14Var.j(z ? 1 : 0).settings.intensity, nl7Var.t);
        nl7Var.p(true, i3, i5, i7, i9);
        nl7Var.w(0);
        final int e = nl7Var.e();
        i14Var.n(z ? 1 : 0, new ResultCallback() {
            @Override
            public final void onComplete(Object obj) {
                Pair pair = (Pair) obj;
                if (pair != null) {
                    long longValue = ((Long) pair.first).longValue();
                    Bitmap bitmap = ((m1d) pair.second).a;
                    i14 i14Var2 = i14.this;
                    if (longValue == i14Var2.h(z ? 1 : 0) && bitmap != null) {
                        int i10 = i14Var2.j(z ? 1 : 0).settings.intensity;
                        nl7 nl7Var2 = nl7Var;
                        nl7Var2.u(i10, bitmap);
                        nl7Var2.v(e);
                        nl7Var2.t(1.0f);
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
        return nl7Var;
    }

    private void setupCollage(wdb wdbVar) {
        ArrayList<wdb> arrayList;
        hyb hybVar = this.G;
        if (hybVar != null) {
            if (wdbVar != null) {
                arrayList = wdbVar.T;
            } else {
                arrayList = null;
            }
            hybVar.setCollage(arrayList);
        }
    }

    private void setupImage(wdb wdbVar) {
        Utilities.g.b(new d78(this, wdbVar, (byte) 26));
    }

    public abstract void a();

    public final void b() {
        float f;
        float f2;
        mlc mlcVar = this.e;
        float f3 = 0.0f;
        if (mlcVar != null) {
            if (!this.P) {
                wdb wdbVar = this.d;
                if (wdbVar != null) {
                    if (!wdbVar.Y) {
                        f2 = wdbVar.P;
                    }
                } else {
                    f2 = 1.0f;
                }
                mlcVar.A0(f2);
            }
            f2 = 0.0f;
            mlcVar.A0(f2);
        }
        mlc mlcVar2 = this.y;
        if (mlcVar2 != null) {
            if (this.P) {
                f = 0.0f;
            } else {
                wdb wdbVar2 = this.d;
                if (wdbVar2 != null) {
                    f = wdbVar2.u0;
                } else {
                    f = 1.0f;
                }
            }
            mlcVar2.A0(f);
        }
        mlc mlcVar3 = this.E;
        if (mlcVar3 != null) {
            if (!this.P) {
                wdb wdbVar3 = this.d;
                if (wdbVar3 != null) {
                    f3 = wdbVar3.G;
                } else {
                    f3 = 1.0f;
                }
            }
            mlcVar3.A0(f3);
        }
        cn2 cn2Var = this.F;
        if (cn2Var != null) {
            cn2Var.setMuted(this.P);
        }
    }

    public final void c(Matrix matrix) {
        wdb wdbVar = this.d;
        if (wdbVar == null) {
            return;
        }
        float[] fArr = this.b0;
        fArr[0] = wdbVar.k0 / 2.0f;
        fArr[1] = wdbVar.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.c0 = fArr[0];
        this.d0 = fArr[1];
        wdb wdbVar2 = this.d;
        fArr[0] = wdbVar2.k0;
        fArr[1] = wdbVar2.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.e0 = (float) Math.toDegrees(Math.atan2(fArr[1] - this.d0, fArr[0] - this.c0));
        float f = fArr[0];
        float f2 = fArr[1];
        wdb wdbVar3 = this.d;
        fArr[0] = wdbVar3.k0 / 2.0f;
        fArr[1] = wdbVar3.l0;
        matrix.mapPoints(fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        boolean z;
        wdb wdbVar;
        es6 es6Var;
        if (this.T != null) {
            float f = 0.0f;
            if (this.h0) {
                Path path = new Path();
                RectF rectF = pl.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                path.addRoundRect(rectF, pl.M(12.0f), pl.M(12.0f), Path.Direction.CW);
                canvas.save();
                canvas.clipPath(path);
            }
            Drawable drawable = this.T;
            if (!(drawable instanceof nl7) || ((nl7) drawable).t != null) {
                f = this.Q.e(false, 1.0f);
            }
            Drawable drawable2 = this.S;
            if (drawable2 != null && f < 1.0f) {
                drawable2.setAlpha((int) ((1.0f - f) * 255.0f));
                wdb.j(canvas, this.S, getWidth(), getHeight());
            }
            this.T.setAlpha((int) (f * 255.0f));
            wdb.j(canvas, this.T, getWidth(), getHeight());
            if (this.h0) {
                canvas.restore();
            }
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.U);
        }
        l53 l53Var = this.B0;
        if (l53Var != null) {
            l53Var.d.b(canvas2, true);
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
                    canvas2.translate(wdbVar.k0 / 2.0f, wdbVar.l0 / 2.0f);
                    canvas2.rotate(-this.d.Q);
                    wdb wdbVar2 = this.d;
                    int i = wdbVar2.k0;
                    int i2 = wdbVar2.l0;
                    int i3 = wdbVar2.Q;
                    es6 es6Var2 = wdbVar2.m0;
                    if (((i3 + es6Var2.k) / 90) % 2 == 1) {
                        i2 = i;
                        i = i2;
                    }
                    float f2 = es6Var2.e;
                    float f3 = es6Var2.f;
                    float f4 = i;
                    float f5 = i2;
                    canvas2.clipRect(((-i) * f2) / 2.0f, ((-i2) * f3) / 2.0f, (f2 * f4) / 2.0f, (f3 * f5) / 2.0f);
                    float f6 = this.d.m0.c;
                    canvas2.scale(f6, f6);
                    es6 es6Var3 = this.d.m0;
                    canvas2.translate(es6Var3.a * f4, es6Var3.b * f5);
                    canvas2.rotate(this.d.m0.d + es6Var.k);
                    if (this.d.m0.l) {
                        canvas2.scale(-1.0f, 1.0f);
                    }
                    canvas2.rotate(this.d.Q);
                    wdb wdbVar3 = this.d;
                    canvas2.translate((-wdbVar3.k0) / 2.0f, (-wdbVar3.l0) / 2.0f);
                }
                Paint paint = this.R;
                paint.setAlpha((int) ((1.0f - d) * 255.0f));
                int width = this.a.getWidth();
                int height = this.a.getHeight();
                Rect rect = this.b;
                rect.set(0, 0, width, height);
                wdb wdbVar4 = this.d;
                int i4 = wdbVar4.k0;
                int i5 = wdbVar4.l0;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tr8.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        wdb wdbVar;
        wdb wdbVar2;
        lkc lkcVar = this.n;
        if (view == lkcVar && (wdbVar2 = this.d) != null && wdbVar2.u) {
            return false;
        }
        if ((view == lkcVar || view == this.r) && (wdbVar = this.d) != null && wdbVar.m0 != null) {
            canvas.save();
            canvas.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
            canvas.concat(this.d.n0);
            wdb wdbVar3 = this.d;
            if (wdbVar3.m0 != null) {
                canvas.translate(wdbVar3.k0 / 2.0f, wdbVar3.l0 / 2.0f);
                canvas.rotate(-this.d.Q);
                wdb wdbVar4 = this.d;
                int i = wdbVar4.k0;
                int i2 = wdbVar4.l0;
                int i3 = wdbVar4.Q;
                es6 es6Var = wdbVar4.m0;
                if (((i3 + es6Var.k) / 90) % 2 == 1) {
                    i2 = i;
                    i = i2;
                }
                float f = es6Var.e;
                float f2 = es6Var.f;
                canvas.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (i * f) / 2.0f, (i2 * f2) / 2.0f);
                canvas.rotate(this.d.Q);
                wdb wdbVar5 = this.d;
                canvas.translate((-wdbVar5.k0) / 2.0f, (-wdbVar5.l0) / 2.0f);
            }
            canvas.concat(this.i0);
            canvas.scale(1.0f / (getWidth() / this.d.i0), 1.0f / (getHeight() / this.d.j0));
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void g(qic qicVar, View... viewArr) {
        lkc lkcVar;
        int M = (int) (pl.M(26.0f) * pl.p);
        int M2 = (int) (pl.M(30.33f) * pl.p);
        int M3 = (int) (pl.M(4.0f) * pl.p);
        ?? r5 = new Bitmap[viewArr.length];
        for (int i = 0; i < viewArr.length; i++) {
            View view = viewArr[i];
            if (view != null && view.getWidth() >= 0 && viewArr[i].getHeight() > 0) {
                View view2 = viewArr[i];
                if (view2 == this && (lkcVar = this.n) != null) {
                    r5[i] = lkcVar.getBitmap();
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
        Utilities.e.b(new fv2(M, M2, M3, r5, qicVar, (byte) 1));
    }

    public int getContentHeight() {
        wdb wdbVar = this.d;
        if (wdbVar == null) {
            return 1;
        }
        return wdbVar.l0;
    }

    public int getContentWidth() {
        wdb wdbVar = this.d;
        if (wdbVar == null) {
            return 1;
        }
        return wdbVar.k0;
    }

    public long getCurrentPosition() {
        mlc mlcVar = this.e;
        if (mlcVar != null) {
            return mlcVar.S();
        }
        mlc mlcVar2 = this.y;
        if (mlcVar2 != null) {
            return mlcVar2.S();
        }
        mlc mlcVar3 = this.E;
        if (mlcVar3 != null) {
            return mlcVar3.S();
        }
        return 0L;
    }

    public long getDuration() {
        wdb wdbVar = this.d;
        if (wdbVar != null) {
            double d = wdbVar.i;
            if (d >= 0.0d) {
                return (long) (d * 1000.0d);
            }
        }
        mlc mlcVar = this.e;
        if (mlcVar != null && mlcVar.U() != -9223372036854775807L) {
            return this.e.U();
        }
        return 1L;
    }

    public int getOrientation() {
        wdb wdbVar = this.d;
        if (wdbVar == null) {
            return 0;
        }
        return wdbVar.Q;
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

    public lkc getTextureView() {
        return this.n;
    }

    public abstract void h();

    public final boolean i() {
        wdb wdbVar;
        if (this.F != null && (wdbVar = this.d) != null && wdbVar.v()) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        return !this.A0.contains(-9982);
    }

    public final void k(defpackage.wdb r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tr8.k(wdb):void");
    }

    public final void l(wdb wdbVar) {
        this.d = wdbVar;
        if (wdbVar == null) {
            setupImage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (wdbVar.K) {
            setupImage(wdbVar);
            if (wdbVar.A0 == 0 && wdbVar.B0 == 0) {
                wdbVar.y(new rj8((dhb) this, (byte) 8));
            } else {
                r();
            }
        } else {
            setupImage(wdbVar);
            r();
        }
        a();
        u(wdbVar);
        q(wdbVar, false);
        s(wdbVar, null, false);
    }

    public final void m(long j) {
        mlc mlcVar = this.e;
        if (mlcVar != null) {
            mlcVar.p0(j, false);
        } else if (i()) {
            this.F.m(j, false);
        } else {
            mlc mlcVar2 = this.y;
            if (mlcVar2 != null) {
                mlcVar2.p0(j, false);
            } else {
                mlc mlcVar3 = this.E;
                if (mlcVar3 != null) {
                    mlcVar3.p0(j, false);
                }
            }
        }
        w(true);
        y(true);
    }

    public final void n(wdb wdbVar, ieb iebVar, long j) {
        this.d = wdbVar;
        if (wdbVar == null) {
            t(null, iebVar, j);
            setupImage(null);
            setupCollage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (wdbVar.v()) {
            setupImage(null);
            t(null, iebVar, j);
            setupCollage(wdbVar);
        } else if (wdbVar.K) {
            setupImage(wdbVar);
            setupCollage(null);
            t(wdbVar, iebVar, j);
            if (wdbVar.A0 == 0 && wdbVar.B0 == 0) {
                wdbVar.y(new sr8(this, (byte) 0));
            } else {
                r();
            }
        } else {
            setupCollage(null);
            t(null, iebVar, 0L);
            setupImage(wdbVar);
            r();
        }
        a();
        u(wdbVar);
        q(wdbVar, false);
        s(wdbVar, null, false);
    }

    public final void o(TextureView textureView, ce8 ce8Var) {
        TextureView textureView2 = this.r;
        if (textureView2 != null) {
            removeView(textureView2);
            this.r = null;
        }
        this.s = ce8Var;
        this.r = textureView;
        if (ce8Var != null) {
            int i = this.V;
            int i2 = this.W;
            mi4 mi4Var = ce8Var.m0;
            if (mi4Var != null) {
                mi4Var.f(i, i2);
            } else {
                ce8Var.K0 = i;
                ce8Var.L0 = i2;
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

    public final void p(u87 u87Var) {
        long j;
        int maxCount;
        wdb wdbVar = this.d;
        if (wdbVar != null) {
            wdbVar.j = true;
            float f = 1.0f;
            if (u87Var != null) {
                int i = u87Var.K1;
                if (u87Var.k != null) {
                    TLRPC.Document F0 = u87Var.F0();
                    if (F0 != null && F0.id != 0) {
                        this.d.z = new TLRPC.TL_inputDocument();
                        TLRPC.InputDocument inputDocument = this.d.z;
                        inputDocument.id = F0.id;
                        inputDocument.file_reference = F0.file_reference;
                        inputDocument.access_hash = F0.access_hash;
                    }
                    int i2 = 0;
                    if (!TextUtils.isEmpty(u87Var.k.attachPath)) {
                        this.d.y = u87Var.k.attachPath;
                    } else {
                        qe4.H(i);
                        File L = qe4.L(F0, null, false, true);
                        if (L == null || !L.exists()) {
                            qe4.H(i);
                            L = qe4.L(F0, null, true, true);
                            if (L != null && L.exists()) {
                                this.d.y = L.getAbsolutePath();
                            } else {
                                wdb wdbVar2 = this.d;
                                wdbVar2.y = null;
                                wdbVar2.z = null;
                                wdbVar2.A = null;
                                wdbVar2.B = null;
                                wdbVar2.D = 0L;
                                wdbVar2.C = 0L;
                                wdbVar2.E = 0.0f;
                                wdbVar2.F = 1.0f;
                                return;
                            }
                        }
                        this.d.y = L.getAbsolutePath();
                    }
                    wdb wdbVar3 = this.d;
                    wdbVar3.A = null;
                    wdbVar3.B = null;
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
                    wdb wdbVar4 = this.d;
                    wdbVar4.D = 0L;
                    if (wdbVar4.K) {
                        wdbVar4.D = wdbVar4.Z * ((float) getDuration());
                    }
                    this.d.E = 0.0f;
                    if (i()) {
                        ArrayList arrayList2 = this.F.h;
                        int size2 = arrayList2.size();
                        while (i2 < size2) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            wdb wdbVar5 = ((bn2) obj).n;
                            if (wdbVar5 != null && wdbVar5.K) {
                                j = this.F.getDuration();
                                break;
                            }
                        }
                    }
                    wdb wdbVar6 = this.d;
                    if (wdbVar6.K) {
                        j = getDuration();
                    } else {
                        j = wdbVar6.C;
                    }
                    hyb hybVar = this.G;
                    if (hybVar == null) {
                        maxCount = 1;
                    } else {
                        maxCount = hybVar.getMaxCount();
                    }
                    wdb wdbVar7 = this.d;
                    if (wdbVar7.C != 0) {
                        f = Math.min(1.0f, ((float) Math.min(j, maxCount * 59000)) / ((float) this.d.C));
                    }
                    wdbVar7.F = f;
                }
            }
            wdbVar.y = null;
            wdbVar.z = null;
            wdbVar.A = null;
            wdbVar.B = null;
            wdbVar.D = 0L;
            wdbVar.C = 0L;
            wdbVar.E = 0.0f;
            wdbVar.F = 1.0f;
        }
        q(this.d, true);
    }

    public final void q(wdb wdbVar, boolean z) {
        boolean z2;
        String str;
        float f;
        float f2;
        float f3;
        mlc mlcVar = this.E;
        if (mlcVar != null) {
            mlcVar.f0();
            this.E.l0();
            this.E = null;
        }
        if (wdbVar != null) {
            hyb hybVar = this.G;
            boolean z3 = false;
            if (hybVar != null) {
                String str2 = wdbVar.y;
                String str3 = wdbVar.A;
                String str4 = wdbVar.B;
                long j = wdbVar.C;
                long j2 = wdbVar.D;
                float f4 = wdbVar.E;
                float f5 = wdbVar.F;
                float f6 = wdbVar.G;
                if (!TextUtils.equals(hybVar.P, str2)) {
                    zxb zxbVar = hybVar.b0;
                    if (zxbVar != null) {
                        zxbVar.a();
                        hybVar.b0 = null;
                        hybVar.V = false;
                    }
                    hybVar.P = str2;
                    hybVar.p();
                }
                hybVar.P = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                hybVar.O = !isEmpty;
                if (isEmpty) {
                    hybVar.Q = false;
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
                if (hybVar.O) {
                    hybVar.S = j;
                    hybVar.R = j2 - (((float) j) * f4);
                    hybVar.T = f4;
                    hybVar.U = f5;
                    hybVar.W = f6;
                    float f7 = 0.0f;
                    if (str != null) {
                        StaticLayout staticLayout = new StaticLayout(str, hybVar.M0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        hybVar.N0 = staticLayout;
                        if (staticLayout.getLineCount() > 0) {
                            f2 = hybVar.N0.getLineWidth(0);
                        } else {
                            f2 = 0.0f;
                        }
                        hybVar.O0 = f2;
                        if (hybVar.N0.getLineCount() > 0) {
                            f3 = hybVar.N0.getLineLeft(0);
                        } else {
                            f3 = 0.0f;
                        }
                        hybVar.P0 = f3;
                    } else {
                        hybVar.O0 = 0.0f;
                        hybVar.N0 = null;
                    }
                    if (str4 != null) {
                        StaticLayout staticLayout2 = new StaticLayout(str4, hybVar.Q0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        hybVar.R0 = staticLayout2;
                        if (staticLayout2.getLineCount() > 0) {
                            f = hybVar.R0.getLineWidth(0);
                        } else {
                            f = 0.0f;
                        }
                        hybVar.S0 = f;
                        if (hybVar.R0.getLineCount() > 0) {
                            f7 = hybVar.R0.getLineLeft(0);
                        }
                        hybVar.T0 = f7;
                    } else {
                        hybVar.S0 = 0.0f;
                        hybVar.R0 = null;
                    }
                }
                if (!z) {
                    z2 = true;
                    hybVar.f0.f(hybVar.O, true);
                } else {
                    z2 = true;
                }
                hybVar.invalidate();
            } else {
                z2 = true;
            }
            if (wdbVar.y != null) {
                mlc mlcVar2 = new mlc();
                this.E = mlcVar2;
                mlcVar2.E = z2;
                mlcVar2.K = new do4(this, (byte) 29);
                mlcVar2.i0(Uri.fromFile(new File(wdbVar.y)), "other");
                b();
                if (this.e != null && getDuration() > 0) {
                    long duration = wdbVar.Z * ((float) getDuration());
                    this.e.p0(duration, false);
                    this.G.setProgress(duration);
                }
                z2 = true;
                w(true);
            }
            ohb ohbVar = ((dhb) this).D0;
            sgb sgbVar = ohbVar.w1;
            if (sgbVar != null) {
                wdb wdbVar2 = ohbVar.L1;
                if (wdbVar2 != null && wdbVar2.y != null) {
                    z3 = z2;
                }
                sgbVar.setHasAudio(z3);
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
            i = pl.q.y;
        }
        wdb wdbVar = this.d;
        int i2 = wdbVar.A0;
        Paint paint = this.U;
        if (i2 != 0 && wdbVar.B0 != 0) {
            float f = i;
            wdb wdbVar2 = this.d;
            int i3 = wdbVar2.A0;
            this.V = i3;
            int i4 = wdbVar2.B0;
            this.W = i4;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{i3, i4}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            lkc lkcVar = this.n;
            if (lkcVar != null) {
                int i5 = this.V;
                int i6 = this.W;
                mi4 mi4Var = lkcVar.b;
                if (mi4Var == null) {
                    lkcVar.n = i5;
                    lkcVar.r = i6;
                } else {
                    mi4Var.f(i5, i6);
                }
            }
            ce8 ce8Var = this.s;
            if (ce8Var != null) {
                int i7 = this.V;
                int i8 = this.W;
                mi4 mi4Var2 = ce8Var.m0;
                if (mi4Var2 != null) {
                    mi4Var2.f(i7, i8);
                } else {
                    ce8Var.K0 = i7;
                    ce8Var.L0 = i8;
                }
            }
        } else {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                new hr0(this, i, (byte) 3).a(ype.b(bitmap, true));
            } else {
                paint.setShader(null);
            }
        }
        invalidate();
    }

    public final void s(wdb wdbVar, zu9 zu9Var, boolean z) {
        mlc mlcVar;
        if (wdbVar != null && wdbVar.o0 != null) {
            mlc mlcVar2 = this.y;
            if (mlcVar2 != null) {
                mlcVar2.l0();
                this.y = null;
            }
            mlc mlcVar3 = new mlc();
            this.y = mlcVar3;
            mlcVar3.E = true;
            mlcVar3.K = new ap3(this, (byte) 25);
            this.y.i0(Uri.fromFile(wdbVar.o0), "other");
            b();
            this.x = zu9Var;
            if (zu9Var != null && (mlcVar = this.y) != null) {
                mlcVar.z0(zu9Var.w0);
            }
            this.G.n(wdbVar.o0.getAbsolutePath(), wdbVar.q0, wdbVar.r0, wdbVar.s0, wdbVar.t0, wdbVar.u0, z);
            y(true);
            return;
        }
        mlc mlcVar4 = this.y;
        if (mlcVar4 != null) {
            mlcVar4.f0();
            this.y.l0();
            this.y = null;
        }
        hyb hybVar = this.G;
        if (hybVar != null) {
            hybVar.setRoundNull(z);
        }
        this.x = null;
        pl.r(this.L);
    }

    public void set(wdb wdbVar) {
        n(wdbVar, null, 0L);
    }

    public void setAllowCropping(boolean z) {
        this.l0 = z;
    }

    public void setCollageView(cn2 cn2Var) {
        this.F = cn2Var;
    }

    public void setCropEditorDrawing(l53 l53Var) {
        if (this.B0 != l53Var) {
            this.B0 = l53Var;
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

    public void setVideoTimelineView(hyb hybVar) {
        this.G = hybVar;
        if (hybVar != null) {
            hybVar.setDelegate(new gj4(this, (byte) 26));
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            set(null);
        }
    }

    public final void t(wdb wdbVar, ieb iebVar, long j) {
        rm0 rm0Var;
        long j2;
        boolean z;
        ArrayList arrayList;
        wm0 wm0Var;
        float f = 0.0f;
        if (wdbVar != null && !wdbVar.v()) {
            mlc mlcVar = this.e;
            if (mlcVar != null) {
                mlcVar.l0();
                this.e = null;
            }
            mlc mlcVar2 = new mlc();
            this.e = mlcVar2;
            mlcVar2.E = true;
            mlcVar2.K = new oo3((ViewGroup) this, (Object) wdbVar, (Object) new Runnable[]{iebVar}, (byte) 25);
            lkc lkcVar = this.n;
            if (lkcVar != null) {
                lkcVar.clearAnimation();
                lkc lkcVar2 = this.n;
                mi4 mi4Var = lkcVar2.b;
                if (mi4Var != null) {
                    mi4Var.postRunnable(new ki4(mi4Var, (byte) 0));
                }
                lkcVar2.a = null;
                removeView(this.n);
                this.n = null;
            }
            this.n = new lkc(this.e, getContext());
            this.H.e();
            lkc lkcVar3 = this.n;
            if (wdbVar.u) {
                rm0Var = null;
            } else {
                rm0Var = this.H;
            }
            lkcVar3.s = rm0Var;
            mi4 mi4Var2 = lkcVar3.b;
            if (mi4Var2 != null && (wm0Var = mi4Var2.J) != null) {
                rm0 rm0Var2 = wm0Var.t;
                if (rm0Var2 != null && rm0Var2.m != null) {
                    rm0Var2.m = null;
                }
                wm0Var.t = rm0Var;
                if (rm0Var != null && rm0Var.m != wm0Var) {
                    rm0Var.m = wm0Var;
                    rm0Var.d();
                }
            }
            this.n.setOpaque(false);
            a();
            m10 m10Var = this.I;
            if (m10Var != null && m10Var.g) {
                m10Var.a(this.n);
            } else {
                lkc lkcVar4 = this.n;
                if (iebVar != null) {
                    f = 1.0f;
                }
                lkcVar4.setAlpha(f);
                addView(this.n, sye.e(-2, -2, 51));
            }
            lm7 lm7Var = new lm7(this, (byte) 18);
            vdb vdbVar = wdbVar.d1;
            if (vdbVar != null) {
                lm7Var.a(vdbVar);
            } else if (wdbVar.K && Build.VERSION.SDK_INT >= 24) {
                Utilities.e.b(new sdb(wdbVar, lm7Var, (byte) 1));
            } else {
                ?? obj = new Object();
                wdbVar.d1 = obj;
                lm7Var.a(obj);
            }
            File file = wdbVar.Z0;
            if (file == null) {
                file = wdbVar.L;
            }
            this.e.i0(Uri.fromFile(file), "other");
            this.e.t0(this.A0.isEmpty());
            this.e.r0(true);
            if (wdbVar.h) {
                j2 = (wdbVar.Z * ((float) wdbVar.h0)) + ((float) j);
            } else {
                j2 = j;
            }
            int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i > 0) {
                this.e.p0(j2, false);
            }
            b();
            w(true);
            if (wdbVar.u && (arrayList = wdbVar.v) != null && arrayList.size() == 1 && ((u87) wdbVar.v.get(0)).D == 5) {
                z = true;
            } else {
                z = false;
            }
            hyb hybVar = this.G;
            File file2 = wdbVar.Z0;
            if (file2 == null) {
                file2 = wdbVar.L;
            }
            hybVar.o(z, file2.getAbsolutePath(), getDuration(), wdbVar.P);
            this.G.setVideoLeft(wdbVar.Z);
            this.G.setVideoRight(wdbVar.a0);
            hyb hybVar2 = this.G;
            if (hybVar2 != null && i > 0) {
                hybVar2.setProgress(j2);
                return;
            }
            return;
        }
        mlc mlcVar3 = this.e;
        if (mlcVar3 != null) {
            mlcVar3.f0();
            this.e.l0();
            this.e = null;
        }
        m10 m10Var2 = this.I;
        if (m10Var2 != null && m10Var2.g) {
            m10Var2.a(null);
        } else {
            lkc lkcVar5 = this.n;
            if (lkcVar5 != null) {
                lkcVar5.clearAnimation();
                this.n.animate().alpha(0.0f).withEndAction(new sr8(this, (byte) 5)).start();
            }
        }
        hyb hybVar3 = this.G;
        if (hybVar3 != null) {
            hybVar3.o(false, null, 1L, 0.0f);
        }
        pl.r(this.L);
        if (iebVar != null) {
            pl.e3(iebVar);
        }
    }

    public final void u(wdb wdbVar) {
        Drawable drawable = this.T;
        this.S = drawable;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        if (wdbVar == null) {
            this.T = null;
            return;
        }
        long j = wdbVar.z0;
        if (j != Long.MIN_VALUE) {
            Drawable d = d(this.T, wdbVar.a, j, wdbVar.y0);
            wdbVar.x0 = d;
            this.T = d;
            if (this.S != d) {
                this.S = null;
            }
            if (d != null) {
                d.setCallback(this);
            }
            rm0 rm0Var = this.H;
            if (rm0Var != null) {
                Drawable drawable2 = this.T;
                if (drawable2 != null) {
                    if (drawable2 instanceof BitmapDrawable) {
                        rm0Var.f(((BitmapDrawable) drawable2).getBitmap(), false);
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
                        rm0Var.f(createBitmap, true);
                    }
                } else {
                    rm0Var.f(null, false);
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
        wdb wdbVar;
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
                f = xze.a(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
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
                float width = wdbVar.i0 / getWidth();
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
                                pl.Y3(this);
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
                                pl.Y3(this);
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
                        ohb ohbVar = ((dhb) this).D0;
                        ohbVar.p1.a(true, false, ohbVar.j0);
                        ohbVar.p1.b(ohbVar.d1.getText());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tr8.w(boolean):void");
    }

    public final void x(int i, boolean z) {
        HashSet hashSet = this.A0;
        if (z) {
            hashSet.add(Integer.valueOf(i));
        } else {
            hashSet.remove(Integer.valueOf(i));
        }
        mlc mlcVar = this.e;
        if (mlcVar != null) {
            mlcVar.t0(hashSet.isEmpty());
        }
        cn2 cn2Var = this.F;
        if (cn2Var != null) {
            cn2Var.setPlaying(hashSet.isEmpty());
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
                zu9 zu9Var = this.x;
                if (zu9Var != null && !zu9Var.D0) {
                    zu9Var.D0 = true;
                    zu9Var.E0.f(true, true);
                    zu9Var.invalidate();
                }
                long S2 = this.y.S();
                if (z && this.y.U() != -9223372036854775807L) {
                    float U = ((float) S2) / ((float) this.y.U());
                    wdb wdbVar = this.d;
                    if ((U < wdbVar.s0 || U > wdbVar.t0) && System.currentTimeMillis() - this.K > 500) {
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
            wdb wdbVar2 = this.d;
            float f2 = wdbVar2.t0;
            float f3 = wdbVar2.s0;
            long j = (f2 - f3) * ((float) wdbVar2.q0);
            long j2 = wdbVar2.r0;
            if (S >= j2 && S <= j + j2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!c0 || !z2) {
                z3 = false;
            }
            long j3 = (S - j2) + (f3 * f);
            zu9 zu9Var2 = this.x;
            if (zu9Var2 != null && zu9Var2.D0 != z2) {
                zu9Var2.D0 = z2;
                zu9Var2.invalidate();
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
