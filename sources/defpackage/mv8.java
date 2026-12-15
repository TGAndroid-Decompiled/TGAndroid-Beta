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
public abstract class mv8 extends FrameLayout {
    public static final int C0 = 0;
    public final HashSet A0;
    public g63 B0;
    public xpc E;
    public wn2 F;
    public w2c G;
    public final cn0 H;
    public final v10 I;
    public long J;
    public long K;
    public final kv8 L;
    public final kv8 M;
    public final kv8 N;
    public ikb O;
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
    public iib d;
    public float d0;
    public xpc e;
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
    public xoc n;
    public final PointF n0;
    public float o0;
    public double p0;
    public boolean q0;
    public TextureView r;
    public boolean r0;
    public uh8 s;
    public boolean s0;
    public final Matrix t0;
    public final Matrix u0;
    public float v0;
    public ikb w;
    public boolean w0;
    public qy9 x;
    public boolean x0;
    public xpc y;
    public long y0;
    public Runnable z0;

    public mv8(Activity activity, cn0 cn0Var, v10 v10Var) {
        super(activity);
        this.b = new Rect();
        this.c = new Rect();
        Paint paint = new Paint(1);
        new kv8(this, (byte) 1);
        this.L = new kv8(this, (byte) 2);
        this.M = new kv8(this, (byte) 3);
        this.N = new kv8(this, (byte) 4);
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
            TLRPC.UserFull Y1 = oj7.s1(i).Y1(j);
            if (Y1 != null) {
                wallPaper = Y1.wallpaper;
            }
        } else {
            TLRPC.ChatFull N0 = oj7.s1(i).N0(-j);
            if (N0 != null) {
                wallPaper = N0.wallpaper;
            }
        }
        return e(drawable, i, wallPaper, z);
    }

    public static android.graphics.drawable.Drawable e(android.graphics.drawable.Drawable r5, int r6, org.telegram.tgnet.TLRPC.WallPaper r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mv8.e(android.graphics.drawable.Drawable, int, org.telegram.tgnet.TLRPC$WallPaper, boolean):android.graphics.drawable.Drawable");
    }

    public static Drawable f(int i, final f24 f24Var, final boolean z) {
        if (f24Var.l()) {
            gyb.F(f24.d(z), f24Var.g(i, z ? 1 : 0), ((e24) f24Var.f.get(z ? 1 : 0)).g, 0, false);
            return new ColorDrawable(-16777216);
        }
        SparseIntArray g = f24Var.g(i, z ? 1 : 0);
        int i2 = gyb.ye;
        int i3 = g.get(i2, gyb.v0(null, i2, false));
        int i4 = gyb.ze;
        int i5 = g.get(i4, gyb.v0(null, i4, false));
        int i6 = gyb.Ae;
        int i7 = g.get(i6, gyb.v0(null, i6, false));
        int i8 = gyb.Be;
        int i9 = g.get(i8, gyb.v0(null, i8, false));
        final ao7 ao7Var = new ao7();
        ao7Var.v(f24Var.j(z ? 1 : 0).settings.intensity, ao7Var.t);
        ao7Var.q(true, i3, i5, i7, i9);
        ao7Var.x(0);
        final int f = ao7Var.f();
        f24Var.n(z ? 1 : 0, new ResultCallback() {
            @Override
            public final void onComplete(Object obj) {
                Pair pair = (Pair) obj;
                if (pair != null) {
                    long longValue = ((Long) pair.first).longValue();
                    Bitmap bitmap = ((b6d) pair.second).a;
                    f24 f24Var2 = f24.this;
                    if (longValue == f24Var2.h(z ? 1 : 0) && bitmap != null) {
                        int i10 = f24Var2.j(z ? 1 : 0).settings.intensity;
                        ao7 ao7Var2 = ao7Var;
                        ao7Var2.v(i10, bitmap);
                        ao7Var2.w(f);
                        ao7Var2.u(1.0f);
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
        return ao7Var;
    }

    private void setupCollage(iib iibVar) {
        ArrayList<iib> arrayList;
        w2c w2cVar = this.G;
        if (w2cVar != null) {
            if (iibVar != null) {
                arrayList = iibVar.T;
            } else {
                arrayList = null;
            }
            w2cVar.setCollage(arrayList);
        }
    }

    private void setupImage(iib iibVar) {
        Utilities.g.b(new hl8(this, iibVar, (byte) 10));
    }

    public abstract void a();

    public final void b() {
        float f;
        float f2;
        xpc xpcVar = this.e;
        float f3 = 0.0f;
        if (xpcVar != null) {
            if (!this.P) {
                iib iibVar = this.d;
                if (iibVar != null) {
                    if (!iibVar.Y) {
                        f2 = iibVar.P;
                    }
                } else {
                    f2 = 1.0f;
                }
                xpcVar.A0(f2);
            }
            f2 = 0.0f;
            xpcVar.A0(f2);
        }
        xpc xpcVar2 = this.y;
        if (xpcVar2 != null) {
            if (this.P) {
                f = 0.0f;
            } else {
                iib iibVar2 = this.d;
                if (iibVar2 != null) {
                    f = iibVar2.u0;
                } else {
                    f = 1.0f;
                }
            }
            xpcVar2.A0(f);
        }
        xpc xpcVar3 = this.E;
        if (xpcVar3 != null) {
            if (!this.P) {
                iib iibVar3 = this.d;
                if (iibVar3 != null) {
                    f3 = iibVar3.G;
                } else {
                    f3 = 1.0f;
                }
            }
            xpcVar3.A0(f3);
        }
        wn2 wn2Var = this.F;
        if (wn2Var != null) {
            wn2Var.setMuted(this.P);
        }
    }

    public final void c(Matrix matrix) {
        iib iibVar = this.d;
        if (iibVar == null) {
            return;
        }
        float[] fArr = this.b0;
        fArr[0] = iibVar.k0 / 2.0f;
        fArr[1] = iibVar.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.c0 = fArr[0];
        this.d0 = fArr[1];
        iib iibVar2 = this.d;
        fArr[0] = iibVar2.k0;
        fArr[1] = iibVar2.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.e0 = (float) Math.toDegrees(Math.atan2(fArr[1] - this.d0, fArr[0] - this.c0));
        float f = fArr[0];
        float f2 = fArr[1];
        iib iibVar3 = this.d;
        fArr[0] = iibVar3.k0 / 2.0f;
        fArr[1] = iibVar3.l0;
        matrix.mapPoints(fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        boolean z;
        iib iibVar;
        nu6 nu6Var;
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
            if (!(drawable instanceof ao7) || ((ao7) drawable).t != null) {
                f = this.Q.e(false, 1.0f);
            }
            Drawable drawable2 = this.S;
            if (drawable2 != null && f < 1.0f) {
                drawable2.setAlpha((int) ((1.0f - f) * 255.0f));
                iib.j(canvas, this.S, getWidth(), getHeight());
            }
            this.T.setAlpha((int) (f * 255.0f));
            iib.j(canvas, this.T, getWidth(), getHeight());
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
                    canvas2.translate(iibVar.k0 / 2.0f, iibVar.l0 / 2.0f);
                    canvas2.rotate(-this.d.Q);
                    iib iibVar2 = this.d;
                    int i = iibVar2.k0;
                    int i2 = iibVar2.l0;
                    int i3 = iibVar2.Q;
                    nu6 nu6Var2 = iibVar2.m0;
                    if (((i3 + nu6Var2.k) / 90) % 2 == 1) {
                        i2 = i;
                        i = i2;
                    }
                    float f2 = nu6Var2.e;
                    float f3 = nu6Var2.f;
                    float f4 = i;
                    float f5 = i2;
                    canvas2.clipRect(((-i) * f2) / 2.0f, ((-i2) * f3) / 2.0f, (f2 * f4) / 2.0f, (f3 * f5) / 2.0f);
                    float f6 = this.d.m0.c;
                    canvas2.scale(f6, f6);
                    nu6 nu6Var3 = this.d.m0;
                    canvas2.translate(nu6Var3.a * f4, nu6Var3.b * f5);
                    canvas2.rotate(this.d.m0.d + nu6Var.k);
                    if (this.d.m0.l) {
                        canvas2.scale(-1.0f, 1.0f);
                    }
                    canvas2.rotate(this.d.Q);
                    iib iibVar3 = this.d;
                    canvas2.translate((-iibVar3.k0) / 2.0f, (-iibVar3.l0) / 2.0f);
                }
                Paint paint = this.R;
                paint.setAlpha((int) ((1.0f - d) * 255.0f));
                int width = this.a.getWidth();
                int height = this.a.getHeight();
                Rect rect = this.b;
                rect.set(0, 0, width, height);
                iib iibVar4 = this.d;
                int i4 = iibVar4.k0;
                int i5 = iibVar4.l0;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mv8.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        iib iibVar;
        iib iibVar2;
        xoc xocVar = this.n;
        if (view == xocVar && (iibVar2 = this.d) != null && iibVar2.u) {
            return false;
        }
        if ((view == xocVar || view == this.r) && (iibVar = this.d) != null && iibVar.m0 != null) {
            canvas.save();
            canvas.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
            canvas.concat(this.d.n0);
            iib iibVar3 = this.d;
            if (iibVar3.m0 != null) {
                canvas.translate(iibVar3.k0 / 2.0f, iibVar3.l0 / 2.0f);
                canvas.rotate(-this.d.Q);
                iib iibVar4 = this.d;
                int i = iibVar4.k0;
                int i2 = iibVar4.l0;
                int i3 = iibVar4.Q;
                nu6 nu6Var = iibVar4.m0;
                if (((i3 + nu6Var.k) / 90) % 2 == 1) {
                    i2 = i;
                    i = i2;
                }
                float f = nu6Var.e;
                float f2 = nu6Var.f;
                canvas.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (i * f) / 2.0f, (i2 * f2) / 2.0f);
                canvas.rotate(this.d.Q);
                iib iibVar5 = this.d;
                canvas.translate((-iibVar5.k0) / 2.0f, (-iibVar5.l0) / 2.0f);
            }
            canvas.concat(this.i0);
            canvas.scale(1.0f / (getWidth() / this.d.i0), 1.0f / (getHeight() / this.d.j0));
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void g(cnc cncVar, View... viewArr) {
        xoc xocVar;
        int M = (int) (bm.M(26.0f) * bm.p);
        int M2 = (int) (bm.M(30.33f) * bm.p);
        int M3 = (int) (bm.M(4.0f) * bm.p);
        ?? r5 = new Bitmap[viewArr.length];
        for (int i = 0; i < viewArr.length; i++) {
            View view = viewArr[i];
            if (view != null && view.getWidth() >= 0 && viewArr[i].getHeight() > 0) {
                View view2 = viewArr[i];
                if (view2 == this && (xocVar = this.n) != null) {
                    r5[i] = xocVar.getBitmap();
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
        Utilities.e.b(new yv2(M, M2, M3, r5, cncVar, (byte) 1));
    }

    public int getContentHeight() {
        iib iibVar = this.d;
        if (iibVar == null) {
            return 1;
        }
        return iibVar.l0;
    }

    public int getContentWidth() {
        iib iibVar = this.d;
        if (iibVar == null) {
            return 1;
        }
        return iibVar.k0;
    }

    public long getCurrentPosition() {
        xpc xpcVar = this.e;
        if (xpcVar != null) {
            return xpcVar.S();
        }
        xpc xpcVar2 = this.y;
        if (xpcVar2 != null) {
            return xpcVar2.S();
        }
        xpc xpcVar3 = this.E;
        if (xpcVar3 != null) {
            return xpcVar3.S();
        }
        return 0L;
    }

    public long getDuration() {
        iib iibVar = this.d;
        if (iibVar != null) {
            double d = iibVar.i;
            if (d >= 0.0d) {
                return (long) (d * 1000.0d);
            }
        }
        xpc xpcVar = this.e;
        if (xpcVar != null && xpcVar.U() != -9223372036854775807L) {
            return this.e.U();
        }
        return 1L;
    }

    public int getOrientation() {
        iib iibVar = this.d;
        if (iibVar == null) {
            return 0;
        }
        return iibVar.Q;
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

    public xoc getTextureView() {
        return this.n;
    }

    public abstract void h();

    public final boolean i() {
        iib iibVar;
        if (this.F != null && (iibVar = this.d) != null && iibVar.v()) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        return !this.A0.contains(-9982);
    }

    public final void k(defpackage.iib r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mv8.k(iib):void");
    }

    public final void l(iib iibVar) {
        this.d = iibVar;
        if (iibVar == null) {
            setupImage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (iibVar.K) {
            setupImage(iibVar);
            if (iibVar.A0 == 0 && iibVar.B0 == 0) {
                iibVar.y(new il8((olb) this, (byte) 18));
            } else {
                r();
            }
        } else {
            setupImage(iibVar);
            r();
        }
        a();
        u(iibVar);
        q(iibVar, false);
        s(iibVar, null, false);
    }

    public final void m(long j) {
        xpc xpcVar = this.e;
        if (xpcVar != null) {
            xpcVar.p0(j, false);
        } else if (i()) {
            this.F.m(j, false);
        } else {
            xpc xpcVar2 = this.y;
            if (xpcVar2 != null) {
                xpcVar2.p0(j, false);
            } else {
                xpc xpcVar3 = this.E;
                if (xpcVar3 != null) {
                    xpcVar3.p0(j, false);
                }
            }
        }
        w(true);
        y(true);
    }

    public final void n(iib iibVar, veb vebVar, long j) {
        this.d = iibVar;
        if (iibVar == null) {
            t(null, vebVar, j);
            setupImage(null);
            setupCollage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (iibVar.v()) {
            setupImage(null);
            t(null, vebVar, j);
            setupCollage(iibVar);
        } else if (iibVar.K) {
            setupImage(iibVar);
            setupCollage(null);
            t(iibVar, vebVar, j);
            if (iibVar.A0 == 0 && iibVar.B0 == 0) {
                iibVar.y(new kv8(this, (byte) 0));
            } else {
                r();
            }
        } else {
            setupCollage(null);
            t(null, vebVar, 0L);
            setupImage(iibVar);
            r();
        }
        a();
        u(iibVar);
        q(iibVar, false);
        s(iibVar, null, false);
    }

    public final void o(TextureView textureView, uh8 uh8Var) {
        TextureView textureView2 = this.r;
        if (textureView2 != null) {
            removeView(textureView2);
            this.r = null;
        }
        this.s = uh8Var;
        this.r = textureView;
        if (uh8Var != null) {
            int i = this.V;
            int i2 = this.W;
            sj4 sj4Var = uh8Var.m0;
            if (sj4Var != null) {
                sj4Var.f(i, i2);
            } else {
                uh8Var.K0 = i;
                uh8Var.L0 = i2;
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

    public final void p(db7 db7Var) {
        long j;
        int maxCount;
        iib iibVar = this.d;
        if (iibVar != null) {
            iibVar.j = true;
            float f = 1.0f;
            if (db7Var != null) {
                int i = db7Var.K1;
                if (db7Var.k != null) {
                    TLRPC.Document F0 = db7Var.F0();
                    if (F0 != null && F0.id != 0) {
                        this.d.z = new TLRPC.TL_inputDocument();
                        TLRPC.InputDocument inputDocument = this.d.z;
                        inputDocument.id = F0.id;
                        inputDocument.file_reference = F0.file_reference;
                        inputDocument.access_hash = F0.access_hash;
                    }
                    int i2 = 0;
                    if (!TextUtils.isEmpty(db7Var.k.attachPath)) {
                        this.d.y = db7Var.k.attachPath;
                    } else {
                        xf4.H(i);
                        File L = xf4.L(F0, null, false, true);
                        if (L == null || !L.exists()) {
                            xf4.H(i);
                            L = xf4.L(F0, null, true, true);
                            if (L != null && L.exists()) {
                                this.d.y = L.getAbsolutePath();
                            } else {
                                iib iibVar2 = this.d;
                                iibVar2.y = null;
                                iibVar2.z = null;
                                iibVar2.A = null;
                                iibVar2.B = null;
                                iibVar2.D = 0L;
                                iibVar2.C = 0L;
                                iibVar2.E = 0.0f;
                                iibVar2.F = 1.0f;
                                return;
                            }
                        }
                        this.d.y = L.getAbsolutePath();
                    }
                    iib iibVar3 = this.d;
                    iibVar3.A = null;
                    iibVar3.B = null;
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
                    iib iibVar4 = this.d;
                    iibVar4.D = 0L;
                    if (iibVar4.K) {
                        iibVar4.D = iibVar4.Z * ((float) getDuration());
                    }
                    this.d.E = 0.0f;
                    if (i()) {
                        ArrayList arrayList2 = this.F.h;
                        int size2 = arrayList2.size();
                        while (i2 < size2) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            iib iibVar5 = ((vn2) obj).n;
                            if (iibVar5 != null && iibVar5.K) {
                                j = this.F.getDuration();
                                break;
                            }
                        }
                    }
                    iib iibVar6 = this.d;
                    if (iibVar6.K) {
                        j = getDuration();
                    } else {
                        j = iibVar6.C;
                    }
                    w2c w2cVar = this.G;
                    if (w2cVar == null) {
                        maxCount = 1;
                    } else {
                        maxCount = w2cVar.getMaxCount();
                    }
                    iib iibVar7 = this.d;
                    if (iibVar7.C != 0) {
                        f = Math.min(1.0f, ((float) Math.min(j, maxCount * 59000)) / ((float) this.d.C));
                    }
                    iibVar7.F = f;
                }
            }
            iibVar.y = null;
            iibVar.z = null;
            iibVar.A = null;
            iibVar.B = null;
            iibVar.D = 0L;
            iibVar.C = 0L;
            iibVar.E = 0.0f;
            iibVar.F = 1.0f;
        }
        q(this.d, true);
    }

    public final void q(iib iibVar, boolean z) {
        boolean z2;
        String str;
        float f;
        float f2;
        float f3;
        xpc xpcVar = this.E;
        if (xpcVar != null) {
            xpcVar.f0();
            this.E.l0();
            this.E = null;
        }
        if (iibVar != null) {
            w2c w2cVar = this.G;
            boolean z3 = false;
            if (w2cVar != null) {
                String str2 = iibVar.y;
                String str3 = iibVar.A;
                String str4 = iibVar.B;
                long j = iibVar.C;
                long j2 = iibVar.D;
                float f4 = iibVar.E;
                float f5 = iibVar.F;
                float f6 = iibVar.G;
                if (!TextUtils.equals(w2cVar.P, str2)) {
                    p2c p2cVar = w2cVar.b0;
                    if (p2cVar != null) {
                        p2cVar.a();
                        w2cVar.b0 = null;
                        w2cVar.V = false;
                    }
                    w2cVar.P = str2;
                    w2cVar.p();
                }
                w2cVar.P = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                w2cVar.O = !isEmpty;
                if (isEmpty) {
                    w2cVar.Q = false;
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
                if (w2cVar.O) {
                    w2cVar.S = j;
                    w2cVar.R = j2 - (((float) j) * f4);
                    w2cVar.T = f4;
                    w2cVar.U = f5;
                    w2cVar.W = f6;
                    float f7 = 0.0f;
                    if (str != null) {
                        StaticLayout staticLayout = new StaticLayout(str, w2cVar.M0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        w2cVar.N0 = staticLayout;
                        if (staticLayout.getLineCount() > 0) {
                            f2 = w2cVar.N0.getLineWidth(0);
                        } else {
                            f2 = 0.0f;
                        }
                        w2cVar.O0 = f2;
                        if (w2cVar.N0.getLineCount() > 0) {
                            f3 = w2cVar.N0.getLineLeft(0);
                        } else {
                            f3 = 0.0f;
                        }
                        w2cVar.P0 = f3;
                    } else {
                        w2cVar.O0 = 0.0f;
                        w2cVar.N0 = null;
                    }
                    if (str4 != null) {
                        StaticLayout staticLayout2 = new StaticLayout(str4, w2cVar.Q0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        w2cVar.R0 = staticLayout2;
                        if (staticLayout2.getLineCount() > 0) {
                            f = w2cVar.R0.getLineWidth(0);
                        } else {
                            f = 0.0f;
                        }
                        w2cVar.S0 = f;
                        if (w2cVar.R0.getLineCount() > 0) {
                            f7 = w2cVar.R0.getLineLeft(0);
                        }
                        w2cVar.T0 = f7;
                    } else {
                        w2cVar.S0 = 0.0f;
                        w2cVar.R0 = null;
                    }
                }
                if (!z) {
                    z2 = true;
                    w2cVar.f0.f(w2cVar.O, true);
                } else {
                    z2 = true;
                }
                w2cVar.invalidate();
            } else {
                z2 = true;
            }
            if (iibVar.y != null) {
                xpc xpcVar2 = new xpc();
                this.E = xpcVar2;
                xpcVar2.E = z2;
                xpcVar2.K = new yl4(this, (byte) 29);
                xpcVar2.i0(Uri.fromFile(new File(iibVar.y)), "other");
                b();
                if (this.e != null && getDuration() > 0) {
                    long duration = iibVar.Z * ((float) getDuration());
                    this.e.p0(duration, false);
                    this.G.setProgress(duration);
                }
                z2 = true;
                w(true);
            }
            zlb zlbVar = ((olb) this).D0;
            dlb dlbVar = zlbVar.w1;
            if (dlbVar != null) {
                iib iibVar2 = zlbVar.L1;
                if (iibVar2 != null && iibVar2.y != null) {
                    z3 = z2;
                }
                dlbVar.setHasAudio(z3);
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
        iib iibVar = this.d;
        int i2 = iibVar.A0;
        Paint paint = this.U;
        if (i2 != 0 && iibVar.B0 != 0) {
            float f = i;
            iib iibVar2 = this.d;
            int i3 = iibVar2.A0;
            this.V = i3;
            int i4 = iibVar2.B0;
            this.W = i4;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{i3, i4}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            xoc xocVar = this.n;
            if (xocVar != null) {
                int i5 = this.V;
                int i6 = this.W;
                sj4 sj4Var = xocVar.b;
                if (sj4Var == null) {
                    xocVar.n = i5;
                    xocVar.r = i6;
                } else {
                    sj4Var.f(i5, i6);
                }
            }
            uh8 uh8Var = this.s;
            if (uh8Var != null) {
                int i7 = this.V;
                int i8 = this.W;
                sj4 sj4Var2 = uh8Var.m0;
                if (sj4Var2 != null) {
                    sj4Var2.f(i7, i8);
                } else {
                    uh8Var.K0 = i7;
                    uh8Var.L0 = i8;
                }
            }
        } else {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                new sr0(this, i, (byte) 4).a(pue.b(bitmap, true));
            } else {
                paint.setShader(null);
            }
        }
        invalidate();
    }

    public final void s(iib iibVar, qy9 qy9Var, boolean z) {
        xpc xpcVar;
        if (iibVar != null && iibVar.o0 != null) {
            xpc xpcVar2 = this.y;
            if (xpcVar2 != null) {
                xpcVar2.l0();
                this.y = null;
            }
            xpc xpcVar3 = new xpc();
            this.y = xpcVar3;
            xpcVar3.E = true;
            xpcVar3.K = new lv8(this, (byte) 0);
            this.y.i0(Uri.fromFile(iibVar.o0), "other");
            b();
            this.x = qy9Var;
            if (qy9Var != null && (xpcVar = this.y) != null) {
                xpcVar.z0(qy9Var.w0);
            }
            this.G.n(iibVar.o0.getAbsolutePath(), iibVar.q0, iibVar.r0, iibVar.s0, iibVar.t0, iibVar.u0, z);
            y(true);
            return;
        }
        xpc xpcVar4 = this.y;
        if (xpcVar4 != null) {
            xpcVar4.f0();
            this.y.l0();
            this.y = null;
        }
        w2c w2cVar = this.G;
        if (w2cVar != null) {
            w2cVar.setRoundNull(z);
        }
        this.x = null;
        bm.r(this.L);
    }

    public void set(iib iibVar) {
        n(iibVar, null, 0L);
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

    public void setVideoTimelineView(w2c w2cVar) {
        this.G = w2cVar;
        if (w2cVar != null) {
            w2cVar.setDelegate(new w64(this));
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            set(null);
        }
    }

    public final void t(iib iibVar, veb vebVar, long j) {
        cn0 cn0Var;
        long j2;
        boolean z;
        ArrayList arrayList;
        hn0 hn0Var;
        float f = 0.0f;
        if (iibVar != null && !iibVar.v()) {
            xpc xpcVar = this.e;
            if (xpcVar != null) {
                xpcVar.l0();
                this.e = null;
            }
            xpc xpcVar2 = new xpc();
            this.e = xpcVar2;
            xpcVar2.E = true;
            xpcVar2.K = new lp3(this, iibVar, new Runnable[]{vebVar}, false, (byte) 26);
            xoc xocVar = this.n;
            if (xocVar != null) {
                xocVar.clearAnimation();
                xoc xocVar2 = this.n;
                sj4 sj4Var = xocVar2.b;
                if (sj4Var != null) {
                    sj4Var.postRunnable(new qj4(sj4Var, (byte) 0));
                }
                xocVar2.a = null;
                removeView(this.n);
                this.n = null;
            }
            this.n = new xoc(this.e, getContext());
            this.H.e();
            xoc xocVar3 = this.n;
            if (iibVar.u) {
                cn0Var = null;
            } else {
                cn0Var = this.H;
            }
            xocVar3.s = cn0Var;
            sj4 sj4Var2 = xocVar3.b;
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
                xoc xocVar4 = this.n;
                if (vebVar != null) {
                    f = 1.0f;
                }
                xocVar4.setAlpha(f);
                addView(this.n, l3f.e(-2, -2, 51));
            }
            ob7 ob7Var = new ob7(this, (byte) 19);
            hib hibVar = iibVar.d1;
            if (hibVar != null) {
                ob7Var.a(hibVar);
            } else if (iibVar.K && Build.VERSION.SDK_INT >= 24) {
                Utilities.e.b(new eib(iibVar, ob7Var, (byte) 1));
            } else {
                ?? obj = new Object();
                iibVar.d1 = obj;
                ob7Var.a(obj);
            }
            File file = iibVar.Z0;
            if (file == null) {
                file = iibVar.L;
            }
            this.e.i0(Uri.fromFile(file), "other");
            this.e.t0(this.A0.isEmpty());
            this.e.r0(true);
            if (iibVar.h) {
                j2 = (iibVar.Z * ((float) iibVar.h0)) + ((float) j);
            } else {
                j2 = j;
            }
            int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i > 0) {
                this.e.p0(j2, false);
            }
            b();
            w(true);
            if (iibVar.u && (arrayList = iibVar.v) != null && arrayList.size() == 1 && ((db7) iibVar.v.get(0)).D == 5) {
                z = true;
            } else {
                z = false;
            }
            w2c w2cVar = this.G;
            File file2 = iibVar.Z0;
            if (file2 == null) {
                file2 = iibVar.L;
            }
            w2cVar.o(z, file2.getAbsolutePath(), getDuration(), iibVar.P);
            this.G.setVideoLeft(iibVar.Z);
            this.G.setVideoRight(iibVar.a0);
            w2c w2cVar2 = this.G;
            if (w2cVar2 != null && i > 0) {
                w2cVar2.setProgress(j2);
                return;
            }
            return;
        }
        xpc xpcVar3 = this.e;
        if (xpcVar3 != null) {
            xpcVar3.f0();
            this.e.l0();
            this.e = null;
        }
        v10 v10Var2 = this.I;
        if (v10Var2 != null && v10Var2.g) {
            v10Var2.a(null);
        } else {
            xoc xocVar5 = this.n;
            if (xocVar5 != null) {
                xocVar5.clearAnimation();
                this.n.animate().alpha(0.0f).withEndAction(new kv8(this, (byte) 5)).start();
            }
        }
        w2c w2cVar3 = this.G;
        if (w2cVar3 != null) {
            w2cVar3.o(false, null, 1L, 0.0f);
        }
        bm.r(this.L);
        if (vebVar != null) {
            bm.f3(vebVar);
        }
    }

    public final void u(iib iibVar) {
        Drawable drawable = this.T;
        this.S = drawable;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        if (iibVar == null) {
            this.T = null;
            return;
        }
        long j = iibVar.z0;
        if (j != Long.MIN_VALUE) {
            Drawable d = d(this.T, iibVar.a, j, iibVar.y0);
            iibVar.x0 = d;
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
        iib iibVar;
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
                f = p4f.a(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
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
                float width = iibVar.i0 / getWidth();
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
                        zlb zlbVar = ((olb) this).D0;
                        zlbVar.p1.a(true, false, zlbVar.j0);
                        zlbVar.p1.b(zlbVar.d1.getText());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mv8.w(boolean):void");
    }

    public final void x(int i, boolean z) {
        HashSet hashSet = this.A0;
        if (z) {
            hashSet.add(Integer.valueOf(i));
        } else {
            hashSet.remove(Integer.valueOf(i));
        }
        xpc xpcVar = this.e;
        if (xpcVar != null) {
            xpcVar.t0(hashSet.isEmpty());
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
                qy9 qy9Var = this.x;
                if (qy9Var != null && !qy9Var.D0) {
                    qy9Var.D0 = true;
                    qy9Var.E0.f(true, true);
                    qy9Var.invalidate();
                }
                long S2 = this.y.S();
                if (z && this.y.U() != -9223372036854775807L) {
                    float U = ((float) S2) / ((float) this.y.U());
                    iib iibVar = this.d;
                    if ((U < iibVar.s0 || U > iibVar.t0) && System.currentTimeMillis() - this.K > 500) {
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
            iib iibVar2 = this.d;
            float f2 = iibVar2.t0;
            float f3 = iibVar2.s0;
            long j = (f2 - f3) * ((float) iibVar2.q0);
            long j2 = iibVar2.r0;
            if (S >= j2 && S <= j + j2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!c0 || !z2) {
                z3 = false;
            }
            long j3 = (S - j2) + (f3 * f);
            qy9 qy9Var2 = this.x;
            if (qy9Var2 != null && qy9Var2.D0 != z2) {
                qy9Var2.D0 = z2;
                qy9Var2.invalidate();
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
