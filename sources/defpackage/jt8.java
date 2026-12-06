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
public abstract class jt8 extends FrameLayout {
    public static final int C0 = 0;
    public final HashSet A0;
    public o53 B0;
    public inc E;
    public fn2 F;
    public e0c G;
    public final wm0 H;
    public final r10 I;
    public long J;
    public long K;
    public final it8 L;
    public final it8 M;
    public final it8 N;
    public thb O;
    public boolean P;
    public final zm Q;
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
    public ufb d;
    public float d0;
    public inc e;
    public float e0;
    public int f;
    public boolean f0;
    public final zm g0;
    public int h;
    public boolean h0;
    public final Matrix i0;
    public final Matrix j0;
    public final Matrix k0;
    public boolean l0;
    public final PointF m0;
    public hmc n;
    public final PointF n0;
    public float o0;
    public double p0;
    public boolean q0;
    public TextureView r;
    public boolean r0;
    public rf8 s;
    public boolean s0;
    public final Matrix t0;
    public final Matrix u0;
    public float v0;
    public thb w;
    public boolean w0;
    public rw9 x;
    public boolean x0;
    public inc y;
    public long y0;
    public Runnable z0;

    public jt8(Activity activity, wm0 wm0Var, r10 r10Var) {
        super(activity);
        this.b = new Rect();
        this.c = new Rect();
        Paint paint = new Paint(1);
        new it8(this, (byte) 1);
        this.L = new it8(this, (byte) 2);
        this.M = new it8(this, (byte) 3);
        this.N = new it8(this, (byte) 4);
        this.Q = new zm(this, 0L, 350L, n63.h);
        this.R = new Paint(7);
        this.U = new Paint(1);
        this.a0 = new Matrix();
        this.b0 = new float[2];
        this.f0 = true;
        this.g0 = new zm(this, 0L, 320L, n63.g);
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
        this.H = wm0Var;
        this.I = r10Var;
        paint.setStrokeWidth(ul.M(1.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setShadowLayer(ul.M(3.0f), 0.0f, ul.M(1.0f), 1073741824);
    }

    public static Drawable d(Drawable drawable, int i, long j, boolean z) {
        TLRPC.WallPaper wallPaper = null;
        if (j == Long.MIN_VALUE) {
            return null;
        }
        if (j >= 0) {
            TLRPC.UserFull Y1 = qh7.s1(i).Y1(j);
            if (Y1 != null) {
                wallPaper = Y1.wallpaper;
            }
        } else {
            TLRPC.ChatFull N0 = qh7.s1(i).N0(-j);
            if (N0 != null) {
                wallPaper = N0.wallpaper;
            }
        }
        return e(drawable, i, wallPaper, z);
    }

    public static android.graphics.drawable.Drawable e(android.graphics.drawable.Drawable r5, int r6, org.telegram.tgnet.TLRPC.WallPaper r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jt8.e(android.graphics.drawable.Drawable, int, org.telegram.tgnet.TLRPC$WallPaper, boolean):android.graphics.drawable.Drawable");
    }

    public static Drawable f(int i, final m14 m14Var, final boolean z) {
        if (m14Var.l()) {
            svb.I(m14.d(z), m14Var.g(i, z ? 1 : 0), ((l14) m14Var.f.get(z ? 1 : 0)).g, 0, false);
            return new ColorDrawable(-16777216);
        }
        SparseIntArray g = m14Var.g(i, z ? 1 : 0);
        int i2 = svb.Ee;
        int i3 = g.get(i2, svb.x0(null, i2, false));
        int i4 = svb.Fe;
        int i5 = g.get(i4, svb.x0(null, i4, false));
        int i6 = svb.Ge;
        int i7 = g.get(i6, svb.x0(null, i6, false));
        int i8 = svb.He;
        int i9 = g.get(i8, svb.x0(null, i8, false));
        final em7 em7Var = new em7();
        em7Var.u(m14Var.j(z ? 1 : 0).settings.intensity, em7Var.t);
        em7Var.p(true, i3, i5, i7, i9);
        em7Var.w(0);
        final int e = em7Var.e();
        m14Var.n(z ? 1 : 0, new ResultCallback() {
            @Override
            public final void onComplete(Object obj) {
                Pair pair = (Pair) obj;
                if (pair != null) {
                    long longValue = ((Long) pair.first).longValue();
                    Bitmap bitmap = ((j3d) pair.second).a;
                    m14 m14Var2 = m14.this;
                    if (longValue == m14Var2.h(z ? 1 : 0) && bitmap != null) {
                        int i10 = m14Var2.j(z ? 1 : 0).settings.intensity;
                        em7 em7Var2 = em7Var;
                        em7Var2.u(i10, bitmap);
                        em7Var2.v(e);
                        em7Var2.t(1.0f);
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
        return em7Var;
    }

    private void setupCollage(ufb ufbVar) {
        ArrayList<ufb> arrayList;
        e0c e0cVar = this.G;
        if (e0cVar != null) {
            if (ufbVar != null) {
                arrayList = ufbVar.T;
            } else {
                arrayList = null;
            }
            e0cVar.setCollage(arrayList);
        }
    }

    private void setupImage(ufb ufbVar) {
        Utilities.g.b(new yo8(this, ufbVar, (byte) 6));
    }

    public abstract void a();

    public final void b() {
        float f;
        float f2;
        inc incVar = this.e;
        float f3 = 0.0f;
        if (incVar != null) {
            if (!this.P) {
                ufb ufbVar = this.d;
                if (ufbVar != null) {
                    if (!ufbVar.Y) {
                        f2 = ufbVar.P;
                    }
                } else {
                    f2 = 1.0f;
                }
                incVar.A0(f2);
            }
            f2 = 0.0f;
            incVar.A0(f2);
        }
        inc incVar2 = this.y;
        if (incVar2 != null) {
            if (this.P) {
                f = 0.0f;
            } else {
                ufb ufbVar2 = this.d;
                if (ufbVar2 != null) {
                    f = ufbVar2.u0;
                } else {
                    f = 1.0f;
                }
            }
            incVar2.A0(f);
        }
        inc incVar3 = this.E;
        if (incVar3 != null) {
            if (!this.P) {
                ufb ufbVar3 = this.d;
                if (ufbVar3 != null) {
                    f3 = ufbVar3.G;
                } else {
                    f3 = 1.0f;
                }
            }
            incVar3.A0(f3);
        }
        fn2 fn2Var = this.F;
        if (fn2Var != null) {
            fn2Var.setMuted(this.P);
        }
    }

    public final void c(Matrix matrix) {
        ufb ufbVar = this.d;
        if (ufbVar == null) {
            return;
        }
        float[] fArr = this.b0;
        fArr[0] = ufbVar.k0 / 2.0f;
        fArr[1] = ufbVar.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.c0 = fArr[0];
        this.d0 = fArr[1];
        ufb ufbVar2 = this.d;
        fArr[0] = ufbVar2.k0;
        fArr[1] = ufbVar2.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.e0 = (float) Math.toDegrees(Math.atan2(fArr[1] - this.d0, fArr[0] - this.c0));
        float f = fArr[0];
        float f2 = fArr[1];
        ufb ufbVar3 = this.d;
        fArr[0] = ufbVar3.k0 / 2.0f;
        fArr[1] = ufbVar3.l0;
        matrix.mapPoints(fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        boolean z;
        ufb ufbVar;
        us6 us6Var;
        if (this.T != null) {
            float f = 0.0f;
            if (this.h0) {
                Path path = new Path();
                RectF rectF = ul.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                path.addRoundRect(rectF, ul.M(12.0f), ul.M(12.0f), Path.Direction.CW);
                canvas.save();
                canvas.clipPath(path);
            }
            Drawable drawable = this.T;
            if (!(drawable instanceof em7) || ((em7) drawable).t != null) {
                f = this.Q.e(false, 1.0f);
            }
            Drawable drawable2 = this.S;
            if (drawable2 != null && f < 1.0f) {
                drawable2.setAlpha((int) ((1.0f - f) * 255.0f));
                ufb.j(canvas, this.S, getWidth(), getHeight());
            }
            this.T.setAlpha((int) (f * 255.0f));
            ufb.j(canvas, this.T, getWidth(), getHeight());
            if (this.h0) {
                canvas.restore();
            }
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.U);
        }
        o53 o53Var = this.B0;
        if (o53Var != null) {
            o53Var.d.b(canvas2, true);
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
                    canvas2.translate(ufbVar.k0 / 2.0f, ufbVar.l0 / 2.0f);
                    canvas2.rotate(-this.d.Q);
                    ufb ufbVar2 = this.d;
                    int i = ufbVar2.k0;
                    int i2 = ufbVar2.l0;
                    int i3 = ufbVar2.Q;
                    us6 us6Var2 = ufbVar2.m0;
                    if (((i3 + us6Var2.k) / 90) % 2 == 1) {
                        i2 = i;
                        i = i2;
                    }
                    float f2 = us6Var2.e;
                    float f3 = us6Var2.f;
                    float f4 = i;
                    float f5 = i2;
                    canvas2.clipRect(((-i) * f2) / 2.0f, ((-i2) * f3) / 2.0f, (f2 * f4) / 2.0f, (f3 * f5) / 2.0f);
                    float f6 = this.d.m0.c;
                    canvas2.scale(f6, f6);
                    us6 us6Var3 = this.d.m0;
                    canvas2.translate(us6Var3.a * f4, us6Var3.b * f5);
                    canvas2.rotate(this.d.m0.d + us6Var.k);
                    if (this.d.m0.l) {
                        canvas2.scale(-1.0f, 1.0f);
                    }
                    canvas2.rotate(this.d.Q);
                    ufb ufbVar3 = this.d;
                    canvas2.translate((-ufbVar3.k0) / 2.0f, (-ufbVar3.l0) / 2.0f);
                }
                Paint paint = this.R;
                paint.setAlpha((int) ((1.0f - d) * 255.0f));
                int width = this.a.getWidth();
                int height = this.a.getHeight();
                Rect rect = this.b;
                rect.set(0, 0, width, height);
                ufb ufbVar4 = this.d;
                int i4 = ufbVar4.k0;
                int i5 = ufbVar4.l0;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jt8.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ufb ufbVar;
        ufb ufbVar2;
        hmc hmcVar = this.n;
        if (view == hmcVar && (ufbVar2 = this.d) != null && ufbVar2.u) {
            return false;
        }
        if ((view == hmcVar || view == this.r) && (ufbVar = this.d) != null && ufbVar.m0 != null) {
            canvas.save();
            canvas.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
            canvas.concat(this.d.n0);
            ufb ufbVar3 = this.d;
            if (ufbVar3.m0 != null) {
                canvas.translate(ufbVar3.k0 / 2.0f, ufbVar3.l0 / 2.0f);
                canvas.rotate(-this.d.Q);
                ufb ufbVar4 = this.d;
                int i = ufbVar4.k0;
                int i2 = ufbVar4.l0;
                int i3 = ufbVar4.Q;
                us6 us6Var = ufbVar4.m0;
                if (((i3 + us6Var.k) / 90) % 2 == 1) {
                    i2 = i;
                    i = i2;
                }
                float f = us6Var.e;
                float f2 = us6Var.f;
                canvas.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (i * f) / 2.0f, (i2 * f2) / 2.0f);
                canvas.rotate(this.d.Q);
                ufb ufbVar5 = this.d;
                canvas.translate((-ufbVar5.k0) / 2.0f, (-ufbVar5.l0) / 2.0f);
            }
            canvas.concat(this.i0);
            canvas.scale(1.0f / (getWidth() / this.d.i0), 1.0f / (getHeight() / this.d.j0));
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void g(mkc mkcVar, View... viewArr) {
        hmc hmcVar;
        int M = (int) (ul.M(26.0f) * ul.p);
        int M2 = (int) (ul.M(30.33f) * ul.p);
        int M3 = (int) (ul.M(4.0f) * ul.p);
        ?? r5 = new Bitmap[viewArr.length];
        for (int i = 0; i < viewArr.length; i++) {
            View view = viewArr[i];
            if (view != null && view.getWidth() >= 0 && viewArr[i].getHeight() > 0) {
                View view2 = viewArr[i];
                if (view2 == this && (hmcVar = this.n) != null) {
                    r5[i] = hmcVar.getBitmap();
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
        Utilities.e.b(new iv2(M, M2, M3, r5, mkcVar, (byte) 1));
    }

    public int getContentHeight() {
        ufb ufbVar = this.d;
        if (ufbVar == null) {
            return 1;
        }
        return ufbVar.l0;
    }

    public int getContentWidth() {
        ufb ufbVar = this.d;
        if (ufbVar == null) {
            return 1;
        }
        return ufbVar.k0;
    }

    public long getCurrentPosition() {
        inc incVar = this.e;
        if (incVar != null) {
            return incVar.S();
        }
        inc incVar2 = this.y;
        if (incVar2 != null) {
            return incVar2.S();
        }
        inc incVar3 = this.E;
        if (incVar3 != null) {
            return incVar3.S();
        }
        return 0L;
    }

    public long getDuration() {
        ufb ufbVar = this.d;
        if (ufbVar != null) {
            double d = ufbVar.i;
            if (d >= 0.0d) {
                return (long) (d * 1000.0d);
            }
        }
        inc incVar = this.e;
        if (incVar != null && incVar.U() != -9223372036854775807L) {
            return this.e.U();
        }
        return 1L;
    }

    public int getOrientation() {
        ufb ufbVar = this.d;
        if (ufbVar == null) {
            return 0;
        }
        return ufbVar.Q;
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

    public hmc getTextureView() {
        return this.n;
    }

    public abstract void h();

    public final boolean i() {
        ufb ufbVar;
        if (this.F != null && (ufbVar = this.d) != null && ufbVar.v()) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        return !this.A0.contains(-9982);
    }

    public final void k(defpackage.ufb r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jt8.k(ufb):void");
    }

    public final void l(ufb ufbVar) {
        this.d = ufbVar;
        if (ufbVar == null) {
            setupImage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (ufbVar.K) {
            setupImage(ufbVar);
            if (ufbVar.A0 == 0 && ufbVar.B0 == 0) {
                ufbVar.y(new it8(this, (byte) 5));
            } else {
                r();
            }
        } else {
            setupImage(ufbVar);
            r();
        }
        a();
        u(ufbVar);
        q(ufbVar, false);
        s(ufbVar, null, false);
    }

    public final void m(long j) {
        inc incVar = this.e;
        if (incVar != null) {
            incVar.p0(j, false);
        } else if (i()) {
            this.F.m(j, false);
        } else {
            inc incVar2 = this.y;
            if (incVar2 != null) {
                incVar2.p0(j, false);
            } else {
                inc incVar3 = this.E;
                if (incVar3 != null) {
                    incVar3.p0(j, false);
                }
            }
        }
        w(true);
        y(true);
    }

    public final void n(ufb ufbVar, geb gebVar, long j) {
        this.d = ufbVar;
        if (ufbVar == null) {
            t(null, gebVar, j);
            setupImage(null);
            setupCollage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (ufbVar.v()) {
            setupImage(null);
            t(null, gebVar, j);
            setupCollage(ufbVar);
        } else if (ufbVar.K) {
            setupImage(ufbVar);
            setupCollage(null);
            t(ufbVar, gebVar, j);
            if (ufbVar.A0 == 0 && ufbVar.B0 == 0) {
                ufbVar.y(new it8(this, (byte) 0));
            } else {
                r();
            }
        } else {
            setupCollage(null);
            t(null, gebVar, 0L);
            setupImage(ufbVar);
            r();
        }
        a();
        u(ufbVar);
        q(ufbVar, false);
        s(ufbVar, null, false);
    }

    public final void o(TextureView textureView, rf8 rf8Var) {
        TextureView textureView2 = this.r;
        if (textureView2 != null) {
            removeView(textureView2);
            this.r = null;
        }
        this.s = rf8Var;
        this.r = textureView;
        if (rf8Var != null) {
            int i = this.V;
            int i2 = this.W;
            zi4 zi4Var = rf8Var.m0;
            if (zi4Var != null) {
                zi4Var.f(i, i2);
            } else {
                rf8Var.K0 = i;
                rf8Var.L0 = i2;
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

    public final void p(k97 k97Var) {
        long j;
        int maxCount;
        ufb ufbVar = this.d;
        if (ufbVar != null) {
            ufbVar.j = true;
            float f = 1.0f;
            if (k97Var != null) {
                int i = k97Var.K1;
                if (k97Var.k != null) {
                    TLRPC.Document F0 = k97Var.F0();
                    if (F0 != null && F0.id != 0) {
                        this.d.z = new TLRPC.TL_inputDocument();
                        TLRPC.InputDocument inputDocument = this.d.z;
                        inputDocument.id = F0.id;
                        inputDocument.file_reference = F0.file_reference;
                        inputDocument.access_hash = F0.access_hash;
                    }
                    int i2 = 0;
                    if (!TextUtils.isEmpty(k97Var.k.attachPath)) {
                        this.d.y = k97Var.k.attachPath;
                    } else {
                        df4.H(i);
                        File L = df4.L(F0, null, false, true);
                        if (L == null || !L.exists()) {
                            df4.H(i);
                            L = df4.L(F0, null, true, true);
                            if (L != null && L.exists()) {
                                this.d.y = L.getAbsolutePath();
                            } else {
                                ufb ufbVar2 = this.d;
                                ufbVar2.y = null;
                                ufbVar2.z = null;
                                ufbVar2.A = null;
                                ufbVar2.B = null;
                                ufbVar2.D = 0L;
                                ufbVar2.C = 0L;
                                ufbVar2.E = 0.0f;
                                ufbVar2.F = 1.0f;
                                return;
                            }
                        }
                        this.d.y = L.getAbsolutePath();
                    }
                    ufb ufbVar3 = this.d;
                    ufbVar3.A = null;
                    ufbVar3.B = null;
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
                    ufb ufbVar4 = this.d;
                    ufbVar4.D = 0L;
                    if (ufbVar4.K) {
                        ufbVar4.D = ufbVar4.Z * ((float) getDuration());
                    }
                    this.d.E = 0.0f;
                    if (i()) {
                        ArrayList arrayList2 = this.F.h;
                        int size2 = arrayList2.size();
                        while (i2 < size2) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            ufb ufbVar5 = ((en2) obj).n;
                            if (ufbVar5 != null && ufbVar5.K) {
                                j = this.F.getDuration();
                                break;
                            }
                        }
                    }
                    ufb ufbVar6 = this.d;
                    if (ufbVar6.K) {
                        j = getDuration();
                    } else {
                        j = ufbVar6.C;
                    }
                    e0c e0cVar = this.G;
                    if (e0cVar == null) {
                        maxCount = 1;
                    } else {
                        maxCount = e0cVar.getMaxCount();
                    }
                    ufb ufbVar7 = this.d;
                    if (ufbVar7.C != 0) {
                        f = Math.min(1.0f, ((float) Math.min(j, maxCount * 59000)) / ((float) this.d.C));
                    }
                    ufbVar7.F = f;
                }
            }
            ufbVar.y = null;
            ufbVar.z = null;
            ufbVar.A = null;
            ufbVar.B = null;
            ufbVar.D = 0L;
            ufbVar.C = 0L;
            ufbVar.E = 0.0f;
            ufbVar.F = 1.0f;
        }
        q(this.d, true);
    }

    public final void q(ufb ufbVar, boolean z) {
        boolean z2;
        String str;
        float f;
        float f2;
        float f3;
        inc incVar = this.E;
        if (incVar != null) {
            incVar.f0();
            this.E.l0();
            this.E = null;
        }
        if (ufbVar != null) {
            e0c e0cVar = this.G;
            boolean z3 = false;
            if (e0cVar != null) {
                String str2 = ufbVar.y;
                String str3 = ufbVar.A;
                String str4 = ufbVar.B;
                long j = ufbVar.C;
                long j2 = ufbVar.D;
                float f4 = ufbVar.E;
                float f5 = ufbVar.F;
                float f6 = ufbVar.G;
                if (!TextUtils.equals(e0cVar.P, str2)) {
                    xzb xzbVar = e0cVar.b0;
                    if (xzbVar != null) {
                        xzbVar.a();
                        e0cVar.b0 = null;
                        e0cVar.V = false;
                    }
                    e0cVar.P = str2;
                    e0cVar.p();
                }
                e0cVar.P = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                e0cVar.O = !isEmpty;
                if (isEmpty) {
                    e0cVar.Q = false;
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
                if (e0cVar.O) {
                    e0cVar.S = j;
                    e0cVar.R = j2 - (((float) j) * f4);
                    e0cVar.T = f4;
                    e0cVar.U = f5;
                    e0cVar.W = f6;
                    float f7 = 0.0f;
                    if (str != null) {
                        StaticLayout staticLayout = new StaticLayout(str, e0cVar.M0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        e0cVar.N0 = staticLayout;
                        if (staticLayout.getLineCount() > 0) {
                            f2 = e0cVar.N0.getLineWidth(0);
                        } else {
                            f2 = 0.0f;
                        }
                        e0cVar.O0 = f2;
                        if (e0cVar.N0.getLineCount() > 0) {
                            f3 = e0cVar.N0.getLineLeft(0);
                        } else {
                            f3 = 0.0f;
                        }
                        e0cVar.P0 = f3;
                    } else {
                        e0cVar.O0 = 0.0f;
                        e0cVar.N0 = null;
                    }
                    if (str4 != null) {
                        StaticLayout staticLayout2 = new StaticLayout(str4, e0cVar.Q0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        e0cVar.R0 = staticLayout2;
                        if (staticLayout2.getLineCount() > 0) {
                            f = e0cVar.R0.getLineWidth(0);
                        } else {
                            f = 0.0f;
                        }
                        e0cVar.S0 = f;
                        if (e0cVar.R0.getLineCount() > 0) {
                            f7 = e0cVar.R0.getLineLeft(0);
                        }
                        e0cVar.T0 = f7;
                    } else {
                        e0cVar.S0 = 0.0f;
                        e0cVar.R0 = null;
                    }
                }
                if (!z) {
                    z2 = true;
                    e0cVar.f0.f(e0cVar.O, true);
                } else {
                    z2 = true;
                }
                e0cVar.invalidate();
            } else {
                z2 = true;
            }
            if (ufbVar.y != null) {
                inc incVar2 = new inc();
                this.E = incVar2;
                incVar2.E = z2;
                incVar2.K = new xu4(this, (byte) 25);
                incVar2.i0(Uri.fromFile(new File(ufbVar.y)), "other");
                b();
                if (this.e != null && getDuration() > 0) {
                    long duration = ufbVar.Z * ((float) getDuration());
                    this.e.p0(duration, false);
                    this.G.setProgress(duration);
                }
                z2 = true;
                w(true);
            }
            kjb kjbVar = ((zib) this).D0;
            oib oibVar = kjbVar.w1;
            if (oibVar != null) {
                ufb ufbVar2 = kjbVar.L1;
                if (ufbVar2 != null && ufbVar2.y != null) {
                    z3 = z2;
                }
                oibVar.setHasAudio(z3);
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
            i = ul.q.y;
        }
        ufb ufbVar = this.d;
        int i2 = ufbVar.A0;
        Paint paint = this.U;
        if (i2 != 0 && ufbVar.B0 != 0) {
            float f = i;
            ufb ufbVar2 = this.d;
            int i3 = ufbVar2.A0;
            this.V = i3;
            int i4 = ufbVar2.B0;
            this.W = i4;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{i3, i4}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            hmc hmcVar = this.n;
            if (hmcVar != null) {
                int i5 = this.V;
                int i6 = this.W;
                zi4 zi4Var = hmcVar.b;
                if (zi4Var == null) {
                    hmcVar.n = i5;
                    hmcVar.r = i6;
                } else {
                    zi4Var.f(i5, i6);
                }
            }
            rf8 rf8Var = this.s;
            if (rf8Var != null) {
                int i7 = this.V;
                int i8 = this.W;
                zi4 zi4Var2 = rf8Var.m0;
                if (zi4Var2 != null) {
                    zi4Var2.f(i7, i8);
                } else {
                    rf8Var.K0 = i7;
                    rf8Var.L0 = i8;
                }
            }
        } else {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                new mr0(this, i, (byte) 3).a(tre.b(bitmap, true));
            } else {
                paint.setShader(null);
            }
        }
        invalidate();
    }

    public final void s(ufb ufbVar, rw9 rw9Var, boolean z) {
        inc incVar;
        if (ufbVar != null && ufbVar.o0 != null) {
            inc incVar2 = this.y;
            if (incVar2 != null) {
                incVar2.l0();
                this.y = null;
            }
            inc incVar3 = new inc();
            this.y = incVar3;
            incVar3.E = true;
            incVar3.K = new cp8(this, (byte) 1);
            this.y.i0(Uri.fromFile(ufbVar.o0), "other");
            b();
            this.x = rw9Var;
            if (rw9Var != null && (incVar = this.y) != null) {
                incVar.z0(rw9Var.w0);
            }
            this.G.n(ufbVar.o0.getAbsolutePath(), ufbVar.q0, ufbVar.r0, ufbVar.s0, ufbVar.t0, ufbVar.u0, z);
            y(true);
            return;
        }
        inc incVar4 = this.y;
        if (incVar4 != null) {
            incVar4.f0();
            this.y.l0();
            this.y = null;
        }
        e0c e0cVar = this.G;
        if (e0cVar != null) {
            e0cVar.setRoundNull(z);
        }
        this.x = null;
        ul.r(this.L);
    }

    public void set(ufb ufbVar) {
        n(ufbVar, null, 0L);
    }

    public void setAllowCropping(boolean z) {
        this.l0 = z;
    }

    public void setCollageView(fn2 fn2Var) {
        this.F = fn2Var;
    }

    public void setCropEditorDrawing(o53 o53Var) {
        if (this.B0 != o53Var) {
            this.B0 = o53Var;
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

    public void setVideoTimelineView(e0c e0cVar) {
        this.G = e0cVar;
        if (e0cVar != null) {
            e0cVar.setDelegate(new pm4(this));
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            set(null);
        }
    }

    public final void t(ufb ufbVar, geb gebVar, long j) {
        wm0 wm0Var;
        boolean z;
        ArrayList arrayList;
        bn0 bn0Var;
        float f = 0.0f;
        if (ufbVar != null && !ufbVar.v()) {
            inc incVar = this.e;
            if (incVar != null) {
                incVar.l0();
                this.e = null;
            }
            inc incVar2 = new inc();
            this.e = incVar2;
            incVar2.E = true;
            incVar2.K = new uo3((ViewGroup) this, (Object) ufbVar, (Object) new Runnable[]{gebVar}, (byte) 25);
            hmc hmcVar = this.n;
            if (hmcVar != null) {
                hmcVar.clearAnimation();
                hmc hmcVar2 = this.n;
                zi4 zi4Var = hmcVar2.b;
                if (zi4Var != null) {
                    zi4Var.postRunnable(new xi4(zi4Var, (byte) 0));
                }
                hmcVar2.a = null;
                removeView(this.n);
                this.n = null;
            }
            this.n = new hmc(this.e, getContext());
            this.H.e();
            hmc hmcVar3 = this.n;
            if (ufbVar.u) {
                wm0Var = null;
            } else {
                wm0Var = this.H;
            }
            hmcVar3.s = wm0Var;
            zi4 zi4Var2 = hmcVar3.b;
            if (zi4Var2 != null && (bn0Var = zi4Var2.J) != null) {
                wm0 wm0Var2 = bn0Var.t;
                if (wm0Var2 != null && wm0Var2.m != null) {
                    wm0Var2.m = null;
                }
                bn0Var.t = wm0Var;
                if (wm0Var != null && wm0Var.m != bn0Var) {
                    wm0Var.m = bn0Var;
                    wm0Var.d();
                }
            }
            this.n.setOpaque(false);
            a();
            r10 r10Var = this.I;
            if (r10Var != null && r10Var.g) {
                r10Var.a(this.n);
            } else {
                hmc hmcVar4 = this.n;
                if (gebVar != null) {
                    f = 1.0f;
                }
                hmcVar4.setAlpha(f);
                addView(this.n, n0f.e(-2, -2, 51));
            }
            cn7 cn7Var = new cn7(this, (byte) 17);
            tfb tfbVar = ufbVar.d1;
            if (tfbVar != null) {
                cn7Var.a(tfbVar);
            } else if (ufbVar.K && Build.VERSION.SDK_INT >= 24) {
                Utilities.e.b(new qfb(ufbVar, cn7Var, (byte) 1));
            } else {
                ?? obj = new Object();
                ufbVar.d1 = obj;
                cn7Var.a(obj);
            }
            File file = ufbVar.Z0;
            if (file == null) {
                file = ufbVar.L;
            }
            this.e.i0(Uri.fromFile(file), "other");
            this.e.t0(this.A0.isEmpty());
            this.e.r0(true);
            if (ufbVar.h) {
                j = (ufbVar.Z * ((float) ufbVar.h0)) + ((float) j);
            }
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i > 0) {
                this.e.p0(j, false);
            }
            b();
            w(true);
            if (ufbVar.u && (arrayList = ufbVar.v) != null && arrayList.size() == 1 && ((k97) ufbVar.v.get(0)).D == 5) {
                z = true;
            } else {
                z = false;
            }
            e0c e0cVar = this.G;
            File file2 = ufbVar.Z0;
            if (file2 == null) {
                file2 = ufbVar.L;
            }
            e0cVar.o(z, file2.getAbsolutePath(), getDuration(), ufbVar.P);
            this.G.setVideoLeft(ufbVar.Z);
            this.G.setVideoRight(ufbVar.a0);
            e0c e0cVar2 = this.G;
            if (e0cVar2 != null && i > 0) {
                e0cVar2.setProgress(j);
                return;
            }
            return;
        }
        inc incVar3 = this.e;
        if (incVar3 != null) {
            incVar3.f0();
            this.e.l0();
            this.e = null;
        }
        r10 r10Var2 = this.I;
        if (r10Var2 != null && r10Var2.g) {
            r10Var2.a(null);
        } else {
            hmc hmcVar5 = this.n;
            if (hmcVar5 != null) {
                hmcVar5.clearAnimation();
                this.n.animate().alpha(0.0f).withEndAction(new it8(this, (byte) 6)).start();
            }
        }
        e0c e0cVar3 = this.G;
        if (e0cVar3 != null) {
            e0cVar3.o(false, null, 1L, 0.0f);
        }
        ul.r(this.L);
        if (gebVar != null) {
            ul.e3(gebVar);
        }
    }

    public final void u(ufb ufbVar) {
        Drawable drawable = this.T;
        this.S = drawable;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        if (ufbVar == null) {
            this.T = null;
            return;
        }
        long j = ufbVar.z0;
        if (j != Long.MIN_VALUE) {
            Drawable d = d(this.T, ufbVar.a, j, ufbVar.y0);
            ufbVar.x0 = d;
            this.T = d;
            if (this.S != d) {
                this.S = null;
            }
            if (d != null) {
                d.setCallback(this);
            }
            wm0 wm0Var = this.H;
            if (wm0Var != null) {
                Drawable drawable2 = this.T;
                if (drawable2 != null) {
                    if (drawable2 instanceof BitmapDrawable) {
                        wm0Var.f(((BitmapDrawable) drawable2).getBitmap(), false);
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
                        wm0Var.f(createBitmap, true);
                    }
                } else {
                    wm0Var.f(null, false);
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
        ufb ufbVar;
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
                f = s1f.a(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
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
                float width = ufbVar.i0 / getWidth();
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
                                ul.Y3(this);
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
                                ul.Y3(this);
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
                        kjb kjbVar = ((zib) this).D0;
                        kjbVar.p1.a(true, false, kjbVar.j0);
                        kjbVar.p1.b(kjbVar.d1.getText());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jt8.w(boolean):void");
    }

    public final void x(int i, boolean z) {
        HashSet hashSet = this.A0;
        if (z) {
            hashSet.add(Integer.valueOf(i));
        } else {
            hashSet.remove(Integer.valueOf(i));
        }
        inc incVar = this.e;
        if (incVar != null) {
            incVar.t0(hashSet.isEmpty());
        }
        fn2 fn2Var = this.F;
        if (fn2Var != null) {
            fn2Var.setPlaying(hashSet.isEmpty());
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
                rw9 rw9Var = this.x;
                if (rw9Var != null && !rw9Var.D0) {
                    rw9Var.D0 = true;
                    rw9Var.E0.f(true, true);
                    rw9Var.invalidate();
                }
                long S2 = this.y.S();
                if (z && this.y.U() != -9223372036854775807L) {
                    float U = ((float) S2) / ((float) this.y.U());
                    ufb ufbVar = this.d;
                    if ((U < ufbVar.s0 || U > ufbVar.t0) && System.currentTimeMillis() - this.K > 500) {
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
            ufb ufbVar2 = this.d;
            float f2 = ufbVar2.t0;
            float f3 = ufbVar2.s0;
            long j = (f2 - f3) * ((float) ufbVar2.q0);
            long j2 = ufbVar2.r0;
            if (S >= j2 && S <= j + j2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!c0 || !z2) {
                z3 = false;
            }
            long j3 = (S - j2) + (f3 * f);
            rw9 rw9Var2 = this.x;
            if (rw9Var2 != null && rw9Var2.D0 != z2) {
                rw9Var2.D0 = z2;
                rw9Var2.invalidate();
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
