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
public abstract class ro8 extends FrameLayout {
    public static final int C0 = 0;
    public final HashSet A0;
    public u33 B0;
    public bic E;
    public tl2 F;
    public avb G;
    public final tl0 H;
    public final n00 I;
    public long J;
    public long K;
    public final qo8 L;
    public final qo8 M;
    public final qo8 N;
    public tcb O;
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
    public rab d;
    public float d0;
    public bic e;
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
    public bhc n;
    public final PointF n0;
    public float o0;
    public double p0;
    public boolean q0;
    public TextureView r;
    public boolean r0;
    public ab8 s;
    public boolean s0;
    public final Matrix t0;
    public final Matrix u0;
    public float v0;
    public tcb w;
    public boolean w0;
    public zr9 x;
    public boolean x0;
    public bic y;
    public long y0;
    public Runnable z0;

    public ro8(Activity activity, tl0 tl0Var, n00 n00Var) {
        super(activity);
        this.b = new Rect();
        this.c = new Rect();
        Paint paint = new Paint(1);
        new qo8(this, (byte) 1);
        this.L = new qo8(this, (byte) 2);
        this.M = new qo8(this, (byte) 3);
        this.N = new qo8(this, (byte) 4);
        this.Q = new lm(this, 0L, 350L, t43.h);
        this.R = new Paint(7);
        this.U = new Paint(1);
        this.a0 = new Matrix();
        this.b0 = new float[2];
        this.f0 = true;
        this.g0 = new lm(this, 0L, 320L, t43.g);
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
        this.H = tl0Var;
        this.I = n00Var;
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
            TLRPC.UserFull Y1 = ce7.s1(i).Y1(j);
            if (Y1 != null) {
                wallPaper = Y1.wallpaper;
            }
        } else {
            TLRPC.ChatFull N0 = ce7.s1(i).N0(-j);
            if (N0 != null) {
                wallPaper = N0.wallpaper;
            }
        }
        return e(drawable, i, wallPaper, z);
    }

    public static android.graphics.drawable.Drawable e(android.graphics.drawable.Drawable r5, int r6, org.telegram.tgnet.TLRPC.WallPaper r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ro8.e(android.graphics.drawable.Drawable, int, org.telegram.tgnet.TLRPC$WallPaper, boolean):android.graphics.drawable.Drawable");
    }

    public static Drawable f(int i, final nz3 nz3Var, final boolean z) {
        if (nz3Var.l()) {
            pqb.I(nz3.d(z), nz3Var.g(i, z ? 1 : 0), ((mz3) nz3Var.f.get(z ? 1 : 0)).g, 0, false);
            return new ColorDrawable(-16777216);
        }
        SparseIntArray g = nz3Var.g(i, z ? 1 : 0);
        int i2 = pqb.Ee;
        int i3 = g.get(i2, pqb.w0(null, i2, false));
        int i4 = pqb.Fe;
        int i5 = g.get(i4, pqb.w0(null, i4, false));
        int i6 = pqb.Ge;
        int i7 = g.get(i6, pqb.w0(null, i6, false));
        int i8 = pqb.He;
        int i9 = g.get(i8, pqb.w0(null, i8, false));
        final pi7 pi7Var = new pi7();
        pi7Var.g = false;
        pi7Var.r(nz3Var.j(z ? 1 : 0).settings.intensity, pi7Var.u);
        pi7Var.n(true, i3, i5, i7, i9);
        pi7Var.t(0);
        final int f = pi7Var.f();
        nz3Var.n(z ? 1 : 0, new ResultCallback() {
            @Override
            public final void onComplete(Object obj) {
                Pair pair = (Pair) obj;
                if (pair != null) {
                    long longValue = ((Long) pair.first).longValue();
                    Bitmap bitmap = ((vxc) pair.second).a;
                    nz3 nz3Var2 = nz3.this;
                    if (longValue == nz3Var2.h(z ? 1 : 0) && bitmap != null) {
                        int i10 = nz3Var2.j(z ? 1 : 0).settings.intensity;
                        pi7 pi7Var2 = pi7Var;
                        pi7Var2.r(i10, bitmap);
                        pi7Var2.s(f);
                        pi7Var2.q(1.0f);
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
        return pi7Var;
    }

    private void setupCollage(rab rabVar) {
        ArrayList<rab> arrayList;
        avb avbVar = this.G;
        if (avbVar != null) {
            if (rabVar != null) {
                arrayList = rabVar.T;
            } else {
                arrayList = null;
            }
            avbVar.setCollage(arrayList);
        }
    }

    private void setupImage(rab rabVar) {
        Utilities.g.c(new b48(this, rabVar, (byte) 24));
    }

    public abstract void a();

    public final void b() {
        float f;
        float f2;
        bic bicVar = this.e;
        float f3 = 0.0f;
        if (bicVar != null) {
            if (!this.P) {
                rab rabVar = this.d;
                if (rabVar != null) {
                    if (!rabVar.Y) {
                        f2 = rabVar.P;
                    }
                } else {
                    f2 = 1.0f;
                }
                bicVar.A0(f2);
            }
            f2 = 0.0f;
            bicVar.A0(f2);
        }
        bic bicVar2 = this.y;
        if (bicVar2 != null) {
            if (this.P) {
                f = 0.0f;
            } else {
                rab rabVar2 = this.d;
                if (rabVar2 != null) {
                    f = rabVar2.u0;
                } else {
                    f = 1.0f;
                }
            }
            bicVar2.A0(f);
        }
        bic bicVar3 = this.E;
        if (bicVar3 != null) {
            if (!this.P) {
                rab rabVar3 = this.d;
                if (rabVar3 != null) {
                    f3 = rabVar3.G;
                } else {
                    f3 = 1.0f;
                }
            }
            bicVar3.A0(f3);
        }
        tl2 tl2Var = this.F;
        if (tl2Var != null) {
            tl2Var.setMuted(this.P);
        }
    }

    public final void c(Matrix matrix) {
        rab rabVar = this.d;
        if (rabVar == null) {
            return;
        }
        float[] fArr = this.b0;
        fArr[0] = rabVar.k0 / 2.0f;
        fArr[1] = rabVar.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.c0 = fArr[0];
        this.d0 = fArr[1];
        rab rabVar2 = this.d;
        fArr[0] = rabVar2.k0;
        fArr[1] = rabVar2.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.e0 = (float) Math.toDegrees(Math.atan2(fArr[1] - this.d0, fArr[0] - this.c0));
        float f = fArr[0];
        float f2 = fArr[1];
        rab rabVar3 = this.d;
        fArr[0] = rabVar3.k0 / 2.0f;
        fArr[1] = rabVar3.l0;
        matrix.mapPoints(fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        boolean z;
        rab rabVar;
        jp6 jp6Var;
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
            if (!(drawable instanceof pi7) || ((pi7) drawable).u != null) {
                f = this.Q.e(false, 1.0f);
            }
            Drawable drawable2 = this.S;
            if (drawable2 != null && f < 1.0f) {
                drawable2.setAlpha((int) ((1.0f - f) * 255.0f));
                rab.j(canvas, this.S, getWidth(), getHeight());
            }
            this.T.setAlpha((int) (f * 255.0f));
            rab.j(canvas, this.T, getWidth(), getHeight());
            if (this.h0) {
                canvas.restore();
            }
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.U);
        }
        u33 u33Var = this.B0;
        if (u33Var != null) {
            u33Var.d.b(canvas2, true);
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
                    canvas2.translate(rabVar.k0 / 2.0f, rabVar.l0 / 2.0f);
                    canvas2.rotate(-this.d.Q);
                    rab rabVar2 = this.d;
                    int i = rabVar2.k0;
                    int i2 = rabVar2.l0;
                    int i3 = rabVar2.Q;
                    jp6 jp6Var2 = rabVar2.m0;
                    if (((i3 + jp6Var2.k) / 90) % 2 == 1) {
                        i2 = i;
                        i = i2;
                    }
                    float f2 = jp6Var2.e;
                    float f3 = jp6Var2.f;
                    float f4 = i;
                    float f5 = i2;
                    canvas2.clipRect(((-i) * f2) / 2.0f, ((-i2) * f3) / 2.0f, (f2 * f4) / 2.0f, (f3 * f5) / 2.0f);
                    float f6 = this.d.m0.c;
                    canvas2.scale(f6, f6);
                    jp6 jp6Var3 = this.d.m0;
                    canvas2.translate(jp6Var3.a * f4, jp6Var3.b * f5);
                    canvas2.rotate(this.d.m0.d + jp6Var.k);
                    if (this.d.m0.l) {
                        canvas2.scale(-1.0f, 1.0f);
                    }
                    canvas2.rotate(this.d.Q);
                    rab rabVar3 = this.d;
                    canvas2.translate((-rabVar3.k0) / 2.0f, (-rabVar3.l0) / 2.0f);
                }
                Paint paint = this.R;
                paint.setAlpha((int) ((1.0f - d) * 255.0f));
                int width = this.a.getWidth();
                int height = this.a.getHeight();
                Rect rect = this.b;
                rect.set(0, 0, width, height);
                rab rabVar4 = this.d;
                int i4 = rabVar4.k0;
                int i5 = rabVar4.l0;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ro8.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        rab rabVar;
        rab rabVar2;
        bhc bhcVar = this.n;
        if (view == bhcVar && (rabVar2 = this.d) != null && rabVar2.u) {
            return false;
        }
        if ((view == bhcVar || view == this.r) && (rabVar = this.d) != null && rabVar.m0 != null) {
            canvas.save();
            canvas.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
            canvas.concat(this.d.n0);
            rab rabVar3 = this.d;
            if (rabVar3.m0 != null) {
                canvas.translate(rabVar3.k0 / 2.0f, rabVar3.l0 / 2.0f);
                canvas.rotate(-this.d.Q);
                rab rabVar4 = this.d;
                int i = rabVar4.k0;
                int i2 = rabVar4.l0;
                int i3 = rabVar4.Q;
                jp6 jp6Var = rabVar4.m0;
                if (((i3 + jp6Var.k) / 90) % 2 == 1) {
                    i2 = i;
                    i = i2;
                }
                float f = jp6Var.e;
                float f2 = jp6Var.f;
                canvas.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (i * f) / 2.0f, (i2 * f2) / 2.0f);
                canvas.rotate(this.d.Q);
                rab rabVar5 = this.d;
                canvas.translate((-rabVar5.k0) / 2.0f, (-rabVar5.l0) / 2.0f);
            }
            canvas.concat(this.i0);
            canvas.scale(1.0f / (getWidth() / this.d.i0), 1.0f / (getHeight() / this.d.j0));
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void g(gfc gfcVar, View... viewArr) {
        bhc bhcVar;
        int M = (int) (gl.M(26.0f) * gl.p);
        int M2 = (int) (gl.M(30.33f) * gl.p);
        int M3 = (int) (gl.M(4.0f) * gl.p);
        ?? r5 = new Bitmap[viewArr.length];
        for (int i = 0; i < viewArr.length; i++) {
            View view = viewArr[i];
            if (view != null && view.getWidth() >= 0 && viewArr[i].getHeight() > 0) {
                View view2 = viewArr[i];
                if (view2 == this && (bhcVar = this.n) != null) {
                    r5[i] = bhcVar.getBitmap();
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
        Utilities.e.c(new rt2(M, M2, M3, r5, gfcVar, (byte) 1));
    }

    public int getContentHeight() {
        rab rabVar = this.d;
        if (rabVar == null) {
            return 1;
        }
        return rabVar.l0;
    }

    public int getContentWidth() {
        rab rabVar = this.d;
        if (rabVar == null) {
            return 1;
        }
        return rabVar.k0;
    }

    public long getCurrentPosition() {
        bic bicVar = this.e;
        if (bicVar != null) {
            return bicVar.S();
        }
        bic bicVar2 = this.y;
        if (bicVar2 != null) {
            return bicVar2.S();
        }
        bic bicVar3 = this.E;
        if (bicVar3 != null) {
            return bicVar3.S();
        }
        return 0L;
    }

    public long getDuration() {
        rab rabVar = this.d;
        if (rabVar != null) {
            double d = rabVar.i;
            if (d >= 0.0d) {
                return (long) (d * 1000.0d);
            }
        }
        bic bicVar = this.e;
        if (bicVar != null && bicVar.U() != -9223372036854775807L) {
            return this.e.U();
        }
        return 1L;
    }

    public int getOrientation() {
        rab rabVar = this.d;
        if (rabVar == null) {
            return 0;
        }
        return rabVar.Q;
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

    public bhc getTextureView() {
        return this.n;
    }

    public abstract void h();

    public final boolean i() {
        rab rabVar;
        if (this.F != null && (rabVar = this.d) != null && rabVar.v()) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        return !this.A0.contains(-9982);
    }

    public final void k(defpackage.rab r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ro8.k(rab):void");
    }

    public final void l(rab rabVar) {
        this.d = rabVar;
        if (rabVar == null) {
            setupImage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (rabVar.K) {
            setupImage(rabVar);
            if (rabVar.A0 == 0 && rabVar.B0 == 0) {
                rabVar.y(new om8((ydb) this, (byte) 4));
            } else {
                r();
            }
        } else {
            setupImage(rabVar);
            r();
        }
        a();
        u(rabVar);
        q(rabVar, false);
        s(rabVar, null, false);
    }

    public final void m(long j) {
        bic bicVar = this.e;
        if (bicVar != null) {
            bicVar.p0(j, false);
        } else if (i()) {
            this.F.m(j, false);
        } else {
            bic bicVar2 = this.y;
            if (bicVar2 != null) {
                bicVar2.p0(j, false);
            } else {
                bic bicVar3 = this.E;
                if (bicVar3 != null) {
                    bicVar3.p0(j, false);
                }
            }
        }
        w(true);
        y(true);
    }

    public final void n(rab rabVar, pbb pbbVar, long j) {
        this.d = rabVar;
        if (rabVar == null) {
            t(null, pbbVar, j);
            setupImage(null);
            setupCollage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (rabVar.v()) {
            setupImage(null);
            t(null, pbbVar, j);
            setupCollage(rabVar);
        } else if (rabVar.K) {
            setupImage(rabVar);
            setupCollage(null);
            t(rabVar, pbbVar, j);
            if (rabVar.A0 == 0 && rabVar.B0 == 0) {
                rabVar.y(new qo8(this, (byte) 0));
            } else {
                r();
            }
        } else {
            setupCollage(null);
            t(null, pbbVar, 0L);
            setupImage(rabVar);
            r();
        }
        a();
        u(rabVar);
        q(rabVar, false);
        s(rabVar, null, false);
    }

    public final void o(TextureView textureView, ab8 ab8Var) {
        TextureView textureView2 = this.r;
        if (textureView2 != null) {
            removeView(textureView2);
            this.r = null;
        }
        this.s = ab8Var;
        this.r = textureView;
        if (ab8Var != null) {
            int i = this.V;
            int i2 = this.W;
            og4 og4Var = ab8Var.m0;
            if (og4Var != null) {
                og4Var.f(i, i2);
            } else {
                ab8Var.K0 = i;
                ab8Var.L0 = i2;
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

    public final void p(y57 y57Var) {
        long j;
        int maxCount;
        rab rabVar = this.d;
        if (rabVar != null) {
            rabVar.j = true;
            float f = 1.0f;
            if (y57Var != null) {
                int i = y57Var.K1;
                if (y57Var.k != null) {
                    TLRPC.Document F0 = y57Var.F0();
                    if (F0 != null && F0.id != 0) {
                        this.d.z = new TLRPC.TL_inputDocument();
                        TLRPC.InputDocument inputDocument = this.d.z;
                        inputDocument.id = F0.id;
                        inputDocument.file_reference = F0.file_reference;
                        inputDocument.access_hash = F0.access_hash;
                    }
                    int i2 = 0;
                    if (!TextUtils.isEmpty(y57Var.k.attachPath)) {
                        this.d.y = y57Var.k.attachPath;
                    } else {
                        tc4.H(i);
                        File K = tc4.K(F0, null, false, true);
                        if (K == null || !K.exists()) {
                            tc4.H(i);
                            K = tc4.K(F0, null, true, true);
                            if (K != null && K.exists()) {
                                this.d.y = K.getAbsolutePath();
                            } else {
                                rab rabVar2 = this.d;
                                rabVar2.y = null;
                                rabVar2.z = null;
                                rabVar2.A = null;
                                rabVar2.B = null;
                                rabVar2.D = 0L;
                                rabVar2.C = 0L;
                                rabVar2.E = 0.0f;
                                rabVar2.F = 1.0f;
                                return;
                            }
                        }
                        this.d.y = K.getAbsolutePath();
                    }
                    rab rabVar3 = this.d;
                    rabVar3.A = null;
                    rabVar3.B = null;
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
                    rab rabVar4 = this.d;
                    rabVar4.D = 0L;
                    if (rabVar4.K) {
                        rabVar4.D = rabVar4.Z * ((float) getDuration());
                    }
                    this.d.E = 0.0f;
                    if (i()) {
                        ArrayList arrayList2 = this.F.h;
                        int size2 = arrayList2.size();
                        while (i2 < size2) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            rab rabVar5 = ((sl2) obj).n;
                            if (rabVar5 != null && rabVar5.K) {
                                j = this.F.getDuration();
                                break;
                            }
                        }
                    }
                    rab rabVar6 = this.d;
                    if (rabVar6.K) {
                        j = getDuration();
                    } else {
                        j = rabVar6.C;
                    }
                    avb avbVar = this.G;
                    if (avbVar == null) {
                        maxCount = 1;
                    } else {
                        maxCount = avbVar.getMaxCount();
                    }
                    rab rabVar7 = this.d;
                    if (rabVar7.C != 0) {
                        f = Math.min(1.0f, ((float) Math.min(j, maxCount * 59000)) / ((float) this.d.C));
                    }
                    rabVar7.F = f;
                }
            }
            rabVar.y = null;
            rabVar.z = null;
            rabVar.A = null;
            rabVar.B = null;
            rabVar.D = 0L;
            rabVar.C = 0L;
            rabVar.E = 0.0f;
            rabVar.F = 1.0f;
        }
        q(this.d, true);
    }

    public final void q(rab rabVar, boolean z) {
        boolean z2;
        String str;
        float f;
        float f2;
        float f3;
        bic bicVar = this.E;
        if (bicVar != null) {
            bicVar.f0();
            this.E.l0();
            this.E = null;
        }
        if (rabVar != null) {
            avb avbVar = this.G;
            boolean z3 = false;
            if (avbVar != null) {
                String str2 = rabVar.y;
                String str3 = rabVar.A;
                String str4 = rabVar.B;
                long j = rabVar.C;
                long j2 = rabVar.D;
                float f4 = rabVar.E;
                float f5 = rabVar.F;
                float f6 = rabVar.G;
                if (!TextUtils.equals(avbVar.P, str2)) {
                    tub tubVar = avbVar.b0;
                    if (tubVar != null) {
                        tubVar.a();
                        avbVar.b0 = null;
                        avbVar.V = false;
                    }
                    avbVar.P = str2;
                    avbVar.p();
                }
                avbVar.P = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                avbVar.O = !isEmpty;
                if (isEmpty) {
                    avbVar.Q = false;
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
                if (avbVar.O) {
                    avbVar.S = j;
                    avbVar.R = j2 - (((float) j) * f4);
                    avbVar.T = f4;
                    avbVar.U = f5;
                    avbVar.W = f6;
                    float f7 = 0.0f;
                    if (str != null) {
                        StaticLayout staticLayout = new StaticLayout(str, avbVar.M0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        avbVar.N0 = staticLayout;
                        if (staticLayout.getLineCount() > 0) {
                            f2 = avbVar.N0.getLineWidth(0);
                        } else {
                            f2 = 0.0f;
                        }
                        avbVar.O0 = f2;
                        if (avbVar.N0.getLineCount() > 0) {
                            f3 = avbVar.N0.getLineLeft(0);
                        } else {
                            f3 = 0.0f;
                        }
                        avbVar.P0 = f3;
                    } else {
                        avbVar.O0 = 0.0f;
                        avbVar.N0 = null;
                    }
                    if (str4 != null) {
                        StaticLayout staticLayout2 = new StaticLayout(str4, avbVar.Q0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        avbVar.R0 = staticLayout2;
                        if (staticLayout2.getLineCount() > 0) {
                            f = avbVar.R0.getLineWidth(0);
                        } else {
                            f = 0.0f;
                        }
                        avbVar.S0 = f;
                        if (avbVar.R0.getLineCount() > 0) {
                            f7 = avbVar.R0.getLineLeft(0);
                        }
                        avbVar.T0 = f7;
                    } else {
                        avbVar.S0 = 0.0f;
                        avbVar.R0 = null;
                    }
                }
                if (!z) {
                    z2 = true;
                    avbVar.f0.f(avbVar.O, true);
                } else {
                    z2 = true;
                }
                avbVar.invalidate();
            } else {
                z2 = true;
            }
            if (rabVar.y != null) {
                bic bicVar2 = new bic();
                this.E = bicVar2;
                bicVar2.E = z2;
                bicVar2.K = new jj3(this, (byte) 27);
                bicVar2.i0(Uri.fromFile(new File(rabVar.y)), "other");
                b();
                if (this.e != null && getDuration() > 0) {
                    long duration = rabVar.Z * ((float) getDuration());
                    this.e.p0(duration, false);
                    this.G.setProgress(duration);
                }
                z2 = true;
                w(true);
            }
            jeb jebVar = ((ydb) this).D0;
            ndb ndbVar = jebVar.w1;
            if (ndbVar != null) {
                rab rabVar2 = jebVar.L1;
                if (rabVar2 != null && rabVar2.y != null) {
                    z3 = z2;
                }
                ndbVar.setHasAudio(z3);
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
        rab rabVar = this.d;
        int i2 = rabVar.A0;
        Paint paint = this.U;
        if (i2 != 0 && rabVar.B0 != 0) {
            float f = i;
            rab rabVar2 = this.d;
            int i3 = rabVar2.A0;
            this.V = i3;
            int i4 = rabVar2.B0;
            this.W = i4;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{i3, i4}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            bhc bhcVar = this.n;
            if (bhcVar != null) {
                int i5 = this.V;
                int i6 = this.W;
                og4 og4Var = bhcVar.b;
                if (og4Var == null) {
                    bhcVar.n = i5;
                    bhcVar.r = i6;
                } else {
                    og4Var.f(i5, i6);
                }
            }
            ab8 ab8Var = this.s;
            if (ab8Var != null) {
                int i7 = this.V;
                int i8 = this.W;
                og4 og4Var2 = ab8Var.m0;
                if (og4Var2 != null) {
                    og4Var2.f(i7, i8);
                } else {
                    ab8Var.K0 = i7;
                    ab8Var.L0 = i8;
                }
            }
        } else {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                new jq0(this, i, (byte) 3).a(yle.b(bitmap, true));
            } else {
                paint.setShader(null);
            }
        }
        invalidate();
    }

    public final void s(rab rabVar, zr9 zr9Var, boolean z) {
        bic bicVar;
        if (rabVar != null && rabVar.o0 != null) {
            bic bicVar2 = this.y;
            if (bicVar2 != null) {
                bicVar2.l0();
                this.y = null;
            }
            bic bicVar3 = new bic();
            this.y = bicVar3;
            bicVar3.E = true;
            bicVar3.K = new hk4(this, (byte) 29);
            this.y.i0(Uri.fromFile(rabVar.o0), "other");
            b();
            this.x = zr9Var;
            if (zr9Var != null && (bicVar = this.y) != null) {
                bicVar.z0(zr9Var.w0);
            }
            this.G.n(rabVar.o0.getAbsolutePath(), rabVar.q0, rabVar.r0, rabVar.s0, rabVar.t0, rabVar.u0, z);
            y(true);
            return;
        }
        bic bicVar4 = this.y;
        if (bicVar4 != null) {
            bicVar4.f0();
            this.y.l0();
            this.y = null;
        }
        avb avbVar = this.G;
        if (avbVar != null) {
            avbVar.setRoundNull(z);
        }
        this.x = null;
        gl.r(this.L);
    }

    public void set(rab rabVar) {
        n(rabVar, null, 0L);
    }

    public void setAllowCropping(boolean z) {
        this.l0 = z;
    }

    public void setCollageView(tl2 tl2Var) {
        this.F = tl2Var;
    }

    public void setCropEditorDrawing(u33 u33Var) {
        if (this.B0 != u33Var) {
            this.B0 = u33Var;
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

    public void setVideoTimelineView(avb avbVar) {
        this.G = avbVar;
        if (avbVar != null) {
            avbVar.setDelegate(new e44(this, (byte) 26));
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            set(null);
        }
    }

    public final void t(rab rabVar, pbb pbbVar, long j) {
        tl0 tl0Var;
        long j2;
        boolean z;
        ArrayList arrayList;
        yl0 yl0Var;
        float f = 0.0f;
        if (rabVar != null && !rabVar.v()) {
            bic bicVar = this.e;
            if (bicVar != null) {
                bicVar.l0();
                this.e = null;
            }
            bic bicVar2 = new bic();
            this.e = bicVar2;
            bicVar2.E = true;
            bicVar2.K = new zm3((ViewGroup) this, (Object) rabVar, (Object) new Runnable[]{pbbVar}, (byte) 24);
            bhc bhcVar = this.n;
            if (bhcVar != null) {
                bhcVar.clearAnimation();
                bhc bhcVar2 = this.n;
                og4 og4Var = bhcVar2.b;
                if (og4Var != null) {
                    og4Var.postRunnable(new mg4(og4Var, (byte) 0));
                }
                bhcVar2.a = null;
                removeView(this.n);
                this.n = null;
            }
            this.n = new bhc(this.e, getContext());
            this.H.e();
            bhc bhcVar3 = this.n;
            if (rabVar.u) {
                tl0Var = null;
            } else {
                tl0Var = this.H;
            }
            bhcVar3.s = tl0Var;
            og4 og4Var2 = bhcVar3.b;
            if (og4Var2 != null && (yl0Var = og4Var2.J) != null) {
                tl0 tl0Var2 = yl0Var.t;
                if (tl0Var2 != null && tl0Var2.m != null) {
                    tl0Var2.m = null;
                }
                yl0Var.t = tl0Var;
                if (tl0Var != null && tl0Var.m != yl0Var) {
                    tl0Var.m = yl0Var;
                    tl0Var.d();
                }
            }
            this.n.setOpaque(false);
            a();
            n00 n00Var = this.I;
            if (n00Var != null && n00Var.g) {
                n00Var.a(this.n);
            } else {
                bhc bhcVar4 = this.n;
                if (pbbVar != null) {
                    f = 1.0f;
                }
                bhcVar4.setAlpha(f);
                addView(this.n, que.e(-2, -2, 51));
            }
            sj7 sj7Var = new sj7(this, (byte) 18);
            qab qabVar = rabVar.d1;
            if (qabVar != null) {
                sj7Var.a(qabVar);
            } else if (rabVar.K && Build.VERSION.SDK_INT >= 24) {
                Utilities.e.c(new nab(rabVar, sj7Var, (byte) 1));
            } else {
                ?? obj = new Object();
                rabVar.d1 = obj;
                sj7Var.a(obj);
            }
            File file = rabVar.Z0;
            if (file == null) {
                file = rabVar.L;
            }
            this.e.i0(Uri.fromFile(file), "other");
            this.e.t0(this.A0.isEmpty());
            this.e.r0(true);
            if (rabVar.h) {
                j2 = (rabVar.Z * ((float) rabVar.h0)) + ((float) j);
            } else {
                j2 = j;
            }
            int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i > 0) {
                this.e.p0(j2, false);
            }
            b();
            w(true);
            if (rabVar.u && (arrayList = rabVar.v) != null && arrayList.size() == 1 && ((y57) rabVar.v.get(0)).D == 5) {
                z = true;
            } else {
                z = false;
            }
            avb avbVar = this.G;
            File file2 = rabVar.Z0;
            if (file2 == null) {
                file2 = rabVar.L;
            }
            avbVar.o(z, file2.getAbsolutePath(), getDuration(), rabVar.P);
            this.G.setVideoLeft(rabVar.Z);
            this.G.setVideoRight(rabVar.a0);
            avb avbVar2 = this.G;
            if (avbVar2 != null && i > 0) {
                avbVar2.setProgress(j2);
                return;
            }
            return;
        }
        bic bicVar3 = this.e;
        if (bicVar3 != null) {
            bicVar3.f0();
            this.e.l0();
            this.e = null;
        }
        n00 n00Var2 = this.I;
        if (n00Var2 != null && n00Var2.g) {
            n00Var2.a(null);
        } else {
            bhc bhcVar5 = this.n;
            if (bhcVar5 != null) {
                bhcVar5.clearAnimation();
                this.n.animate().alpha(0.0f).withEndAction(new qo8(this, (byte) 5)).start();
            }
        }
        avb avbVar3 = this.G;
        if (avbVar3 != null) {
            avbVar3.o(false, null, 1L, 0.0f);
        }
        gl.r(this.L);
        if (pbbVar != null) {
            gl.d3(pbbVar);
        }
    }

    public final void u(rab rabVar) {
        Drawable drawable = this.T;
        this.S = drawable;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        if (rabVar == null) {
            this.T = null;
            return;
        }
        long j = rabVar.z0;
        if (j != Long.MIN_VALUE) {
            Drawable d = d(this.T, rabVar.a, j, rabVar.y0);
            rabVar.x0 = d;
            this.T = d;
            if (this.S != d) {
                this.S = null;
            }
            if (d != null) {
                d.setCallback(this);
            }
            tl0 tl0Var = this.H;
            if (tl0Var != null) {
                Drawable drawable2 = this.T;
                if (drawable2 != null) {
                    if (drawable2 instanceof BitmapDrawable) {
                        tl0Var.f(((BitmapDrawable) drawable2).getBitmap(), false);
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
                        tl0Var.f(createBitmap, true);
                    }
                } else {
                    tl0Var.f(null, false);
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
        rab rabVar;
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
                f = awe.a(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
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
                float width = rabVar.i0 / getWidth();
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
                        jeb jebVar = ((ydb) this).D0;
                        jebVar.p1.a(true, false, jebVar.j0);
                        jebVar.p1.b(jebVar.d1.getText());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ro8.w(boolean):void");
    }

    public final void x(int i, boolean z) {
        HashSet hashSet = this.A0;
        if (z) {
            hashSet.add(Integer.valueOf(i));
        } else {
            hashSet.remove(Integer.valueOf(i));
        }
        bic bicVar = this.e;
        if (bicVar != null) {
            bicVar.t0(hashSet.isEmpty());
        }
        tl2 tl2Var = this.F;
        if (tl2Var != null) {
            tl2Var.setPlaying(hashSet.isEmpty());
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
                zr9 zr9Var = this.x;
                if (zr9Var != null && !zr9Var.D0) {
                    zr9Var.D0 = true;
                    zr9Var.E0.f(true, true);
                    zr9Var.invalidate();
                }
                long S2 = this.y.S();
                if (z && this.y.U() != -9223372036854775807L) {
                    float U = ((float) S2) / ((float) this.y.U());
                    rab rabVar = this.d;
                    if ((U < rabVar.s0 || U > rabVar.t0) && System.currentTimeMillis() - this.K > 500) {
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
            rab rabVar2 = this.d;
            float f2 = rabVar2.t0;
            float f3 = rabVar2.s0;
            long j = (f2 - f3) * ((float) rabVar2.q0);
            long j2 = rabVar2.r0;
            if (S >= j2 && S <= j + j2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!c0 || !z2) {
                z3 = false;
            }
            long j3 = (S - j2) + (f3 * f);
            zr9 zr9Var2 = this.x;
            if (zr9Var2 != null && zr9Var2.D0 != z2) {
                zr9Var2.D0 = z2;
                zr9Var2.invalidate();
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
