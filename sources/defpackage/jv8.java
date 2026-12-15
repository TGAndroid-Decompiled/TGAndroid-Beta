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
public abstract class jv8 extends FrameLayout {
    public static final int C0 = 0;
    public final HashSet A0;
    public g63 B0;
    public tpc E;
    public wn2 F;
    public s2c G;
    public final cn0 H;
    public final v10 I;
    public long J;
    public long K;
    public final hv8 L;
    public final hv8 M;
    public final hv8 N;
    public dkb O;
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
    public dib d;
    public float d0;
    public tpc e;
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
    public toc n;
    public final PointF n0;
    public float o0;
    public double p0;
    public boolean q0;
    public TextureView r;
    public boolean r0;
    public rh8 s;
    public boolean s0;
    public final Matrix t0;
    public final Matrix u0;
    public float v0;
    public dkb w;
    public boolean w0;
    public ny9 x;
    public boolean x0;
    public tpc y;
    public long y0;
    public Runnable z0;

    public jv8(Activity activity, cn0 cn0Var, v10 v10Var) {
        super(activity);
        this.b = new Rect();
        this.c = new Rect();
        Paint paint = new Paint(1);
        new hv8(this, (byte) 1);
        this.L = new hv8(this, (byte) 2);
        this.M = new hv8(this, (byte) 3);
        this.N = new hv8(this, (byte) 4);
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
            TLRPC.UserFull Y1 = lj7.s1(i).Y1(j);
            if (Y1 != null) {
                wallPaper = Y1.wallpaper;
            }
        } else {
            TLRPC.ChatFull N0 = lj7.s1(i).N0(-j);
            if (N0 != null) {
                wallPaper = N0.wallpaper;
            }
        }
        return e(drawable, i, wallPaper, z);
    }

    public static android.graphics.drawable.Drawable e(android.graphics.drawable.Drawable r5, int r6, org.telegram.tgnet.TLRPC.WallPaper r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jv8.e(android.graphics.drawable.Drawable, int, org.telegram.tgnet.TLRPC$WallPaper, boolean):android.graphics.drawable.Drawable");
    }

    public static Drawable f(int i, final e24 e24Var, final boolean z) {
        if (e24Var.l()) {
            cyb.F(e24.d(z), e24Var.g(i, z ? 1 : 0), ((d24) e24Var.f.get(z ? 1 : 0)).g, 0, false);
            return new ColorDrawable(-16777216);
        }
        SparseIntArray g = e24Var.g(i, z ? 1 : 0);
        int i2 = cyb.ye;
        int i3 = g.get(i2, cyb.v0(null, i2, false));
        int i4 = cyb.ze;
        int i5 = g.get(i4, cyb.v0(null, i4, false));
        int i6 = cyb.Ae;
        int i7 = g.get(i6, cyb.v0(null, i6, false));
        int i8 = cyb.Be;
        int i9 = g.get(i8, cyb.v0(null, i8, false));
        final xn7 xn7Var = new xn7();
        xn7Var.v(e24Var.j(z ? 1 : 0).settings.intensity, xn7Var.t);
        xn7Var.q(true, i3, i5, i7, i9);
        xn7Var.x(0);
        final int f = xn7Var.f();
        e24Var.n(z ? 1 : 0, new ResultCallback() {
            @Override
            public final void onComplete(Object obj) {
                Pair pair = (Pair) obj;
                if (pair != null) {
                    long longValue = ((Long) pair.first).longValue();
                    Bitmap bitmap = ((x5d) pair.second).a;
                    e24 e24Var2 = e24.this;
                    if (longValue == e24Var2.h(z ? 1 : 0) && bitmap != null) {
                        int i10 = e24Var2.j(z ? 1 : 0).settings.intensity;
                        xn7 xn7Var2 = xn7Var;
                        xn7Var2.v(i10, bitmap);
                        xn7Var2.w(f);
                        xn7Var2.u(1.0f);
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
        return xn7Var;
    }

    private void setupCollage(dib dibVar) {
        ArrayList<dib> arrayList;
        s2c s2cVar = this.G;
        if (s2cVar != null) {
            if (dibVar != null) {
                arrayList = dibVar.T;
            } else {
                arrayList = null;
            }
            s2cVar.setCollage(arrayList);
        }
    }

    private void setupImage(dib dibVar) {
        Utilities.g.b(new el8(this, dibVar, (byte) 10));
    }

    public abstract void a();

    public final void b() {
        float f;
        float f2;
        tpc tpcVar = this.e;
        float f3 = 0.0f;
        if (tpcVar != null) {
            if (!this.P) {
                dib dibVar = this.d;
                if (dibVar != null) {
                    if (!dibVar.Y) {
                        f2 = dibVar.P;
                    }
                } else {
                    f2 = 1.0f;
                }
                tpcVar.A0(f2);
            }
            f2 = 0.0f;
            tpcVar.A0(f2);
        }
        tpc tpcVar2 = this.y;
        if (tpcVar2 != null) {
            if (this.P) {
                f = 0.0f;
            } else {
                dib dibVar2 = this.d;
                if (dibVar2 != null) {
                    f = dibVar2.u0;
                } else {
                    f = 1.0f;
                }
            }
            tpcVar2.A0(f);
        }
        tpc tpcVar3 = this.E;
        if (tpcVar3 != null) {
            if (!this.P) {
                dib dibVar3 = this.d;
                if (dibVar3 != null) {
                    f3 = dibVar3.G;
                } else {
                    f3 = 1.0f;
                }
            }
            tpcVar3.A0(f3);
        }
        wn2 wn2Var = this.F;
        if (wn2Var != null) {
            wn2Var.setMuted(this.P);
        }
    }

    public final void c(Matrix matrix) {
        dib dibVar = this.d;
        if (dibVar == null) {
            return;
        }
        float[] fArr = this.b0;
        fArr[0] = dibVar.k0 / 2.0f;
        fArr[1] = dibVar.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.c0 = fArr[0];
        this.d0 = fArr[1];
        dib dibVar2 = this.d;
        fArr[0] = dibVar2.k0;
        fArr[1] = dibVar2.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.e0 = (float) Math.toDegrees(Math.atan2(fArr[1] - this.d0, fArr[0] - this.c0));
        float f = fArr[0];
        float f2 = fArr[1];
        dib dibVar3 = this.d;
        fArr[0] = dibVar3.k0 / 2.0f;
        fArr[1] = dibVar3.l0;
        matrix.mapPoints(fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        boolean z;
        dib dibVar;
        ku6 ku6Var;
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
            if (!(drawable instanceof xn7) || ((xn7) drawable).t != null) {
                f = this.Q.e(false, 1.0f);
            }
            Drawable drawable2 = this.S;
            if (drawable2 != null && f < 1.0f) {
                drawable2.setAlpha((int) ((1.0f - f) * 255.0f));
                dib.j(canvas, this.S, getWidth(), getHeight());
            }
            this.T.setAlpha((int) (f * 255.0f));
            dib.j(canvas, this.T, getWidth(), getHeight());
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
                    canvas2.translate(dibVar.k0 / 2.0f, dibVar.l0 / 2.0f);
                    canvas2.rotate(-this.d.Q);
                    dib dibVar2 = this.d;
                    int i = dibVar2.k0;
                    int i2 = dibVar2.l0;
                    int i3 = dibVar2.Q;
                    ku6 ku6Var2 = dibVar2.m0;
                    if (((i3 + ku6Var2.k) / 90) % 2 == 1) {
                        i2 = i;
                        i = i2;
                    }
                    float f2 = ku6Var2.e;
                    float f3 = ku6Var2.f;
                    float f4 = i;
                    float f5 = i2;
                    canvas2.clipRect(((-i) * f2) / 2.0f, ((-i2) * f3) / 2.0f, (f2 * f4) / 2.0f, (f3 * f5) / 2.0f);
                    float f6 = this.d.m0.c;
                    canvas2.scale(f6, f6);
                    ku6 ku6Var3 = this.d.m0;
                    canvas2.translate(ku6Var3.a * f4, ku6Var3.b * f5);
                    canvas2.rotate(this.d.m0.d + ku6Var.k);
                    if (this.d.m0.l) {
                        canvas2.scale(-1.0f, 1.0f);
                    }
                    canvas2.rotate(this.d.Q);
                    dib dibVar3 = this.d;
                    canvas2.translate((-dibVar3.k0) / 2.0f, (-dibVar3.l0) / 2.0f);
                }
                Paint paint = this.R;
                paint.setAlpha((int) ((1.0f - d) * 255.0f));
                int width = this.a.getWidth();
                int height = this.a.getHeight();
                Rect rect = this.b;
                rect.set(0, 0, width, height);
                dib dibVar4 = this.d;
                int i4 = dibVar4.k0;
                int i5 = dibVar4.l0;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jv8.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        dib dibVar;
        dib dibVar2;
        toc tocVar = this.n;
        if (view == tocVar && (dibVar2 = this.d) != null && dibVar2.u) {
            return false;
        }
        if ((view == tocVar || view == this.r) && (dibVar = this.d) != null && dibVar.m0 != null) {
            canvas.save();
            canvas.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
            canvas.concat(this.d.n0);
            dib dibVar3 = this.d;
            if (dibVar3.m0 != null) {
                canvas.translate(dibVar3.k0 / 2.0f, dibVar3.l0 / 2.0f);
                canvas.rotate(-this.d.Q);
                dib dibVar4 = this.d;
                int i = dibVar4.k0;
                int i2 = dibVar4.l0;
                int i3 = dibVar4.Q;
                ku6 ku6Var = dibVar4.m0;
                if (((i3 + ku6Var.k) / 90) % 2 == 1) {
                    i2 = i;
                    i = i2;
                }
                float f = ku6Var.e;
                float f2 = ku6Var.f;
                canvas.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (i * f) / 2.0f, (i2 * f2) / 2.0f);
                canvas.rotate(this.d.Q);
                dib dibVar5 = this.d;
                canvas.translate((-dibVar5.k0) / 2.0f, (-dibVar5.l0) / 2.0f);
            }
            canvas.concat(this.i0);
            canvas.scale(1.0f / (getWidth() / this.d.i0), 1.0f / (getHeight() / this.d.j0));
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void g(xmc xmcVar, View... viewArr) {
        toc tocVar;
        int M = (int) (bm.M(26.0f) * bm.p);
        int M2 = (int) (bm.M(30.33f) * bm.p);
        int M3 = (int) (bm.M(4.0f) * bm.p);
        ?? r5 = new Bitmap[viewArr.length];
        for (int i = 0; i < viewArr.length; i++) {
            View view = viewArr[i];
            if (view != null && view.getWidth() >= 0 && viewArr[i].getHeight() > 0) {
                View view2 = viewArr[i];
                if (view2 == this && (tocVar = this.n) != null) {
                    r5[i] = tocVar.getBitmap();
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
        Utilities.e.b(new yv2(M, M2, M3, r5, xmcVar, (byte) 1));
    }

    public int getContentHeight() {
        dib dibVar = this.d;
        if (dibVar == null) {
            return 1;
        }
        return dibVar.l0;
    }

    public int getContentWidth() {
        dib dibVar = this.d;
        if (dibVar == null) {
            return 1;
        }
        return dibVar.k0;
    }

    public long getCurrentPosition() {
        tpc tpcVar = this.e;
        if (tpcVar != null) {
            return tpcVar.S();
        }
        tpc tpcVar2 = this.y;
        if (tpcVar2 != null) {
            return tpcVar2.S();
        }
        tpc tpcVar3 = this.E;
        if (tpcVar3 != null) {
            return tpcVar3.S();
        }
        return 0L;
    }

    public long getDuration() {
        dib dibVar = this.d;
        if (dibVar != null) {
            double d = dibVar.i;
            if (d >= 0.0d) {
                return (long) (d * 1000.0d);
            }
        }
        tpc tpcVar = this.e;
        if (tpcVar != null && tpcVar.U() != -9223372036854775807L) {
            return this.e.U();
        }
        return 1L;
    }

    public int getOrientation() {
        dib dibVar = this.d;
        if (dibVar == null) {
            return 0;
        }
        return dibVar.Q;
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

    public toc getTextureView() {
        return this.n;
    }

    public abstract void h();

    public final boolean i() {
        dib dibVar;
        if (this.F != null && (dibVar = this.d) != null && dibVar.v()) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        return !this.A0.contains(-9982);
    }

    public final void k(defpackage.dib r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jv8.k(dib):void");
    }

    public final void l(dib dibVar) {
        this.d = dibVar;
        if (dibVar == null) {
            setupImage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (dibVar.K) {
            setupImage(dibVar);
            if (dibVar.A0 == 0 && dibVar.B0 == 0) {
                dibVar.y(new gl8((jlb) this, (byte) 17));
            } else {
                r();
            }
        } else {
            setupImage(dibVar);
            r();
        }
        a();
        u(dibVar);
        q(dibVar, false);
        s(dibVar, null, false);
    }

    public final void m(long j) {
        tpc tpcVar = this.e;
        if (tpcVar != null) {
            tpcVar.p0(j, false);
        } else if (i()) {
            this.F.m(j, false);
        } else {
            tpc tpcVar2 = this.y;
            if (tpcVar2 != null) {
                tpcVar2.p0(j, false);
            } else {
                tpc tpcVar3 = this.E;
                if (tpcVar3 != null) {
                    tpcVar3.p0(j, false);
                }
            }
        }
        w(true);
        y(true);
    }

    public final void n(dib dibVar, seb sebVar, long j) {
        this.d = dibVar;
        if (dibVar == null) {
            t(null, sebVar, j);
            setupImage(null);
            setupCollage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (dibVar.v()) {
            setupImage(null);
            t(null, sebVar, j);
            setupCollage(dibVar);
        } else if (dibVar.K) {
            setupImage(dibVar);
            setupCollage(null);
            t(dibVar, sebVar, j);
            if (dibVar.A0 == 0 && dibVar.B0 == 0) {
                dibVar.y(new hv8(this, (byte) 0));
            } else {
                r();
            }
        } else {
            setupCollage(null);
            t(null, sebVar, 0L);
            setupImage(dibVar);
            r();
        }
        a();
        u(dibVar);
        q(dibVar, false);
        s(dibVar, null, false);
    }

    public final void o(TextureView textureView, rh8 rh8Var) {
        TextureView textureView2 = this.r;
        if (textureView2 != null) {
            removeView(textureView2);
            this.r = null;
        }
        this.s = rh8Var;
        this.r = textureView;
        if (rh8Var != null) {
            int i = this.V;
            int i2 = this.W;
            rj4 rj4Var = rh8Var.m0;
            if (rj4Var != null) {
                rj4Var.f(i, i2);
            } else {
                rh8Var.K0 = i;
                rh8Var.L0 = i2;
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

    public final void p(ab7 ab7Var) {
        long j;
        int maxCount;
        dib dibVar = this.d;
        if (dibVar != null) {
            dibVar.j = true;
            float f = 1.0f;
            if (ab7Var != null) {
                int i = ab7Var.K1;
                if (ab7Var.k != null) {
                    TLRPC.Document F0 = ab7Var.F0();
                    if (F0 != null && F0.id != 0) {
                        this.d.z = new TLRPC.TL_inputDocument();
                        TLRPC.InputDocument inputDocument = this.d.z;
                        inputDocument.id = F0.id;
                        inputDocument.file_reference = F0.file_reference;
                        inputDocument.access_hash = F0.access_hash;
                    }
                    int i2 = 0;
                    if (!TextUtils.isEmpty(ab7Var.k.attachPath)) {
                        this.d.y = ab7Var.k.attachPath;
                    } else {
                        wf4.H(i);
                        File L = wf4.L(F0, null, false, true);
                        if (L == null || !L.exists()) {
                            wf4.H(i);
                            L = wf4.L(F0, null, true, true);
                            if (L != null && L.exists()) {
                                this.d.y = L.getAbsolutePath();
                            } else {
                                dib dibVar2 = this.d;
                                dibVar2.y = null;
                                dibVar2.z = null;
                                dibVar2.A = null;
                                dibVar2.B = null;
                                dibVar2.D = 0L;
                                dibVar2.C = 0L;
                                dibVar2.E = 0.0f;
                                dibVar2.F = 1.0f;
                                return;
                            }
                        }
                        this.d.y = L.getAbsolutePath();
                    }
                    dib dibVar3 = this.d;
                    dibVar3.A = null;
                    dibVar3.B = null;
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
                    dib dibVar4 = this.d;
                    dibVar4.D = 0L;
                    if (dibVar4.K) {
                        dibVar4.D = dibVar4.Z * ((float) getDuration());
                    }
                    this.d.E = 0.0f;
                    if (i()) {
                        ArrayList arrayList2 = this.F.h;
                        int size2 = arrayList2.size();
                        while (i2 < size2) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            dib dibVar5 = ((vn2) obj).n;
                            if (dibVar5 != null && dibVar5.K) {
                                j = this.F.getDuration();
                                break;
                            }
                        }
                    }
                    dib dibVar6 = this.d;
                    if (dibVar6.K) {
                        j = getDuration();
                    } else {
                        j = dibVar6.C;
                    }
                    s2c s2cVar = this.G;
                    if (s2cVar == null) {
                        maxCount = 1;
                    } else {
                        maxCount = s2cVar.getMaxCount();
                    }
                    dib dibVar7 = this.d;
                    if (dibVar7.C != 0) {
                        f = Math.min(1.0f, ((float) Math.min(j, maxCount * 59000)) / ((float) this.d.C));
                    }
                    dibVar7.F = f;
                }
            }
            dibVar.y = null;
            dibVar.z = null;
            dibVar.A = null;
            dibVar.B = null;
            dibVar.D = 0L;
            dibVar.C = 0L;
            dibVar.E = 0.0f;
            dibVar.F = 1.0f;
        }
        q(this.d, true);
    }

    public final void q(dib dibVar, boolean z) {
        boolean z2;
        String str;
        float f;
        float f2;
        float f3;
        tpc tpcVar = this.E;
        if (tpcVar != null) {
            tpcVar.f0();
            this.E.l0();
            this.E = null;
        }
        if (dibVar != null) {
            s2c s2cVar = this.G;
            boolean z3 = false;
            if (s2cVar != null) {
                String str2 = dibVar.y;
                String str3 = dibVar.A;
                String str4 = dibVar.B;
                long j = dibVar.C;
                long j2 = dibVar.D;
                float f4 = dibVar.E;
                float f5 = dibVar.F;
                float f6 = dibVar.G;
                if (!TextUtils.equals(s2cVar.P, str2)) {
                    l2c l2cVar = s2cVar.b0;
                    if (l2cVar != null) {
                        l2cVar.a();
                        s2cVar.b0 = null;
                        s2cVar.V = false;
                    }
                    s2cVar.P = str2;
                    s2cVar.p();
                }
                s2cVar.P = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                s2cVar.O = !isEmpty;
                if (isEmpty) {
                    s2cVar.Q = false;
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
                if (s2cVar.O) {
                    s2cVar.S = j;
                    s2cVar.R = j2 - (((float) j) * f4);
                    s2cVar.T = f4;
                    s2cVar.U = f5;
                    s2cVar.W = f6;
                    float f7 = 0.0f;
                    if (str != null) {
                        StaticLayout staticLayout = new StaticLayout(str, s2cVar.M0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        s2cVar.N0 = staticLayout;
                        if (staticLayout.getLineCount() > 0) {
                            f2 = s2cVar.N0.getLineWidth(0);
                        } else {
                            f2 = 0.0f;
                        }
                        s2cVar.O0 = f2;
                        if (s2cVar.N0.getLineCount() > 0) {
                            f3 = s2cVar.N0.getLineLeft(0);
                        } else {
                            f3 = 0.0f;
                        }
                        s2cVar.P0 = f3;
                    } else {
                        s2cVar.O0 = 0.0f;
                        s2cVar.N0 = null;
                    }
                    if (str4 != null) {
                        StaticLayout staticLayout2 = new StaticLayout(str4, s2cVar.Q0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        s2cVar.R0 = staticLayout2;
                        if (staticLayout2.getLineCount() > 0) {
                            f = s2cVar.R0.getLineWidth(0);
                        } else {
                            f = 0.0f;
                        }
                        s2cVar.S0 = f;
                        if (s2cVar.R0.getLineCount() > 0) {
                            f7 = s2cVar.R0.getLineLeft(0);
                        }
                        s2cVar.T0 = f7;
                    } else {
                        s2cVar.S0 = 0.0f;
                        s2cVar.R0 = null;
                    }
                }
                if (!z) {
                    z2 = true;
                    s2cVar.f0.f(s2cVar.O, true);
                } else {
                    z2 = true;
                }
                s2cVar.invalidate();
            } else {
                z2 = true;
            }
            if (dibVar.y != null) {
                tpc tpcVar2 = new tpc();
                this.E = tpcVar2;
                tpcVar2.E = z2;
                tpcVar2.K = new xl4(this, (byte) 29);
                tpcVar2.i0(Uri.fromFile(new File(dibVar.y)), "other");
                b();
                if (this.e != null && getDuration() > 0) {
                    long duration = dibVar.Z * ((float) getDuration());
                    this.e.p0(duration, false);
                    this.G.setProgress(duration);
                }
                z2 = true;
                w(true);
            }
            ulb ulbVar = ((jlb) this).D0;
            ykb ykbVar = ulbVar.w1;
            if (ykbVar != null) {
                dib dibVar2 = ulbVar.L1;
                if (dibVar2 != null && dibVar2.y != null) {
                    z3 = z2;
                }
                ykbVar.setHasAudio(z3);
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
        dib dibVar = this.d;
        int i2 = dibVar.A0;
        Paint paint = this.U;
        if (i2 != 0 && dibVar.B0 != 0) {
            float f = i;
            dib dibVar2 = this.d;
            int i3 = dibVar2.A0;
            this.V = i3;
            int i4 = dibVar2.B0;
            this.W = i4;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{i3, i4}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            toc tocVar = this.n;
            if (tocVar != null) {
                int i5 = this.V;
                int i6 = this.W;
                rj4 rj4Var = tocVar.b;
                if (rj4Var == null) {
                    tocVar.n = i5;
                    tocVar.r = i6;
                } else {
                    rj4Var.f(i5, i6);
                }
            }
            rh8 rh8Var = this.s;
            if (rh8Var != null) {
                int i7 = this.V;
                int i8 = this.W;
                rj4 rj4Var2 = rh8Var.m0;
                if (rj4Var2 != null) {
                    rj4Var2.f(i7, i8);
                } else {
                    rh8Var.K0 = i7;
                    rh8Var.L0 = i8;
                }
            }
        } else {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                new sr0(this, i, (byte) 4).a(lue.b(bitmap, true));
            } else {
                paint.setShader(null);
            }
        }
        invalidate();
    }

    public final void s(dib dibVar, ny9 ny9Var, boolean z) {
        tpc tpcVar;
        if (dibVar != null && dibVar.o0 != null) {
            tpc tpcVar2 = this.y;
            if (tpcVar2 != null) {
                tpcVar2.l0();
                this.y = null;
            }
            tpc tpcVar3 = new tpc();
            this.y = tpcVar3;
            tpcVar3.E = true;
            tpcVar3.K = new iv8(this, (byte) 0);
            this.y.i0(Uri.fromFile(dibVar.o0), "other");
            b();
            this.x = ny9Var;
            if (ny9Var != null && (tpcVar = this.y) != null) {
                tpcVar.z0(ny9Var.w0);
            }
            this.G.n(dibVar.o0.getAbsolutePath(), dibVar.q0, dibVar.r0, dibVar.s0, dibVar.t0, dibVar.u0, z);
            y(true);
            return;
        }
        tpc tpcVar4 = this.y;
        if (tpcVar4 != null) {
            tpcVar4.f0();
            this.y.l0();
            this.y = null;
        }
        s2c s2cVar = this.G;
        if (s2cVar != null) {
            s2cVar.setRoundNull(z);
        }
        this.x = null;
        bm.r(this.L);
    }

    public void set(dib dibVar) {
        n(dibVar, null, 0L);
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

    public void setVideoTimelineView(s2c s2cVar) {
        this.G = s2cVar;
        if (s2cVar != null) {
            s2cVar.setDelegate(new v64(this));
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            set(null);
        }
    }

    public final void t(dib dibVar, seb sebVar, long j) {
        cn0 cn0Var;
        long j2;
        boolean z;
        ArrayList arrayList;
        hn0 hn0Var;
        float f = 0.0f;
        if (dibVar != null && !dibVar.v()) {
            tpc tpcVar = this.e;
            if (tpcVar != null) {
                tpcVar.l0();
                this.e = null;
            }
            tpc tpcVar2 = new tpc();
            this.e = tpcVar2;
            tpcVar2.E = true;
            tpcVar2.K = new lp3(this, dibVar, new Runnable[]{sebVar}, false, (byte) 26);
            toc tocVar = this.n;
            if (tocVar != null) {
                tocVar.clearAnimation();
                toc tocVar2 = this.n;
                rj4 rj4Var = tocVar2.b;
                if (rj4Var != null) {
                    rj4Var.postRunnable(new pj4(rj4Var, (byte) 0));
                }
                tocVar2.a = null;
                removeView(this.n);
                this.n = null;
            }
            this.n = new toc(this.e, getContext());
            this.H.e();
            toc tocVar3 = this.n;
            if (dibVar.u) {
                cn0Var = null;
            } else {
                cn0Var = this.H;
            }
            tocVar3.s = cn0Var;
            rj4 rj4Var2 = tocVar3.b;
            if (rj4Var2 != null && (hn0Var = rj4Var2.J) != null) {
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
                toc tocVar4 = this.n;
                if (sebVar != null) {
                    f = 1.0f;
                }
                tocVar4.setAlpha(f);
                addView(this.n, h3f.e(-2, -2, 51));
            }
            lb7 lb7Var = new lb7(this, (byte) 19);
            cib cibVar = dibVar.d1;
            if (cibVar != null) {
                lb7Var.a(cibVar);
            } else if (dibVar.K && Build.VERSION.SDK_INT >= 24) {
                Utilities.e.b(new zhb(dibVar, lb7Var, (byte) 1));
            } else {
                ?? obj = new Object();
                dibVar.d1 = obj;
                lb7Var.a(obj);
            }
            File file = dibVar.Z0;
            if (file == null) {
                file = dibVar.L;
            }
            this.e.i0(Uri.fromFile(file), "other");
            this.e.t0(this.A0.isEmpty());
            this.e.r0(true);
            if (dibVar.h) {
                j2 = (dibVar.Z * ((float) dibVar.h0)) + ((float) j);
            } else {
                j2 = j;
            }
            int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i > 0) {
                this.e.p0(j2, false);
            }
            b();
            w(true);
            if (dibVar.u && (arrayList = dibVar.v) != null && arrayList.size() == 1 && ((ab7) dibVar.v.get(0)).D == 5) {
                z = true;
            } else {
                z = false;
            }
            s2c s2cVar = this.G;
            File file2 = dibVar.Z0;
            if (file2 == null) {
                file2 = dibVar.L;
            }
            s2cVar.o(z, file2.getAbsolutePath(), getDuration(), dibVar.P);
            this.G.setVideoLeft(dibVar.Z);
            this.G.setVideoRight(dibVar.a0);
            s2c s2cVar2 = this.G;
            if (s2cVar2 != null && i > 0) {
                s2cVar2.setProgress(j2);
                return;
            }
            return;
        }
        tpc tpcVar3 = this.e;
        if (tpcVar3 != null) {
            tpcVar3.f0();
            this.e.l0();
            this.e = null;
        }
        v10 v10Var2 = this.I;
        if (v10Var2 != null && v10Var2.g) {
            v10Var2.a(null);
        } else {
            toc tocVar5 = this.n;
            if (tocVar5 != null) {
                tocVar5.clearAnimation();
                this.n.animate().alpha(0.0f).withEndAction(new hv8(this, (byte) 5)).start();
            }
        }
        s2c s2cVar3 = this.G;
        if (s2cVar3 != null) {
            s2cVar3.o(false, null, 1L, 0.0f);
        }
        bm.r(this.L);
        if (sebVar != null) {
            bm.f3(sebVar);
        }
    }

    public final void u(dib dibVar) {
        Drawable drawable = this.T;
        this.S = drawable;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        if (dibVar == null) {
            this.T = null;
            return;
        }
        long j = dibVar.z0;
        if (j != Long.MIN_VALUE) {
            Drawable d = d(this.T, dibVar.a, j, dibVar.y0);
            dibVar.x0 = d;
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
        dib dibVar;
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
                f = l4f.a(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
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
                float width = dibVar.i0 / getWidth();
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
                        ulb ulbVar = ((jlb) this).D0;
                        ulbVar.p1.a(true, false, ulbVar.j0);
                        ulbVar.p1.b(ulbVar.d1.getText());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jv8.w(boolean):void");
    }

    public final void x(int i, boolean z) {
        HashSet hashSet = this.A0;
        if (z) {
            hashSet.add(Integer.valueOf(i));
        } else {
            hashSet.remove(Integer.valueOf(i));
        }
        tpc tpcVar = this.e;
        if (tpcVar != null) {
            tpcVar.t0(hashSet.isEmpty());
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
                ny9 ny9Var = this.x;
                if (ny9Var != null && !ny9Var.D0) {
                    ny9Var.D0 = true;
                    ny9Var.E0.f(true, true);
                    ny9Var.invalidate();
                }
                long S2 = this.y.S();
                if (z && this.y.U() != -9223372036854775807L) {
                    float U = ((float) S2) / ((float) this.y.U());
                    dib dibVar = this.d;
                    if ((U < dibVar.s0 || U > dibVar.t0) && System.currentTimeMillis() - this.K > 500) {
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
            dib dibVar2 = this.d;
            float f2 = dibVar2.t0;
            float f3 = dibVar2.s0;
            long j = (f2 - f3) * ((float) dibVar2.q0);
            long j2 = dibVar2.r0;
            if (S >= j2 && S <= j + j2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!c0 || !z2) {
                z3 = false;
            }
            long j3 = (S - j2) + (f3 * f);
            ny9 ny9Var2 = this.x;
            if (ny9Var2 != null && ny9Var2.D0 != z2) {
                ny9Var2.D0 = z2;
                ny9Var2.invalidate();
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
