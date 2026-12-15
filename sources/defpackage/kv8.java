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
public abstract class kv8 extends FrameLayout {
    public static final int C0 = 0;
    public final HashSet A0;
    public g63 B0;
    public vpc E;
    public wn2 F;
    public u2c G;
    public final cn0 H;
    public final v10 I;
    public long J;
    public long K;
    public final iv8 L;
    public final iv8 M;
    public final iv8 N;
    public gkb O;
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
    public gib d;
    public float d0;
    public vpc e;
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
    public voc n;
    public final PointF n0;
    public float o0;
    public double p0;
    public boolean q0;
    public TextureView r;
    public boolean r0;
    public sh8 s;
    public boolean s0;
    public final Matrix t0;
    public final Matrix u0;
    public float v0;
    public gkb w;
    public boolean w0;
    public oy9 x;
    public boolean x0;
    public vpc y;
    public long y0;
    public Runnable z0;

    public kv8(Activity activity, cn0 cn0Var, v10 v10Var) {
        super(activity);
        this.b = new Rect();
        this.c = new Rect();
        Paint paint = new Paint(1);
        new iv8(this, (byte) 1);
        this.L = new iv8(this, (byte) 2);
        this.M = new iv8(this, (byte) 3);
        this.N = new iv8(this, (byte) 4);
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
            TLRPC.UserFull Y1 = mj7.s1(i).Y1(j);
            if (Y1 != null) {
                wallPaper = Y1.wallpaper;
            }
        } else {
            TLRPC.ChatFull N0 = mj7.s1(i).N0(-j);
            if (N0 != null) {
                wallPaper = N0.wallpaper;
            }
        }
        return e(drawable, i, wallPaper, z);
    }

    public static android.graphics.drawable.Drawable e(android.graphics.drawable.Drawable r5, int r6, org.telegram.tgnet.TLRPC.WallPaper r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kv8.e(android.graphics.drawable.Drawable, int, org.telegram.tgnet.TLRPC$WallPaper, boolean):android.graphics.drawable.Drawable");
    }

    public static Drawable f(int i, final f24 f24Var, final boolean z) {
        if (f24Var.l()) {
            eyb.F(f24.d(z), f24Var.g(i, z ? 1 : 0), ((e24) f24Var.f.get(z ? 1 : 0)).g, 0, false);
            return new ColorDrawable(-16777216);
        }
        SparseIntArray g = f24Var.g(i, z ? 1 : 0);
        int i2 = eyb.ye;
        int i3 = g.get(i2, eyb.v0(null, i2, false));
        int i4 = eyb.ze;
        int i5 = g.get(i4, eyb.v0(null, i4, false));
        int i6 = eyb.Ae;
        int i7 = g.get(i6, eyb.v0(null, i6, false));
        int i8 = eyb.Be;
        int i9 = g.get(i8, eyb.v0(null, i8, false));
        final yn7 yn7Var = new yn7();
        yn7Var.v(f24Var.j(z ? 1 : 0).settings.intensity, yn7Var.t);
        yn7Var.q(true, i3, i5, i7, i9);
        yn7Var.x(0);
        final int f = yn7Var.f();
        f24Var.n(z ? 1 : 0, new ResultCallback() {
            @Override
            public final void onComplete(Object obj) {
                Pair pair = (Pair) obj;
                if (pair != null) {
                    long longValue = ((Long) pair.first).longValue();
                    Bitmap bitmap = ((z5d) pair.second).a;
                    f24 f24Var2 = f24.this;
                    if (longValue == f24Var2.h(z ? 1 : 0) && bitmap != null) {
                        int i10 = f24Var2.j(z ? 1 : 0).settings.intensity;
                        yn7 yn7Var2 = yn7Var;
                        yn7Var2.v(i10, bitmap);
                        yn7Var2.w(f);
                        yn7Var2.u(1.0f);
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
        return yn7Var;
    }

    private void setupCollage(gib gibVar) {
        ArrayList<gib> arrayList;
        u2c u2cVar = this.G;
        if (u2cVar != null) {
            if (gibVar != null) {
                arrayList = gibVar.T;
            } else {
                arrayList = null;
            }
            u2cVar.setCollage(arrayList);
        }
    }

    private void setupImage(gib gibVar) {
        Utilities.g.b(new fl8(this, gibVar, (byte) 10));
    }

    public abstract void a();

    public final void b() {
        float f;
        float f2;
        vpc vpcVar = this.e;
        float f3 = 0.0f;
        if (vpcVar != null) {
            if (!this.P) {
                gib gibVar = this.d;
                if (gibVar != null) {
                    if (!gibVar.Y) {
                        f2 = gibVar.P;
                    }
                } else {
                    f2 = 1.0f;
                }
                vpcVar.A0(f2);
            }
            f2 = 0.0f;
            vpcVar.A0(f2);
        }
        vpc vpcVar2 = this.y;
        if (vpcVar2 != null) {
            if (this.P) {
                f = 0.0f;
            } else {
                gib gibVar2 = this.d;
                if (gibVar2 != null) {
                    f = gibVar2.u0;
                } else {
                    f = 1.0f;
                }
            }
            vpcVar2.A0(f);
        }
        vpc vpcVar3 = this.E;
        if (vpcVar3 != null) {
            if (!this.P) {
                gib gibVar3 = this.d;
                if (gibVar3 != null) {
                    f3 = gibVar3.G;
                } else {
                    f3 = 1.0f;
                }
            }
            vpcVar3.A0(f3);
        }
        wn2 wn2Var = this.F;
        if (wn2Var != null) {
            wn2Var.setMuted(this.P);
        }
    }

    public final void c(Matrix matrix) {
        gib gibVar = this.d;
        if (gibVar == null) {
            return;
        }
        float[] fArr = this.b0;
        fArr[0] = gibVar.k0 / 2.0f;
        fArr[1] = gibVar.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.c0 = fArr[0];
        this.d0 = fArr[1];
        gib gibVar2 = this.d;
        fArr[0] = gibVar2.k0;
        fArr[1] = gibVar2.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.e0 = (float) Math.toDegrees(Math.atan2(fArr[1] - this.d0, fArr[0] - this.c0));
        float f = fArr[0];
        float f2 = fArr[1];
        gib gibVar3 = this.d;
        fArr[0] = gibVar3.k0 / 2.0f;
        fArr[1] = gibVar3.l0;
        matrix.mapPoints(fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        boolean z;
        gib gibVar;
        lu6 lu6Var;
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
            if (!(drawable instanceof yn7) || ((yn7) drawable).t != null) {
                f = this.Q.e(false, 1.0f);
            }
            Drawable drawable2 = this.S;
            if (drawable2 != null && f < 1.0f) {
                drawable2.setAlpha((int) ((1.0f - f) * 255.0f));
                gib.j(canvas, this.S, getWidth(), getHeight());
            }
            this.T.setAlpha((int) (f * 255.0f));
            gib.j(canvas, this.T, getWidth(), getHeight());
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
                    canvas2.translate(gibVar.k0 / 2.0f, gibVar.l0 / 2.0f);
                    canvas2.rotate(-this.d.Q);
                    gib gibVar2 = this.d;
                    int i = gibVar2.k0;
                    int i2 = gibVar2.l0;
                    int i3 = gibVar2.Q;
                    lu6 lu6Var2 = gibVar2.m0;
                    if (((i3 + lu6Var2.k) / 90) % 2 == 1) {
                        i2 = i;
                        i = i2;
                    }
                    float f2 = lu6Var2.e;
                    float f3 = lu6Var2.f;
                    float f4 = i;
                    float f5 = i2;
                    canvas2.clipRect(((-i) * f2) / 2.0f, ((-i2) * f3) / 2.0f, (f2 * f4) / 2.0f, (f3 * f5) / 2.0f);
                    float f6 = this.d.m0.c;
                    canvas2.scale(f6, f6);
                    lu6 lu6Var3 = this.d.m0;
                    canvas2.translate(lu6Var3.a * f4, lu6Var3.b * f5);
                    canvas2.rotate(this.d.m0.d + lu6Var.k);
                    if (this.d.m0.l) {
                        canvas2.scale(-1.0f, 1.0f);
                    }
                    canvas2.rotate(this.d.Q);
                    gib gibVar3 = this.d;
                    canvas2.translate((-gibVar3.k0) / 2.0f, (-gibVar3.l0) / 2.0f);
                }
                Paint paint = this.R;
                paint.setAlpha((int) ((1.0f - d) * 255.0f));
                int width = this.a.getWidth();
                int height = this.a.getHeight();
                Rect rect = this.b;
                rect.set(0, 0, width, height);
                gib gibVar4 = this.d;
                int i4 = gibVar4.k0;
                int i5 = gibVar4.l0;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kv8.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        gib gibVar;
        gib gibVar2;
        voc vocVar = this.n;
        if (view == vocVar && (gibVar2 = this.d) != null && gibVar2.u) {
            return false;
        }
        if ((view == vocVar || view == this.r) && (gibVar = this.d) != null && gibVar.m0 != null) {
            canvas.save();
            canvas.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
            canvas.concat(this.d.n0);
            gib gibVar3 = this.d;
            if (gibVar3.m0 != null) {
                canvas.translate(gibVar3.k0 / 2.0f, gibVar3.l0 / 2.0f);
                canvas.rotate(-this.d.Q);
                gib gibVar4 = this.d;
                int i = gibVar4.k0;
                int i2 = gibVar4.l0;
                int i3 = gibVar4.Q;
                lu6 lu6Var = gibVar4.m0;
                if (((i3 + lu6Var.k) / 90) % 2 == 1) {
                    i2 = i;
                    i = i2;
                }
                float f = lu6Var.e;
                float f2 = lu6Var.f;
                canvas.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (i * f) / 2.0f, (i2 * f2) / 2.0f);
                canvas.rotate(this.d.Q);
                gib gibVar5 = this.d;
                canvas.translate((-gibVar5.k0) / 2.0f, (-gibVar5.l0) / 2.0f);
            }
            canvas.concat(this.i0);
            canvas.scale(1.0f / (getWidth() / this.d.i0), 1.0f / (getHeight() / this.d.j0));
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void g(zmc zmcVar, View... viewArr) {
        voc vocVar;
        int M = (int) (bm.M(26.0f) * bm.p);
        int M2 = (int) (bm.M(30.33f) * bm.p);
        int M3 = (int) (bm.M(4.0f) * bm.p);
        ?? r5 = new Bitmap[viewArr.length];
        for (int i = 0; i < viewArr.length; i++) {
            View view = viewArr[i];
            if (view != null && view.getWidth() >= 0 && viewArr[i].getHeight() > 0) {
                View view2 = viewArr[i];
                if (view2 == this && (vocVar = this.n) != null) {
                    r5[i] = vocVar.getBitmap();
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
        Utilities.e.b(new yv2(M, M2, M3, r5, zmcVar, (byte) 1));
    }

    public int getContentHeight() {
        gib gibVar = this.d;
        if (gibVar == null) {
            return 1;
        }
        return gibVar.l0;
    }

    public int getContentWidth() {
        gib gibVar = this.d;
        if (gibVar == null) {
            return 1;
        }
        return gibVar.k0;
    }

    public long getCurrentPosition() {
        vpc vpcVar = this.e;
        if (vpcVar != null) {
            return vpcVar.S();
        }
        vpc vpcVar2 = this.y;
        if (vpcVar2 != null) {
            return vpcVar2.S();
        }
        vpc vpcVar3 = this.E;
        if (vpcVar3 != null) {
            return vpcVar3.S();
        }
        return 0L;
    }

    public long getDuration() {
        gib gibVar = this.d;
        if (gibVar != null) {
            double d = gibVar.i;
            if (d >= 0.0d) {
                return (long) (d * 1000.0d);
            }
        }
        vpc vpcVar = this.e;
        if (vpcVar != null && vpcVar.U() != -9223372036854775807L) {
            return this.e.U();
        }
        return 1L;
    }

    public int getOrientation() {
        gib gibVar = this.d;
        if (gibVar == null) {
            return 0;
        }
        return gibVar.Q;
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

    public voc getTextureView() {
        return this.n;
    }

    public abstract void h();

    public final boolean i() {
        gib gibVar;
        if (this.F != null && (gibVar = this.d) != null && gibVar.v()) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        return !this.A0.contains(-9982);
    }

    public final void k(defpackage.gib r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kv8.k(gib):void");
    }

    public final void l(gib gibVar) {
        this.d = gibVar;
        if (gibVar == null) {
            setupImage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (gibVar.K) {
            setupImage(gibVar);
            if (gibVar.A0 == 0 && gibVar.B0 == 0) {
                gibVar.y(new hl8((mlb) this, (byte) 17));
            } else {
                r();
            }
        } else {
            setupImage(gibVar);
            r();
        }
        a();
        u(gibVar);
        q(gibVar, false);
        s(gibVar, null, false);
    }

    public final void m(long j) {
        vpc vpcVar = this.e;
        if (vpcVar != null) {
            vpcVar.p0(j, false);
        } else if (i()) {
            this.F.m(j, false);
        } else {
            vpc vpcVar2 = this.y;
            if (vpcVar2 != null) {
                vpcVar2.p0(j, false);
            } else {
                vpc vpcVar3 = this.E;
                if (vpcVar3 != null) {
                    vpcVar3.p0(j, false);
                }
            }
        }
        w(true);
        y(true);
    }

    public final void n(gib gibVar, teb tebVar, long j) {
        this.d = gibVar;
        if (gibVar == null) {
            t(null, tebVar, j);
            setupImage(null);
            setupCollage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (gibVar.v()) {
            setupImage(null);
            t(null, tebVar, j);
            setupCollage(gibVar);
        } else if (gibVar.K) {
            setupImage(gibVar);
            setupCollage(null);
            t(gibVar, tebVar, j);
            if (gibVar.A0 == 0 && gibVar.B0 == 0) {
                gibVar.y(new iv8(this, (byte) 0));
            } else {
                r();
            }
        } else {
            setupCollage(null);
            t(null, tebVar, 0L);
            setupImage(gibVar);
            r();
        }
        a();
        u(gibVar);
        q(gibVar, false);
        s(gibVar, null, false);
    }

    public final void o(TextureView textureView, sh8 sh8Var) {
        TextureView textureView2 = this.r;
        if (textureView2 != null) {
            removeView(textureView2);
            this.r = null;
        }
        this.s = sh8Var;
        this.r = textureView;
        if (sh8Var != null) {
            int i = this.V;
            int i2 = this.W;
            sj4 sj4Var = sh8Var.m0;
            if (sj4Var != null) {
                sj4Var.f(i, i2);
            } else {
                sh8Var.K0 = i;
                sh8Var.L0 = i2;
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

    public final void p(bb7 bb7Var) {
        long j;
        int maxCount;
        gib gibVar = this.d;
        if (gibVar != null) {
            gibVar.j = true;
            float f = 1.0f;
            if (bb7Var != null) {
                int i = bb7Var.K1;
                if (bb7Var.k != null) {
                    TLRPC.Document F0 = bb7Var.F0();
                    if (F0 != null && F0.id != 0) {
                        this.d.z = new TLRPC.TL_inputDocument();
                        TLRPC.InputDocument inputDocument = this.d.z;
                        inputDocument.id = F0.id;
                        inputDocument.file_reference = F0.file_reference;
                        inputDocument.access_hash = F0.access_hash;
                    }
                    int i2 = 0;
                    if (!TextUtils.isEmpty(bb7Var.k.attachPath)) {
                        this.d.y = bb7Var.k.attachPath;
                    } else {
                        xf4.H(i);
                        File L = xf4.L(F0, null, false, true);
                        if (L == null || !L.exists()) {
                            xf4.H(i);
                            L = xf4.L(F0, null, true, true);
                            if (L != null && L.exists()) {
                                this.d.y = L.getAbsolutePath();
                            } else {
                                gib gibVar2 = this.d;
                                gibVar2.y = null;
                                gibVar2.z = null;
                                gibVar2.A = null;
                                gibVar2.B = null;
                                gibVar2.D = 0L;
                                gibVar2.C = 0L;
                                gibVar2.E = 0.0f;
                                gibVar2.F = 1.0f;
                                return;
                            }
                        }
                        this.d.y = L.getAbsolutePath();
                    }
                    gib gibVar3 = this.d;
                    gibVar3.A = null;
                    gibVar3.B = null;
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
                    gib gibVar4 = this.d;
                    gibVar4.D = 0L;
                    if (gibVar4.K) {
                        gibVar4.D = gibVar4.Z * ((float) getDuration());
                    }
                    this.d.E = 0.0f;
                    if (i()) {
                        ArrayList arrayList2 = this.F.h;
                        int size2 = arrayList2.size();
                        while (i2 < size2) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            gib gibVar5 = ((vn2) obj).n;
                            if (gibVar5 != null && gibVar5.K) {
                                j = this.F.getDuration();
                                break;
                            }
                        }
                    }
                    gib gibVar6 = this.d;
                    if (gibVar6.K) {
                        j = getDuration();
                    } else {
                        j = gibVar6.C;
                    }
                    u2c u2cVar = this.G;
                    if (u2cVar == null) {
                        maxCount = 1;
                    } else {
                        maxCount = u2cVar.getMaxCount();
                    }
                    gib gibVar7 = this.d;
                    if (gibVar7.C != 0) {
                        f = Math.min(1.0f, ((float) Math.min(j, maxCount * 59000)) / ((float) this.d.C));
                    }
                    gibVar7.F = f;
                }
            }
            gibVar.y = null;
            gibVar.z = null;
            gibVar.A = null;
            gibVar.B = null;
            gibVar.D = 0L;
            gibVar.C = 0L;
            gibVar.E = 0.0f;
            gibVar.F = 1.0f;
        }
        q(this.d, true);
    }

    public final void q(gib gibVar, boolean z) {
        boolean z2;
        String str;
        float f;
        float f2;
        float f3;
        vpc vpcVar = this.E;
        if (vpcVar != null) {
            vpcVar.f0();
            this.E.l0();
            this.E = null;
        }
        if (gibVar != null) {
            u2c u2cVar = this.G;
            boolean z3 = false;
            if (u2cVar != null) {
                String str2 = gibVar.y;
                String str3 = gibVar.A;
                String str4 = gibVar.B;
                long j = gibVar.C;
                long j2 = gibVar.D;
                float f4 = gibVar.E;
                float f5 = gibVar.F;
                float f6 = gibVar.G;
                if (!TextUtils.equals(u2cVar.P, str2)) {
                    n2c n2cVar = u2cVar.b0;
                    if (n2cVar != null) {
                        n2cVar.a();
                        u2cVar.b0 = null;
                        u2cVar.V = false;
                    }
                    u2cVar.P = str2;
                    u2cVar.p();
                }
                u2cVar.P = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                u2cVar.O = !isEmpty;
                if (isEmpty) {
                    u2cVar.Q = false;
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
                if (u2cVar.O) {
                    u2cVar.S = j;
                    u2cVar.R = j2 - (((float) j) * f4);
                    u2cVar.T = f4;
                    u2cVar.U = f5;
                    u2cVar.W = f6;
                    float f7 = 0.0f;
                    if (str != null) {
                        StaticLayout staticLayout = new StaticLayout(str, u2cVar.M0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        u2cVar.N0 = staticLayout;
                        if (staticLayout.getLineCount() > 0) {
                            f2 = u2cVar.N0.getLineWidth(0);
                        } else {
                            f2 = 0.0f;
                        }
                        u2cVar.O0 = f2;
                        if (u2cVar.N0.getLineCount() > 0) {
                            f3 = u2cVar.N0.getLineLeft(0);
                        } else {
                            f3 = 0.0f;
                        }
                        u2cVar.P0 = f3;
                    } else {
                        u2cVar.O0 = 0.0f;
                        u2cVar.N0 = null;
                    }
                    if (str4 != null) {
                        StaticLayout staticLayout2 = new StaticLayout(str4, u2cVar.Q0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        u2cVar.R0 = staticLayout2;
                        if (staticLayout2.getLineCount() > 0) {
                            f = u2cVar.R0.getLineWidth(0);
                        } else {
                            f = 0.0f;
                        }
                        u2cVar.S0 = f;
                        if (u2cVar.R0.getLineCount() > 0) {
                            f7 = u2cVar.R0.getLineLeft(0);
                        }
                        u2cVar.T0 = f7;
                    } else {
                        u2cVar.S0 = 0.0f;
                        u2cVar.R0 = null;
                    }
                }
                if (!z) {
                    z2 = true;
                    u2cVar.f0.f(u2cVar.O, true);
                } else {
                    z2 = true;
                }
                u2cVar.invalidate();
            } else {
                z2 = true;
            }
            if (gibVar.y != null) {
                vpc vpcVar2 = new vpc();
                this.E = vpcVar2;
                vpcVar2.E = z2;
                vpcVar2.K = new yl4(this, (byte) 29);
                vpcVar2.i0(Uri.fromFile(new File(gibVar.y)), "other");
                b();
                if (this.e != null && getDuration() > 0) {
                    long duration = gibVar.Z * ((float) getDuration());
                    this.e.p0(duration, false);
                    this.G.setProgress(duration);
                }
                z2 = true;
                w(true);
            }
            xlb xlbVar = ((mlb) this).D0;
            blb blbVar = xlbVar.w1;
            if (blbVar != null) {
                gib gibVar2 = xlbVar.L1;
                if (gibVar2 != null && gibVar2.y != null) {
                    z3 = z2;
                }
                blbVar.setHasAudio(z3);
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
        gib gibVar = this.d;
        int i2 = gibVar.A0;
        Paint paint = this.U;
        if (i2 != 0 && gibVar.B0 != 0) {
            float f = i;
            gib gibVar2 = this.d;
            int i3 = gibVar2.A0;
            this.V = i3;
            int i4 = gibVar2.B0;
            this.W = i4;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{i3, i4}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            voc vocVar = this.n;
            if (vocVar != null) {
                int i5 = this.V;
                int i6 = this.W;
                sj4 sj4Var = vocVar.b;
                if (sj4Var == null) {
                    vocVar.n = i5;
                    vocVar.r = i6;
                } else {
                    sj4Var.f(i5, i6);
                }
            }
            sh8 sh8Var = this.s;
            if (sh8Var != null) {
                int i7 = this.V;
                int i8 = this.W;
                sj4 sj4Var2 = sh8Var.m0;
                if (sj4Var2 != null) {
                    sj4Var2.f(i7, i8);
                } else {
                    sh8Var.K0 = i7;
                    sh8Var.L0 = i8;
                }
            }
        } else {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                new sr0(this, i, (byte) 4).a(nue.b(bitmap, true));
            } else {
                paint.setShader(null);
            }
        }
        invalidate();
    }

    public final void s(gib gibVar, oy9 oy9Var, boolean z) {
        vpc vpcVar;
        if (gibVar != null && gibVar.o0 != null) {
            vpc vpcVar2 = this.y;
            if (vpcVar2 != null) {
                vpcVar2.l0();
                this.y = null;
            }
            vpc vpcVar3 = new vpc();
            this.y = vpcVar3;
            vpcVar3.E = true;
            vpcVar3.K = new jv8(this, (byte) 0);
            this.y.i0(Uri.fromFile(gibVar.o0), "other");
            b();
            this.x = oy9Var;
            if (oy9Var != null && (vpcVar = this.y) != null) {
                vpcVar.z0(oy9Var.w0);
            }
            this.G.n(gibVar.o0.getAbsolutePath(), gibVar.q0, gibVar.r0, gibVar.s0, gibVar.t0, gibVar.u0, z);
            y(true);
            return;
        }
        vpc vpcVar4 = this.y;
        if (vpcVar4 != null) {
            vpcVar4.f0();
            this.y.l0();
            this.y = null;
        }
        u2c u2cVar = this.G;
        if (u2cVar != null) {
            u2cVar.setRoundNull(z);
        }
        this.x = null;
        bm.r(this.L);
    }

    public void set(gib gibVar) {
        n(gibVar, null, 0L);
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

    public void setVideoTimelineView(u2c u2cVar) {
        this.G = u2cVar;
        if (u2cVar != null) {
            u2cVar.setDelegate(new w64(this));
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            set(null);
        }
    }

    public final void t(gib gibVar, teb tebVar, long j) {
        cn0 cn0Var;
        long j2;
        boolean z;
        ArrayList arrayList;
        hn0 hn0Var;
        float f = 0.0f;
        if (gibVar != null && !gibVar.v()) {
            vpc vpcVar = this.e;
            if (vpcVar != null) {
                vpcVar.l0();
                this.e = null;
            }
            vpc vpcVar2 = new vpc();
            this.e = vpcVar2;
            vpcVar2.E = true;
            vpcVar2.K = new lp3(this, gibVar, new Runnable[]{tebVar}, false, (byte) 26);
            voc vocVar = this.n;
            if (vocVar != null) {
                vocVar.clearAnimation();
                voc vocVar2 = this.n;
                sj4 sj4Var = vocVar2.b;
                if (sj4Var != null) {
                    sj4Var.postRunnable(new qj4(sj4Var, (byte) 0));
                }
                vocVar2.a = null;
                removeView(this.n);
                this.n = null;
            }
            this.n = new voc(this.e, getContext());
            this.H.e();
            voc vocVar3 = this.n;
            if (gibVar.u) {
                cn0Var = null;
            } else {
                cn0Var = this.H;
            }
            vocVar3.s = cn0Var;
            sj4 sj4Var2 = vocVar3.b;
            if (sj4Var2 != null && (hn0Var = sj4Var2.J) != null) {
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
                voc vocVar4 = this.n;
                if (tebVar != null) {
                    f = 1.0f;
                }
                vocVar4.setAlpha(f);
                addView(this.n, j3f.e(-2, -2, 51));
            }
            mb7 mb7Var = new mb7(this, (byte) 19);
            fib fibVar = gibVar.d1;
            if (fibVar != null) {
                mb7Var.a(fibVar);
            } else if (gibVar.K && Build.VERSION.SDK_INT >= 24) {
                Utilities.e.b(new cib(gibVar, mb7Var, (byte) 1));
            } else {
                ?? obj = new Object();
                gibVar.d1 = obj;
                mb7Var.a(obj);
            }
            File file = gibVar.Z0;
            if (file == null) {
                file = gibVar.L;
            }
            this.e.i0(Uri.fromFile(file), "other");
            this.e.t0(this.A0.isEmpty());
            this.e.r0(true);
            if (gibVar.h) {
                j2 = (gibVar.Z * ((float) gibVar.h0)) + ((float) j);
            } else {
                j2 = j;
            }
            int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i > 0) {
                this.e.p0(j2, false);
            }
            b();
            w(true);
            if (gibVar.u && (arrayList = gibVar.v) != null && arrayList.size() == 1 && ((bb7) gibVar.v.get(0)).D == 5) {
                z = true;
            } else {
                z = false;
            }
            u2c u2cVar = this.G;
            File file2 = gibVar.Z0;
            if (file2 == null) {
                file2 = gibVar.L;
            }
            u2cVar.o(z, file2.getAbsolutePath(), getDuration(), gibVar.P);
            this.G.setVideoLeft(gibVar.Z);
            this.G.setVideoRight(gibVar.a0);
            u2c u2cVar2 = this.G;
            if (u2cVar2 != null && i > 0) {
                u2cVar2.setProgress(j2);
                return;
            }
            return;
        }
        vpc vpcVar3 = this.e;
        if (vpcVar3 != null) {
            vpcVar3.f0();
            this.e.l0();
            this.e = null;
        }
        v10 v10Var2 = this.I;
        if (v10Var2 != null && v10Var2.g) {
            v10Var2.a(null);
        } else {
            voc vocVar5 = this.n;
            if (vocVar5 != null) {
                vocVar5.clearAnimation();
                this.n.animate().alpha(0.0f).withEndAction(new iv8(this, (byte) 5)).start();
            }
        }
        u2c u2cVar3 = this.G;
        if (u2cVar3 != null) {
            u2cVar3.o(false, null, 1L, 0.0f);
        }
        bm.r(this.L);
        if (tebVar != null) {
            bm.f3(tebVar);
        }
    }

    public final void u(gib gibVar) {
        Drawable drawable = this.T;
        this.S = drawable;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        if (gibVar == null) {
            this.T = null;
            return;
        }
        long j = gibVar.z0;
        if (j != Long.MIN_VALUE) {
            Drawable d = d(this.T, gibVar.a, j, gibVar.y0);
            gibVar.x0 = d;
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
        gib gibVar;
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
                f = n4f.a(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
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
                float width = gibVar.i0 / getWidth();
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
                        xlb xlbVar = ((mlb) this).D0;
                        xlbVar.p1.a(true, false, xlbVar.j0);
                        xlbVar.p1.b(xlbVar.d1.getText());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kv8.w(boolean):void");
    }

    public final void x(int i, boolean z) {
        HashSet hashSet = this.A0;
        if (z) {
            hashSet.add(Integer.valueOf(i));
        } else {
            hashSet.remove(Integer.valueOf(i));
        }
        vpc vpcVar = this.e;
        if (vpcVar != null) {
            vpcVar.t0(hashSet.isEmpty());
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
                oy9 oy9Var = this.x;
                if (oy9Var != null && !oy9Var.D0) {
                    oy9Var.D0 = true;
                    oy9Var.E0.f(true, true);
                    oy9Var.invalidate();
                }
                long S2 = this.y.S();
                if (z && this.y.U() != -9223372036854775807L) {
                    float U = ((float) S2) / ((float) this.y.U());
                    gib gibVar = this.d;
                    if ((U < gibVar.s0 || U > gibVar.t0) && System.currentTimeMillis() - this.K > 500) {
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
            gib gibVar2 = this.d;
            float f2 = gibVar2.t0;
            float f3 = gibVar2.s0;
            long j = (f2 - f3) * ((float) gibVar2.q0);
            long j2 = gibVar2.r0;
            if (S >= j2 && S <= j + j2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!c0 || !z2) {
                z3 = false;
            }
            long j3 = (S - j2) + (f3 * f);
            oy9 oy9Var2 = this.x;
            if (oy9Var2 != null && oy9Var2.D0 != z2) {
                oy9Var2.D0 = z2;
                oy9Var2.invalidate();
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
