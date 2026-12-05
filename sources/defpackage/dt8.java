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
public abstract class dt8 extends FrameLayout {
    public static final int C0 = 0;
    public final HashSet A0;
    public k53 B0;
    public bnc E;
    public bn2 F;
    public xzb G;
    public final rm0 H;
    public final m10 I;
    public long J;
    public long K;
    public final bt8 L;
    public final bt8 M;
    public final bt8 N;
    public khb O;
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
    public lfb d;
    public float d0;
    public bnc e;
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
    public amc n;
    public final PointF n0;
    public float o0;
    public double p0;
    public boolean q0;
    public TextureView r;
    public boolean r0;
    public kf8 s;
    public boolean s0;
    public final Matrix t0;
    public final Matrix u0;
    public float v0;
    public khb w;
    public boolean w0;
    public gw9 x;
    public boolean x0;
    public bnc y;
    public long y0;
    public Runnable z0;

    public dt8(Activity activity, rm0 rm0Var, m10 m10Var) {
        super(activity);
        this.b = new Rect();
        this.c = new Rect();
        Paint paint = new Paint(1);
        new bt8(this, (byte) 1);
        this.L = new bt8(this, (byte) 2);
        this.M = new bt8(this, (byte) 3);
        this.N = new bt8(this, (byte) 4);
        this.Q = new um(this, 0L, 350L, j63.h);
        this.R = new Paint(7);
        this.U = new Paint(1);
        this.a0 = new Matrix();
        this.b0 = new float[2];
        this.f0 = true;
        this.g0 = new um(this, 0L, 320L, j63.g);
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
            TLRPC.UserFull Y1 = kh7.s1(i).Y1(j);
            if (Y1 != null) {
                wallPaper = Y1.wallpaper;
            }
        } else {
            TLRPC.ChatFull N0 = kh7.s1(i).N0(-j);
            if (N0 != null) {
                wallPaper = N0.wallpaper;
            }
        }
        return e(drawable, i, wallPaper, z);
    }

    public static android.graphics.drawable.Drawable e(android.graphics.drawable.Drawable r5, int r6, org.telegram.tgnet.TLRPC.WallPaper r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dt8.e(android.graphics.drawable.Drawable, int, org.telegram.tgnet.TLRPC$WallPaper, boolean):android.graphics.drawable.Drawable");
    }

    public static Drawable f(int i, final i14 i14Var, final boolean z) {
        if (i14Var.l()) {
            lvb.I(i14.d(z), i14Var.g(i, z ? 1 : 0), ((h14) i14Var.f.get(z ? 1 : 0)).g, 0, false);
            return new ColorDrawable(-16777216);
        }
        SparseIntArray g = i14Var.g(i, z ? 1 : 0);
        int i2 = lvb.Ee;
        int i3 = g.get(i2, lvb.w0(null, i2, false));
        int i4 = lvb.Fe;
        int i5 = g.get(i4, lvb.w0(null, i4, false));
        int i6 = lvb.Ge;
        int i7 = g.get(i6, lvb.w0(null, i6, false));
        int i8 = lvb.He;
        int i9 = g.get(i8, lvb.w0(null, i8, false));
        final yl7 yl7Var = new yl7();
        yl7Var.u(i14Var.j(z ? 1 : 0).settings.intensity, yl7Var.t);
        yl7Var.p(true, i3, i5, i7, i9);
        yl7Var.w(0);
        final int e = yl7Var.e();
        i14Var.n(z ? 1 : 0, new ResultCallback() {
            @Override
            public final void onComplete(Object obj) {
                Pair pair = (Pair) obj;
                if (pair != null) {
                    long longValue = ((Long) pair.first).longValue();
                    Bitmap bitmap = ((c3d) pair.second).a;
                    i14 i14Var2 = i14.this;
                    if (longValue == i14Var2.h(z ? 1 : 0) && bitmap != null) {
                        int i10 = i14Var2.j(z ? 1 : 0).settings.intensity;
                        yl7 yl7Var2 = yl7Var;
                        yl7Var2.u(i10, bitmap);
                        yl7Var2.v(e);
                        yl7Var2.t(1.0f);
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
        return yl7Var;
    }

    private void setupCollage(lfb lfbVar) {
        ArrayList<lfb> arrayList;
        xzb xzbVar = this.G;
        if (xzbVar != null) {
            if (lfbVar != null) {
                arrayList = lfbVar.T;
            } else {
                arrayList = null;
            }
            xzbVar.setCollage(arrayList);
        }
    }

    private void setupImage(lfb lfbVar) {
        Utilities.g.b(new ro8(this, lfbVar, (byte) 6));
    }

    public abstract void a();

    public final void b() {
        float f;
        float f2;
        bnc bncVar = this.e;
        float f3 = 0.0f;
        if (bncVar != null) {
            if (!this.P) {
                lfb lfbVar = this.d;
                if (lfbVar != null) {
                    if (!lfbVar.Y) {
                        f2 = lfbVar.P;
                    }
                } else {
                    f2 = 1.0f;
                }
                bncVar.A0(f2);
            }
            f2 = 0.0f;
            bncVar.A0(f2);
        }
        bnc bncVar2 = this.y;
        if (bncVar2 != null) {
            if (this.P) {
                f = 0.0f;
            } else {
                lfb lfbVar2 = this.d;
                if (lfbVar2 != null) {
                    f = lfbVar2.u0;
                } else {
                    f = 1.0f;
                }
            }
            bncVar2.A0(f);
        }
        bnc bncVar3 = this.E;
        if (bncVar3 != null) {
            if (!this.P) {
                lfb lfbVar3 = this.d;
                if (lfbVar3 != null) {
                    f3 = lfbVar3.G;
                } else {
                    f3 = 1.0f;
                }
            }
            bncVar3.A0(f3);
        }
        bn2 bn2Var = this.F;
        if (bn2Var != null) {
            bn2Var.setMuted(this.P);
        }
    }

    public final void c(Matrix matrix) {
        lfb lfbVar = this.d;
        if (lfbVar == null) {
            return;
        }
        float[] fArr = this.b0;
        fArr[0] = lfbVar.k0 / 2.0f;
        fArr[1] = lfbVar.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.c0 = fArr[0];
        this.d0 = fArr[1];
        lfb lfbVar2 = this.d;
        fArr[0] = lfbVar2.k0;
        fArr[1] = lfbVar2.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.e0 = (float) Math.toDegrees(Math.atan2(fArr[1] - this.d0, fArr[0] - this.c0));
        float f = fArr[0];
        float f2 = fArr[1];
        lfb lfbVar3 = this.d;
        fArr[0] = lfbVar3.k0 / 2.0f;
        fArr[1] = lfbVar3.l0;
        matrix.mapPoints(fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        boolean z;
        lfb lfbVar;
        os6 os6Var;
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
            if (!(drawable instanceof yl7) || ((yl7) drawable).t != null) {
                f = this.Q.e(false, 1.0f);
            }
            Drawable drawable2 = this.S;
            if (drawable2 != null && f < 1.0f) {
                drawable2.setAlpha((int) ((1.0f - f) * 255.0f));
                lfb.j(canvas, this.S, getWidth(), getHeight());
            }
            this.T.setAlpha((int) (f * 255.0f));
            lfb.j(canvas, this.T, getWidth(), getHeight());
            if (this.h0) {
                canvas.restore();
            }
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.U);
        }
        k53 k53Var = this.B0;
        if (k53Var != null) {
            k53Var.d.b(canvas2, true);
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
                    canvas2.translate(lfbVar.k0 / 2.0f, lfbVar.l0 / 2.0f);
                    canvas2.rotate(-this.d.Q);
                    lfb lfbVar2 = this.d;
                    int i = lfbVar2.k0;
                    int i2 = lfbVar2.l0;
                    int i3 = lfbVar2.Q;
                    os6 os6Var2 = lfbVar2.m0;
                    if (((i3 + os6Var2.k) / 90) % 2 == 1) {
                        i2 = i;
                        i = i2;
                    }
                    float f2 = os6Var2.e;
                    float f3 = os6Var2.f;
                    float f4 = i;
                    float f5 = i2;
                    canvas2.clipRect(((-i) * f2) / 2.0f, ((-i2) * f3) / 2.0f, (f2 * f4) / 2.0f, (f3 * f5) / 2.0f);
                    float f6 = this.d.m0.c;
                    canvas2.scale(f6, f6);
                    os6 os6Var3 = this.d.m0;
                    canvas2.translate(os6Var3.a * f4, os6Var3.b * f5);
                    canvas2.rotate(this.d.m0.d + os6Var.k);
                    if (this.d.m0.l) {
                        canvas2.scale(-1.0f, 1.0f);
                    }
                    canvas2.rotate(this.d.Q);
                    lfb lfbVar3 = this.d;
                    canvas2.translate((-lfbVar3.k0) / 2.0f, (-lfbVar3.l0) / 2.0f);
                }
                Paint paint = this.R;
                paint.setAlpha((int) ((1.0f - d) * 255.0f));
                int width = this.a.getWidth();
                int height = this.a.getHeight();
                Rect rect = this.b;
                rect.set(0, 0, width, height);
                lfb lfbVar4 = this.d;
                int i4 = lfbVar4.k0;
                int i5 = lfbVar4.l0;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dt8.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        lfb lfbVar;
        lfb lfbVar2;
        amc amcVar = this.n;
        if (view == amcVar && (lfbVar2 = this.d) != null && lfbVar2.u) {
            return false;
        }
        if ((view == amcVar || view == this.r) && (lfbVar = this.d) != null && lfbVar.m0 != null) {
            canvas.save();
            canvas.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
            canvas.concat(this.d.n0);
            lfb lfbVar3 = this.d;
            if (lfbVar3.m0 != null) {
                canvas.translate(lfbVar3.k0 / 2.0f, lfbVar3.l0 / 2.0f);
                canvas.rotate(-this.d.Q);
                lfb lfbVar4 = this.d;
                int i = lfbVar4.k0;
                int i2 = lfbVar4.l0;
                int i3 = lfbVar4.Q;
                os6 os6Var = lfbVar4.m0;
                if (((i3 + os6Var.k) / 90) % 2 == 1) {
                    i2 = i;
                    i = i2;
                }
                float f = os6Var.e;
                float f2 = os6Var.f;
                canvas.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (i * f) / 2.0f, (i2 * f2) / 2.0f);
                canvas.rotate(this.d.Q);
                lfb lfbVar5 = this.d;
                canvas.translate((-lfbVar5.k0) / 2.0f, (-lfbVar5.l0) / 2.0f);
            }
            canvas.concat(this.i0);
            canvas.scale(1.0f / (getWidth() / this.d.i0), 1.0f / (getHeight() / this.d.j0));
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void g(fkc fkcVar, View... viewArr) {
        amc amcVar;
        int M = (int) (pl.M(26.0f) * pl.p);
        int M2 = (int) (pl.M(30.33f) * pl.p);
        int M3 = (int) (pl.M(4.0f) * pl.p);
        ?? r5 = new Bitmap[viewArr.length];
        for (int i = 0; i < viewArr.length; i++) {
            View view = viewArr[i];
            if (view != null && view.getWidth() >= 0 && viewArr[i].getHeight() > 0) {
                View view2 = viewArr[i];
                if (view2 == this && (amcVar = this.n) != null) {
                    r5[i] = amcVar.getBitmap();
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
        Utilities.e.b(new ev2(M, M2, M3, r5, fkcVar, (byte) 1));
    }

    public int getContentHeight() {
        lfb lfbVar = this.d;
        if (lfbVar == null) {
            return 1;
        }
        return lfbVar.l0;
    }

    public int getContentWidth() {
        lfb lfbVar = this.d;
        if (lfbVar == null) {
            return 1;
        }
        return lfbVar.k0;
    }

    public long getCurrentPosition() {
        bnc bncVar = this.e;
        if (bncVar != null) {
            return bncVar.S();
        }
        bnc bncVar2 = this.y;
        if (bncVar2 != null) {
            return bncVar2.S();
        }
        bnc bncVar3 = this.E;
        if (bncVar3 != null) {
            return bncVar3.S();
        }
        return 0L;
    }

    public long getDuration() {
        lfb lfbVar = this.d;
        if (lfbVar != null) {
            double d = lfbVar.i;
            if (d >= 0.0d) {
                return (long) (d * 1000.0d);
            }
        }
        bnc bncVar = this.e;
        if (bncVar != null && bncVar.U() != -9223372036854775807L) {
            return this.e.U();
        }
        return 1L;
    }

    public int getOrientation() {
        lfb lfbVar = this.d;
        if (lfbVar == null) {
            return 0;
        }
        return lfbVar.Q;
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

    public amc getTextureView() {
        return this.n;
    }

    public abstract void h();

    public final boolean i() {
        lfb lfbVar;
        if (this.F != null && (lfbVar = this.d) != null && lfbVar.v()) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        return !this.A0.contains(-9982);
    }

    public final void k(defpackage.lfb r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dt8.k(lfb):void");
    }

    public final void l(lfb lfbVar) {
        this.d = lfbVar;
        if (lfbVar == null) {
            setupImage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (lfbVar.K) {
            setupImage(lfbVar);
            if (lfbVar.A0 == 0 && lfbVar.B0 == 0) {
                lfbVar.y(new vj8((qib) this, (byte) 12));
            } else {
                r();
            }
        } else {
            setupImage(lfbVar);
            r();
        }
        a();
        u(lfbVar);
        q(lfbVar, false);
        s(lfbVar, null, false);
    }

    public final void m(long j) {
        bnc bncVar = this.e;
        if (bncVar != null) {
            bncVar.p0(j, false);
        } else if (i()) {
            this.F.m(j, false);
        } else {
            bnc bncVar2 = this.y;
            if (bncVar2 != null) {
                bncVar2.p0(j, false);
            } else {
                bnc bncVar3 = this.E;
                if (bncVar3 != null) {
                    bncVar3.p0(j, false);
                }
            }
        }
        w(true);
        y(true);
    }

    public final void n(lfb lfbVar, xdb xdbVar, long j) {
        this.d = lfbVar;
        if (lfbVar == null) {
            t(null, xdbVar, j);
            setupImage(null);
            setupCollage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (lfbVar.v()) {
            setupImage(null);
            t(null, xdbVar, j);
            setupCollage(lfbVar);
        } else if (lfbVar.K) {
            setupImage(lfbVar);
            setupCollage(null);
            t(lfbVar, xdbVar, j);
            if (lfbVar.A0 == 0 && lfbVar.B0 == 0) {
                lfbVar.y(new bt8(this, (byte) 0));
            } else {
                r();
            }
        } else {
            setupCollage(null);
            t(null, xdbVar, 0L);
            setupImage(lfbVar);
            r();
        }
        a();
        u(lfbVar);
        q(lfbVar, false);
        s(lfbVar, null, false);
    }

    public final void o(TextureView textureView, kf8 kf8Var) {
        TextureView textureView2 = this.r;
        if (textureView2 != null) {
            removeView(textureView2);
            this.r = null;
        }
        this.s = kf8Var;
        this.r = textureView;
        if (kf8Var != null) {
            int i = this.V;
            int i2 = this.W;
            vi4 vi4Var = kf8Var.m0;
            if (vi4Var != null) {
                vi4Var.f(i, i2);
            } else {
                kf8Var.K0 = i;
                kf8Var.L0 = i2;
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

    public final void p(e97 e97Var) {
        long j;
        int maxCount;
        lfb lfbVar = this.d;
        if (lfbVar != null) {
            lfbVar.j = true;
            float f = 1.0f;
            if (e97Var != null) {
                int i = e97Var.K1;
                if (e97Var.k != null) {
                    TLRPC.Document F0 = e97Var.F0();
                    if (F0 != null && F0.id != 0) {
                        this.d.z = new TLRPC.TL_inputDocument();
                        TLRPC.InputDocument inputDocument = this.d.z;
                        inputDocument.id = F0.id;
                        inputDocument.file_reference = F0.file_reference;
                        inputDocument.access_hash = F0.access_hash;
                    }
                    int i2 = 0;
                    if (!TextUtils.isEmpty(e97Var.k.attachPath)) {
                        this.d.y = e97Var.k.attachPath;
                    } else {
                        ze4.H(i);
                        File L = ze4.L(F0, null, false, true);
                        if (L == null || !L.exists()) {
                            ze4.H(i);
                            L = ze4.L(F0, null, true, true);
                            if (L != null && L.exists()) {
                                this.d.y = L.getAbsolutePath();
                            } else {
                                lfb lfbVar2 = this.d;
                                lfbVar2.y = null;
                                lfbVar2.z = null;
                                lfbVar2.A = null;
                                lfbVar2.B = null;
                                lfbVar2.D = 0L;
                                lfbVar2.C = 0L;
                                lfbVar2.E = 0.0f;
                                lfbVar2.F = 1.0f;
                                return;
                            }
                        }
                        this.d.y = L.getAbsolutePath();
                    }
                    lfb lfbVar3 = this.d;
                    lfbVar3.A = null;
                    lfbVar3.B = null;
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
                    lfb lfbVar4 = this.d;
                    lfbVar4.D = 0L;
                    if (lfbVar4.K) {
                        lfbVar4.D = lfbVar4.Z * ((float) getDuration());
                    }
                    this.d.E = 0.0f;
                    if (i()) {
                        ArrayList arrayList2 = this.F.h;
                        int size2 = arrayList2.size();
                        while (i2 < size2) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            lfb lfbVar5 = ((an2) obj).n;
                            if (lfbVar5 != null && lfbVar5.K) {
                                j = this.F.getDuration();
                                break;
                            }
                        }
                    }
                    lfb lfbVar6 = this.d;
                    if (lfbVar6.K) {
                        j = getDuration();
                    } else {
                        j = lfbVar6.C;
                    }
                    xzb xzbVar = this.G;
                    if (xzbVar == null) {
                        maxCount = 1;
                    } else {
                        maxCount = xzbVar.getMaxCount();
                    }
                    lfb lfbVar7 = this.d;
                    if (lfbVar7.C != 0) {
                        f = Math.min(1.0f, ((float) Math.min(j, maxCount * 59000)) / ((float) this.d.C));
                    }
                    lfbVar7.F = f;
                }
            }
            lfbVar.y = null;
            lfbVar.z = null;
            lfbVar.A = null;
            lfbVar.B = null;
            lfbVar.D = 0L;
            lfbVar.C = 0L;
            lfbVar.E = 0.0f;
            lfbVar.F = 1.0f;
        }
        q(this.d, true);
    }

    public final void q(lfb lfbVar, boolean z) {
        boolean z2;
        String str;
        float f;
        float f2;
        float f3;
        bnc bncVar = this.E;
        if (bncVar != null) {
            bncVar.f0();
            this.E.l0();
            this.E = null;
        }
        if (lfbVar != null) {
            xzb xzbVar = this.G;
            boolean z3 = false;
            if (xzbVar != null) {
                String str2 = lfbVar.y;
                String str3 = lfbVar.A;
                String str4 = lfbVar.B;
                long j = lfbVar.C;
                long j2 = lfbVar.D;
                float f4 = lfbVar.E;
                float f5 = lfbVar.F;
                float f6 = lfbVar.G;
                if (!TextUtils.equals(xzbVar.P, str2)) {
                    qzb qzbVar = xzbVar.b0;
                    if (qzbVar != null) {
                        qzbVar.a();
                        xzbVar.b0 = null;
                        xzbVar.V = false;
                    }
                    xzbVar.P = str2;
                    xzbVar.p();
                }
                xzbVar.P = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                xzbVar.O = !isEmpty;
                if (isEmpty) {
                    xzbVar.Q = false;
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
                if (xzbVar.O) {
                    xzbVar.S = j;
                    xzbVar.R = j2 - (((float) j) * f4);
                    xzbVar.T = f4;
                    xzbVar.U = f5;
                    xzbVar.W = f6;
                    float f7 = 0.0f;
                    if (str != null) {
                        StaticLayout staticLayout = new StaticLayout(str, xzbVar.M0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        xzbVar.N0 = staticLayout;
                        if (staticLayout.getLineCount() > 0) {
                            f2 = xzbVar.N0.getLineWidth(0);
                        } else {
                            f2 = 0.0f;
                        }
                        xzbVar.O0 = f2;
                        if (xzbVar.N0.getLineCount() > 0) {
                            f3 = xzbVar.N0.getLineLeft(0);
                        } else {
                            f3 = 0.0f;
                        }
                        xzbVar.P0 = f3;
                    } else {
                        xzbVar.O0 = 0.0f;
                        xzbVar.N0 = null;
                    }
                    if (str4 != null) {
                        StaticLayout staticLayout2 = new StaticLayout(str4, xzbVar.Q0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        xzbVar.R0 = staticLayout2;
                        if (staticLayout2.getLineCount() > 0) {
                            f = xzbVar.R0.getLineWidth(0);
                        } else {
                            f = 0.0f;
                        }
                        xzbVar.S0 = f;
                        if (xzbVar.R0.getLineCount() > 0) {
                            f7 = xzbVar.R0.getLineLeft(0);
                        }
                        xzbVar.T0 = f7;
                    } else {
                        xzbVar.S0 = 0.0f;
                        xzbVar.R0 = null;
                    }
                }
                if (!z) {
                    z2 = true;
                    xzbVar.f0.f(xzbVar.O, true);
                } else {
                    z2 = true;
                }
                xzbVar.invalidate();
            } else {
                z2 = true;
            }
            if (lfbVar.y != null) {
                bnc bncVar2 = new bnc();
                this.E = bncVar2;
                bncVar2.E = z2;
                bncVar2.K = new qj4(this, (byte) 28);
                bncVar2.i0(Uri.fromFile(new File(lfbVar.y)), "other");
                b();
                if (this.e != null && getDuration() > 0) {
                    long duration = lfbVar.Z * ((float) getDuration());
                    this.e.p0(duration, false);
                    this.G.setProgress(duration);
                }
                z2 = true;
                w(true);
            }
            bjb bjbVar = ((qib) this).D0;
            fib fibVar = bjbVar.w1;
            if (fibVar != null) {
                lfb lfbVar2 = bjbVar.L1;
                if (lfbVar2 != null && lfbVar2.y != null) {
                    z3 = z2;
                }
                fibVar.setHasAudio(z3);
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
        lfb lfbVar = this.d;
        int i2 = lfbVar.A0;
        Paint paint = this.U;
        if (i2 != 0 && lfbVar.B0 != 0) {
            float f = i;
            lfb lfbVar2 = this.d;
            int i3 = lfbVar2.A0;
            this.V = i3;
            int i4 = lfbVar2.B0;
            this.W = i4;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{i3, i4}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            amc amcVar = this.n;
            if (amcVar != null) {
                int i5 = this.V;
                int i6 = this.W;
                vi4 vi4Var = amcVar.b;
                if (vi4Var == null) {
                    amcVar.n = i5;
                    amcVar.r = i6;
                } else {
                    vi4Var.f(i5, i6);
                }
            }
            kf8 kf8Var = this.s;
            if (kf8Var != null) {
                int i7 = this.V;
                int i8 = this.W;
                vi4 vi4Var2 = kf8Var.m0;
                if (vi4Var2 != null) {
                    vi4Var2.f(i7, i8);
                } else {
                    kf8Var.K0 = i7;
                    kf8Var.L0 = i8;
                }
            }
        } else {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                new hr0(this, i, (byte) 3).a(ore.b(bitmap, true));
            } else {
                paint.setShader(null);
            }
        }
        invalidate();
    }

    public final void s(lfb lfbVar, gw9 gw9Var, boolean z) {
        bnc bncVar;
        if (lfbVar != null && lfbVar.o0 != null) {
            bnc bncVar2 = this.y;
            if (bncVar2 != null) {
                bncVar2.l0();
                this.y = null;
            }
            bnc bncVar3 = new bnc();
            this.y = bncVar3;
            bncVar3.E = true;
            bncVar3.K = new or3(this);
            this.y.i0(Uri.fromFile(lfbVar.o0), "other");
            b();
            this.x = gw9Var;
            if (gw9Var != null && (bncVar = this.y) != null) {
                bncVar.z0(gw9Var.w0);
            }
            this.G.n(lfbVar.o0.getAbsolutePath(), lfbVar.q0, lfbVar.r0, lfbVar.s0, lfbVar.t0, lfbVar.u0, z);
            y(true);
            return;
        }
        bnc bncVar4 = this.y;
        if (bncVar4 != null) {
            bncVar4.f0();
            this.y.l0();
            this.y = null;
        }
        xzb xzbVar = this.G;
        if (xzbVar != null) {
            xzbVar.setRoundNull(z);
        }
        this.x = null;
        pl.r(this.L);
    }

    public void set(lfb lfbVar) {
        n(lfbVar, null, 0L);
    }

    public void setAllowCropping(boolean z) {
        this.l0 = z;
    }

    public void setCollageView(bn2 bn2Var) {
        this.F = bn2Var;
    }

    public void setCropEditorDrawing(k53 k53Var) {
        if (this.B0 != k53Var) {
            this.B0 = k53Var;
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

    public void setVideoTimelineView(xzb xzbVar) {
        this.G = xzbVar;
        if (xzbVar != null) {
            xzbVar.setDelegate(new ct8(this, (byte) 0));
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            set(null);
        }
    }

    public final void t(lfb lfbVar, xdb xdbVar, long j) {
        rm0 rm0Var;
        long j2;
        boolean z;
        ArrayList arrayList;
        wm0 wm0Var;
        float f = 0.0f;
        if (lfbVar != null && !lfbVar.v()) {
            bnc bncVar = this.e;
            if (bncVar != null) {
                bncVar.l0();
                this.e = null;
            }
            bnc bncVar2 = new bnc();
            this.e = bncVar2;
            bncVar2.E = true;
            bncVar2.K = new oo3((ViewGroup) this, (Object) lfbVar, (Object) new Runnable[]{xdbVar}, (byte) 25);
            amc amcVar = this.n;
            if (amcVar != null) {
                amcVar.clearAnimation();
                amc amcVar2 = this.n;
                vi4 vi4Var = amcVar2.b;
                if (vi4Var != null) {
                    vi4Var.postRunnable(new ti4(vi4Var, (byte) 0));
                }
                amcVar2.a = null;
                removeView(this.n);
                this.n = null;
            }
            this.n = new amc(this.e, getContext());
            this.H.e();
            amc amcVar3 = this.n;
            if (lfbVar.u) {
                rm0Var = null;
            } else {
                rm0Var = this.H;
            }
            amcVar3.s = rm0Var;
            vi4 vi4Var2 = amcVar3.b;
            if (vi4Var2 != null && (wm0Var = vi4Var2.J) != null) {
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
                amc amcVar4 = this.n;
                if (xdbVar != null) {
                    f = 1.0f;
                }
                amcVar4.setAlpha(f);
                addView(this.n, j0f.e(-2, -2, 51));
            }
            wm7 wm7Var = new wm7(this, (byte) 17);
            kfb kfbVar = lfbVar.d1;
            if (kfbVar != null) {
                wm7Var.a(kfbVar);
            } else if (lfbVar.K && Build.VERSION.SDK_INT >= 24) {
                Utilities.e.b(new hfb(lfbVar, wm7Var, (byte) 1));
            } else {
                ?? obj = new Object();
                lfbVar.d1 = obj;
                wm7Var.a(obj);
            }
            File file = lfbVar.Z0;
            if (file == null) {
                file = lfbVar.L;
            }
            this.e.i0(Uri.fromFile(file), "other");
            this.e.t0(this.A0.isEmpty());
            this.e.r0(true);
            if (lfbVar.h) {
                j2 = (lfbVar.Z * ((float) lfbVar.h0)) + ((float) j);
            } else {
                j2 = j;
            }
            int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i > 0) {
                this.e.p0(j2, false);
            }
            b();
            w(true);
            if (lfbVar.u && (arrayList = lfbVar.v) != null && arrayList.size() == 1 && ((e97) lfbVar.v.get(0)).D == 5) {
                z = true;
            } else {
                z = false;
            }
            xzb xzbVar = this.G;
            File file2 = lfbVar.Z0;
            if (file2 == null) {
                file2 = lfbVar.L;
            }
            xzbVar.o(z, file2.getAbsolutePath(), getDuration(), lfbVar.P);
            this.G.setVideoLeft(lfbVar.Z);
            this.G.setVideoRight(lfbVar.a0);
            xzb xzbVar2 = this.G;
            if (xzbVar2 != null && i > 0) {
                xzbVar2.setProgress(j2);
                return;
            }
            return;
        }
        bnc bncVar3 = this.e;
        if (bncVar3 != null) {
            bncVar3.f0();
            this.e.l0();
            this.e = null;
        }
        m10 m10Var2 = this.I;
        if (m10Var2 != null && m10Var2.g) {
            m10Var2.a(null);
        } else {
            amc amcVar5 = this.n;
            if (amcVar5 != null) {
                amcVar5.clearAnimation();
                this.n.animate().alpha(0.0f).withEndAction(new bt8(this, (byte) 5)).start();
            }
        }
        xzb xzbVar3 = this.G;
        if (xzbVar3 != null) {
            xzbVar3.o(false, null, 1L, 0.0f);
        }
        pl.r(this.L);
        if (xdbVar != null) {
            pl.e3(xdbVar);
        }
    }

    public final void u(lfb lfbVar) {
        Drawable drawable = this.T;
        this.S = drawable;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        if (lfbVar == null) {
            this.T = null;
            return;
        }
        long j = lfbVar.z0;
        if (j != Long.MIN_VALUE) {
            Drawable d = d(this.T, lfbVar.a, j, lfbVar.y0);
            lfbVar.x0 = d;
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
        lfb lfbVar;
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
                f = o1f.a(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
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
                float width = lfbVar.i0 / getWidth();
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
                        bjb bjbVar = ((qib) this).D0;
                        bjbVar.p1.a(true, false, bjbVar.j0);
                        bjbVar.p1.b(bjbVar.d1.getText());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dt8.w(boolean):void");
    }

    public final void x(int i, boolean z) {
        HashSet hashSet = this.A0;
        if (z) {
            hashSet.add(Integer.valueOf(i));
        } else {
            hashSet.remove(Integer.valueOf(i));
        }
        bnc bncVar = this.e;
        if (bncVar != null) {
            bncVar.t0(hashSet.isEmpty());
        }
        bn2 bn2Var = this.F;
        if (bn2Var != null) {
            bn2Var.setPlaying(hashSet.isEmpty());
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
                gw9 gw9Var = this.x;
                if (gw9Var != null && !gw9Var.D0) {
                    gw9Var.D0 = true;
                    gw9Var.E0.f(true, true);
                    gw9Var.invalidate();
                }
                long S2 = this.y.S();
                if (z && this.y.U() != -9223372036854775807L) {
                    float U = ((float) S2) / ((float) this.y.U());
                    lfb lfbVar = this.d;
                    if ((U < lfbVar.s0 || U > lfbVar.t0) && System.currentTimeMillis() - this.K > 500) {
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
            lfb lfbVar2 = this.d;
            float f2 = lfbVar2.t0;
            float f3 = lfbVar2.s0;
            long j = (f2 - f3) * ((float) lfbVar2.q0);
            long j2 = lfbVar2.r0;
            if (S >= j2 && S <= j + j2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!c0 || !z2) {
                z3 = false;
            }
            long j3 = (S - j2) + (f3 * f);
            gw9 gw9Var2 = this.x;
            if (gw9Var2 != null && gw9Var2.D0 != z2) {
                gw9Var2.D0 = z2;
                gw9Var2.invalidate();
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
