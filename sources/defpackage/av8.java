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
public abstract class av8 extends FrameLayout {
    public static final int F0 = 0;
    public boolean A0;
    public long B0;
    public Runnable C0;
    public final HashSet D0;
    public i53 E0;
    public ccf H;
    public en2 I;
    public qne J;
    public final tn0 K;
    public final p20 L;
    public long M;
    public long N;
    public final zu8 O;
    public final zu8 P;
    public final zu8 Q;
    public gib R;
    public boolean S;
    public final sn T;
    public final Paint U;
    public Drawable V;
    public Drawable W;
    public Bitmap a;
    public final Paint a0;
    public final Rect b;
    public int b0;
    public final Rect c;
    public int c0;
    public kgb d;
    public final Matrix d0;
    public ccf e;
    public final float[] e0;
    public int f;
    public float f0;
    public float g0;
    public int h;
    public float h0;
    public boolean i0;
    public final sn j0;
    public boolean k0;
    public final Matrix l0;
    public final Matrix m0;
    public z9f n;
    public final Matrix n0;
    public boolean o0;
    public final PointF p0;
    public final PointF q0;
    public TextureView r;
    public float r0;
    public kh8 s;
    public double s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;
    public gib w;
    public final Matrix w0;
    public by9 x;
    public final Matrix x0;
    public ccf y;
    public float y0;
    public boolean z0;

    public av8(Activity activity, tn0 tn0Var, p20 p20Var) {
        super(activity);
        this.b = new Rect();
        this.c = new Rect();
        Paint paint = new Paint(1);
        new zu8(this, (byte) 1);
        this.O = new zu8(this, (byte) 2);
        this.P = new zu8(this, (byte) 3);
        this.Q = new zu8(this, (byte) 4);
        this.T = new sn(this, 0L, 350L, h63.h);
        this.U = new Paint(7);
        this.a0 = new Paint(1);
        this.d0 = new Matrix();
        this.e0 = new float[2];
        this.i0 = true;
        this.j0 = new sn(this, 0L, 320L, h63.g);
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
        this.K = tn0Var;
        this.L = p20Var;
        paint.setStrokeWidth(nm.M(1.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setShadowLayer(nm.M(3.0f), 0.0f, nm.M(1.0f), 1073741824);
    }

    public static Drawable d(Drawable drawable, int i, long j, boolean z) {
        s1d s1dVar = null;
        if (j == Long.MIN_VALUE) {
            return null;
        }
        if (j >= 0) {
            rzc c2 = gj7.w1(i).c2(j);
            if (c2 != null) {
                s1dVar = c2.wallpaper;
            }
        } else {
            vub P0 = gj7.w1(i).P0(-j);
            if (P0 != null) {
                s1dVar = P0.wallpaper;
            }
        }
        return e(drawable, i, s1dVar, z);
    }

    public static android.graphics.drawable.Drawable e(android.graphics.drawable.Drawable r5, int r6, defpackage.s1d r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.av8.e(android.graphics.drawable.Drawable, int, s1d, boolean):android.graphics.drawable.Drawable");
    }

    public static Drawable f(int i, final x24 x24Var, final boolean z) {
        if (x24Var.m()) {
            aje.G(x24.d(z), x24Var.g(i, z ? 1 : 0), ((w24) x24Var.f.get(z ? 1 : 0)).g, 0, false);
            return new ColorDrawable(-16777216);
        }
        SparseIntArray g = x24Var.g(i, z ? 1 : 0);
        int i2 = aje.ye;
        int i3 = g.get(i2, aje.v0(null, i2, false));
        int i4 = aje.ze;
        int i5 = g.get(i4, aje.v0(null, i4, false));
        int i6 = aje.Ae;
        int i7 = g.get(i6, aje.v0(null, i6, false));
        int i8 = aje.Be;
        int i9 = g.get(i8, aje.v0(null, i8, false));
        final wn7 wn7Var = new wn7();
        wn7Var.v(x24Var.k(z ? 1 : 0).settings.intensity, wn7Var.t);
        wn7Var.q(true, i3, i5, i7, i9);
        wn7Var.x(0);
        final int f = wn7Var.f();
        x24Var.o(z ? 1 : 0, new ResultCallback() {
            @Override
            public final void onComplete(Object obj) {
                Pair pair = (Pair) obj;
                if (pair != null) {
                    long longValue = ((Long) pair.first).longValue();
                    Bitmap bitmap = ((qsf) pair.second).a;
                    x24 x24Var2 = x24.this;
                    if (longValue == x24Var2.i(z ? 1 : 0) && bitmap != null) {
                        int i10 = x24Var2.k(z ? 1 : 0).settings.intensity;
                        wn7 wn7Var2 = wn7Var;
                        wn7Var2.v(i10, bitmap);
                        wn7Var2.w(f);
                        wn7Var2.u(1.0f);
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
        return wn7Var;
    }

    private void setupCollage(kgb kgbVar) {
        ArrayList<kgb> arrayList;
        qne qneVar = this.J;
        if (qneVar != null) {
            if (kgbVar != null) {
                arrayList = kgbVar.T;
            } else {
                arrayList = null;
            }
            qneVar.setCollage(arrayList);
        }
    }

    private void setupImage(kgb kgbVar) {
        Utilities.g.b(new nd8(this, kgbVar, (byte) 23));
    }

    public abstract void a();

    public final void b() {
        float f;
        float f2;
        ccf ccfVar = this.e;
        float f3 = 0.0f;
        if (ccfVar != null) {
            if (!this.S) {
                kgb kgbVar = this.d;
                if (kgbVar != null) {
                    if (!kgbVar.Y) {
                        f2 = kgbVar.P;
                    }
                } else {
                    f2 = 1.0f;
                }
                ccfVar.B0(f2);
            }
            f2 = 0.0f;
            ccfVar.B0(f2);
        }
        ccf ccfVar2 = this.y;
        if (ccfVar2 != null) {
            if (this.S) {
                f = 0.0f;
            } else {
                kgb kgbVar2 = this.d;
                if (kgbVar2 != null) {
                    f = kgbVar2.u0;
                } else {
                    f = 1.0f;
                }
            }
            ccfVar2.B0(f);
        }
        ccf ccfVar3 = this.H;
        if (ccfVar3 != null) {
            if (!this.S) {
                kgb kgbVar3 = this.d;
                if (kgbVar3 != null) {
                    f3 = kgbVar3.G;
                } else {
                    f3 = 1.0f;
                }
            }
            ccfVar3.B0(f3);
        }
        en2 en2Var = this.I;
        if (en2Var != null) {
            en2Var.setMuted(this.S);
        }
    }

    public final void c(Matrix matrix) {
        kgb kgbVar = this.d;
        if (kgbVar == null) {
            return;
        }
        float[] fArr = this.e0;
        fArr[0] = kgbVar.k0 / 2.0f;
        fArr[1] = kgbVar.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.f0 = fArr[0];
        this.g0 = fArr[1];
        kgb kgbVar2 = this.d;
        fArr[0] = kgbVar2.k0;
        fArr[1] = kgbVar2.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.h0 = (float) Math.toDegrees(Math.atan2(fArr[1] - this.g0, fArr[0] - this.f0));
        float f = fArr[0];
        float f2 = fArr[1];
        kgb kgbVar3 = this.d;
        fArr[0] = kgbVar3.k0 / 2.0f;
        fArr[1] = kgbVar3.l0;
        matrix.mapPoints(fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        boolean z;
        kgb kgbVar;
        nu6 nu6Var;
        if (this.W != null) {
            float f = 0.0f;
            if (this.k0) {
                Path path = new Path();
                RectF rectF = nm.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                path.addRoundRect(rectF, nm.M(12.0f), nm.M(12.0f), Path.Direction.CW);
                canvas.save();
                canvas.clipPath(path);
            }
            Drawable drawable = this.W;
            if (!(drawable instanceof wn7) || ((wn7) drawable).t != null) {
                f = this.T.f(false, 1.0f);
            }
            Drawable drawable2 = this.V;
            if (drawable2 != null && f < 1.0f) {
                drawable2.setAlpha((int) ((1.0f - f) * 255.0f));
                kgb.j(canvas, this.V, getWidth(), getHeight());
            }
            this.W.setAlpha((int) (f * 255.0f));
            kgb.j(canvas, this.W, getWidth(), getHeight());
            if (this.k0) {
                canvas.restore();
            }
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a0);
        }
        i53 i53Var = this.E0;
        if (i53Var != null) {
            i53Var.d.b(canvas2, true);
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
                    canvas2.translate(kgbVar.k0 / 2.0f, kgbVar.l0 / 2.0f);
                    canvas2.rotate(-this.d.Q);
                    kgb kgbVar2 = this.d;
                    int i = kgbVar2.k0;
                    int i2 = kgbVar2.l0;
                    int i3 = kgbVar2.Q;
                    nu6 nu6Var2 = kgbVar2.m0;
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
                    kgb kgbVar3 = this.d;
                    canvas2.translate((-kgbVar3.k0) / 2.0f, (-kgbVar3.l0) / 2.0f);
                }
                Paint paint = this.U;
                paint.setAlpha((int) ((1.0f - e) * 255.0f));
                int width = this.a.getWidth();
                int height = this.a.getHeight();
                Rect rect = this.b;
                rect.set(0, 0, width, height);
                kgb kgbVar4 = this.d;
                int i4 = kgbVar4.k0;
                int i5 = kgbVar4.l0;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.av8.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        kgb kgbVar;
        kgb kgbVar2;
        z9f z9fVar = this.n;
        if (view == z9fVar && (kgbVar2 = this.d) != null && kgbVar2.u) {
            return false;
        }
        if ((view == z9fVar || view == this.r) && (kgbVar = this.d) != null && kgbVar.m0 != null) {
            canvas.save();
            canvas.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
            canvas.concat(this.d.n0);
            kgb kgbVar3 = this.d;
            if (kgbVar3.m0 != null) {
                canvas.translate(kgbVar3.k0 / 2.0f, kgbVar3.l0 / 2.0f);
                canvas.rotate(-this.d.Q);
                kgb kgbVar4 = this.d;
                int i = kgbVar4.k0;
                int i2 = kgbVar4.l0;
                int i3 = kgbVar4.Q;
                nu6 nu6Var = kgbVar4.m0;
                if (((i3 + nu6Var.k) / 90) % 2 == 1) {
                    i2 = i;
                    i = i2;
                }
                float f = nu6Var.e;
                float f2 = nu6Var.f;
                canvas.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (i * f) / 2.0f, (i2 * f2) / 2.0f);
                canvas.rotate(this.d.Q);
                kgb kgbVar5 = this.d;
                canvas.translate((-kgbVar5.k0) / 2.0f, (-kgbVar5.l0) / 2.0f);
            }
            canvas.concat(this.l0);
            canvas.scale(1.0f / (getWidth() / this.d.i0), 1.0f / (getHeight() / this.d.j0));
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void g(d8f d8fVar, View... viewArr) {
        z9f z9fVar;
        int M = (int) (nm.M(26.0f) * nm.p);
        int M2 = (int) (nm.M(30.33f) * nm.p);
        int M3 = (int) (nm.M(4.0f) * nm.p);
        ?? r5 = new Bitmap[viewArr.length];
        for (int i = 0; i < viewArr.length; i++) {
            View view = viewArr[i];
            if (view != null && view.getWidth() >= 0 && viewArr[i].getHeight() > 0) {
                View view2 = viewArr[i];
                if (view2 == this && (z9fVar = this.n) != null) {
                    r5[i] = z9fVar.getBitmap();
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
        Utilities.e.b(new gv2(M, M2, M3, r5, d8fVar, (byte) 1));
    }

    public int getContentHeight() {
        kgb kgbVar = this.d;
        if (kgbVar == null) {
            return 1;
        }
        return kgbVar.l0;
    }

    public int getContentWidth() {
        kgb kgbVar = this.d;
        if (kgbVar == null) {
            return 1;
        }
        return kgbVar.k0;
    }

    public long getCurrentPosition() {
        ccf ccfVar = this.e;
        if (ccfVar != null) {
            return ccfVar.S();
        }
        ccf ccfVar2 = this.y;
        if (ccfVar2 != null) {
            return ccfVar2.S();
        }
        ccf ccfVar3 = this.H;
        if (ccfVar3 != null) {
            return ccfVar3.S();
        }
        return 0L;
    }

    public long getDuration() {
        kgb kgbVar = this.d;
        if (kgbVar != null) {
            double d = kgbVar.i;
            if (d >= 0.0d) {
                return (long) (d * 1000.0d);
            }
        }
        ccf ccfVar = this.e;
        if (ccfVar != null && ccfVar.U() != -9223372036854775807L) {
            return this.e.U();
        }
        return 1L;
    }

    public int getOrientation() {
        kgb kgbVar = this.d;
        if (kgbVar == null) {
            return 0;
        }
        return kgbVar.Q;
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

    public z9f getTextureView() {
        return this.n;
    }

    public abstract void h();

    public final boolean i() {
        kgb kgbVar;
        if (this.I != null && (kgbVar = this.d) != null && kgbVar.v()) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        return !this.D0.contains(-9982);
    }

    public final void k(defpackage.kgb r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.av8.k(kgb):void");
    }

    public final void l(kgb kgbVar) {
        this.d = kgbVar;
        if (kgbVar == null) {
            setupImage(null);
            u(null);
            this.a0.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (kgbVar.K) {
            setupImage(kgbVar);
            if (kgbVar.A0 == 0 && kgbVar.B0 == 0) {
                kgbVar.y(new hh8((mjb) this, (byte) 26));
            } else {
                r();
            }
        } else {
            setupImage(kgbVar);
            r();
        }
        a();
        u(kgbVar);
        q(kgbVar, false);
        s(kgbVar, null, false);
    }

    public final void m(long j) {
        ccf ccfVar = this.e;
        if (ccfVar != null) {
            ccfVar.p0(j, false);
        } else if (i()) {
            this.I.m(j, false);
        } else {
            ccf ccfVar2 = this.y;
            if (ccfVar2 != null) {
                ccfVar2.p0(j, false);
            } else {
                ccf ccfVar3 = this.H;
                if (ccfVar3 != null) {
                    ccfVar3.p0(j, false);
                }
            }
        }
        w(true);
        y(true);
    }

    public final void n(kgb kgbVar, oeb oebVar, long j) {
        this.d = kgbVar;
        if (kgbVar == null) {
            t(null, oebVar, j);
            setupImage(null);
            setupCollage(null);
            u(null);
            this.a0.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (kgbVar.v()) {
            setupImage(null);
            t(null, oebVar, j);
            setupCollage(kgbVar);
        } else if (kgbVar.K) {
            setupImage(kgbVar);
            setupCollage(null);
            t(kgbVar, oebVar, j);
            if (kgbVar.A0 == 0 && kgbVar.B0 == 0) {
                kgbVar.y(new zu8(this, (byte) 0));
            } else {
                r();
            }
        } else {
            setupCollage(null);
            t(null, oebVar, 0L);
            setupImage(kgbVar);
            r();
        }
        a();
        u(kgbVar);
        q(kgbVar, false);
        s(kgbVar, null, false);
    }

    public final void o(TextureView textureView, kh8 kh8Var) {
        TextureView textureView2 = this.r;
        if (textureView2 != null) {
            removeView(textureView2);
            this.r = null;
        }
        this.s = kh8Var;
        this.r = textureView;
        if (kh8Var != null) {
            int i = this.b0;
            int i2 = this.c0;
            lk4 lk4Var = kh8Var.p0;
            if (lk4Var != null) {
                lk4Var.f(i, i2);
            } else {
                kh8Var.N0 = i;
                kh8Var.O0 = i2;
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

    public final void p(xa7 xa7Var) {
        long j;
        int maxCount;
        kgb kgbVar = this.d;
        if (kgbVar != null) {
            kgbVar.j = true;
            float f = 1.0f;
            if (xa7Var != null) {
                int i = xa7Var.K1;
                if (xa7Var.k != null) {
                    TLRPC.Document I0 = xa7Var.I0();
                    int i2 = 0;
                    if (I0 != null && I0.id != 0) {
                        this.d.z = new i3c((byte) 0);
                        h3c h3cVar = this.d.z;
                        h3cVar.id = I0.id;
                        h3cVar.file_reference = I0.file_reference;
                        h3cVar.access_hash = I0.access_hash;
                    }
                    if (!TextUtils.isEmpty(xa7Var.k.attachPath)) {
                        this.d.y = xa7Var.k.attachPath;
                    } else {
                        og4.I(i);
                        File M = og4.M(I0, null, false, true);
                        if (M == null || !M.exists()) {
                            og4.I(i);
                            M = og4.M(I0, null, true, true);
                            if (M != null && M.exists()) {
                                this.d.y = M.getAbsolutePath();
                            } else {
                                kgb kgbVar2 = this.d;
                                kgbVar2.y = null;
                                kgbVar2.z = null;
                                kgbVar2.A = null;
                                kgbVar2.B = null;
                                kgbVar2.D = 0L;
                                kgbVar2.C = 0L;
                                kgbVar2.E = 0.0f;
                                kgbVar2.F = 1.0f;
                                return;
                            }
                        }
                        this.d.y = M.getAbsolutePath();
                    }
                    kgb kgbVar3 = this.d;
                    kgbVar3.A = null;
                    kgbVar3.B = null;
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
                    kgb kgbVar4 = this.d;
                    kgbVar4.D = 0L;
                    if (kgbVar4.K) {
                        kgbVar4.D = kgbVar4.Z * ((float) getDuration());
                    }
                    this.d.E = 0.0f;
                    if (i()) {
                        ArrayList arrayList2 = this.I.h;
                        int size2 = arrayList2.size();
                        while (i2 < size2) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            kgb kgbVar5 = ((dn2) obj).n;
                            if (kgbVar5 != null && kgbVar5.K) {
                                j = this.I.getDuration();
                                break;
                            }
                        }
                    }
                    kgb kgbVar6 = this.d;
                    if (kgbVar6.K) {
                        j = getDuration();
                    } else {
                        j = kgbVar6.C;
                    }
                    qne qneVar = this.J;
                    if (qneVar == null) {
                        maxCount = 1;
                    } else {
                        maxCount = qneVar.getMaxCount();
                    }
                    kgb kgbVar7 = this.d;
                    if (kgbVar7.C != 0) {
                        f = Math.min(1.0f, ((float) Math.min(j, maxCount * 59000)) / ((float) this.d.C));
                    }
                    kgbVar7.F = f;
                }
            }
            kgbVar.y = null;
            kgbVar.z = null;
            kgbVar.A = null;
            kgbVar.B = null;
            kgbVar.D = 0L;
            kgbVar.C = 0L;
            kgbVar.E = 0.0f;
            kgbVar.F = 1.0f;
        }
        q(this.d, true);
    }

    public final void q(kgb kgbVar, boolean z) {
        boolean z2;
        String str;
        float f;
        float f2;
        float f3;
        ccf ccfVar = this.H;
        if (ccfVar != null) {
            ccfVar.f0();
            this.H.l0();
            this.H = null;
        }
        if (kgbVar != null) {
            qne qneVar = this.J;
            boolean z3 = false;
            if (qneVar != null) {
                String str2 = kgbVar.y;
                String str3 = kgbVar.A;
                String str4 = kgbVar.B;
                long j = kgbVar.C;
                long j2 = kgbVar.D;
                float f4 = kgbVar.E;
                float f5 = kgbVar.F;
                float f6 = kgbVar.G;
                if (!TextUtils.equals(qneVar.S, str2)) {
                    ine ineVar = qneVar.e0;
                    if (ineVar != null) {
                        ineVar.a();
                        qneVar.e0 = null;
                        qneVar.b0 = false;
                    }
                    qneVar.S = str2;
                    qneVar.v();
                }
                qneVar.S = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                qneVar.R = !isEmpty;
                if (isEmpty) {
                    qneVar.T = false;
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
                if (qneVar.R) {
                    qneVar.V = j;
                    qneVar.U = j2 - (((float) j) * f4);
                    qneVar.W = f4;
                    qneVar.a0 = f5;
                    qneVar.c0 = f6;
                    float f7 = 0.0f;
                    if (str != null) {
                        StaticLayout staticLayout = new StaticLayout(str, qneVar.P0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        qneVar.Q0 = staticLayout;
                        if (staticLayout.getLineCount() > 0) {
                            f2 = qneVar.Q0.getLineWidth(0);
                        } else {
                            f2 = 0.0f;
                        }
                        qneVar.R0 = f2;
                        if (qneVar.Q0.getLineCount() > 0) {
                            f3 = qneVar.Q0.getLineLeft(0);
                        } else {
                            f3 = 0.0f;
                        }
                        qneVar.S0 = f3;
                    } else {
                        qneVar.R0 = 0.0f;
                        qneVar.Q0 = null;
                    }
                    if (str4 != null) {
                        StaticLayout staticLayout2 = new StaticLayout(str4, qneVar.T0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        qneVar.U0 = staticLayout2;
                        if (staticLayout2.getLineCount() > 0) {
                            f = qneVar.U0.getLineWidth(0);
                        } else {
                            f = 0.0f;
                        }
                        qneVar.V0 = f;
                        if (qneVar.U0.getLineCount() > 0) {
                            f7 = qneVar.U0.getLineLeft(0);
                        }
                        qneVar.W0 = f7;
                    } else {
                        qneVar.V0 = 0.0f;
                        qneVar.U0 = null;
                    }
                }
                if (!z) {
                    z2 = true;
                    qneVar.i0.g(qneVar.R, true);
                } else {
                    z2 = true;
                }
                qneVar.invalidate();
            } else {
                z2 = true;
            }
            if (kgbVar.y != null) {
                ccf ccfVar2 = new ccf();
                this.H = ccfVar2;
                ccfVar2.H = z2;
                ccfVar2.N = new ph8(this, (byte) 2);
                ccfVar2.i0(Uri.fromFile(new File(kgbVar.y)), "other");
                b();
                if (this.e != null && getDuration() > 0) {
                    long duration = kgbVar.Z * ((float) getDuration());
                    this.e.p0(duration, false);
                    this.J.setProgress(duration);
                }
                z2 = true;
                w(true);
            }
            xjb xjbVar = ((mjb) this).G0;
            bjb bjbVar = xjbVar.z1;
            if (bjbVar != null) {
                kgb kgbVar2 = xjbVar.O1;
                if (kgbVar2 != null && kgbVar2.y != null) {
                    z3 = z2;
                }
                bjbVar.setHasAudio(z3);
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
            i = nm.q.y;
        }
        kgb kgbVar = this.d;
        int i2 = kgbVar.A0;
        Paint paint = this.a0;
        if (i2 != 0 && kgbVar.B0 != 0) {
            float f = i;
            kgb kgbVar2 = this.d;
            int i3 = kgbVar2.A0;
            this.b0 = i3;
            int i4 = kgbVar2.B0;
            this.c0 = i4;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{i3, i4}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            z9f z9fVar = this.n;
            if (z9fVar != null) {
                int i5 = this.b0;
                int i6 = this.c0;
                lk4 lk4Var = z9fVar.b;
                if (lk4Var == null) {
                    z9fVar.n = i5;
                    z9fVar.r = i6;
                } else {
                    lk4Var.f(i5, i6);
                }
            }
            kh8 kh8Var = this.s;
            if (kh8Var != null) {
                int i7 = this.b0;
                int i8 = this.c0;
                lk4 lk4Var2 = kh8Var.p0;
                if (lk4Var2 != null) {
                    lk4Var2.f(i7, i8);
                } else {
                    kh8Var.N0 = i7;
                    kh8Var.O0 = i8;
                }
            }
        } else {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                new fs0(this, i, (byte) 3).a(aih.b(bitmap, true));
            } else {
                paint.setShader(null);
            }
        }
        invalidate();
    }

    public final void s(kgb kgbVar, by9 by9Var, boolean z) {
        ccf ccfVar;
        if (kgbVar != null && kgbVar.o0 != null) {
            ccf ccfVar2 = this.y;
            if (ccfVar2 != null) {
                ccfVar2.l0();
                this.y = null;
            }
            ccf ccfVar3 = new ccf();
            this.y = ccfVar3;
            ccfVar3.H = true;
            ccfVar3.N = new f98(this, (byte) 8);
            this.y.i0(Uri.fromFile(kgbVar.o0), "other");
            b();
            this.x = by9Var;
            if (by9Var != null && (ccfVar = this.y) != null) {
                ccfVar.z0(by9Var.z0);
            }
            this.J.t(kgbVar.o0.getAbsolutePath(), kgbVar.q0, kgbVar.r0, kgbVar.s0, kgbVar.t0, kgbVar.u0, z);
            y(true);
            return;
        }
        ccf ccfVar4 = this.y;
        if (ccfVar4 != null) {
            ccfVar4.f0();
            this.y.l0();
            this.y = null;
        }
        qne qneVar = this.J;
        if (qneVar != null) {
            qneVar.setRoundNull(z);
        }
        this.x = null;
        nm.r(this.O);
    }

    public void set(kgb kgbVar) {
        n(kgbVar, null, 0L);
    }

    public void setAllowCropping(boolean z) {
        this.o0 = z;
    }

    public void setCollageView(en2 en2Var) {
        this.I = en2Var;
    }

    public void setCropEditorDrawing(i53 i53Var) {
        if (this.E0 != i53Var) {
            this.E0 = i53Var;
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

    public void setVideoTimelineView(qne qneVar) {
        this.J = qneVar;
        if (qneVar != null) {
            qneVar.setDelegate(new p77(this, (byte) 11));
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            set(null);
        }
    }

    public final void t(kgb kgbVar, oeb oebVar, long j) {
        tn0 tn0Var;
        long j2;
        boolean z;
        ArrayList arrayList;
        yn0 yn0Var;
        float f = 0.0f;
        if (kgbVar != null && !kgbVar.v()) {
            ccf ccfVar = this.e;
            if (ccfVar != null) {
                ccfVar.l0();
                this.e = null;
            }
            ccf ccfVar2 = new ccf();
            this.e = ccfVar2;
            ccfVar2.H = true;
            ccfVar2.N = new wa7((Object) this, (Object) kgbVar, (Object) new Runnable[]{oebVar}, false, (byte) 5);
            z9f z9fVar = this.n;
            if (z9fVar != null) {
                z9fVar.clearAnimation();
                z9f z9fVar2 = this.n;
                lk4 lk4Var = z9fVar2.b;
                if (lk4Var != null) {
                    lk4Var.postRunnable(new jk4(lk4Var, (byte) 0));
                }
                z9fVar2.a = null;
                removeView(this.n);
                this.n = null;
            }
            this.n = new z9f(this.e, getContext());
            this.K.e();
            z9f z9fVar3 = this.n;
            if (kgbVar.u) {
                tn0Var = null;
            } else {
                tn0Var = this.K;
            }
            z9fVar3.s = tn0Var;
            lk4 lk4Var2 = z9fVar3.b;
            if (lk4Var2 != null && (yn0Var = lk4Var2.M) != null) {
                tn0 tn0Var2 = yn0Var.t;
                if (tn0Var2 != null && tn0Var2.m != null) {
                    tn0Var2.m = null;
                }
                yn0Var.t = tn0Var;
                if (tn0Var != null && tn0Var.m != yn0Var) {
                    tn0Var.m = yn0Var;
                    tn0Var.d();
                }
            }
            this.n.setOpaque(false);
            a();
            p20 p20Var = this.L;
            if (p20Var != null && p20Var.g) {
                p20Var.a(this.n);
            } else {
                z9f z9fVar4 = this.n;
                if (oebVar != null) {
                    f = 1.0f;
                }
                z9fVar4.setAlpha(f);
                addView(this.n, nqh.e(-2, -2, 51));
            }
            gb7 gb7Var = new gb7(this, (byte) 19);
            jgb jgbVar = kgbVar.d1;
            if (jgbVar != null) {
                gb7Var.a(jgbVar);
            } else if (kgbVar.K && Build.VERSION.SDK_INT >= 24) {
                Utilities.e.b(new ggb(kgbVar, gb7Var, (byte) 1));
            } else {
                ?? obj = new Object();
                kgbVar.d1 = obj;
                gb7Var.a(obj);
            }
            File file = kgbVar.Z0;
            if (file == null) {
                file = kgbVar.L;
            }
            this.e.i0(Uri.fromFile(file), "other");
            this.e.t0(this.D0.isEmpty());
            this.e.r0(true);
            if (kgbVar.h) {
                j2 = (kgbVar.Z * ((float) kgbVar.h0)) + ((float) j);
            } else {
                j2 = j;
            }
            int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i > 0) {
                this.e.p0(j2, false);
            }
            b();
            w(true);
            if (kgbVar.u && (arrayList = kgbVar.v) != null && arrayList.size() == 1 && ((xa7) kgbVar.v.get(0)).D == 5) {
                z = true;
            } else {
                z = false;
            }
            qne qneVar = this.J;
            File file2 = kgbVar.Z0;
            if (file2 == null) {
                file2 = kgbVar.L;
            }
            qneVar.u(z, file2.getAbsolutePath(), getDuration(), kgbVar.P);
            this.J.setVideoLeft(kgbVar.Z);
            this.J.setVideoRight(kgbVar.a0);
            qne qneVar2 = this.J;
            if (qneVar2 != null && i > 0) {
                qneVar2.setProgress(j2);
                return;
            }
            return;
        }
        ccf ccfVar3 = this.e;
        if (ccfVar3 != null) {
            ccfVar3.f0();
            this.e.l0();
            this.e = null;
        }
        p20 p20Var2 = this.L;
        if (p20Var2 != null && p20Var2.g) {
            p20Var2.a(null);
        } else {
            z9f z9fVar5 = this.n;
            if (z9fVar5 != null) {
                z9fVar5.clearAnimation();
                this.n.animate().alpha(0.0f).withEndAction(new zu8(this, (byte) 5)).start();
            }
        }
        qne qneVar3 = this.J;
        if (qneVar3 != null) {
            qneVar3.u(false, null, 1L, 0.0f);
        }
        nm.r(this.O);
        if (oebVar != null) {
            nm.h3(oebVar);
        }
    }

    public final void u(kgb kgbVar) {
        Drawable drawable = this.W;
        this.V = drawable;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        if (kgbVar == null) {
            this.W = null;
            return;
        }
        long j = kgbVar.z0;
        if (j != Long.MIN_VALUE) {
            Drawable d = d(this.W, kgbVar.a, j, kgbVar.y0);
            kgbVar.x0 = d;
            this.W = d;
            if (this.V != d) {
                this.V = null;
            }
            if (d != null) {
                d.setCallback(this);
            }
            tn0 tn0Var = this.K;
            if (tn0Var != null) {
                Drawable drawable2 = this.W;
                if (drawable2 != null) {
                    if (drawable2 instanceof BitmapDrawable) {
                        tn0Var.f(((BitmapDrawable) drawable2).getBitmap(), false);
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
                        tn0Var.f(createBitmap, true);
                    }
                } else {
                    tn0Var.f(null, false);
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
        kgb kgbVar;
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
                f = srh.a(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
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
                float width = kgbVar.i0 / getWidth();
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
                                nm.c4(this);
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
                                nm.c4(this);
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
                        xjb xjbVar = ((mjb) this).G0;
                        xjbVar.s1.a(true, false, xjbVar.m0);
                        xjbVar.s1.b(xjbVar.g1.getText());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.av8.w(boolean):void");
    }

    public final void x(int i, boolean z) {
        HashSet hashSet = this.D0;
        if (z) {
            hashSet.add(Integer.valueOf(i));
        } else {
            hashSet.remove(Integer.valueOf(i));
        }
        ccf ccfVar = this.e;
        if (ccfVar != null) {
            ccfVar.t0(hashSet.isEmpty());
        }
        en2 en2Var = this.I;
        if (en2Var != null) {
            en2Var.setPlaying(hashSet.isEmpty());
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
                by9 by9Var = this.x;
                if (by9Var != null && !by9Var.G0) {
                    by9Var.G0 = true;
                    by9Var.H0.g(true, true);
                    by9Var.invalidate();
                }
                long S2 = this.y.S();
                if (z && this.y.U() != -9223372036854775807L) {
                    float U = ((float) S2) / ((float) this.y.U());
                    kgb kgbVar = this.d;
                    if ((U < kgbVar.s0 || U > kgbVar.t0) && System.currentTimeMillis() - this.N > 500) {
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
            kgb kgbVar2 = this.d;
            float f2 = kgbVar2.t0;
            float f3 = kgbVar2.s0;
            long j = (f2 - f3) * ((float) kgbVar2.q0);
            long j2 = kgbVar2.r0;
            if (S >= j2 && S <= j + j2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!c0 || !z2) {
                z3 = false;
            }
            long j3 = (S - j2) + (f3 * f);
            by9 by9Var2 = this.x;
            if (by9Var2 != null && by9Var2.G0 != z2) {
                by9Var2.G0 = z2;
                by9Var2.invalidate();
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
