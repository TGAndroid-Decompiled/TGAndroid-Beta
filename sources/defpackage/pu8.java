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
public abstract class pu8 extends FrameLayout {
    public static final int C0 = 0;
    public final HashSet A0;
    public u53 B0;
    public doc E;
    public kn2 F;
    public y0c G;
    public final bn0 H;
    public final w10 I;
    public long J;
    public long K;
    public final ou8 L;
    public final ou8 M;
    public final ou8 N;
    public pib O;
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
    public pgb d;
    public float d0;
    public doc e;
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
    public cnc n;
    public final PointF n0;
    public float o0;
    public double p0;
    public boolean q0;
    public TextureView r;
    public boolean r0;
    public wg8 s;
    public boolean s0;
    public final Matrix t0;
    public final Matrix u0;
    public float v0;
    public pib w;
    public boolean w0;
    public nx9 x;
    public boolean x0;
    public doc y;
    public long y0;
    public Runnable z0;

    public pu8(Activity activity, bn0 bn0Var, w10 w10Var) {
        super(activity);
        this.b = new Rect();
        this.c = new Rect();
        Paint paint = new Paint(1);
        new ou8(this, (byte) 1);
        this.L = new ou8(this, (byte) 2);
        this.M = new ou8(this, (byte) 3);
        this.N = new ou8(this, (byte) 4);
        this.Q = new gn(this, 0L, 350L, t63.h);
        this.R = new Paint(7);
        this.U = new Paint(1);
        this.a0 = new Matrix();
        this.b0 = new float[2];
        this.f0 = true;
        this.g0 = new gn(this, 0L, 320L, t63.g);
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
        this.H = bn0Var;
        this.I = w10Var;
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
            TLRPC.UserFull Y1 = xi7.s1(i).Y1(j);
            if (Y1 != null) {
                wallPaper = Y1.wallpaper;
            }
        } else {
            TLRPC.ChatFull N0 = xi7.s1(i).N0(-j);
            if (N0 != null) {
                wallPaper = N0.wallpaper;
            }
        }
        return e(drawable, i, wallPaper, z);
    }

    public static android.graphics.drawable.Drawable e(android.graphics.drawable.Drawable r5, int r6, org.telegram.tgnet.TLRPC.WallPaper r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pu8.e(android.graphics.drawable.Drawable, int, org.telegram.tgnet.TLRPC$WallPaper, boolean):android.graphics.drawable.Drawable");
    }

    public static Drawable f(int i, final r14 r14Var, final boolean z) {
        if (r14Var.l()) {
            nwb.I(r14.d(z), r14Var.g(i, z ? 1 : 0), ((q14) r14Var.f.get(z ? 1 : 0)).g, 0, false);
            return new ColorDrawable(-16777216);
        }
        SparseIntArray g = r14Var.g(i, z ? 1 : 0);
        int i2 = nwb.Ee;
        int i3 = g.get(i2, nwb.x0(null, i2, false));
        int i4 = nwb.Fe;
        int i5 = g.get(i4, nwb.x0(null, i4, false));
        int i6 = nwb.Ge;
        int i7 = g.get(i6, nwb.x0(null, i6, false));
        int i8 = nwb.He;
        int i9 = g.get(i8, nwb.x0(null, i8, false));
        final kn7 kn7Var = new kn7();
        kn7Var.u(r14Var.j(z ? 1 : 0).settings.intensity, kn7Var.t);
        kn7Var.p(true, i3, i5, i7, i9);
        kn7Var.w(0);
        final int e = kn7Var.e();
        r14Var.n(z ? 1 : 0, new ResultCallback() {
            @Override
            public final void onComplete(Object obj) {
                Pair pair = (Pair) obj;
                if (pair != null) {
                    long longValue = ((Long) pair.first).longValue();
                    Bitmap bitmap = ((e4d) pair.second).a;
                    r14 r14Var2 = r14.this;
                    if (longValue == r14Var2.h(z ? 1 : 0) && bitmap != null) {
                        int i10 = r14Var2.j(z ? 1 : 0).settings.intensity;
                        kn7 kn7Var2 = kn7Var;
                        kn7Var2.u(i10, bitmap);
                        kn7Var2.v(e);
                        kn7Var2.t(1.0f);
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
        return kn7Var;
    }

    private void setupCollage(pgb pgbVar) {
        ArrayList<pgb> arrayList;
        y0c y0cVar = this.G;
        if (y0cVar != null) {
            if (pgbVar != null) {
                arrayList = pgbVar.T;
            } else {
                arrayList = null;
            }
            y0cVar.setCollage(arrayList);
        }
    }

    private void setupImage(pgb pgbVar) {
        Utilities.g.b(new kk8(this, pgbVar, (byte) 9));
    }

    public abstract void a();

    public final void b() {
        float f;
        float f2;
        doc docVar = this.e;
        float f3 = 0.0f;
        if (docVar != null) {
            if (!this.P) {
                pgb pgbVar = this.d;
                if (pgbVar != null) {
                    if (!pgbVar.Y) {
                        f2 = pgbVar.P;
                    }
                } else {
                    f2 = 1.0f;
                }
                docVar.A0(f2);
            }
            f2 = 0.0f;
            docVar.A0(f2);
        }
        doc docVar2 = this.y;
        if (docVar2 != null) {
            if (this.P) {
                f = 0.0f;
            } else {
                pgb pgbVar2 = this.d;
                if (pgbVar2 != null) {
                    f = pgbVar2.u0;
                } else {
                    f = 1.0f;
                }
            }
            docVar2.A0(f);
        }
        doc docVar3 = this.E;
        if (docVar3 != null) {
            if (!this.P) {
                pgb pgbVar3 = this.d;
                if (pgbVar3 != null) {
                    f3 = pgbVar3.G;
                } else {
                    f3 = 1.0f;
                }
            }
            docVar3.A0(f3);
        }
        kn2 kn2Var = this.F;
        if (kn2Var != null) {
            kn2Var.setMuted(this.P);
        }
    }

    public final void c(Matrix matrix) {
        pgb pgbVar = this.d;
        if (pgbVar == null) {
            return;
        }
        float[] fArr = this.b0;
        fArr[0] = pgbVar.k0 / 2.0f;
        fArr[1] = pgbVar.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.c0 = fArr[0];
        this.d0 = fArr[1];
        pgb pgbVar2 = this.d;
        fArr[0] = pgbVar2.k0;
        fArr[1] = pgbVar2.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.e0 = (float) Math.toDegrees(Math.atan2(fArr[1] - this.d0, fArr[0] - this.c0));
        float f = fArr[0];
        float f2 = fArr[1];
        pgb pgbVar3 = this.d;
        fArr[0] = pgbVar3.k0 / 2.0f;
        fArr[1] = pgbVar3.l0;
        matrix.mapPoints(fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        boolean z;
        pgb pgbVar;
        zt6 zt6Var;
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
            if (!(drawable instanceof kn7) || ((kn7) drawable).t != null) {
                f = this.Q.e(false, 1.0f);
            }
            Drawable drawable2 = this.S;
            if (drawable2 != null && f < 1.0f) {
                drawable2.setAlpha((int) ((1.0f - f) * 255.0f));
                pgb.j(canvas, this.S, getWidth(), getHeight());
            }
            this.T.setAlpha((int) (f * 255.0f));
            pgb.j(canvas, this.T, getWidth(), getHeight());
            if (this.h0) {
                canvas.restore();
            }
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.U);
        }
        u53 u53Var = this.B0;
        if (u53Var != null) {
            u53Var.d.b(canvas2, true);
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
                    canvas2.translate(pgbVar.k0 / 2.0f, pgbVar.l0 / 2.0f);
                    canvas2.rotate(-this.d.Q);
                    pgb pgbVar2 = this.d;
                    int i = pgbVar2.k0;
                    int i2 = pgbVar2.l0;
                    int i3 = pgbVar2.Q;
                    zt6 zt6Var2 = pgbVar2.m0;
                    if (((i3 + zt6Var2.k) / 90) % 2 == 1) {
                        i2 = i;
                        i = i2;
                    }
                    float f2 = zt6Var2.e;
                    float f3 = zt6Var2.f;
                    float f4 = i;
                    float f5 = i2;
                    canvas2.clipRect(((-i) * f2) / 2.0f, ((-i2) * f3) / 2.0f, (f2 * f4) / 2.0f, (f3 * f5) / 2.0f);
                    float f6 = this.d.m0.c;
                    canvas2.scale(f6, f6);
                    zt6 zt6Var3 = this.d.m0;
                    canvas2.translate(zt6Var3.a * f4, zt6Var3.b * f5);
                    canvas2.rotate(this.d.m0.d + zt6Var.k);
                    if (this.d.m0.l) {
                        canvas2.scale(-1.0f, 1.0f);
                    }
                    canvas2.rotate(this.d.Q);
                    pgb pgbVar3 = this.d;
                    canvas2.translate((-pgbVar3.k0) / 2.0f, (-pgbVar3.l0) / 2.0f);
                }
                Paint paint = this.R;
                paint.setAlpha((int) ((1.0f - d) * 255.0f));
                int width = this.a.getWidth();
                int height = this.a.getHeight();
                Rect rect = this.b;
                rect.set(0, 0, width, height);
                pgb pgbVar4 = this.d;
                int i4 = pgbVar4.k0;
                int i5 = pgbVar4.l0;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pu8.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        pgb pgbVar;
        pgb pgbVar2;
        cnc cncVar = this.n;
        if (view == cncVar && (pgbVar2 = this.d) != null && pgbVar2.u) {
            return false;
        }
        if ((view == cncVar || view == this.r) && (pgbVar = this.d) != null && pgbVar.m0 != null) {
            canvas.save();
            canvas.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
            canvas.concat(this.d.n0);
            pgb pgbVar3 = this.d;
            if (pgbVar3.m0 != null) {
                canvas.translate(pgbVar3.k0 / 2.0f, pgbVar3.l0 / 2.0f);
                canvas.rotate(-this.d.Q);
                pgb pgbVar4 = this.d;
                int i = pgbVar4.k0;
                int i2 = pgbVar4.l0;
                int i3 = pgbVar4.Q;
                zt6 zt6Var = pgbVar4.m0;
                if (((i3 + zt6Var.k) / 90) % 2 == 1) {
                    i2 = i;
                    i = i2;
                }
                float f = zt6Var.e;
                float f2 = zt6Var.f;
                canvas.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (i * f) / 2.0f, (i2 * f2) / 2.0f);
                canvas.rotate(this.d.Q);
                pgb pgbVar5 = this.d;
                canvas.translate((-pgbVar5.k0) / 2.0f, (-pgbVar5.l0) / 2.0f);
            }
            canvas.concat(this.i0);
            canvas.scale(1.0f / (getWidth() / this.d.i0), 1.0f / (getHeight() / this.d.j0));
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void g(glc glcVar, View... viewArr) {
        cnc cncVar;
        int M = (int) (bm.M(26.0f) * bm.p);
        int M2 = (int) (bm.M(30.33f) * bm.p);
        int M3 = (int) (bm.M(4.0f) * bm.p);
        ?? r5 = new Bitmap[viewArr.length];
        for (int i = 0; i < viewArr.length; i++) {
            View view = viewArr[i];
            if (view != null && view.getWidth() >= 0 && viewArr[i].getHeight() > 0) {
                View view2 = viewArr[i];
                if (view2 == this && (cncVar = this.n) != null) {
                    r5[i] = cncVar.getBitmap();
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
        Utilities.e.b(new ov2(M, M2, M3, r5, glcVar, (byte) 1));
    }

    public int getContentHeight() {
        pgb pgbVar = this.d;
        if (pgbVar == null) {
            return 1;
        }
        return pgbVar.l0;
    }

    public int getContentWidth() {
        pgb pgbVar = this.d;
        if (pgbVar == null) {
            return 1;
        }
        return pgbVar.k0;
    }

    public long getCurrentPosition() {
        doc docVar = this.e;
        if (docVar != null) {
            return docVar.S();
        }
        doc docVar2 = this.y;
        if (docVar2 != null) {
            return docVar2.S();
        }
        doc docVar3 = this.E;
        if (docVar3 != null) {
            return docVar3.S();
        }
        return 0L;
    }

    public long getDuration() {
        pgb pgbVar = this.d;
        if (pgbVar != null) {
            double d = pgbVar.i;
            if (d >= 0.0d) {
                return (long) (d * 1000.0d);
            }
        }
        doc docVar = this.e;
        if (docVar != null && docVar.U() != -9223372036854775807L) {
            return this.e.U();
        }
        return 1L;
    }

    public int getOrientation() {
        pgb pgbVar = this.d;
        if (pgbVar == null) {
            return 0;
        }
        return pgbVar.Q;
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

    public cnc getTextureView() {
        return this.n;
    }

    public abstract void h();

    public final boolean i() {
        pgb pgbVar;
        if (this.F != null && (pgbVar = this.d) != null && pgbVar.v()) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        return !this.A0.contains(-9982);
    }

    public final void k(defpackage.pgb r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pu8.k(pgb):void");
    }

    public final void l(pgb pgbVar) {
        this.d = pgbVar;
        if (pgbVar == null) {
            setupImage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (pgbVar.K) {
            setupImage(pgbVar);
            if (pgbVar.A0 == 0 && pgbVar.B0 == 0) {
                pgbVar.y(new mk8((vjb) this, (byte) 17));
            } else {
                r();
            }
        } else {
            setupImage(pgbVar);
            r();
        }
        a();
        u(pgbVar);
        q(pgbVar, false);
        s(pgbVar, null, false);
    }

    public final void m(long j) {
        doc docVar = this.e;
        if (docVar != null) {
            docVar.p0(j, false);
        } else if (i()) {
            this.F.m(j, false);
        } else {
            doc docVar2 = this.y;
            if (docVar2 != null) {
                docVar2.p0(j, false);
            } else {
                doc docVar3 = this.E;
                if (docVar3 != null) {
                    docVar3.p0(j, false);
                }
            }
        }
        w(true);
        y(true);
    }

    public final void n(pgb pgbVar, xdb xdbVar, long j) {
        this.d = pgbVar;
        if (pgbVar == null) {
            t(null, xdbVar, j);
            setupImage(null);
            setupCollage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (pgbVar.v()) {
            setupImage(null);
            t(null, xdbVar, j);
            setupCollage(pgbVar);
        } else if (pgbVar.K) {
            setupImage(pgbVar);
            setupCollage(null);
            t(pgbVar, xdbVar, j);
            if (pgbVar.A0 == 0 && pgbVar.B0 == 0) {
                pgbVar.y(new ou8(this, (byte) 0));
            } else {
                r();
            }
        } else {
            setupCollage(null);
            t(null, xdbVar, 0L);
            setupImage(pgbVar);
            r();
        }
        a();
        u(pgbVar);
        q(pgbVar, false);
        s(pgbVar, null, false);
    }

    public final void o(TextureView textureView, wg8 wg8Var) {
        TextureView textureView2 = this.r;
        if (textureView2 != null) {
            removeView(textureView2);
            this.r = null;
        }
        this.s = wg8Var;
        this.r = textureView;
        if (wg8Var != null) {
            int i = this.V;
            int i2 = this.W;
            dj4 dj4Var = wg8Var.m0;
            if (dj4Var != null) {
                dj4Var.f(i, i2);
            } else {
                wg8Var.K0 = i;
                wg8Var.L0 = i2;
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

    public final void p(pa7 pa7Var) {
        long j;
        int maxCount;
        pgb pgbVar = this.d;
        if (pgbVar != null) {
            pgbVar.j = true;
            float f = 1.0f;
            if (pa7Var != null) {
                int i = pa7Var.K1;
                if (pa7Var.k != null) {
                    TLRPC.Document F0 = pa7Var.F0();
                    if (F0 != null && F0.id != 0) {
                        this.d.z = new TLRPC.TL_inputDocument();
                        TLRPC.InputDocument inputDocument = this.d.z;
                        inputDocument.id = F0.id;
                        inputDocument.file_reference = F0.file_reference;
                        inputDocument.access_hash = F0.access_hash;
                    }
                    int i2 = 0;
                    if (!TextUtils.isEmpty(pa7Var.k.attachPath)) {
                        this.d.y = pa7Var.k.attachPath;
                    } else {
                        hf4.H(i);
                        File L = hf4.L(F0, null, false, true);
                        if (L == null || !L.exists()) {
                            hf4.H(i);
                            L = hf4.L(F0, null, true, true);
                            if (L != null && L.exists()) {
                                this.d.y = L.getAbsolutePath();
                            } else {
                                pgb pgbVar2 = this.d;
                                pgbVar2.y = null;
                                pgbVar2.z = null;
                                pgbVar2.A = null;
                                pgbVar2.B = null;
                                pgbVar2.D = 0L;
                                pgbVar2.C = 0L;
                                pgbVar2.E = 0.0f;
                                pgbVar2.F = 1.0f;
                                return;
                            }
                        }
                        this.d.y = L.getAbsolutePath();
                    }
                    pgb pgbVar3 = this.d;
                    pgbVar3.A = null;
                    pgbVar3.B = null;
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
                    pgb pgbVar4 = this.d;
                    pgbVar4.D = 0L;
                    if (pgbVar4.K) {
                        pgbVar4.D = pgbVar4.Z * ((float) getDuration());
                    }
                    this.d.E = 0.0f;
                    if (i()) {
                        ArrayList arrayList2 = this.F.h;
                        int size2 = arrayList2.size();
                        while (i2 < size2) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            pgb pgbVar5 = ((jn2) obj).n;
                            if (pgbVar5 != null && pgbVar5.K) {
                                j = this.F.getDuration();
                                break;
                            }
                        }
                    }
                    pgb pgbVar6 = this.d;
                    if (pgbVar6.K) {
                        j = getDuration();
                    } else {
                        j = pgbVar6.C;
                    }
                    y0c y0cVar = this.G;
                    if (y0cVar == null) {
                        maxCount = 1;
                    } else {
                        maxCount = y0cVar.getMaxCount();
                    }
                    pgb pgbVar7 = this.d;
                    if (pgbVar7.C != 0) {
                        f = Math.min(1.0f, ((float) Math.min(j, maxCount * 59000)) / ((float) this.d.C));
                    }
                    pgbVar7.F = f;
                }
            }
            pgbVar.y = null;
            pgbVar.z = null;
            pgbVar.A = null;
            pgbVar.B = null;
            pgbVar.D = 0L;
            pgbVar.C = 0L;
            pgbVar.E = 0.0f;
            pgbVar.F = 1.0f;
        }
        q(this.d, true);
    }

    public final void q(pgb pgbVar, boolean z) {
        boolean z2;
        String str;
        float f;
        float f2;
        float f3;
        doc docVar = this.E;
        if (docVar != null) {
            docVar.f0();
            this.E.l0();
            this.E = null;
        }
        if (pgbVar != null) {
            y0c y0cVar = this.G;
            boolean z3 = false;
            if (y0cVar != null) {
                String str2 = pgbVar.y;
                String str3 = pgbVar.A;
                String str4 = pgbVar.B;
                long j = pgbVar.C;
                long j2 = pgbVar.D;
                float f4 = pgbVar.E;
                float f5 = pgbVar.F;
                float f6 = pgbVar.G;
                if (!TextUtils.equals(y0cVar.P, str2)) {
                    r0c r0cVar = y0cVar.b0;
                    if (r0cVar != null) {
                        r0cVar.a();
                        y0cVar.b0 = null;
                        y0cVar.V = false;
                    }
                    y0cVar.P = str2;
                    y0cVar.p();
                }
                y0cVar.P = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                y0cVar.O = !isEmpty;
                if (isEmpty) {
                    y0cVar.Q = false;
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
                if (y0cVar.O) {
                    y0cVar.S = j;
                    y0cVar.R = j2 - (((float) j) * f4);
                    y0cVar.T = f4;
                    y0cVar.U = f5;
                    y0cVar.W = f6;
                    float f7 = 0.0f;
                    if (str != null) {
                        StaticLayout staticLayout = new StaticLayout(str, y0cVar.M0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        y0cVar.N0 = staticLayout;
                        if (staticLayout.getLineCount() > 0) {
                            f2 = y0cVar.N0.getLineWidth(0);
                        } else {
                            f2 = 0.0f;
                        }
                        y0cVar.O0 = f2;
                        if (y0cVar.N0.getLineCount() > 0) {
                            f3 = y0cVar.N0.getLineLeft(0);
                        } else {
                            f3 = 0.0f;
                        }
                        y0cVar.P0 = f3;
                    } else {
                        y0cVar.O0 = 0.0f;
                        y0cVar.N0 = null;
                    }
                    if (str4 != null) {
                        StaticLayout staticLayout2 = new StaticLayout(str4, y0cVar.Q0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        y0cVar.R0 = staticLayout2;
                        if (staticLayout2.getLineCount() > 0) {
                            f = y0cVar.R0.getLineWidth(0);
                        } else {
                            f = 0.0f;
                        }
                        y0cVar.S0 = f;
                        if (y0cVar.R0.getLineCount() > 0) {
                            f7 = y0cVar.R0.getLineLeft(0);
                        }
                        y0cVar.T0 = f7;
                    } else {
                        y0cVar.S0 = 0.0f;
                        y0cVar.R0 = null;
                    }
                }
                if (!z) {
                    z2 = true;
                    y0cVar.f0.f(y0cVar.O, true);
                } else {
                    z2 = true;
                }
                y0cVar.invalidate();
            } else {
                z2 = true;
            }
            if (pgbVar.y != null) {
                doc docVar2 = new doc();
                this.E = docVar2;
                docVar2.E = z2;
                docVar2.K = new so4(this, (byte) 28);
                docVar2.i0(Uri.fromFile(new File(pgbVar.y)), "other");
                b();
                if (this.e != null && getDuration() > 0) {
                    long duration = pgbVar.Z * ((float) getDuration());
                    this.e.p0(duration, false);
                    this.G.setProgress(duration);
                }
                z2 = true;
                w(true);
            }
            gkb gkbVar = ((vjb) this).D0;
            kjb kjbVar = gkbVar.w1;
            if (kjbVar != null) {
                pgb pgbVar2 = gkbVar.L1;
                if (pgbVar2 != null && pgbVar2.y != null) {
                    z3 = z2;
                }
                kjbVar.setHasAudio(z3);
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
        pgb pgbVar = this.d;
        int i2 = pgbVar.A0;
        Paint paint = this.U;
        if (i2 != 0 && pgbVar.B0 != 0) {
            float f = i;
            pgb pgbVar2 = this.d;
            int i3 = pgbVar2.A0;
            this.V = i3;
            int i4 = pgbVar2.B0;
            this.W = i4;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{i3, i4}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            cnc cncVar = this.n;
            if (cncVar != null) {
                int i5 = this.V;
                int i6 = this.W;
                dj4 dj4Var = cncVar.b;
                if (dj4Var == null) {
                    cncVar.n = i5;
                    cncVar.r = i6;
                } else {
                    dj4Var.f(i5, i6);
                }
            }
            wg8 wg8Var = this.s;
            if (wg8Var != null) {
                int i7 = this.V;
                int i8 = this.W;
                dj4 dj4Var2 = wg8Var.m0;
                if (dj4Var2 != null) {
                    dj4Var2.f(i7, i8);
                } else {
                    wg8Var.K0 = i7;
                    wg8Var.L0 = i8;
                }
            }
        } else {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                new rr0(this, i, (byte) 4).a(mse.b(bitmap, true));
            } else {
                paint.setShader(null);
            }
        }
        invalidate();
    }

    public final void s(pgb pgbVar, nx9 nx9Var, boolean z) {
        doc docVar;
        if (pgbVar != null && pgbVar.o0 != null) {
            doc docVar2 = this.y;
            if (docVar2 != null) {
                docVar2.l0();
                this.y = null;
            }
            doc docVar3 = new doc();
            this.y = docVar3;
            docVar3.E = true;
            docVar3.K = new tm4(this, (byte) 24);
            this.y.i0(Uri.fromFile(pgbVar.o0), "other");
            b();
            this.x = nx9Var;
            if (nx9Var != null && (docVar = this.y) != null) {
                docVar.z0(nx9Var.w0);
            }
            this.G.n(pgbVar.o0.getAbsolutePath(), pgbVar.q0, pgbVar.r0, pgbVar.s0, pgbVar.t0, pgbVar.u0, z);
            y(true);
            return;
        }
        doc docVar4 = this.y;
        if (docVar4 != null) {
            docVar4.f0();
            this.y.l0();
            this.y = null;
        }
        y0c y0cVar = this.G;
        if (y0cVar != null) {
            y0cVar.setRoundNull(z);
        }
        this.x = null;
        bm.r(this.L);
    }

    public void set(pgb pgbVar) {
        n(pgbVar, null, 0L);
    }

    public void setAllowCropping(boolean z) {
        this.l0 = z;
    }

    public void setCollageView(kn2 kn2Var) {
        this.F = kn2Var;
    }

    public void setCropEditorDrawing(u53 u53Var) {
        if (this.B0 != u53Var) {
            this.B0 = u53Var;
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

    public void setVideoTimelineView(y0c y0cVar) {
        this.G = y0cVar;
        if (y0cVar != null) {
            y0cVar.setDelegate(new cv4(this));
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            set(null);
        }
    }

    public final void t(pgb pgbVar, xdb xdbVar, long j) {
        bn0 bn0Var;
        long j2;
        boolean z;
        ArrayList arrayList;
        gn0 gn0Var;
        float f = 0.0f;
        if (pgbVar != null && !pgbVar.v()) {
            doc docVar = this.e;
            if (docVar != null) {
                docVar.l0();
                this.e = null;
            }
            doc docVar2 = new doc();
            this.e = docVar2;
            docVar2.E = true;
            docVar2.K = new xo3((ViewGroup) this, (Object) pgbVar, (Object) new Runnable[]{xdbVar}, (byte) 25);
            cnc cncVar = this.n;
            if (cncVar != null) {
                cncVar.clearAnimation();
                cnc cncVar2 = this.n;
                dj4 dj4Var = cncVar2.b;
                if (dj4Var != null) {
                    dj4Var.postRunnable(new bj4(dj4Var, (byte) 0));
                }
                cncVar2.a = null;
                removeView(this.n);
                this.n = null;
            }
            this.n = new cnc(this.e, getContext());
            this.H.e();
            cnc cncVar3 = this.n;
            if (pgbVar.u) {
                bn0Var = null;
            } else {
                bn0Var = this.H;
            }
            cncVar3.s = bn0Var;
            dj4 dj4Var2 = cncVar3.b;
            if (dj4Var2 != null && (gn0Var = dj4Var2.J) != null) {
                bn0 bn0Var2 = gn0Var.t;
                if (bn0Var2 != null && bn0Var2.m != null) {
                    bn0Var2.m = null;
                }
                gn0Var.t = bn0Var;
                if (bn0Var != null && bn0Var.m != gn0Var) {
                    bn0Var.m = gn0Var;
                    bn0Var.d();
                }
            }
            this.n.setOpaque(false);
            a();
            w10 w10Var = this.I;
            if (w10Var != null && w10Var.g) {
                w10Var.a(this.n);
            } else {
                cnc cncVar4 = this.n;
                if (xdbVar != null) {
                    f = 1.0f;
                }
                cncVar4.setAlpha(f);
                addView(this.n, k1f.e(-2, -2, 51));
            }
            io7 io7Var = new io7(this, (byte) 17);
            ogb ogbVar = pgbVar.d1;
            if (ogbVar != null) {
                io7Var.a(ogbVar);
            } else if (pgbVar.K && Build.VERSION.SDK_INT >= 24) {
                Utilities.e.b(new lgb(pgbVar, io7Var, (byte) 1));
            } else {
                ?? obj = new Object();
                pgbVar.d1 = obj;
                io7Var.a(obj);
            }
            File file = pgbVar.Z0;
            if (file == null) {
                file = pgbVar.L;
            }
            this.e.i0(Uri.fromFile(file), "other");
            this.e.t0(this.A0.isEmpty());
            this.e.r0(true);
            if (pgbVar.h) {
                j2 = (pgbVar.Z * ((float) pgbVar.h0)) + ((float) j);
            } else {
                j2 = j;
            }
            int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i > 0) {
                this.e.p0(j2, false);
            }
            b();
            w(true);
            if (pgbVar.u && (arrayList = pgbVar.v) != null && arrayList.size() == 1 && ((pa7) pgbVar.v.get(0)).D == 5) {
                z = true;
            } else {
                z = false;
            }
            y0c y0cVar = this.G;
            File file2 = pgbVar.Z0;
            if (file2 == null) {
                file2 = pgbVar.L;
            }
            y0cVar.o(z, file2.getAbsolutePath(), getDuration(), pgbVar.P);
            this.G.setVideoLeft(pgbVar.Z);
            this.G.setVideoRight(pgbVar.a0);
            y0c y0cVar2 = this.G;
            if (y0cVar2 != null && i > 0) {
                y0cVar2.setProgress(j2);
                return;
            }
            return;
        }
        doc docVar3 = this.e;
        if (docVar3 != null) {
            docVar3.f0();
            this.e.l0();
            this.e = null;
        }
        w10 w10Var2 = this.I;
        if (w10Var2 != null && w10Var2.g) {
            w10Var2.a(null);
        } else {
            cnc cncVar5 = this.n;
            if (cncVar5 != null) {
                cncVar5.clearAnimation();
                this.n.animate().alpha(0.0f).withEndAction(new ou8(this, (byte) 5)).start();
            }
        }
        y0c y0cVar3 = this.G;
        if (y0cVar3 != null) {
            y0cVar3.o(false, null, 1L, 0.0f);
        }
        bm.r(this.L);
        if (xdbVar != null) {
            bm.f3(xdbVar);
        }
    }

    public final void u(pgb pgbVar) {
        Drawable drawable = this.T;
        this.S = drawable;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        if (pgbVar == null) {
            this.T = null;
            return;
        }
        long j = pgbVar.z0;
        if (j != Long.MIN_VALUE) {
            Drawable d = d(this.T, pgbVar.a, j, pgbVar.y0);
            pgbVar.x0 = d;
            this.T = d;
            if (this.S != d) {
                this.S = null;
            }
            if (d != null) {
                d.setCallback(this);
            }
            bn0 bn0Var = this.H;
            if (bn0Var != null) {
                Drawable drawable2 = this.T;
                if (drawable2 != null) {
                    if (drawable2 instanceof BitmapDrawable) {
                        bn0Var.f(((BitmapDrawable) drawable2).getBitmap(), false);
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
                        bn0Var.f(createBitmap, true);
                    }
                } else {
                    bn0Var.f(null, false);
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
        pgb pgbVar;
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
                f = n2f.a(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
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
                float width = pgbVar.i0 / getWidth();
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
                        gkb gkbVar = ((vjb) this).D0;
                        gkbVar.p1.a(true, false, gkbVar.j0);
                        gkbVar.p1.b(gkbVar.d1.getText());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pu8.w(boolean):void");
    }

    public final void x(int i, boolean z) {
        HashSet hashSet = this.A0;
        if (z) {
            hashSet.add(Integer.valueOf(i));
        } else {
            hashSet.remove(Integer.valueOf(i));
        }
        doc docVar = this.e;
        if (docVar != null) {
            docVar.t0(hashSet.isEmpty());
        }
        kn2 kn2Var = this.F;
        if (kn2Var != null) {
            kn2Var.setPlaying(hashSet.isEmpty());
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
                nx9 nx9Var = this.x;
                if (nx9Var != null && !nx9Var.D0) {
                    nx9Var.D0 = true;
                    nx9Var.E0.f(true, true);
                    nx9Var.invalidate();
                }
                long S2 = this.y.S();
                if (z && this.y.U() != -9223372036854775807L) {
                    float U = ((float) S2) / ((float) this.y.U());
                    pgb pgbVar = this.d;
                    if ((U < pgbVar.s0 || U > pgbVar.t0) && System.currentTimeMillis() - this.K > 500) {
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
            pgb pgbVar2 = this.d;
            float f2 = pgbVar2.t0;
            float f3 = pgbVar2.s0;
            long j = (f2 - f3) * ((float) pgbVar2.q0);
            long j2 = pgbVar2.r0;
            if (S >= j2 && S <= j + j2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!c0 || !z2) {
                z3 = false;
            }
            long j3 = (S - j2) + (f3 * f);
            nx9 nx9Var2 = this.x;
            if (nx9Var2 != null && nx9Var2.D0 != z2) {
                nx9Var2.D0 = z2;
                nx9Var2.invalidate();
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
