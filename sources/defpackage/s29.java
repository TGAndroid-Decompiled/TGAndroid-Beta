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
public abstract class s29 extends FrameLayout {
    public static final int F0 = 0;
    public boolean A0;
    public long B0;
    public Runnable C0;
    public final HashSet D0;
    public l83 E0;
    public a1d H;
    public zp2 I;
    public acc J;
    public final so0 K;
    public final g30 L;
    public long M;
    public long N;
    public final q29 O;
    public final q29 P;
    public final q29 Q;
    public dtb R;
    public boolean S;
    public final io T;
    public final Paint U;
    public Drawable V;
    public Drawable W;
    public Bitmap a;
    public final Paint a0;
    public final Rect b;
    public int b0;
    public final Rect c;
    public int c0;
    public crb d;
    public final Matrix d0;
    public a1d e;
    public final float[] e0;
    public int f;
    public float f0;
    public float g0;
    public int h;
    public float h0;
    public boolean i0;
    public final io j0;
    public boolean k0;
    public final Matrix l0;
    public final Matrix m0;
    public xyc n;
    public final Matrix n0;
    public boolean o0;
    public final PointF p0;
    public final PointF q0;
    public TextureView r;
    public float r0;
    public xo8 s;
    public double s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;
    public dtb w;
    public final Matrix w0;
    public r6a x;
    public final Matrix x0;
    public a1d y;
    public float y0;
    public boolean z0;

    public s29(Activity activity, so0 so0Var, g30 g30Var) {
        super(activity);
        this.b = new Rect();
        this.c = new Rect();
        Paint paint = new Paint(1);
        new q29(this, (byte) 1);
        this.O = new q29(this, (byte) 2);
        this.P = new q29(this, (byte) 3);
        this.Q = new q29(this, (byte) 4);
        this.T = new io(this, 0L, 350L, k93.h);
        this.U = new Paint(7);
        this.a0 = new Paint(1);
        this.d0 = new Matrix();
        this.e0 = new float[2];
        this.i0 = true;
        this.j0 = new io(this, 0L, 320L, k93.g);
        this.k0 = false;
        this.l0 = new Matrix();
        this.m0 = new Matrix();
        this.n0 = new Matrix();
        this.o0 = true;
        this.p0 = new PointF();
        this.q0 = new PointF();
        this.w0 = new Matrix();
        this.x0 = new Matrix();
        this.D0 = new HashSet();
        this.K = so0Var;
        this.L = g30Var;
        paint.setStrokeWidth(cn.M(1.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setShadowLayer(cn.M(3.0f), 0.0f, cn.M(1.0f), 1073741824);
    }

    public static Drawable d(Drawable drawable, int i, long j, boolean z) {
        TLRPC.WallPaper wallPaper = null;
        if (j == Long.MIN_VALUE) {
            return null;
        }
        if (j >= 0) {
            TLRPC.UserFull c2 = cq7.w1(i).c2(j);
            if (c2 != null) {
                wallPaper = c2.wallpaper;
            }
        } else {
            TLRPC.ChatFull P0 = cq7.w1(i).P0(-j);
            if (P0 != null) {
                wallPaper = P0.wallpaper;
            }
        }
        return e(drawable, i, wallPaper, z);
    }

    public static android.graphics.drawable.Drawable e(android.graphics.drawable.Drawable r5, int r6, org.telegram.tgnet.TLRPC.WallPaper r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s29.e(android.graphics.drawable.Drawable, int, org.telegram.tgnet.TLRPC$WallPaper, boolean):android.graphics.drawable.Drawable");
    }

    public static Drawable f(int i, final f64 f64Var, final boolean z) {
        if (f64Var.m()) {
            d7c.G(f64.d(z), f64Var.g(i, z ? 1 : 0), ((e64) f64Var.f.get(z ? 1 : 0)).g, 0, false);
            return new ColorDrawable(-16777216);
        }
        SparseIntArray g = f64Var.g(i, z ? 1 : 0);
        int i2 = d7c.ye;
        int i3 = g.get(i2, d7c.v0(null, i2, false));
        int i4 = d7c.ze;
        int i5 = g.get(i4, d7c.v0(null, i4, false));
        int i6 = d7c.Ae;
        int i7 = g.get(i6, d7c.v0(null, i6, false));
        int i8 = d7c.Be;
        int i9 = g.get(i8, d7c.v0(null, i8, false));
        final pu7 pu7Var = new pu7();
        pu7Var.v(f64Var.k(z ? 1 : 0).settings.intensity, pu7Var.t);
        pu7Var.q(true, i3, i5, i7, i9);
        pu7Var.x(0);
        final int f = pu7Var.f();
        f64Var.o(z ? 1 : 0, new ResultCallback() {
            @Override
            public final void onComplete(Object obj) {
                Pair pair = (Pair) obj;
                if (pair != null) {
                    long longValue = ((Long) pair.first).longValue();
                    Bitmap bitmap = ((ohd) pair.second).a;
                    f64 f64Var2 = f64.this;
                    if (longValue == f64Var2.i(z ? 1 : 0) && bitmap != null) {
                        int i10 = f64Var2.k(z ? 1 : 0).settings.intensity;
                        pu7 pu7Var2 = pu7Var;
                        pu7Var2.v(i10, bitmap);
                        pu7Var2.w(f);
                        pu7Var2.u(1.0f);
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
        return pu7Var;
    }

    private void setupCollage(crb crbVar) {
        ArrayList<crb> arrayList;
        acc accVar = this.J;
        if (accVar != null) {
            if (crbVar != null) {
                arrayList = crbVar.T;
            } else {
                arrayList = null;
            }
            accVar.setCollage(arrayList);
        }
    }

    private void setupImage(crb crbVar) {
        Utilities.g.b(new vk8(this, crbVar, (byte) 23));
    }

    public abstract void a();

    public final void b() {
        float f;
        float f2;
        a1d a1dVar = this.e;
        float f3 = 0.0f;
        if (a1dVar != null) {
            if (!this.S) {
                crb crbVar = this.d;
                if (crbVar != null) {
                    if (!crbVar.Y) {
                        f2 = crbVar.P;
                    }
                } else {
                    f2 = 1.0f;
                }
                a1dVar.B0(f2);
            }
            f2 = 0.0f;
            a1dVar.B0(f2);
        }
        a1d a1dVar2 = this.y;
        if (a1dVar2 != null) {
            if (this.S) {
                f = 0.0f;
            } else {
                crb crbVar2 = this.d;
                if (crbVar2 != null) {
                    f = crbVar2.u0;
                } else {
                    f = 1.0f;
                }
            }
            a1dVar2.B0(f);
        }
        a1d a1dVar3 = this.H;
        if (a1dVar3 != null) {
            if (!this.S) {
                crb crbVar3 = this.d;
                if (crbVar3 != null) {
                    f3 = crbVar3.G;
                } else {
                    f3 = 1.0f;
                }
            }
            a1dVar3.B0(f3);
        }
        zp2 zp2Var = this.I;
        if (zp2Var != null) {
            zp2Var.setMuted(this.S);
        }
    }

    public final void c(Matrix matrix) {
        crb crbVar = this.d;
        if (crbVar == null) {
            return;
        }
        float[] fArr = this.e0;
        fArr[0] = crbVar.k0 / 2.0f;
        fArr[1] = crbVar.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.f0 = fArr[0];
        this.g0 = fArr[1];
        crb crbVar2 = this.d;
        fArr[0] = crbVar2.k0;
        fArr[1] = crbVar2.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.h0 = (float) Math.toDegrees(Math.atan2(fArr[1] - this.g0, fArr[0] - this.f0));
        float f = fArr[0];
        float f2 = fArr[1];
        crb crbVar3 = this.d;
        fArr[0] = crbVar3.k0 / 2.0f;
        fArr[1] = crbVar3.l0;
        matrix.mapPoints(fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        boolean z;
        crb crbVar;
        d17 d17Var;
        if (this.W != null) {
            float f = 0.0f;
            if (this.k0) {
                Path path = new Path();
                RectF rectF = cn.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                path.addRoundRect(rectF, cn.M(12.0f), cn.M(12.0f), Path.Direction.CW);
                canvas.save();
                canvas.clipPath(path);
            }
            Drawable drawable = this.W;
            if (!(drawable instanceof pu7) || ((pu7) drawable).t != null) {
                f = this.T.f(false, 1.0f);
            }
            Drawable drawable2 = this.V;
            if (drawable2 != null && f < 1.0f) {
                drawable2.setAlpha((int) ((1.0f - f) * 255.0f));
                crb.j(canvas, this.V, getWidth(), getHeight());
            }
            this.W.setAlpha((int) (f * 255.0f));
            crb.j(canvas, this.W, getWidth(), getHeight());
            if (this.k0) {
                canvas.restore();
            }
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a0);
        }
        l83 l83Var = this.E0;
        if (l83Var != null) {
            l83Var.d.b(canvas2, true);
        } else if (this.i0 && this.d != null && !i()) {
            if (this.a == null) {
                z = true;
            } else {
                z = false;
            }
            float e = this.j0.e(z);
            if (this.a != null) {
                canvas2.save();
                canvas2.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
                canvas2.concat(this.d.n0);
                if (this.d.m0 != null) {
                    canvas2.translate(crbVar.k0 / 2.0f, crbVar.l0 / 2.0f);
                    canvas2.rotate(-this.d.Q);
                    crb crbVar2 = this.d;
                    int i = crbVar2.k0;
                    int i2 = crbVar2.l0;
                    int i3 = crbVar2.Q;
                    d17 d17Var2 = crbVar2.m0;
                    if (((i3 + d17Var2.k) / 90) % 2 == 1) {
                        i2 = i;
                        i = i2;
                    }
                    float f2 = d17Var2.e;
                    float f3 = d17Var2.f;
                    float f4 = i;
                    float f5 = i2;
                    canvas2.clipRect(((-i) * f2) / 2.0f, ((-i2) * f3) / 2.0f, (f2 * f4) / 2.0f, (f3 * f5) / 2.0f);
                    float f6 = this.d.m0.c;
                    canvas2.scale(f6, f6);
                    d17 d17Var3 = this.d.m0;
                    canvas2.translate(d17Var3.a * f4, d17Var3.b * f5);
                    canvas2.rotate(this.d.m0.d + d17Var.k);
                    if (this.d.m0.l) {
                        canvas2.scale(-1.0f, 1.0f);
                    }
                    canvas2.rotate(this.d.Q);
                    crb crbVar3 = this.d;
                    canvas2.translate((-crbVar3.k0) / 2.0f, (-crbVar3.l0) / 2.0f);
                }
                Paint paint = this.U;
                paint.setAlpha((int) ((1.0f - e) * 255.0f));
                int width = this.a.getWidth();
                int height = this.a.getHeight();
                Rect rect = this.b;
                rect.set(0, 0, width, height);
                crb crbVar4 = this.d;
                int i4 = crbVar4.k0;
                int i5 = crbVar4.l0;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s29.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        crb crbVar;
        crb crbVar2;
        xyc xycVar = this.n;
        if (view == xycVar && (crbVar2 = this.d) != null && crbVar2.u) {
            return false;
        }
        if ((view == xycVar || view == this.r) && (crbVar = this.d) != null && crbVar.m0 != null) {
            canvas.save();
            canvas.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
            canvas.concat(this.d.n0);
            crb crbVar3 = this.d;
            if (crbVar3.m0 != null) {
                canvas.translate(crbVar3.k0 / 2.0f, crbVar3.l0 / 2.0f);
                canvas.rotate(-this.d.Q);
                crb crbVar4 = this.d;
                int i = crbVar4.k0;
                int i2 = crbVar4.l0;
                int i3 = crbVar4.Q;
                d17 d17Var = crbVar4.m0;
                if (((i3 + d17Var.k) / 90) % 2 == 1) {
                    i2 = i;
                    i = i2;
                }
                float f = d17Var.e;
                float f2 = d17Var.f;
                canvas.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (i * f) / 2.0f, (i2 * f2) / 2.0f);
                canvas.rotate(this.d.Q);
                crb crbVar5 = this.d;
                canvas.translate((-crbVar5.k0) / 2.0f, (-crbVar5.l0) / 2.0f);
            }
            canvas.concat(this.l0);
            canvas.scale(1.0f / (getWidth() / this.d.i0), 1.0f / (getHeight() / this.d.j0));
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void g(cxc cxcVar, View... viewArr) {
        xyc xycVar;
        int M = (int) (cn.M(26.0f) * cn.p);
        int M2 = (int) (cn.M(30.33f) * cn.p);
        int M3 = (int) (cn.M(4.0f) * cn.p);
        ?? r5 = new Bitmap[viewArr.length];
        for (int i = 0; i < viewArr.length; i++) {
            View view = viewArr[i];
            if (view != null && view.getWidth() >= 0 && viewArr[i].getHeight() > 0) {
                View view2 = viewArr[i];
                if (view2 == this && (xycVar = this.n) != null) {
                    r5[i] = xycVar.getBitmap();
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
        Utilities.e.b(new ey2(M, M2, M3, r5, cxcVar, (byte) 1));
    }

    public int getContentHeight() {
        crb crbVar = this.d;
        if (crbVar == null) {
            return 1;
        }
        return crbVar.l0;
    }

    public int getContentWidth() {
        crb crbVar = this.d;
        if (crbVar == null) {
            return 1;
        }
        return crbVar.k0;
    }

    public long getCurrentPosition() {
        a1d a1dVar = this.e;
        if (a1dVar != null) {
            return a1dVar.S();
        }
        a1d a1dVar2 = this.y;
        if (a1dVar2 != null) {
            return a1dVar2.S();
        }
        a1d a1dVar3 = this.H;
        if (a1dVar3 != null) {
            return a1dVar3.S();
        }
        return 0L;
    }

    public long getDuration() {
        crb crbVar = this.d;
        if (crbVar != null) {
            double d = crbVar.i;
            if (d >= 0.0d) {
                return (long) (d * 1000.0d);
            }
        }
        a1d a1dVar = this.e;
        if (a1dVar != null && a1dVar.U() != -9223372036854775807L) {
            return this.e.U();
        }
        return 1L;
    }

    public int getOrientation() {
        crb crbVar = this.d;
        if (crbVar == null) {
            return 0;
        }
        return crbVar.Q;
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

    public xyc getTextureView() {
        return this.n;
    }

    public abstract void h();

    public final boolean i() {
        crb crbVar;
        if (this.I != null && (crbVar = this.d) != null && crbVar.v()) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        return !this.D0.contains(-9982);
    }

    public final void k(defpackage.crb r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s29.k(crb):void");
    }

    public final void l(crb crbVar) {
        this.d = crbVar;
        if (crbVar == null) {
            setupImage(null);
            u(null);
            this.a0.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (crbVar.K) {
            setupImage(crbVar);
            if (crbVar.A0 == 0 && crbVar.B0 == 0) {
                crbVar.y(new q29(this, (byte) 5));
            } else {
                r();
            }
        } else {
            setupImage(crbVar);
            r();
        }
        a();
        u(crbVar);
        q(crbVar, false);
        s(crbVar, null, false);
    }

    public final void m(long j) {
        a1d a1dVar = this.e;
        if (a1dVar != null) {
            a1dVar.p0(j, false);
        } else if (i()) {
            this.I.m(j, false);
        } else {
            a1d a1dVar2 = this.y;
            if (a1dVar2 != null) {
                a1dVar2.p0(j, false);
            } else {
                a1d a1dVar3 = this.H;
                if (a1dVar3 != null) {
                    a1dVar3.p0(j, false);
                }
            }
        }
        w(true);
        y(true);
    }

    public final void n(crb crbVar, epb epbVar, long j) {
        this.d = crbVar;
        if (crbVar == null) {
            t(null, epbVar, j);
            setupImage(null);
            setupCollage(null);
            u(null);
            this.a0.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (crbVar.v()) {
            setupImage(null);
            t(null, epbVar, j);
            setupCollage(crbVar);
        } else if (crbVar.K) {
            setupImage(crbVar);
            setupCollage(null);
            t(crbVar, epbVar, j);
            if (crbVar.A0 == 0 && crbVar.B0 == 0) {
                crbVar.y(new q29(this, (byte) 0));
            } else {
                r();
            }
        } else {
            setupCollage(null);
            t(null, epbVar, 0L);
            setupImage(crbVar);
            r();
        }
        a();
        u(crbVar);
        q(crbVar, false);
        s(crbVar, null, false);
    }

    public final void o(TextureView textureView, xo8 xo8Var) {
        TextureView textureView2 = this.r;
        if (textureView2 != null) {
            removeView(textureView2);
            this.r = null;
        }
        this.s = xo8Var;
        this.r = textureView;
        if (xo8Var != null) {
            int i = this.b0;
            int i2 = this.c0;
            io4 io4Var = xo8Var.p0;
            if (io4Var != null) {
                io4Var.f(i, i2);
            } else {
                xo8Var.N0 = i;
                xo8Var.O0 = i2;
            }
        }
        TextureView textureView3 = this.r;
        if (textureView3 != null) {
            addView(textureView3);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.o0) {
            v(motionEvent);
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public final void p(qh7 qh7Var) {
        long j;
        int maxCount;
        crb crbVar = this.d;
        if (crbVar != null) {
            crbVar.j = true;
            float f = 1.0f;
            if (qh7Var != null) {
                int i = qh7Var.K1;
                if (qh7Var.k != null) {
                    TLRPC.Document I0 = qh7Var.I0();
                    if (I0 != null && I0.id != 0) {
                        this.d.z = new TLRPC.TL_inputDocument();
                        TLRPC.InputDocument inputDocument = this.d.z;
                        inputDocument.id = I0.id;
                        inputDocument.file_reference = I0.file_reference;
                        inputDocument.access_hash = I0.access_hash;
                    }
                    int i2 = 0;
                    if (!TextUtils.isEmpty(qh7Var.k.attachPath)) {
                        this.d.y = qh7Var.k.attachPath;
                    } else {
                        mk4.I(i);
                        File M = mk4.M(I0, null, false, true);
                        if (M == null || !M.exists()) {
                            mk4.I(i);
                            M = mk4.M(I0, null, true, true);
                            if (M != null && M.exists()) {
                                this.d.y = M.getAbsolutePath();
                            } else {
                                crb crbVar2 = this.d;
                                crbVar2.y = null;
                                crbVar2.z = null;
                                crbVar2.A = null;
                                crbVar2.B = null;
                                crbVar2.D = 0L;
                                crbVar2.C = 0L;
                                crbVar2.E = 0.0f;
                                crbVar2.F = 1.0f;
                                return;
                            }
                        }
                        this.d.y = M.getAbsolutePath();
                    }
                    crb crbVar3 = this.d;
                    crbVar3.A = null;
                    crbVar3.B = null;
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
                    crb crbVar4 = this.d;
                    crbVar4.D = 0L;
                    if (crbVar4.K) {
                        crbVar4.D = crbVar4.Z * ((float) getDuration());
                    }
                    this.d.E = 0.0f;
                    if (i()) {
                        ArrayList arrayList2 = this.I.h;
                        int size2 = arrayList2.size();
                        while (i2 < size2) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            crb crbVar5 = ((yp2) obj).n;
                            if (crbVar5 != null && crbVar5.K) {
                                j = this.I.getDuration();
                                break;
                            }
                        }
                    }
                    crb crbVar6 = this.d;
                    if (crbVar6.K) {
                        j = getDuration();
                    } else {
                        j = crbVar6.C;
                    }
                    acc accVar = this.J;
                    if (accVar == null) {
                        maxCount = 1;
                    } else {
                        maxCount = accVar.getMaxCount();
                    }
                    crb crbVar7 = this.d;
                    if (crbVar7.C != 0) {
                        f = Math.min(1.0f, ((float) Math.min(j, maxCount * 59000)) / ((float) this.d.C));
                    }
                    crbVar7.F = f;
                }
            }
            crbVar.y = null;
            crbVar.z = null;
            crbVar.A = null;
            crbVar.B = null;
            crbVar.D = 0L;
            crbVar.C = 0L;
            crbVar.E = 0.0f;
            crbVar.F = 1.0f;
        }
        q(this.d, true);
    }

    public final void q(crb crbVar, boolean z) {
        boolean z2;
        String str;
        float f;
        float f2;
        float f3;
        a1d a1dVar = this.H;
        if (a1dVar != null) {
            a1dVar.f0();
            this.H.l0();
            this.H = null;
        }
        if (crbVar != null) {
            acc accVar = this.J;
            boolean z3 = false;
            if (accVar != null) {
                String str2 = crbVar.y;
                String str3 = crbVar.A;
                String str4 = crbVar.B;
                long j = crbVar.C;
                long j2 = crbVar.D;
                float f4 = crbVar.E;
                float f5 = crbVar.F;
                float f6 = crbVar.G;
                if (!TextUtils.equals(accVar.S, str2)) {
                    rbc rbcVar = accVar.e0;
                    if (rbcVar != null) {
                        rbcVar.a();
                        accVar.e0 = null;
                        accVar.b0 = false;
                    }
                    accVar.S = str2;
                    accVar.v();
                }
                accVar.S = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                accVar.R = !isEmpty;
                if (isEmpty) {
                    accVar.T = false;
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
                if (accVar.R) {
                    accVar.V = j;
                    accVar.U = j2 - (((float) j) * f4);
                    accVar.W = f4;
                    accVar.a0 = f5;
                    accVar.c0 = f6;
                    float f7 = 0.0f;
                    if (str != null) {
                        StaticLayout staticLayout = new StaticLayout(str, accVar.P0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        accVar.Q0 = staticLayout;
                        if (staticLayout.getLineCount() > 0) {
                            f2 = accVar.Q0.getLineWidth(0);
                        } else {
                            f2 = 0.0f;
                        }
                        accVar.R0 = f2;
                        if (accVar.Q0.getLineCount() > 0) {
                            f3 = accVar.Q0.getLineLeft(0);
                        } else {
                            f3 = 0.0f;
                        }
                        accVar.S0 = f3;
                    } else {
                        accVar.R0 = 0.0f;
                        accVar.Q0 = null;
                    }
                    if (str4 != null) {
                        StaticLayout staticLayout2 = new StaticLayout(str4, accVar.T0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        accVar.U0 = staticLayout2;
                        if (staticLayout2.getLineCount() > 0) {
                            f = accVar.U0.getLineWidth(0);
                        } else {
                            f = 0.0f;
                        }
                        accVar.V0 = f;
                        if (accVar.U0.getLineCount() > 0) {
                            f7 = accVar.U0.getLineLeft(0);
                        }
                        accVar.W0 = f7;
                    } else {
                        accVar.V0 = 0.0f;
                        accVar.U0 = null;
                    }
                }
                if (!z) {
                    z2 = true;
                    accVar.i0.g(accVar.R, true);
                } else {
                    z2 = true;
                }
                accVar.invalidate();
            } else {
                z2 = true;
            }
            if (crbVar.y != null) {
                a1d a1dVar2 = new a1d();
                this.H = a1dVar2;
                a1dVar2.H = z2;
                a1dVar2.N = new dv8(this, z2 ? (byte) 1 : (byte) 0);
                a1dVar2.i0(Uri.fromFile(new File(crbVar.y)), "other");
                b();
                if (this.e != null && getDuration() > 0) {
                    long duration = crbVar.Z * ((float) getDuration());
                    this.e.p0(duration, false);
                    this.J.setProgress(duration);
                }
                z2 = true;
                w(true);
            }
            uub uubVar = ((jub) this).G0;
            ytb ytbVar = uubVar.z1;
            if (ytbVar != null) {
                crb crbVar2 = uubVar.O1;
                if (crbVar2 != null && crbVar2.y != null) {
                    z3 = z2;
                }
                ytbVar.setHasAudio(z3);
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
            i = cn.q.y;
        }
        crb crbVar = this.d;
        int i2 = crbVar.A0;
        Paint paint = this.a0;
        if (i2 != 0 && crbVar.B0 != 0) {
            float f = i;
            crb crbVar2 = this.d;
            int i3 = crbVar2.A0;
            this.b0 = i3;
            int i4 = crbVar2.B0;
            this.c0 = i4;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{i3, i4}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            xyc xycVar = this.n;
            if (xycVar != null) {
                int i5 = this.b0;
                int i6 = this.c0;
                io4 io4Var = xycVar.b;
                if (io4Var == null) {
                    xycVar.n = i5;
                    xycVar.r = i6;
                } else {
                    io4Var.f(i5, i6);
                }
            }
            xo8 xo8Var = this.s;
            if (xo8Var != null) {
                int i7 = this.b0;
                int i8 = this.c0;
                io4 io4Var2 = xo8Var.p0;
                if (io4Var2 != null) {
                    io4Var2.f(i7, i8);
                } else {
                    xo8Var.N0 = i7;
                    xo8Var.O0 = i8;
                }
            }
        } else {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                new ht0(this, i, (byte) 3).a(t6f.b(bitmap, true));
            } else {
                paint.setShader(null);
            }
        }
        invalidate();
    }

    public final void s(crb crbVar, r6a r6aVar, boolean z) {
        a1d a1dVar;
        if (crbVar != null && crbVar.o0 != null) {
            a1d a1dVar2 = this.y;
            if (a1dVar2 != null) {
                a1dVar2.l0();
                this.y = null;
            }
            a1d a1dVar3 = new a1d();
            this.y = a1dVar3;
            a1dVar3.H = true;
            a1dVar3.N = new r29(this, (byte) 0);
            this.y.i0(Uri.fromFile(crbVar.o0), "other");
            b();
            this.x = r6aVar;
            if (r6aVar != null && (a1dVar = this.y) != null) {
                a1dVar.z0(r6aVar.z0);
            }
            this.J.t(crbVar.o0.getAbsolutePath(), crbVar.q0, crbVar.r0, crbVar.s0, crbVar.t0, crbVar.u0, z);
            y(true);
            return;
        }
        a1d a1dVar4 = this.y;
        if (a1dVar4 != null) {
            a1dVar4.f0();
            this.y.l0();
            this.y = null;
        }
        acc accVar = this.J;
        if (accVar != null) {
            accVar.setRoundNull(z);
        }
        this.x = null;
        cn.r(this.O);
    }

    public void set(crb crbVar) {
        n(crbVar, null, 0L);
    }

    public void setAllowCropping(boolean z) {
        this.o0 = z;
    }

    public void setCollageView(zp2 zp2Var) {
        this.I = zp2Var;
    }

    public void setCropEditorDrawing(l83 l83Var) {
        if (this.E0 != l83Var) {
            this.E0 = l83Var;
            invalidate();
        }
    }

    public void setDraw(boolean z) {
        this.i0 = z;
        invalidate();
    }

    public void setOnTapListener(Runnable runnable) {
        this.C0 = runnable;
    }

    public void setVideoTimelineView(acc accVar) {
        this.J = accVar;
        if (accVar != null) {
            accVar.setDelegate(new jo4(this, (byte) 29));
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            set(null);
        }
    }

    public final void t(crb crbVar, epb epbVar, long j) {
        so0 so0Var;
        boolean z;
        ArrayList arrayList;
        xo0 xo0Var;
        float f = 0.0f;
        if (crbVar != null && !crbVar.v()) {
            a1d a1dVar = this.e;
            if (a1dVar != null) {
                a1dVar.l0();
                this.e = null;
            }
            a1d a1dVar2 = new a1d();
            this.e = a1dVar2;
            a1dVar2.H = true;
            a1dVar2.N = new xg8(this, crbVar, new Runnable[]{epbVar}, (byte) 1);
            xyc xycVar = this.n;
            if (xycVar != null) {
                xycVar.clearAnimation();
                xyc xycVar2 = this.n;
                io4 io4Var = xycVar2.b;
                if (io4Var != null) {
                    io4Var.postRunnable(new go4(io4Var, (byte) 0));
                }
                xycVar2.a = null;
                removeView(this.n);
                this.n = null;
            }
            this.n = new xyc(this.e, getContext());
            this.K.e();
            xyc xycVar3 = this.n;
            if (crbVar.u) {
                so0Var = null;
            } else {
                so0Var = this.K;
            }
            xycVar3.s = so0Var;
            io4 io4Var2 = xycVar3.b;
            if (io4Var2 != null && (xo0Var = io4Var2.M) != null) {
                so0 so0Var2 = xo0Var.t;
                if (so0Var2 != null && so0Var2.m != null) {
                    so0Var2.m = null;
                }
                xo0Var.t = so0Var;
                if (so0Var != null && so0Var.m != xo0Var) {
                    so0Var.m = xo0Var;
                    so0Var.d();
                }
            }
            this.n.setOpaque(false);
            a();
            g30 g30Var = this.L;
            if (g30Var != null && g30Var.g) {
                g30Var.a(this.n);
            } else {
                xyc xycVar4 = this.n;
                if (epbVar != null) {
                    f = 1.0f;
                }
                xycVar4.setAlpha(f);
                addView(this.n, eff.e(-2, -2, 51));
            }
            bi7 bi7Var = new bi7(this, (byte) 19);
            brb brbVar = crbVar.d1;
            if (brbVar != null) {
                bi7Var.a(brbVar);
            } else if (crbVar.K && Build.VERSION.SDK_INT >= 24) {
                Utilities.e.b(new yqb(crbVar, bi7Var, (byte) 1));
            } else {
                ?? obj = new Object();
                crbVar.d1 = obj;
                bi7Var.a(obj);
            }
            File file = crbVar.Z0;
            if (file == null) {
                file = crbVar.L;
            }
            this.e.i0(Uri.fromFile(file), "other");
            this.e.t0(this.D0.isEmpty());
            this.e.r0(true);
            if (crbVar.h) {
                j = (crbVar.Z * ((float) crbVar.h0)) + ((float) j);
            }
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i > 0) {
                this.e.p0(j, false);
            }
            b();
            w(true);
            if (crbVar.u && (arrayList = crbVar.v) != null && arrayList.size() == 1 && ((qh7) crbVar.v.get(0)).D == 5) {
                z = true;
            } else {
                z = false;
            }
            acc accVar = this.J;
            File file2 = crbVar.Z0;
            if (file2 == null) {
                file2 = crbVar.L;
            }
            accVar.u(z, file2.getAbsolutePath(), getDuration(), crbVar.P);
            this.J.setVideoLeft(crbVar.Z);
            this.J.setVideoRight(crbVar.a0);
            acc accVar2 = this.J;
            if (accVar2 != null && i > 0) {
                accVar2.setProgress(j);
                return;
            }
            return;
        }
        a1d a1dVar3 = this.e;
        if (a1dVar3 != null) {
            a1dVar3.f0();
            this.e.l0();
            this.e = null;
        }
        g30 g30Var2 = this.L;
        if (g30Var2 != null && g30Var2.g) {
            g30Var2.a(null);
        } else {
            xyc xycVar5 = this.n;
            if (xycVar5 != null) {
                xycVar5.clearAnimation();
                this.n.animate().alpha(0.0f).withEndAction(new q29(this, (byte) 6)).start();
            }
        }
        acc accVar3 = this.J;
        if (accVar3 != null) {
            accVar3.u(false, null, 1L, 0.0f);
        }
        cn.r(this.O);
        if (epbVar != null) {
            cn.g3(epbVar);
        }
    }

    public final void u(crb crbVar) {
        Drawable drawable = this.W;
        this.V = drawable;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        if (crbVar == null) {
            this.W = null;
            return;
        }
        long j = crbVar.z0;
        if (j != Long.MIN_VALUE) {
            Drawable d = d(this.W, crbVar.a, j, crbVar.y0);
            crbVar.x0 = d;
            this.W = d;
            if (this.V != d) {
                this.V = null;
            }
            if (d != null) {
                d.setCallback(this);
            }
            so0 so0Var = this.K;
            if (so0Var != null) {
                Drawable drawable2 = this.W;
                if (drawable2 != null) {
                    if (drawable2 instanceof BitmapDrawable) {
                        so0Var.f(((BitmapDrawable) drawable2).getBitmap(), false);
                    } else {
                        int intrinsicWidth = drawable2.getIntrinsicWidth();
                        int intrinsicHeight = this.W.getIntrinsicHeight();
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
                        this.W.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
                        this.W.draw(new Canvas(createBitmap));
                        so0Var.f(createBitmap, true);
                    }
                } else {
                    so0Var.f(null, false);
                }
            }
            invalidate();
            return;
        }
        this.W = null;
    }

    public final boolean v(MotionEvent motionEvent) {
        boolean z;
        double d;
        float f;
        crb crbVar;
        PointF pointF;
        boolean z2;
        boolean z3;
        if (this.o0) {
            if (motionEvent.getPointerCount() > 1) {
                z = true;
            } else {
                z = false;
            }
            PointF pointF2 = this.q0;
            if (z) {
                pointF2.x = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                pointF2.y = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                f = hgf.a(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
                d = Math.atan2(motionEvent.getY(1) - motionEvent.getY(0), motionEvent.getX(1) - motionEvent.getX(0));
            } else {
                pointF2.x = motionEvent.getX(0);
                pointF2.y = motionEvent.getY(0);
                d = 0.0d;
                f = 0.0f;
            }
            boolean z4 = this.t0;
            PointF pointF3 = this.p0;
            if (z4 != z) {
                pointF3.x = pointF2.x;
                pointF3.y = pointF2.y;
                this.r0 = f;
                this.s0 = d;
                this.t0 = z;
            }
            if (this.d != null) {
                float width = crbVar.i0 / getWidth();
                int actionMasked = motionEvent.getActionMasked();
                Matrix matrix = this.w0;
                if (actionMasked == 0) {
                    this.y0 = 0.0f;
                    this.z0 = false;
                    invalidate();
                    this.A0 = true;
                    matrix.set(this.d.n0);
                }
                if (motionEvent.getActionMasked() == 2 && this.A0 && this.d != null) {
                    float f2 = pointF2.x * width;
                    float f3 = pointF2.y * width;
                    float f4 = pointF3.x * width;
                    float f5 = pointF3.y * width;
                    if (motionEvent.getPointerCount() > 1) {
                        float f6 = this.r0;
                        if (f6 != 0.0f) {
                            float f7 = f / f6;
                            matrix.postScale(f7, f7, f2, f3);
                        }
                        pointF = pointF2;
                        float degrees = (float) Math.toDegrees(d - this.s0);
                        float f8 = this.y0 + degrees;
                        this.y0 = f8;
                        if (!this.v0) {
                            if (Math.abs(f8) > 20.0f) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            this.v0 = z2;
                            if (!z2) {
                                c(matrix);
                                if ((Math.round(this.h0 / 90.0f) * 90.0f) - this.h0 > 20.0f) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                this.v0 = z3;
                            }
                            if (!this.z0) {
                                cn.b4(this);
                                this.z0 = true;
                            }
                        }
                        if (this.v0) {
                            matrix.postRotate(degrees, f2, f3);
                        }
                        this.u0 = true;
                    } else {
                        pointF = pointF2;
                    }
                    if (motionEvent.getPointerCount() > 1 || this.u0) {
                        matrix.postTranslate(f2 - f4, f3 - f5);
                    }
                    Matrix matrix2 = this.x0;
                    matrix2.set(matrix);
                    Matrix matrix3 = this.d0;
                    matrix3.set(matrix);
                    c(matrix3);
                    float round = (Math.round(this.h0 / 90.0f) * 90.0f) - this.h0;
                    if (this.v0) {
                        if (Math.abs(round) < 3.5f) {
                            matrix2.postRotate(round, this.f0, this.g0);
                            if (!this.z0) {
                                cn.b4(this);
                                this.z0 = true;
                            }
                        } else {
                            this.z0 = false;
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
                        this.u0 = false;
                        uub uubVar = ((jub) this).G0;
                        uubVar.s1.a(true, false, uubVar.m0);
                        uubVar.s1.b(uubVar.g1.getText());
                    }
                    this.A0 = false;
                    this.v0 = false;
                    this.y0 = 0.0f;
                    this.z0 = false;
                    invalidate();
                }
                PointF pointF4 = pointF;
                pointF3.x = pointF4.x;
                pointF3.y = pointF4.y;
                this.r0 = f;
                this.s0 = d;
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.W != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public final void w(boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s29.w(boolean):void");
    }

    public final void x(int i, boolean z) {
        HashSet hashSet = this.D0;
        if (z) {
            hashSet.add(Integer.valueOf(i));
        } else {
            hashSet.remove(Integer.valueOf(i));
        }
        a1d a1dVar = this.e;
        if (a1dVar != null) {
            a1dVar.t0(hashSet.isEmpty());
        }
        zp2 zp2Var = this.I;
        if (zp2Var != null) {
            zp2Var.setPlaying(hashSet.isEmpty());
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
                this.y.t0(this.D0.isEmpty());
                this.y.r0(true);
                r6a r6aVar = this.x;
                if (r6aVar != null && !r6aVar.G0) {
                    r6aVar.G0 = true;
                    r6aVar.H0.g(true, true);
                    r6aVar.invalidate();
                }
                long S2 = this.y.S();
                if (z && this.y.U() != -9223372036854775807L) {
                    float U = ((float) S2) / ((float) this.y.U());
                    crb crbVar = this.d;
                    if ((U < crbVar.s0 || U > crbVar.t0) && System.currentTimeMillis() - this.N > 500) {
                        this.N = System.currentTimeMillis();
                        this.y.p0(-this.d.r0, false);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i()) {
                S = this.I.getPositionWithOffset();
                c0 = this.I.u0;
            } else {
                S = this.e.S();
                c0 = this.e.c0();
            }
            crb crbVar2 = this.d;
            float f2 = crbVar2.t0;
            float f3 = crbVar2.s0;
            long j = (f2 - f3) * ((float) crbVar2.q0);
            long j2 = crbVar2.r0;
            if (S >= j2 && S <= j + j2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!c0 || !z2) {
                z3 = false;
            }
            long j3 = (S - j2) + (f3 * f);
            r6a r6aVar2 = this.x;
            if (r6aVar2 != null && r6aVar2.G0 != z2) {
                r6aVar2.G0 = z2;
                r6aVar2.invalidate();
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
