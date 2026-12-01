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
public abstract class ar8 extends FrameLayout {
    public static final int C0 = 0;
    public final HashSet A0;
    public r43 B0;
    public lkc E;
    public nm2 F;
    public kxb G;
    public final em0 H;
    public final y00 I;
    public long J;
    public long K;
    public final zq8 L;
    public final zq8 M;
    public final zq8 N;
    public afb O;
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
    public zcb d;
    public float d0;
    public lkc e;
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
    public ljc n;
    public final PointF n0;
    public float o0;
    public double p0;
    public boolean q0;
    public TextureView r;
    public boolean r0;
    public id8 s;
    public boolean s0;
    public final Matrix t0;
    public final Matrix u0;
    public float v0;
    public afb w;
    public boolean w0;
    public fu9 x;
    public boolean x0;
    public lkc y;
    public long y0;
    public Runnable z0;

    public ar8(Activity activity, em0 em0Var, y00 y00Var) {
        super(activity);
        this.b = new Rect();
        this.c = new Rect();
        Paint paint = new Paint(1);
        new zq8(this, (byte) 1);
        this.L = new zq8(this, (byte) 2);
        this.M = new zq8(this, (byte) 3);
        this.N = new zq8(this, (byte) 4);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ar8.e(android.graphics.drawable.Drawable, int, org.telegram.tgnet.TLRPC$WallPaper, boolean):android.graphics.drawable.Drawable");
    }

    public static Drawable f(int i, final m04 m04Var, final boolean z) {
        if (m04Var.l()) {
            zsb.I(m04.d(z), m04Var.g(i, z ? 1 : 0), ((l04) m04Var.f.get(z ? 1 : 0)).g, 0, false);
            return new ColorDrawable(-16777216);
        }
        SparseIntArray g = m04Var.g(i, z ? 1 : 0);
        int i2 = zsb.Ee;
        int i3 = g.get(i2, zsb.w0(null, i2, false));
        int i4 = zsb.Fe;
        int i5 = g.get(i4, zsb.w0(null, i4, false));
        int i6 = zsb.Ge;
        int i7 = g.get(i6, zsb.w0(null, i6, false));
        int i8 = zsb.He;
        int i9 = g.get(i8, zsb.w0(null, i8, false));
        final sk7 sk7Var = new sk7();
        sk7Var.g = false;
        sk7Var.r(m04Var.j(z ? 1 : 0).settings.intensity, sk7Var.u);
        sk7Var.n(true, i3, i5, i7, i9);
        sk7Var.t(0);
        final int f = sk7Var.f();
        m04Var.n(z ? 1 : 0, new ResultCallback() {
            @Override
            public final void onComplete(Object obj) {
                Pair pair = (Pair) obj;
                if (pair != null) {
                    long longValue = ((Long) pair.first).longValue();
                    Bitmap bitmap = ((n0d) pair.second).a;
                    m04 m04Var2 = m04.this;
                    if (longValue == m04Var2.h(z ? 1 : 0) && bitmap != null) {
                        int i10 = m04Var2.j(z ? 1 : 0).settings.intensity;
                        sk7 sk7Var2 = sk7Var;
                        sk7Var2.r(i10, bitmap);
                        sk7Var2.s(f);
                        sk7Var2.q(1.0f);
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
        return sk7Var;
    }

    private void setupCollage(zcb zcbVar) {
        ArrayList<zcb> arrayList;
        kxb kxbVar = this.G;
        if (kxbVar != null) {
            if (zcbVar != null) {
                arrayList = zcbVar.T;
            } else {
                arrayList = null;
            }
            kxbVar.setCollage(arrayList);
        }
    }

    private void setupImage(zcb zcbVar) {
        Utilities.g.c(new j68(this, zcbVar, (byte) 25));
    }

    public abstract void a();

    public final void b() {
        float f;
        float f2;
        lkc lkcVar = this.e;
        float f3 = 0.0f;
        if (lkcVar != null) {
            if (!this.P) {
                zcb zcbVar = this.d;
                if (zcbVar != null) {
                    if (!zcbVar.Y) {
                        f2 = zcbVar.P;
                    }
                } else {
                    f2 = 1.0f;
                }
                lkcVar.A0(f2);
            }
            f2 = 0.0f;
            lkcVar.A0(f2);
        }
        lkc lkcVar2 = this.y;
        if (lkcVar2 != null) {
            if (this.P) {
                f = 0.0f;
            } else {
                zcb zcbVar2 = this.d;
                if (zcbVar2 != null) {
                    f = zcbVar2.u0;
                } else {
                    f = 1.0f;
                }
            }
            lkcVar2.A0(f);
        }
        lkc lkcVar3 = this.E;
        if (lkcVar3 != null) {
            if (!this.P) {
                zcb zcbVar3 = this.d;
                if (zcbVar3 != null) {
                    f3 = zcbVar3.G;
                } else {
                    f3 = 1.0f;
                }
            }
            lkcVar3.A0(f3);
        }
        nm2 nm2Var = this.F;
        if (nm2Var != null) {
            nm2Var.setMuted(this.P);
        }
    }

    public final void c(Matrix matrix) {
        zcb zcbVar = this.d;
        if (zcbVar == null) {
            return;
        }
        float[] fArr = this.b0;
        fArr[0] = zcbVar.k0 / 2.0f;
        fArr[1] = zcbVar.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.c0 = fArr[0];
        this.d0 = fArr[1];
        zcb zcbVar2 = this.d;
        fArr[0] = zcbVar2.k0;
        fArr[1] = zcbVar2.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.e0 = (float) Math.toDegrees(Math.atan2(fArr[1] - this.d0, fArr[0] - this.c0));
        float f = fArr[0];
        float f2 = fArr[1];
        zcb zcbVar3 = this.d;
        fArr[0] = zcbVar3.k0 / 2.0f;
        fArr[1] = zcbVar3.l0;
        matrix.mapPoints(fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        boolean z;
        zcb zcbVar;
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
            if (!(drawable instanceof sk7) || ((sk7) drawable).u != null) {
                f = this.Q.e(false, 1.0f);
            }
            Drawable drawable2 = this.S;
            if (drawable2 != null && f < 1.0f) {
                drawable2.setAlpha((int) ((1.0f - f) * 255.0f));
                zcb.j(canvas, this.S, getWidth(), getHeight());
            }
            this.T.setAlpha((int) (f * 255.0f));
            zcb.j(canvas, this.T, getWidth(), getHeight());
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
                    canvas2.translate(zcbVar.k0 / 2.0f, zcbVar.l0 / 2.0f);
                    canvas2.rotate(-this.d.Q);
                    zcb zcbVar2 = this.d;
                    int i = zcbVar2.k0;
                    int i2 = zcbVar2.l0;
                    int i3 = zcbVar2.Q;
                    jr6 jr6Var2 = zcbVar2.m0;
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
                    zcb zcbVar3 = this.d;
                    canvas2.translate((-zcbVar3.k0) / 2.0f, (-zcbVar3.l0) / 2.0f);
                }
                Paint paint = this.R;
                paint.setAlpha((int) ((1.0f - d) * 255.0f));
                int width = this.a.getWidth();
                int height = this.a.getHeight();
                Rect rect = this.b;
                rect.set(0, 0, width, height);
                zcb zcbVar4 = this.d;
                int i4 = zcbVar4.k0;
                int i5 = zcbVar4.l0;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ar8.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        zcb zcbVar;
        zcb zcbVar2;
        ljc ljcVar = this.n;
        if (view == ljcVar && (zcbVar2 = this.d) != null && zcbVar2.u) {
            return false;
        }
        if ((view == ljcVar || view == this.r) && (zcbVar = this.d) != null && zcbVar.m0 != null) {
            canvas.save();
            canvas.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
            canvas.concat(this.d.n0);
            zcb zcbVar3 = this.d;
            if (zcbVar3.m0 != null) {
                canvas.translate(zcbVar3.k0 / 2.0f, zcbVar3.l0 / 2.0f);
                canvas.rotate(-this.d.Q);
                zcb zcbVar4 = this.d;
                int i = zcbVar4.k0;
                int i2 = zcbVar4.l0;
                int i3 = zcbVar4.Q;
                jr6 jr6Var = zcbVar4.m0;
                if (((i3 + jr6Var.k) / 90) % 2 == 1) {
                    i2 = i;
                    i = i2;
                }
                float f = jr6Var.e;
                float f2 = jr6Var.f;
                canvas.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (i * f) / 2.0f, (i2 * f2) / 2.0f);
                canvas.rotate(this.d.Q);
                zcb zcbVar5 = this.d;
                canvas.translate((-zcbVar5.k0) / 2.0f, (-zcbVar5.l0) / 2.0f);
            }
            canvas.concat(this.i0);
            canvas.scale(1.0f / (getWidth() / this.d.i0), 1.0f / (getHeight() / this.d.j0));
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void g(phc phcVar, View... viewArr) {
        ljc ljcVar;
        int M = (int) (gl.M(26.0f) * gl.p);
        int M2 = (int) (gl.M(30.33f) * gl.p);
        int M3 = (int) (gl.M(4.0f) * gl.p);
        ?? r5 = new Bitmap[viewArr.length];
        for (int i = 0; i < viewArr.length; i++) {
            View view = viewArr[i];
            if (view != null && view.getWidth() >= 0 && viewArr[i].getHeight() > 0) {
                View view2 = viewArr[i];
                if (view2 == this && (ljcVar = this.n) != null) {
                    r5[i] = ljcVar.getBitmap();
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
        Utilities.e.c(new lu2(M, M2, M3, r5, phcVar, (byte) 1));
    }

    public int getContentHeight() {
        zcb zcbVar = this.d;
        if (zcbVar == null) {
            return 1;
        }
        return zcbVar.l0;
    }

    public int getContentWidth() {
        zcb zcbVar = this.d;
        if (zcbVar == null) {
            return 1;
        }
        return zcbVar.k0;
    }

    public long getCurrentPosition() {
        lkc lkcVar = this.e;
        if (lkcVar != null) {
            return lkcVar.S();
        }
        lkc lkcVar2 = this.y;
        if (lkcVar2 != null) {
            return lkcVar2.S();
        }
        lkc lkcVar3 = this.E;
        if (lkcVar3 != null) {
            return lkcVar3.S();
        }
        return 0L;
    }

    public long getDuration() {
        zcb zcbVar = this.d;
        if (zcbVar != null) {
            double d = zcbVar.i;
            if (d >= 0.0d) {
                return (long) (d * 1000.0d);
            }
        }
        lkc lkcVar = this.e;
        if (lkcVar != null && lkcVar.U() != -9223372036854775807L) {
            return this.e.U();
        }
        return 1L;
    }

    public int getOrientation() {
        zcb zcbVar = this.d;
        if (zcbVar == null) {
            return 0;
        }
        return zcbVar.Q;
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

    public ljc getTextureView() {
        return this.n;
    }

    public abstract void h();

    public final boolean i() {
        zcb zcbVar;
        if (this.F != null && (zcbVar = this.d) != null && zcbVar.v()) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        return !this.A0.contains(-9982);
    }

    public final void k(defpackage.zcb r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ar8.k(zcb):void");
    }

    public final void l(zcb zcbVar) {
        this.d = zcbVar;
        if (zcbVar == null) {
            setupImage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (zcbVar.K) {
            setupImage(zcbVar);
            if (zcbVar.A0 == 0 && zcbVar.B0 == 0) {
                zcbVar.y(new xi8((ggb) this, (byte) 8));
            } else {
                r();
            }
        } else {
            setupImage(zcbVar);
            r();
        }
        a();
        u(zcbVar);
        q(zcbVar, false);
        s(zcbVar, null, false);
    }

    public final void m(long j) {
        lkc lkcVar = this.e;
        if (lkcVar != null) {
            lkcVar.p0(j, false);
        } else if (i()) {
            this.F.m(j, false);
        } else {
            lkc lkcVar2 = this.y;
            if (lkcVar2 != null) {
                lkcVar2.p0(j, false);
            } else {
                lkc lkcVar3 = this.E;
                if (lkcVar3 != null) {
                    lkcVar3.p0(j, false);
                }
            }
        }
        w(true);
        y(true);
    }

    public final void n(zcb zcbVar, pdb pdbVar, long j) {
        this.d = zcbVar;
        if (zcbVar == null) {
            t(null, pdbVar, j);
            setupImage(null);
            setupCollage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (zcbVar.v()) {
            setupImage(null);
            t(null, pdbVar, j);
            setupCollage(zcbVar);
        } else if (zcbVar.K) {
            setupImage(zcbVar);
            setupCollage(null);
            t(zcbVar, pdbVar, j);
            if (zcbVar.A0 == 0 && zcbVar.B0 == 0) {
                zcbVar.y(new zq8(this, (byte) 0));
            } else {
                r();
            }
        } else {
            setupCollage(null);
            t(null, pdbVar, 0L);
            setupImage(zcbVar);
            r();
        }
        a();
        u(zcbVar);
        q(zcbVar, false);
        s(zcbVar, null, false);
    }

    public final void o(TextureView textureView, id8 id8Var) {
        TextureView textureView2 = this.r;
        if (textureView2 != null) {
            removeView(textureView2);
            this.r = null;
        }
        this.s = id8Var;
        this.r = textureView;
        if (id8Var != null) {
            int i = this.V;
            int i2 = this.W;
            qh4 qh4Var = id8Var.m0;
            if (qh4Var != null) {
                qh4Var.f(i, i2);
            } else {
                id8Var.K0 = i;
                id8Var.L0 = i2;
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
        zcb zcbVar = this.d;
        if (zcbVar != null) {
            zcbVar.j = true;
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
                                zcb zcbVar2 = this.d;
                                zcbVar2.y = null;
                                zcbVar2.z = null;
                                zcbVar2.A = null;
                                zcbVar2.B = null;
                                zcbVar2.D = 0L;
                                zcbVar2.C = 0L;
                                zcbVar2.E = 0.0f;
                                zcbVar2.F = 1.0f;
                                return;
                            }
                        }
                        this.d.y = L.getAbsolutePath();
                    }
                    zcb zcbVar3 = this.d;
                    zcbVar3.A = null;
                    zcbVar3.B = null;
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
                    zcb zcbVar4 = this.d;
                    zcbVar4.D = 0L;
                    if (zcbVar4.K) {
                        zcbVar4.D = zcbVar4.Z * ((float) getDuration());
                    }
                    this.d.E = 0.0f;
                    if (i()) {
                        ArrayList arrayList2 = this.F.h;
                        int size2 = arrayList2.size();
                        while (i2 < size2) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            zcb zcbVar5 = ((mm2) obj).n;
                            if (zcbVar5 != null && zcbVar5.K) {
                                j = this.F.getDuration();
                                break;
                            }
                        }
                    }
                    zcb zcbVar6 = this.d;
                    if (zcbVar6.K) {
                        j = getDuration();
                    } else {
                        j = zcbVar6.C;
                    }
                    kxb kxbVar = this.G;
                    if (kxbVar == null) {
                        maxCount = 1;
                    } else {
                        maxCount = kxbVar.getMaxCount();
                    }
                    zcb zcbVar7 = this.d;
                    if (zcbVar7.C != 0) {
                        f = Math.min(1.0f, ((float) Math.min(j, maxCount * 59000)) / ((float) this.d.C));
                    }
                    zcbVar7.F = f;
                }
            }
            zcbVar.y = null;
            zcbVar.z = null;
            zcbVar.A = null;
            zcbVar.B = null;
            zcbVar.D = 0L;
            zcbVar.C = 0L;
            zcbVar.E = 0.0f;
            zcbVar.F = 1.0f;
        }
        q(this.d, true);
    }

    public final void q(zcb zcbVar, boolean z) {
        boolean z2;
        String str;
        float f;
        float f2;
        float f3;
        lkc lkcVar = this.E;
        if (lkcVar != null) {
            lkcVar.f0();
            this.E.l0();
            this.E = null;
        }
        if (zcbVar != null) {
            kxb kxbVar = this.G;
            boolean z3 = false;
            if (kxbVar != null) {
                String str2 = zcbVar.y;
                String str3 = zcbVar.A;
                String str4 = zcbVar.B;
                long j = zcbVar.C;
                long j2 = zcbVar.D;
                float f4 = zcbVar.E;
                float f5 = zcbVar.F;
                float f6 = zcbVar.G;
                if (!TextUtils.equals(kxbVar.P, str2)) {
                    dxb dxbVar = kxbVar.b0;
                    if (dxbVar != null) {
                        dxbVar.a();
                        kxbVar.b0 = null;
                        kxbVar.V = false;
                    }
                    kxbVar.P = str2;
                    kxbVar.p();
                }
                kxbVar.P = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                kxbVar.O = !isEmpty;
                if (isEmpty) {
                    kxbVar.Q = false;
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
                if (kxbVar.O) {
                    kxbVar.S = j;
                    kxbVar.R = j2 - (((float) j) * f4);
                    kxbVar.T = f4;
                    kxbVar.U = f5;
                    kxbVar.W = f6;
                    float f7 = 0.0f;
                    if (str != null) {
                        StaticLayout staticLayout = new StaticLayout(str, kxbVar.M0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        kxbVar.N0 = staticLayout;
                        if (staticLayout.getLineCount() > 0) {
                            f2 = kxbVar.N0.getLineWidth(0);
                        } else {
                            f2 = 0.0f;
                        }
                        kxbVar.O0 = f2;
                        if (kxbVar.N0.getLineCount() > 0) {
                            f3 = kxbVar.N0.getLineLeft(0);
                        } else {
                            f3 = 0.0f;
                        }
                        kxbVar.P0 = f3;
                    } else {
                        kxbVar.O0 = 0.0f;
                        kxbVar.N0 = null;
                    }
                    if (str4 != null) {
                        StaticLayout staticLayout2 = new StaticLayout(str4, kxbVar.Q0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        kxbVar.R0 = staticLayout2;
                        if (staticLayout2.getLineCount() > 0) {
                            f = kxbVar.R0.getLineWidth(0);
                        } else {
                            f = 0.0f;
                        }
                        kxbVar.S0 = f;
                        if (kxbVar.R0.getLineCount() > 0) {
                            f7 = kxbVar.R0.getLineLeft(0);
                        }
                        kxbVar.T0 = f7;
                    } else {
                        kxbVar.S0 = 0.0f;
                        kxbVar.R0 = null;
                    }
                }
                if (!z) {
                    z2 = true;
                    kxbVar.f0.f(kxbVar.O, true);
                } else {
                    z2 = true;
                }
                kxbVar.invalidate();
            } else {
                z2 = true;
            }
            if (zcbVar.y != null) {
                lkc lkcVar2 = new lkc();
                this.E = lkcVar2;
                lkcVar2.E = z2;
                lkcVar2.K = new eo3(this, (byte) 26);
                lkcVar2.i0(Uri.fromFile(new File(zcbVar.y)), "other");
                b();
                if (this.e != null && getDuration() > 0) {
                    long duration = zcbVar.Z * ((float) getDuration());
                    this.e.p0(duration, false);
                    this.G.setProgress(duration);
                }
                z2 = true;
                w(true);
            }
            rgb rgbVar = ((ggb) this).D0;
            vfb vfbVar = rgbVar.w1;
            if (vfbVar != null) {
                zcb zcbVar2 = rgbVar.L1;
                if (zcbVar2 != null && zcbVar2.y != null) {
                    z3 = z2;
                }
                vfbVar.setHasAudio(z3);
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
        zcb zcbVar = this.d;
        int i2 = zcbVar.A0;
        Paint paint = this.U;
        if (i2 != 0 && zcbVar.B0 != 0) {
            float f = i;
            zcb zcbVar2 = this.d;
            int i3 = zcbVar2.A0;
            this.V = i3;
            int i4 = zcbVar2.B0;
            this.W = i4;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{i3, i4}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            ljc ljcVar = this.n;
            if (ljcVar != null) {
                int i5 = this.V;
                int i6 = this.W;
                qh4 qh4Var = ljcVar.b;
                if (qh4Var == null) {
                    ljcVar.n = i5;
                    ljcVar.r = i6;
                } else {
                    qh4Var.f(i5, i6);
                }
            }
            id8 id8Var = this.s;
            if (id8Var != null) {
                int i7 = this.V;
                int i8 = this.W;
                qh4 qh4Var2 = id8Var.m0;
                if (qh4Var2 != null) {
                    qh4Var2.f(i7, i8);
                } else {
                    id8Var.K0 = i7;
                    id8Var.L0 = i8;
                }
            }
        } else {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                new uq0(this, i, (byte) 3).a(woe.b(bitmap, true));
            } else {
                paint.setShader(null);
            }
        }
        invalidate();
    }

    public final void s(zcb zcbVar, fu9 fu9Var, boolean z) {
        lkc lkcVar;
        if (zcbVar != null && zcbVar.o0 != null) {
            lkc lkcVar2 = this.y;
            if (lkcVar2 != null) {
                lkcVar2.l0();
                this.y = null;
            }
            lkc lkcVar3 = new lkc();
            this.y = lkcVar3;
            lkcVar3.E = true;
            lkcVar3.K = new tm8(this, (byte) 1);
            this.y.i0(Uri.fromFile(zcbVar.o0), "other");
            b();
            this.x = fu9Var;
            if (fu9Var != null && (lkcVar = this.y) != null) {
                lkcVar.z0(fu9Var.w0);
            }
            this.G.n(zcbVar.o0.getAbsolutePath(), zcbVar.q0, zcbVar.r0, zcbVar.s0, zcbVar.t0, zcbVar.u0, z);
            y(true);
            return;
        }
        lkc lkcVar4 = this.y;
        if (lkcVar4 != null) {
            lkcVar4.f0();
            this.y.l0();
            this.y = null;
        }
        kxb kxbVar = this.G;
        if (kxbVar != null) {
            kxbVar.setRoundNull(z);
        }
        this.x = null;
        gl.r(this.L);
    }

    public void set(zcb zcbVar) {
        n(zcbVar, null, 0L);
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

    public void setVideoTimelineView(kxb kxbVar) {
        this.G = kxbVar;
        if (kxbVar != null) {
            kxbVar.setDelegate(new sq3(this));
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            set(null);
        }
    }

    public final void t(zcb zcbVar, pdb pdbVar, long j) {
        em0 em0Var;
        long j2;
        boolean z;
        ArrayList arrayList;
        jm0 jm0Var;
        float f = 0.0f;
        if (zcbVar != null && !zcbVar.v()) {
            lkc lkcVar = this.e;
            if (lkcVar != null) {
                lkcVar.l0();
                this.e = null;
            }
            lkc lkcVar2 = new lkc();
            this.e = lkcVar2;
            lkcVar2.E = true;
            lkcVar2.K = new un3((ViewGroup) this, (Object) zcbVar, (Object) new Runnable[]{pdbVar}, (byte) 25);
            ljc ljcVar = this.n;
            if (ljcVar != null) {
                ljcVar.clearAnimation();
                ljc ljcVar2 = this.n;
                qh4 qh4Var = ljcVar2.b;
                if (qh4Var != null) {
                    qh4Var.postRunnable(new oh4(qh4Var, (byte) 0));
                }
                ljcVar2.a = null;
                removeView(this.n);
                this.n = null;
            }
            this.n = new ljc(this.e, getContext());
            this.H.e();
            ljc ljcVar3 = this.n;
            if (zcbVar.u) {
                em0Var = null;
            } else {
                em0Var = this.H;
            }
            ljcVar3.s = em0Var;
            qh4 qh4Var2 = ljcVar3.b;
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
                ljc ljcVar4 = this.n;
                if (pdbVar != null) {
                    f = 1.0f;
                }
                ljcVar4.setAlpha(f);
                addView(this.n, rxe.e(-2, -2, 51));
            }
            ul7 ul7Var = new ul7(this, (byte) 18);
            ycb ycbVar = zcbVar.d1;
            if (ycbVar != null) {
                ul7Var.a(ycbVar);
            } else if (zcbVar.K && Build.VERSION.SDK_INT >= 24) {
                Utilities.e.c(new vcb(zcbVar, ul7Var, (byte) 1));
            } else {
                ?? obj = new Object();
                zcbVar.d1 = obj;
                ul7Var.a(obj);
            }
            File file = zcbVar.Z0;
            if (file == null) {
                file = zcbVar.L;
            }
            this.e.i0(Uri.fromFile(file), "other");
            this.e.t0(this.A0.isEmpty());
            this.e.r0(true);
            if (zcbVar.h) {
                j2 = (zcbVar.Z * ((float) zcbVar.h0)) + ((float) j);
            } else {
                j2 = j;
            }
            int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i > 0) {
                this.e.p0(j2, false);
            }
            b();
            w(true);
            if (zcbVar.u && (arrayList = zcbVar.v) != null && arrayList.size() == 1 && ((z77) zcbVar.v.get(0)).D == 5) {
                z = true;
            } else {
                z = false;
            }
            kxb kxbVar = this.G;
            File file2 = zcbVar.Z0;
            if (file2 == null) {
                file2 = zcbVar.L;
            }
            kxbVar.o(z, file2.getAbsolutePath(), getDuration(), zcbVar.P);
            this.G.setVideoLeft(zcbVar.Z);
            this.G.setVideoRight(zcbVar.a0);
            kxb kxbVar2 = this.G;
            if (kxbVar2 != null && i > 0) {
                kxbVar2.setProgress(j2);
                return;
            }
            return;
        }
        lkc lkcVar3 = this.e;
        if (lkcVar3 != null) {
            lkcVar3.f0();
            this.e.l0();
            this.e = null;
        }
        y00 y00Var2 = this.I;
        if (y00Var2 != null && y00Var2.g) {
            y00Var2.a(null);
        } else {
            ljc ljcVar5 = this.n;
            if (ljcVar5 != null) {
                ljcVar5.clearAnimation();
                this.n.animate().alpha(0.0f).withEndAction(new zq8(this, (byte) 5)).start();
            }
        }
        kxb kxbVar3 = this.G;
        if (kxbVar3 != null) {
            kxbVar3.o(false, null, 1L, 0.0f);
        }
        gl.r(this.L);
        if (pdbVar != null) {
            gl.d3(pdbVar);
        }
    }

    public final void u(zcb zcbVar) {
        Drawable drawable = this.T;
        this.S = drawable;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        if (zcbVar == null) {
            this.T = null;
            return;
        }
        long j = zcbVar.z0;
        if (j != Long.MIN_VALUE) {
            Drawable d = d(this.T, zcbVar.a, j, zcbVar.y0);
            zcbVar.x0 = d;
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
        zcb zcbVar;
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
                f = wye.a(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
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
                float width = zcbVar.i0 / getWidth();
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
                        rgb rgbVar = ((ggb) this).D0;
                        rgbVar.p1.a(true, false, rgbVar.j0);
                        rgbVar.p1.b(rgbVar.d1.getText());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ar8.w(boolean):void");
    }

    public final void x(int i, boolean z) {
        HashSet hashSet = this.A0;
        if (z) {
            hashSet.add(Integer.valueOf(i));
        } else {
            hashSet.remove(Integer.valueOf(i));
        }
        lkc lkcVar = this.e;
        if (lkcVar != null) {
            lkcVar.t0(hashSet.isEmpty());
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
                fu9 fu9Var = this.x;
                if (fu9Var != null && !fu9Var.D0) {
                    fu9Var.D0 = true;
                    fu9Var.E0.f(true, true);
                    fu9Var.invalidate();
                }
                long S2 = this.y.S();
                if (z && this.y.U() != -9223372036854775807L) {
                    float U = ((float) S2) / ((float) this.y.U());
                    zcb zcbVar = this.d;
                    if ((U < zcbVar.s0 || U > zcbVar.t0) && System.currentTimeMillis() - this.K > 500) {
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
            zcb zcbVar2 = this.d;
            float f2 = zcbVar2.t0;
            float f3 = zcbVar2.s0;
            long j = (f2 - f3) * ((float) zcbVar2.q0);
            long j2 = zcbVar2.r0;
            if (S >= j2 && S <= j + j2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!c0 || !z2) {
                z3 = false;
            }
            long j3 = (S - j2) + (f3 * f);
            fu9 fu9Var2 = this.x;
            if (fu9Var2 != null && fu9Var2.D0 != z2) {
                fu9Var2.D0 = z2;
                fu9Var2.invalidate();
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
