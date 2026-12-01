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
public abstract class er8 extends FrameLayout {
    public static final int C0 = 0;
    public final HashSet A0;
    public r43 B0;
    public rkc E;
    public nm2 F;
    public pxb G;
    public final em0 H;
    public final y00 I;
    public long J;
    public long K;
    public final dr8 L;
    public final dr8 M;
    public final dr8 N;
    public efb O;
    public boolean P;
    public final lm Q;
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
    public ddb d;
    public float d0;
    public rkc e;
    public float e0;
    public int f;
    public boolean f0;
    public final lm g0;
    public int h;
    public boolean h0;
    public final Matrix i0;
    public final Matrix j0;
    public final Matrix k0;
    public boolean l0;
    public final PointF m0;
    public rjc n;
    public final PointF n0;
    public float o0;
    public double p0;
    public boolean q0;
    public TextureView r;
    public boolean r0;
    public md8 s;
    public boolean s0;
    public final Matrix t0;
    public final Matrix u0;
    public float v0;
    public efb w;
    public boolean w0;
    public ju9 x;
    public boolean x0;
    public rkc y;
    public long y0;
    public Runnable z0;

    public er8(Activity activity, em0 em0Var, y00 y00Var) {
        super(activity);
        this.b = new Rect();
        this.c = new Rect();
        Paint paint = new Paint(1);
        new dr8(this, (byte) 1);
        this.L = new dr8(this, (byte) 2);
        this.M = new dr8(this, (byte) 3);
        this.N = new dr8(this, (byte) 4);
        this.Q = new lm(this, 0L, 350L, q53.h);
        this.R = new Paint(7);
        this.U = new Paint(1);
        this.a0 = new Matrix();
        this.b0 = new float[2];
        this.f0 = true;
        this.g0 = new lm(this, 0L, 320L, q53.g);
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
        this.H = em0Var;
        this.I = y00Var;
        paint.setStrokeWidth(gl.M(1.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setShadowLayer(gl.M(3.0f), 0.0f, gl.M(1.0f), 1073741824);
    }

    public static Drawable d(Drawable drawable, int i, long j, boolean z) {
        TLRPC.WallPaper wallPaper = null;
        if (j == Long.MIN_VALUE) {
            return null;
        }
        if (j >= 0) {
            TLRPC.UserFull Y1 = fg7.s1(i).Y1(j);
            if (Y1 != null) {
                wallPaper = Y1.wallpaper;
            }
        } else {
            TLRPC.ChatFull N0 = fg7.s1(i).N0(-j);
            if (N0 != null) {
                wallPaper = N0.wallpaper;
            }
        }
        return e(drawable, i, wallPaper, z);
    }

    public static android.graphics.drawable.Drawable e(android.graphics.drawable.Drawable r5, int r6, org.telegram.tgnet.TLRPC.WallPaper r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.er8.e(android.graphics.drawable.Drawable, int, org.telegram.tgnet.TLRPC$WallPaper, boolean):android.graphics.drawable.Drawable");
    }

    public static Drawable f(int i, final m04 m04Var, final boolean z) {
        if (m04Var.l()) {
            etb.I(m04.d(z), m04Var.g(i, z ? 1 : 0), ((l04) m04Var.f.get(z ? 1 : 0)).g, 0, false);
            return new ColorDrawable(-16777216);
        }
        SparseIntArray g = m04Var.g(i, z ? 1 : 0);
        int i2 = etb.Ee;
        int i3 = g.get(i2, etb.w0(null, i2, false));
        int i4 = etb.Fe;
        int i5 = g.get(i4, etb.w0(null, i4, false));
        int i6 = etb.Ge;
        int i7 = g.get(i6, etb.w0(null, i6, false));
        int i8 = etb.He;
        int i9 = g.get(i8, etb.w0(null, i8, false));
        final tk7 tk7Var = new tk7();
        tk7Var.g = false;
        tk7Var.r(m04Var.j(z ? 1 : 0).settings.intensity, tk7Var.u);
        tk7Var.n(true, i3, i5, i7, i9);
        tk7Var.t(0);
        final int f = tk7Var.f();
        m04Var.n(z ? 1 : 0, new ResultCallback() {
            @Override
            public final void onComplete(Object obj) {
                Pair pair = (Pair) obj;
                if (pair != null) {
                    long longValue = ((Long) pair.first).longValue();
                    Bitmap bitmap = ((r0d) pair.second).a;
                    m04 m04Var2 = m04.this;
                    if (longValue == m04Var2.h(z ? 1 : 0) && bitmap != null) {
                        int i10 = m04Var2.j(z ? 1 : 0).settings.intensity;
                        tk7 tk7Var2 = tk7Var;
                        tk7Var2.r(i10, bitmap);
                        tk7Var2.s(f);
                        tk7Var2.q(1.0f);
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
        return tk7Var;
    }

    private void setupCollage(ddb ddbVar) {
        ArrayList<ddb> arrayList;
        pxb pxbVar = this.G;
        if (pxbVar != null) {
            if (ddbVar != null) {
                arrayList = ddbVar.T;
            } else {
                arrayList = null;
            }
            pxbVar.setCollage(arrayList);
        }
    }

    private void setupImage(ddb ddbVar) {
        Utilities.g.c(new n68(this, ddbVar, (byte) 26));
    }

    public abstract void a();

    public final void b() {
        float f;
        float f2;
        rkc rkcVar = this.e;
        float f3 = 0.0f;
        if (rkcVar != null) {
            if (!this.P) {
                ddb ddbVar = this.d;
                if (ddbVar != null) {
                    if (!ddbVar.Y) {
                        f2 = ddbVar.P;
                    }
                } else {
                    f2 = 1.0f;
                }
                rkcVar.A0(f2);
            }
            f2 = 0.0f;
            rkcVar.A0(f2);
        }
        rkc rkcVar2 = this.y;
        if (rkcVar2 != null) {
            if (this.P) {
                f = 0.0f;
            } else {
                ddb ddbVar2 = this.d;
                if (ddbVar2 != null) {
                    f = ddbVar2.u0;
                } else {
                    f = 1.0f;
                }
            }
            rkcVar2.A0(f);
        }
        rkc rkcVar3 = this.E;
        if (rkcVar3 != null) {
            if (!this.P) {
                ddb ddbVar3 = this.d;
                if (ddbVar3 != null) {
                    f3 = ddbVar3.G;
                } else {
                    f3 = 1.0f;
                }
            }
            rkcVar3.A0(f3);
        }
        nm2 nm2Var = this.F;
        if (nm2Var != null) {
            nm2Var.setMuted(this.P);
        }
    }

    public final void c(Matrix matrix) {
        ddb ddbVar = this.d;
        if (ddbVar == null) {
            return;
        }
        float[] fArr = this.b0;
        fArr[0] = ddbVar.k0 / 2.0f;
        fArr[1] = ddbVar.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.c0 = fArr[0];
        this.d0 = fArr[1];
        ddb ddbVar2 = this.d;
        fArr[0] = ddbVar2.k0;
        fArr[1] = ddbVar2.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.e0 = (float) Math.toDegrees(Math.atan2(fArr[1] - this.d0, fArr[0] - this.c0));
        float f = fArr[0];
        float f2 = fArr[1];
        ddb ddbVar3 = this.d;
        fArr[0] = ddbVar3.k0 / 2.0f;
        fArr[1] = ddbVar3.l0;
        matrix.mapPoints(fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        boolean z;
        ddb ddbVar;
        jr6 jr6Var;
        if (this.T != null) {
            float f = 0.0f;
            if (this.h0) {
                Path path = new Path();
                RectF rectF = gl.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                path.addRoundRect(rectF, gl.M(12.0f), gl.M(12.0f), Path.Direction.CW);
                canvas.save();
                canvas.clipPath(path);
            }
            Drawable drawable = this.T;
            if (!(drawable instanceof tk7) || ((tk7) drawable).u != null) {
                f = this.Q.e(false, 1.0f);
            }
            Drawable drawable2 = this.S;
            if (drawable2 != null && f < 1.0f) {
                drawable2.setAlpha((int) ((1.0f - f) * 255.0f));
                ddb.j(canvas, this.S, getWidth(), getHeight());
            }
            this.T.setAlpha((int) (f * 255.0f));
            ddb.j(canvas, this.T, getWidth(), getHeight());
            if (this.h0) {
                canvas.restore();
            }
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.U);
        }
        r43 r43Var = this.B0;
        if (r43Var != null) {
            r43Var.d.b(canvas2, true);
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
                    canvas2.translate(ddbVar.k0 / 2.0f, ddbVar.l0 / 2.0f);
                    canvas2.rotate(-this.d.Q);
                    ddb ddbVar2 = this.d;
                    int i = ddbVar2.k0;
                    int i2 = ddbVar2.l0;
                    int i3 = ddbVar2.Q;
                    jr6 jr6Var2 = ddbVar2.m0;
                    if (((i3 + jr6Var2.k) / 90) % 2 == 1) {
                        i2 = i;
                        i = i2;
                    }
                    float f2 = jr6Var2.e;
                    float f3 = jr6Var2.f;
                    float f4 = i;
                    float f5 = i2;
                    canvas2.clipRect(((-i) * f2) / 2.0f, ((-i2) * f3) / 2.0f, (f2 * f4) / 2.0f, (f3 * f5) / 2.0f);
                    float f6 = this.d.m0.c;
                    canvas2.scale(f6, f6);
                    jr6 jr6Var3 = this.d.m0;
                    canvas2.translate(jr6Var3.a * f4, jr6Var3.b * f5);
                    canvas2.rotate(this.d.m0.d + jr6Var.k);
                    if (this.d.m0.l) {
                        canvas2.scale(-1.0f, 1.0f);
                    }
                    canvas2.rotate(this.d.Q);
                    ddb ddbVar3 = this.d;
                    canvas2.translate((-ddbVar3.k0) / 2.0f, (-ddbVar3.l0) / 2.0f);
                }
                Paint paint = this.R;
                paint.setAlpha((int) ((1.0f - d) * 255.0f));
                int width = this.a.getWidth();
                int height = this.a.getHeight();
                Rect rect = this.b;
                rect.set(0, 0, width, height);
                ddb ddbVar4 = this.d;
                int i4 = ddbVar4.k0;
                int i5 = ddbVar4.l0;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.er8.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ddb ddbVar;
        ddb ddbVar2;
        rjc rjcVar = this.n;
        if (view == rjcVar && (ddbVar2 = this.d) != null && ddbVar2.u) {
            return false;
        }
        if ((view == rjcVar || view == this.r) && (ddbVar = this.d) != null && ddbVar.m0 != null) {
            canvas.save();
            canvas.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
            canvas.concat(this.d.n0);
            ddb ddbVar3 = this.d;
            if (ddbVar3.m0 != null) {
                canvas.translate(ddbVar3.k0 / 2.0f, ddbVar3.l0 / 2.0f);
                canvas.rotate(-this.d.Q);
                ddb ddbVar4 = this.d;
                int i = ddbVar4.k0;
                int i2 = ddbVar4.l0;
                int i3 = ddbVar4.Q;
                jr6 jr6Var = ddbVar4.m0;
                if (((i3 + jr6Var.k) / 90) % 2 == 1) {
                    i2 = i;
                    i = i2;
                }
                float f = jr6Var.e;
                float f2 = jr6Var.f;
                canvas.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (i * f) / 2.0f, (i2 * f2) / 2.0f);
                canvas.rotate(this.d.Q);
                ddb ddbVar5 = this.d;
                canvas.translate((-ddbVar5.k0) / 2.0f, (-ddbVar5.l0) / 2.0f);
            }
            canvas.concat(this.i0);
            canvas.scale(1.0f / (getWidth() / this.d.i0), 1.0f / (getHeight() / this.d.j0));
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void g(vhc vhcVar, View... viewArr) {
        rjc rjcVar;
        int M = (int) (gl.M(26.0f) * gl.p);
        int M2 = (int) (gl.M(30.33f) * gl.p);
        int M3 = (int) (gl.M(4.0f) * gl.p);
        ?? r5 = new Bitmap[viewArr.length];
        for (int i = 0; i < viewArr.length; i++) {
            View view = viewArr[i];
            if (view != null && view.getWidth() >= 0 && viewArr[i].getHeight() > 0) {
                View view2 = viewArr[i];
                if (view2 == this && (rjcVar = this.n) != null) {
                    r5[i] = rjcVar.getBitmap();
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
        Utilities.e.c(new lu2(M, M2, M3, r5, vhcVar, (byte) 1));
    }

    public int getContentHeight() {
        ddb ddbVar = this.d;
        if (ddbVar == null) {
            return 1;
        }
        return ddbVar.l0;
    }

    public int getContentWidth() {
        ddb ddbVar = this.d;
        if (ddbVar == null) {
            return 1;
        }
        return ddbVar.k0;
    }

    public long getCurrentPosition() {
        rkc rkcVar = this.e;
        if (rkcVar != null) {
            return rkcVar.S();
        }
        rkc rkcVar2 = this.y;
        if (rkcVar2 != null) {
            return rkcVar2.S();
        }
        rkc rkcVar3 = this.E;
        if (rkcVar3 != null) {
            return rkcVar3.S();
        }
        return 0L;
    }

    public long getDuration() {
        ddb ddbVar = this.d;
        if (ddbVar != null) {
            double d = ddbVar.i;
            if (d >= 0.0d) {
                return (long) (d * 1000.0d);
            }
        }
        rkc rkcVar = this.e;
        if (rkcVar != null && rkcVar.U() != -9223372036854775807L) {
            return this.e.U();
        }
        return 1L;
    }

    public int getOrientation() {
        ddb ddbVar = this.d;
        if (ddbVar == null) {
            return 0;
        }
        return ddbVar.Q;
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

    public rjc getTextureView() {
        return this.n;
    }

    public abstract void h();

    public final boolean i() {
        ddb ddbVar;
        if (this.F != null && (ddbVar = this.d) != null && ddbVar.v()) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        return !this.A0.contains(-9982);
    }

    public final void k(defpackage.ddb r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.er8.k(ddb):void");
    }

    public final void l(ddb ddbVar) {
        this.d = ddbVar;
        if (ddbVar == null) {
            setupImage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (ddbVar.K) {
            setupImage(ddbVar);
            if (ddbVar.A0 == 0 && ddbVar.B0 == 0) {
                ddbVar.y(new dr8(this, (byte) 5));
            } else {
                r();
            }
        } else {
            setupImage(ddbVar);
            r();
        }
        a();
        u(ddbVar);
        q(ddbVar, false);
        s(ddbVar, null, false);
    }

    public final void m(long j) {
        rkc rkcVar = this.e;
        if (rkcVar != null) {
            rkcVar.p0(j, false);
        } else if (i()) {
            this.F.m(j, false);
        } else {
            rkc rkcVar2 = this.y;
            if (rkcVar2 != null) {
                rkcVar2.p0(j, false);
            } else {
                rkc rkcVar3 = this.E;
                if (rkcVar3 != null) {
                    rkcVar3.p0(j, false);
                }
            }
        }
        w(true);
        y(true);
    }

    public final void n(ddb ddbVar, pdb pdbVar, long j) {
        this.d = ddbVar;
        if (ddbVar == null) {
            t(null, pdbVar, j);
            setupImage(null);
            setupCollage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (ddbVar.v()) {
            setupImage(null);
            t(null, pdbVar, j);
            setupCollage(ddbVar);
        } else if (ddbVar.K) {
            setupImage(ddbVar);
            setupCollage(null);
            t(ddbVar, pdbVar, j);
            if (ddbVar.A0 == 0 && ddbVar.B0 == 0) {
                ddbVar.y(new dr8(this, (byte) 0));
            } else {
                r();
            }
        } else {
            setupCollage(null);
            t(null, pdbVar, 0L);
            setupImage(ddbVar);
            r();
        }
        a();
        u(ddbVar);
        q(ddbVar, false);
        s(ddbVar, null, false);
    }

    public final void o(TextureView textureView, md8 md8Var) {
        TextureView textureView2 = this.r;
        if (textureView2 != null) {
            removeView(textureView2);
            this.r = null;
        }
        this.s = md8Var;
        this.r = textureView;
        if (md8Var != null) {
            int i = this.V;
            int i2 = this.W;
            qh4 qh4Var = md8Var.m0;
            if (qh4Var != null) {
                qh4Var.f(i, i2);
            } else {
                md8Var.K0 = i;
                md8Var.L0 = i2;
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

    public final void p(z77 z77Var) {
        long j;
        int maxCount;
        ddb ddbVar = this.d;
        if (ddbVar != null) {
            ddbVar.j = true;
            float f = 1.0f;
            if (z77Var != null) {
                int i = z77Var.K1;
                if (z77Var.k != null) {
                    TLRPC.Document F0 = z77Var.F0();
                    if (F0 != null && F0.id != 0) {
                        this.d.z = new TLRPC.TL_inputDocument();
                        TLRPC.InputDocument inputDocument = this.d.z;
                        inputDocument.id = F0.id;
                        inputDocument.file_reference = F0.file_reference;
                        inputDocument.access_hash = F0.access_hash;
                    }
                    int i2 = 0;
                    if (!TextUtils.isEmpty(z77Var.k.attachPath)) {
                        this.d.y = z77Var.k.attachPath;
                    } else {
                        ud4.H(i);
                        File L = ud4.L(F0, null, false, true);
                        if (L == null || !L.exists()) {
                            ud4.H(i);
                            L = ud4.L(F0, null, true, true);
                            if (L != null && L.exists()) {
                                this.d.y = L.getAbsolutePath();
                            } else {
                                ddb ddbVar2 = this.d;
                                ddbVar2.y = null;
                                ddbVar2.z = null;
                                ddbVar2.A = null;
                                ddbVar2.B = null;
                                ddbVar2.D = 0L;
                                ddbVar2.C = 0L;
                                ddbVar2.E = 0.0f;
                                ddbVar2.F = 1.0f;
                                return;
                            }
                        }
                        this.d.y = L.getAbsolutePath();
                    }
                    ddb ddbVar3 = this.d;
                    ddbVar3.A = null;
                    ddbVar3.B = null;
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
                    ddb ddbVar4 = this.d;
                    ddbVar4.D = 0L;
                    if (ddbVar4.K) {
                        ddbVar4.D = ddbVar4.Z * ((float) getDuration());
                    }
                    this.d.E = 0.0f;
                    if (i()) {
                        ArrayList arrayList2 = this.F.h;
                        int size2 = arrayList2.size();
                        while (i2 < size2) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            ddb ddbVar5 = ((mm2) obj).n;
                            if (ddbVar5 != null && ddbVar5.K) {
                                j = this.F.getDuration();
                                break;
                            }
                        }
                    }
                    ddb ddbVar6 = this.d;
                    if (ddbVar6.K) {
                        j = getDuration();
                    } else {
                        j = ddbVar6.C;
                    }
                    pxb pxbVar = this.G;
                    if (pxbVar == null) {
                        maxCount = 1;
                    } else {
                        maxCount = pxbVar.getMaxCount();
                    }
                    ddb ddbVar7 = this.d;
                    if (ddbVar7.C != 0) {
                        f = Math.min(1.0f, ((float) Math.min(j, maxCount * 59000)) / ((float) this.d.C));
                    }
                    ddbVar7.F = f;
                }
            }
            ddbVar.y = null;
            ddbVar.z = null;
            ddbVar.A = null;
            ddbVar.B = null;
            ddbVar.D = 0L;
            ddbVar.C = 0L;
            ddbVar.E = 0.0f;
            ddbVar.F = 1.0f;
        }
        q(this.d, true);
    }

    public final void q(ddb ddbVar, boolean z) {
        boolean z2;
        String str;
        float f;
        float f2;
        float f3;
        rkc rkcVar = this.E;
        if (rkcVar != null) {
            rkcVar.f0();
            this.E.l0();
            this.E = null;
        }
        if (ddbVar != null) {
            pxb pxbVar = this.G;
            boolean z3 = false;
            if (pxbVar != null) {
                String str2 = ddbVar.y;
                String str3 = ddbVar.A;
                String str4 = ddbVar.B;
                long j = ddbVar.C;
                long j2 = ddbVar.D;
                float f4 = ddbVar.E;
                float f5 = ddbVar.F;
                float f6 = ddbVar.G;
                if (!TextUtils.equals(pxbVar.P, str2)) {
                    ixb ixbVar = pxbVar.b0;
                    if (ixbVar != null) {
                        ixbVar.a();
                        pxbVar.b0 = null;
                        pxbVar.V = false;
                    }
                    pxbVar.P = str2;
                    pxbVar.p();
                }
                pxbVar.P = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                pxbVar.O = !isEmpty;
                if (isEmpty) {
                    pxbVar.Q = false;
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
                if (pxbVar.O) {
                    pxbVar.S = j;
                    pxbVar.R = j2 - (((float) j) * f4);
                    pxbVar.T = f4;
                    pxbVar.U = f5;
                    pxbVar.W = f6;
                    float f7 = 0.0f;
                    if (str != null) {
                        StaticLayout staticLayout = new StaticLayout(str, pxbVar.M0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        pxbVar.N0 = staticLayout;
                        if (staticLayout.getLineCount() > 0) {
                            f2 = pxbVar.N0.getLineWidth(0);
                        } else {
                            f2 = 0.0f;
                        }
                        pxbVar.O0 = f2;
                        if (pxbVar.N0.getLineCount() > 0) {
                            f3 = pxbVar.N0.getLineLeft(0);
                        } else {
                            f3 = 0.0f;
                        }
                        pxbVar.P0 = f3;
                    } else {
                        pxbVar.O0 = 0.0f;
                        pxbVar.N0 = null;
                    }
                    if (str4 != null) {
                        StaticLayout staticLayout2 = new StaticLayout(str4, pxbVar.Q0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        pxbVar.R0 = staticLayout2;
                        if (staticLayout2.getLineCount() > 0) {
                            f = pxbVar.R0.getLineWidth(0);
                        } else {
                            f = 0.0f;
                        }
                        pxbVar.S0 = f;
                        if (pxbVar.R0.getLineCount() > 0) {
                            f7 = pxbVar.R0.getLineLeft(0);
                        }
                        pxbVar.T0 = f7;
                    } else {
                        pxbVar.S0 = 0.0f;
                        pxbVar.R0 = null;
                    }
                }
                if (!z) {
                    z2 = true;
                    pxbVar.f0.f(pxbVar.O, true);
                } else {
                    z2 = true;
                }
                pxbVar.invalidate();
            } else {
                z2 = true;
            }
            if (ddbVar.y != null) {
                rkc rkcVar2 = new rkc();
                this.E = rkcVar2;
                rkcVar2.E = z2;
                rkcVar2.K = new eo3(this, (byte) 26);
                rkcVar2.i0(Uri.fromFile(new File(ddbVar.y)), "other");
                b();
                if (this.e != null && getDuration() > 0) {
                    long duration = ddbVar.Z * ((float) getDuration());
                    this.e.p0(duration, false);
                    this.G.setProgress(duration);
                }
                z2 = true;
                w(true);
            }
            vgb vgbVar = ((kgb) this).D0;
            zfb zfbVar = vgbVar.w1;
            if (zfbVar != null) {
                ddb ddbVar2 = vgbVar.L1;
                if (ddbVar2 != null && ddbVar2.y != null) {
                    z3 = z2;
                }
                zfbVar.setHasAudio(z3);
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
            i = gl.q.y;
        }
        ddb ddbVar = this.d;
        int i2 = ddbVar.A0;
        Paint paint = this.U;
        if (i2 != 0 && ddbVar.B0 != 0) {
            float f = i;
            ddb ddbVar2 = this.d;
            int i3 = ddbVar2.A0;
            this.V = i3;
            int i4 = ddbVar2.B0;
            this.W = i4;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{i3, i4}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            rjc rjcVar = this.n;
            if (rjcVar != null) {
                int i5 = this.V;
                int i6 = this.W;
                qh4 qh4Var = rjcVar.b;
                if (qh4Var == null) {
                    rjcVar.n = i5;
                    rjcVar.r = i6;
                } else {
                    qh4Var.f(i5, i6);
                }
            }
            md8 md8Var = this.s;
            if (md8Var != null) {
                int i7 = this.V;
                int i8 = this.W;
                qh4 qh4Var2 = md8Var.m0;
                if (qh4Var2 != null) {
                    qh4Var2.f(i7, i8);
                } else {
                    md8Var.K0 = i7;
                    md8Var.L0 = i8;
                }
            }
        } else {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                new uq0(this, i, (byte) 3).a(ape.b(bitmap, true));
            } else {
                paint.setShader(null);
            }
        }
        invalidate();
    }

    public final void s(ddb ddbVar, ju9 ju9Var, boolean z) {
        rkc rkcVar;
        if (ddbVar != null && ddbVar.o0 != null) {
            rkc rkcVar2 = this.y;
            if (rkcVar2 != null) {
                rkcVar2.l0();
                this.y = null;
            }
            rkc rkcVar3 = new rkc();
            this.y = rkcVar3;
            rkcVar3.E = true;
            rkcVar3.K = new xm8(this, (byte) 1);
            this.y.i0(Uri.fromFile(ddbVar.o0), "other");
            b();
            this.x = ju9Var;
            if (ju9Var != null && (rkcVar = this.y) != null) {
                rkcVar.z0(ju9Var.w0);
            }
            this.G.n(ddbVar.o0.getAbsolutePath(), ddbVar.q0, ddbVar.r0, ddbVar.s0, ddbVar.t0, ddbVar.u0, z);
            y(true);
            return;
        }
        rkc rkcVar4 = this.y;
        if (rkcVar4 != null) {
            rkcVar4.f0();
            this.y.l0();
            this.y = null;
        }
        pxb pxbVar = this.G;
        if (pxbVar != null) {
            pxbVar.setRoundNull(z);
        }
        this.x = null;
        gl.r(this.L);
    }

    public void set(ddb ddbVar) {
        n(ddbVar, null, 0L);
    }

    public void setAllowCropping(boolean z) {
        this.l0 = z;
    }

    public void setCollageView(nm2 nm2Var) {
        this.F = nm2Var;
    }

    public void setCropEditorDrawing(r43 r43Var) {
        if (this.B0 != r43Var) {
            this.B0 = r43Var;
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

    public void setVideoTimelineView(pxb pxbVar) {
        this.G = pxbVar;
        if (pxbVar != null) {
            pxbVar.setDelegate(new sq3(this));
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            set(null);
        }
    }

    public final void t(ddb ddbVar, pdb pdbVar, long j) {
        em0 em0Var;
        boolean z;
        ArrayList arrayList;
        jm0 jm0Var;
        float f = 0.0f;
        if (ddbVar != null && !ddbVar.v()) {
            rkc rkcVar = this.e;
            if (rkcVar != null) {
                rkcVar.l0();
                this.e = null;
            }
            rkc rkcVar2 = new rkc();
            this.e = rkcVar2;
            rkcVar2.E = true;
            rkcVar2.K = new un3((ViewGroup) this, (Object) ddbVar, (Object) new Runnable[]{pdbVar}, (byte) 25);
            rjc rjcVar = this.n;
            if (rjcVar != null) {
                rjcVar.clearAnimation();
                rjc rjcVar2 = this.n;
                qh4 qh4Var = rjcVar2.b;
                if (qh4Var != null) {
                    qh4Var.postRunnable(new oh4(qh4Var, (byte) 0));
                }
                rjcVar2.a = null;
                removeView(this.n);
                this.n = null;
            }
            this.n = new rjc(this.e, getContext());
            this.H.e();
            rjc rjcVar3 = this.n;
            if (ddbVar.u) {
                em0Var = null;
            } else {
                em0Var = this.H;
            }
            rjcVar3.s = em0Var;
            qh4 qh4Var2 = rjcVar3.b;
            if (qh4Var2 != null && (jm0Var = qh4Var2.J) != null) {
                em0 em0Var2 = jm0Var.t;
                if (em0Var2 != null && em0Var2.m != null) {
                    em0Var2.m = null;
                }
                jm0Var.t = em0Var;
                if (em0Var != null && em0Var.m != jm0Var) {
                    em0Var.m = jm0Var;
                    em0Var.d();
                }
            }
            this.n.setOpaque(false);
            a();
            y00 y00Var = this.I;
            if (y00Var != null && y00Var.g) {
                y00Var.a(this.n);
            } else {
                rjc rjcVar4 = this.n;
                if (pdbVar != null) {
                    f = 1.0f;
                }
                rjcVar4.setAlpha(f);
                addView(this.n, vxe.e(-2, -2, 51));
            }
            vl7 vl7Var = new vl7(this, (byte) 18);
            cdb cdbVar = ddbVar.d1;
            if (cdbVar != null) {
                vl7Var.a(cdbVar);
            } else if (ddbVar.K && Build.VERSION.SDK_INT >= 24) {
                Utilities.e.c(new zcb(ddbVar, vl7Var, (byte) 1));
            } else {
                ?? obj = new Object();
                ddbVar.d1 = obj;
                vl7Var.a(obj);
            }
            File file = ddbVar.Z0;
            if (file == null) {
                file = ddbVar.L;
            }
            this.e.i0(Uri.fromFile(file), "other");
            this.e.t0(this.A0.isEmpty());
            this.e.r0(true);
            if (ddbVar.h) {
                j = (ddbVar.Z * ((float) ddbVar.h0)) + ((float) j);
            }
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i > 0) {
                this.e.p0(j, false);
            }
            b();
            w(true);
            if (ddbVar.u && (arrayList = ddbVar.v) != null && arrayList.size() == 1 && ((z77) ddbVar.v.get(0)).D == 5) {
                z = true;
            } else {
                z = false;
            }
            pxb pxbVar = this.G;
            File file2 = ddbVar.Z0;
            if (file2 == null) {
                file2 = ddbVar.L;
            }
            pxbVar.o(z, file2.getAbsolutePath(), getDuration(), ddbVar.P);
            this.G.setVideoLeft(ddbVar.Z);
            this.G.setVideoRight(ddbVar.a0);
            pxb pxbVar2 = this.G;
            if (pxbVar2 != null && i > 0) {
                pxbVar2.setProgress(j);
                return;
            }
            return;
        }
        rkc rkcVar3 = this.e;
        if (rkcVar3 != null) {
            rkcVar3.f0();
            this.e.l0();
            this.e = null;
        }
        y00 y00Var2 = this.I;
        if (y00Var2 != null && y00Var2.g) {
            y00Var2.a(null);
        } else {
            rjc rjcVar5 = this.n;
            if (rjcVar5 != null) {
                rjcVar5.clearAnimation();
                this.n.animate().alpha(0.0f).withEndAction(new dr8(this, (byte) 6)).start();
            }
        }
        pxb pxbVar3 = this.G;
        if (pxbVar3 != null) {
            pxbVar3.o(false, null, 1L, 0.0f);
        }
        gl.r(this.L);
        if (pdbVar != null) {
            gl.d3(pdbVar);
        }
    }

    public final void u(ddb ddbVar) {
        Drawable drawable = this.T;
        this.S = drawable;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        if (ddbVar == null) {
            this.T = null;
            return;
        }
        long j = ddbVar.z0;
        if (j != Long.MIN_VALUE) {
            Drawable d = d(this.T, ddbVar.a, j, ddbVar.y0);
            ddbVar.x0 = d;
            this.T = d;
            if (this.S != d) {
                this.S = null;
            }
            if (d != null) {
                d.setCallback(this);
            }
            em0 em0Var = this.H;
            if (em0Var != null) {
                Drawable drawable2 = this.T;
                if (drawable2 != null) {
                    if (drawable2 instanceof BitmapDrawable) {
                        em0Var.f(((BitmapDrawable) drawable2).getBitmap(), false);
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
                        em0Var.f(createBitmap, true);
                    }
                } else {
                    em0Var.f(null, false);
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
        ddb ddbVar;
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
                f = aze.a(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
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
                float width = ddbVar.i0 / getWidth();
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
                                gl.X3(this);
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
                                gl.X3(this);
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
                        vgb vgbVar = ((kgb) this).D0;
                        vgbVar.p1.a(true, false, vgbVar.j0);
                        vgbVar.p1.b(vgbVar.d1.getText());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.er8.w(boolean):void");
    }

    public final void x(int i, boolean z) {
        HashSet hashSet = this.A0;
        if (z) {
            hashSet.add(Integer.valueOf(i));
        } else {
            hashSet.remove(Integer.valueOf(i));
        }
        rkc rkcVar = this.e;
        if (rkcVar != null) {
            rkcVar.t0(hashSet.isEmpty());
        }
        nm2 nm2Var = this.F;
        if (nm2Var != null) {
            nm2Var.setPlaying(hashSet.isEmpty());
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
                ju9 ju9Var = this.x;
                if (ju9Var != null && !ju9Var.D0) {
                    ju9Var.D0 = true;
                    ju9Var.E0.f(true, true);
                    ju9Var.invalidate();
                }
                long S2 = this.y.S();
                if (z && this.y.U() != -9223372036854775807L) {
                    float U = ((float) S2) / ((float) this.y.U());
                    ddb ddbVar = this.d;
                    if ((U < ddbVar.s0 || U > ddbVar.t0) && System.currentTimeMillis() - this.K > 500) {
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
            ddb ddbVar2 = this.d;
            float f2 = ddbVar2.t0;
            float f3 = ddbVar2.s0;
            long j = (f2 - f3) * ((float) ddbVar2.q0);
            long j2 = ddbVar2.r0;
            if (S >= j2 && S <= j + j2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!c0 || !z2) {
                z3 = false;
            }
            long j3 = (S - j2) + (f3 * f);
            ju9 ju9Var2 = this.x;
            if (ju9Var2 != null && ju9Var2.D0 != z2) {
                ju9Var2.D0 = z2;
                ju9Var2.invalidate();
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
