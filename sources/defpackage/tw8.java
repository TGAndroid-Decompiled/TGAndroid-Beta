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
public abstract class tw8 extends FrameLayout {
    public static final int F0 = 0;
    public boolean A0;
    public long B0;
    public Runnable C0;
    public final HashSet D0;
    public j53 E0;
    public yff H;
    public fn2 I;
    public rqe J;
    public final tn0 K;
    public final p20 L;
    public long M;
    public long N;
    public final sw8 O;
    public final sw8 P;
    public final sw8 Q;
    public bkb R;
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
    public fib d;
    public final Matrix d0;
    public yff e;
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
    public udf n;
    public final Matrix n0;
    public boolean o0;
    public final PointF p0;
    public final PointF q0;
    public TextureView r;
    public float r0;
    public cj8 s;
    public double s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;
    public bkb w;
    public final Matrix w0;
    public uz9 x;
    public final Matrix x0;
    public yff y;
    public float y0;
    public boolean z0;

    public tw8(Activity activity, tn0 tn0Var, p20 p20Var) {
        super(activity);
        this.b = new Rect();
        this.c = new Rect();
        Paint paint = new Paint(1);
        new sw8(this, (byte) 1);
        this.O = new sw8(this, (byte) 2);
        this.P = new sw8(this, (byte) 3);
        this.Q = new sw8(this, (byte) 4);
        this.T = new sn(this, 0L, 350L, i63.h);
        this.U = new Paint(7);
        this.a0 = new Paint(1);
        this.d0 = new Matrix();
        this.e0 = new float[2];
        this.i0 = true;
        this.j0 = new sn(this, 0L, 320L, i63.g);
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
        m4d m4dVar = null;
        if (j == Long.MIN_VALUE) {
            return null;
        }
        if (j >= 0) {
            l2d c2 = mk7.w1(i).c2(j);
            if (c2 != null) {
                m4dVar = c2.wallpaper;
            }
        } else {
            dxb P0 = mk7.w1(i).P0(-j);
            if (P0 != null) {
                m4dVar = P0.wallpaper;
            }
        }
        return e(drawable, i, m4dVar, z);
    }

    public static android.graphics.drawable.Drawable e(android.graphics.drawable.Drawable r5, int r6, defpackage.m4d r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tw8.e(android.graphics.drawable.Drawable, int, m4d, boolean):android.graphics.drawable.Drawable");
    }

    public static Drawable f(int i, final y24 y24Var, final boolean z) {
        if (y24Var.m()) {
            yle.G(y24.d(z), y24Var.g(i, z ? 1 : 0), ((x24) y24Var.f.get(z ? 1 : 0)).g, 0, false);
            return new ColorDrawable(-16777216);
        }
        SparseIntArray g = y24Var.g(i, z ? 1 : 0);
        int i2 = yle.ye;
        int i3 = g.get(i2, yle.v0(null, i2, false));
        int i4 = yle.ze;
        int i5 = g.get(i4, yle.v0(null, i4, false));
        int i6 = yle.Ae;
        int i7 = g.get(i6, yle.v0(null, i6, false));
        int i8 = yle.Be;
        int i9 = g.get(i8, yle.v0(null, i8, false));
        final bp7 bp7Var = new bp7();
        bp7Var.v(y24Var.k(z ? 1 : 0).settings.intensity, bp7Var.t);
        bp7Var.q(true, i3, i5, i7, i9);
        bp7Var.x(0);
        final int f = bp7Var.f();
        y24Var.o(z ? 1 : 0, new ResultCallback() {
            @Override
            public final void onComplete(Object obj) {
                Pair pair = (Pair) obj;
                if (pair != null) {
                    long longValue = ((Long) pair.first).longValue();
                    Bitmap bitmap = ((kwf) pair.second).a;
                    y24 y24Var2 = y24.this;
                    if (longValue == y24Var2.i(z ? 1 : 0) && bitmap != null) {
                        int i10 = y24Var2.k(z ? 1 : 0).settings.intensity;
                        bp7 bp7Var2 = bp7Var;
                        bp7Var2.v(i10, bitmap);
                        bp7Var2.w(f);
                        bp7Var2.u(1.0f);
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
        return bp7Var;
    }

    private void setupCollage(fib fibVar) {
        ArrayList<fib> arrayList;
        rqe rqeVar = this.J;
        if (rqeVar != null) {
            if (fibVar != null) {
                arrayList = fibVar.T;
            } else {
                arrayList = null;
            }
            rqeVar.setCollage(arrayList);
        }
    }

    private void setupImage(fib fibVar) {
        Utilities.g.b(new oc8(this, fibVar, (byte) 28));
    }

    public abstract void a();

    public final void b() {
        float f;
        float f2;
        yff yffVar = this.e;
        float f3 = 0.0f;
        if (yffVar != null) {
            if (!this.S) {
                fib fibVar = this.d;
                if (fibVar != null) {
                    if (!fibVar.Y) {
                        f2 = fibVar.P;
                    }
                } else {
                    f2 = 1.0f;
                }
                yffVar.B0(f2);
            }
            f2 = 0.0f;
            yffVar.B0(f2);
        }
        yff yffVar2 = this.y;
        if (yffVar2 != null) {
            if (this.S) {
                f = 0.0f;
            } else {
                fib fibVar2 = this.d;
                if (fibVar2 != null) {
                    f = fibVar2.u0;
                } else {
                    f = 1.0f;
                }
            }
            yffVar2.B0(f);
        }
        yff yffVar3 = this.H;
        if (yffVar3 != null) {
            if (!this.S) {
                fib fibVar3 = this.d;
                if (fibVar3 != null) {
                    f3 = fibVar3.G;
                } else {
                    f3 = 1.0f;
                }
            }
            yffVar3.B0(f3);
        }
        fn2 fn2Var = this.I;
        if (fn2Var != null) {
            fn2Var.setMuted(this.S);
        }
    }

    public final void c(Matrix matrix) {
        fib fibVar = this.d;
        if (fibVar == null) {
            return;
        }
        float[] fArr = this.e0;
        fArr[0] = fibVar.k0 / 2.0f;
        fArr[1] = fibVar.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.f0 = fArr[0];
        this.g0 = fArr[1];
        fib fibVar2 = this.d;
        fArr[0] = fibVar2.k0;
        fArr[1] = fibVar2.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.h0 = (float) Math.toDegrees(Math.atan2(fArr[1] - this.g0, fArr[0] - this.f0));
        float f = fArr[0];
        float f2 = fArr[1];
        fib fibVar3 = this.d;
        fArr[0] = fibVar3.k0 / 2.0f;
        fArr[1] = fibVar3.l0;
        matrix.mapPoints(fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        boolean z;
        fib fibVar;
        tv6 tv6Var;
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
            if (!(drawable instanceof bp7) || ((bp7) drawable).t != null) {
                f = this.T.f(false, 1.0f);
            }
            Drawable drawable2 = this.V;
            if (drawable2 != null && f < 1.0f) {
                drawable2.setAlpha((int) ((1.0f - f) * 255.0f));
                fib.j(canvas, this.V, getWidth(), getHeight());
            }
            this.W.setAlpha((int) (f * 255.0f));
            fib.j(canvas, this.W, getWidth(), getHeight());
            if (this.k0) {
                canvas.restore();
            }
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a0);
        }
        j53 j53Var = this.E0;
        if (j53Var != null) {
            j53Var.d.b(canvas2, true);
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
                    canvas2.translate(fibVar.k0 / 2.0f, fibVar.l0 / 2.0f);
                    canvas2.rotate(-this.d.Q);
                    fib fibVar2 = this.d;
                    int i = fibVar2.k0;
                    int i2 = fibVar2.l0;
                    int i3 = fibVar2.Q;
                    tv6 tv6Var2 = fibVar2.m0;
                    if (((i3 + tv6Var2.k) / 90) % 2 == 1) {
                        i2 = i;
                        i = i2;
                    }
                    float f2 = tv6Var2.e;
                    float f3 = tv6Var2.f;
                    float f4 = i;
                    float f5 = i2;
                    canvas2.clipRect(((-i) * f2) / 2.0f, ((-i2) * f3) / 2.0f, (f2 * f4) / 2.0f, (f3 * f5) / 2.0f);
                    float f6 = this.d.m0.c;
                    canvas2.scale(f6, f6);
                    tv6 tv6Var3 = this.d.m0;
                    canvas2.translate(tv6Var3.a * f4, tv6Var3.b * f5);
                    canvas2.rotate(this.d.m0.d + tv6Var.k);
                    if (this.d.m0.l) {
                        canvas2.scale(-1.0f, 1.0f);
                    }
                    canvas2.rotate(this.d.Q);
                    fib fibVar3 = this.d;
                    canvas2.translate((-fibVar3.k0) / 2.0f, (-fibVar3.l0) / 2.0f);
                }
                Paint paint = this.U;
                paint.setAlpha((int) ((1.0f - e) * 255.0f));
                int width = this.a.getWidth();
                int height = this.a.getHeight();
                Rect rect = this.b;
                rect.set(0, 0, width, height);
                fib fibVar4 = this.d;
                int i4 = fibVar4.k0;
                int i5 = fibVar4.l0;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tw8.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        fib fibVar;
        fib fibVar2;
        udf udfVar = this.n;
        if (view == udfVar && (fibVar2 = this.d) != null && fibVar2.u) {
            return false;
        }
        if ((view == udfVar || view == this.r) && (fibVar = this.d) != null && fibVar.m0 != null) {
            canvas.save();
            canvas.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
            canvas.concat(this.d.n0);
            fib fibVar3 = this.d;
            if (fibVar3.m0 != null) {
                canvas.translate(fibVar3.k0 / 2.0f, fibVar3.l0 / 2.0f);
                canvas.rotate(-this.d.Q);
                fib fibVar4 = this.d;
                int i = fibVar4.k0;
                int i2 = fibVar4.l0;
                int i3 = fibVar4.Q;
                tv6 tv6Var = fibVar4.m0;
                if (((i3 + tv6Var.k) / 90) % 2 == 1) {
                    i2 = i;
                    i = i2;
                }
                float f = tv6Var.e;
                float f2 = tv6Var.f;
                canvas.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (i * f) / 2.0f, (i2 * f2) / 2.0f);
                canvas.rotate(this.d.Q);
                fib fibVar5 = this.d;
                canvas.translate((-fibVar5.k0) / 2.0f, (-fibVar5.l0) / 2.0f);
            }
            canvas.concat(this.l0);
            canvas.scale(1.0f / (getWidth() / this.d.i0), 1.0f / (getHeight() / this.d.j0));
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void g(ubf ubfVar, View... viewArr) {
        udf udfVar;
        int M = (int) (nm.M(26.0f) * nm.p);
        int M2 = (int) (nm.M(30.33f) * nm.p);
        int M3 = (int) (nm.M(4.0f) * nm.p);
        ?? r5 = new Bitmap[viewArr.length];
        for (int i = 0; i < viewArr.length; i++) {
            View view = viewArr[i];
            if (view != null && view.getWidth() >= 0 && viewArr[i].getHeight() > 0) {
                View view2 = viewArr[i];
                if (view2 == this && (udfVar = this.n) != null) {
                    r5[i] = udfVar.getBitmap();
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
        Utilities.e.b(new hv2(M, M2, M3, r5, ubfVar, (byte) 1));
    }

    public int getContentHeight() {
        fib fibVar = this.d;
        if (fibVar == null) {
            return 1;
        }
        return fibVar.l0;
    }

    public int getContentWidth() {
        fib fibVar = this.d;
        if (fibVar == null) {
            return 1;
        }
        return fibVar.k0;
    }

    public long getCurrentPosition() {
        yff yffVar = this.e;
        if (yffVar != null) {
            return yffVar.S();
        }
        yff yffVar2 = this.y;
        if (yffVar2 != null) {
            return yffVar2.S();
        }
        yff yffVar3 = this.H;
        if (yffVar3 != null) {
            return yffVar3.S();
        }
        return 0L;
    }

    public long getDuration() {
        fib fibVar = this.d;
        if (fibVar != null) {
            double d = fibVar.i;
            if (d >= 0.0d) {
                return (long) (d * 1000.0d);
            }
        }
        yff yffVar = this.e;
        if (yffVar != null && yffVar.U() != -9223372036854775807L) {
            return this.e.U();
        }
        return 1L;
    }

    public int getOrientation() {
        fib fibVar = this.d;
        if (fibVar == null) {
            return 0;
        }
        return fibVar.Q;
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

    public udf getTextureView() {
        return this.n;
    }

    public abstract void h();

    public final boolean i() {
        fib fibVar;
        if (this.I != null && (fibVar = this.d) != null && fibVar.v()) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        return !this.D0.contains(-9982);
    }

    public final void k(defpackage.fib r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tw8.k(fib):void");
    }

    public final void l(fib fibVar) {
        this.d = fibVar;
        if (fibVar == null) {
            setupImage(null);
            u(null);
            this.a0.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (fibVar.K) {
            setupImage(fibVar);
            if (fibVar.A0 == 0 && fibVar.B0 == 0) {
                fibVar.y(new zh8((hlb) this, (byte) 28));
            } else {
                r();
            }
        } else {
            setupImage(fibVar);
            r();
        }
        a();
        u(fibVar);
        q(fibVar, false);
        s(fibVar, null, false);
    }

    public final void m(long j) {
        yff yffVar = this.e;
        if (yffVar != null) {
            yffVar.p0(j, false);
        } else if (i()) {
            this.I.m(j, false);
        } else {
            yff yffVar2 = this.y;
            if (yffVar2 != null) {
                yffVar2.p0(j, false);
            } else {
                yff yffVar3 = this.H;
                if (yffVar3 != null) {
                    yffVar3.p0(j, false);
                }
            }
        }
        w(true);
        y(true);
    }

    public final void n(fib fibVar, ufb ufbVar, long j) {
        this.d = fibVar;
        if (fibVar == null) {
            t(null, ufbVar, j);
            setupImage(null);
            setupCollage(null);
            u(null);
            this.a0.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (fibVar.v()) {
            setupImage(null);
            t(null, ufbVar, j);
            setupCollage(fibVar);
        } else if (fibVar.K) {
            setupImage(fibVar);
            setupCollage(null);
            t(fibVar, ufbVar, j);
            if (fibVar.A0 == 0 && fibVar.B0 == 0) {
                fibVar.y(new sw8(this, (byte) 0));
            } else {
                r();
            }
        } else {
            setupCollage(null);
            t(null, ufbVar, 0L);
            setupImage(fibVar);
            r();
        }
        a();
        u(fibVar);
        q(fibVar, false);
        s(fibVar, null, false);
    }

    public final void o(TextureView textureView, cj8 cj8Var) {
        TextureView textureView2 = this.r;
        if (textureView2 != null) {
            removeView(textureView2);
            this.r = null;
        }
        this.s = cj8Var;
        this.r = textureView;
        if (cj8Var != null) {
            int i = this.b0;
            int i2 = this.c0;
            mk4 mk4Var = cj8Var.p0;
            if (mk4Var != null) {
                mk4Var.f(i, i2);
            } else {
                cj8Var.N0 = i;
                cj8Var.O0 = i2;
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

    public final void p(dc7 dc7Var) {
        long j;
        int maxCount;
        fib fibVar = this.d;
        if (fibVar != null) {
            fibVar.j = true;
            float f = 1.0f;
            if (dc7Var != null) {
                int i = dc7Var.K1;
                if (dc7Var.k != null) {
                    TLRPC.Document I0 = dc7Var.I0();
                    int i2 = 0;
                    if (I0 != null && I0.id != 0) {
                        this.d.z = new z5c((byte) 0);
                        y5c y5cVar = this.d.z;
                        y5cVar.id = I0.id;
                        y5cVar.file_reference = I0.file_reference;
                        y5cVar.access_hash = I0.access_hash;
                    }
                    if (!TextUtils.isEmpty(dc7Var.k.attachPath)) {
                        this.d.y = dc7Var.k.attachPath;
                    } else {
                        pg4.I(i);
                        File M = pg4.M(I0, null, false, true);
                        if (M == null || !M.exists()) {
                            pg4.I(i);
                            M = pg4.M(I0, null, true, true);
                            if (M != null && M.exists()) {
                                this.d.y = M.getAbsolutePath();
                            } else {
                                fib fibVar2 = this.d;
                                fibVar2.y = null;
                                fibVar2.z = null;
                                fibVar2.A = null;
                                fibVar2.B = null;
                                fibVar2.D = 0L;
                                fibVar2.C = 0L;
                                fibVar2.E = 0.0f;
                                fibVar2.F = 1.0f;
                                return;
                            }
                        }
                        this.d.y = M.getAbsolutePath();
                    }
                    fib fibVar3 = this.d;
                    fibVar3.A = null;
                    fibVar3.B = null;
                    if (I0 != null) {
                        ArrayList<u0c> arrayList = I0.attributes;
                        int size = arrayList.size();
                        int i3 = 0;
                        while (true) {
                            if (i3 >= size) {
                                break;
                            }
                            u0c u0cVar = arrayList.get(i3);
                            i3++;
                            u0c u0cVar2 = u0cVar;
                            if (u0cVar2 instanceof TLRPC.TL_documentAttributeAudio) {
                                this.d.A = u0cVar2.performer;
                                if (!TextUtils.isEmpty(u0cVar2.title)) {
                                    this.d.B = u0cVar2.title;
                                }
                                this.d.C = (long) (u0cVar2.duration * 1000.0d);
                            } else if (u0cVar2 instanceof x0c) {
                                this.d.B = u0cVar2.file_name;
                            }
                        }
                    }
                    fib fibVar4 = this.d;
                    fibVar4.D = 0L;
                    if (fibVar4.K) {
                        fibVar4.D = fibVar4.Z * ((float) getDuration());
                    }
                    this.d.E = 0.0f;
                    if (i()) {
                        ArrayList arrayList2 = this.I.h;
                        int size2 = arrayList2.size();
                        while (i2 < size2) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            fib fibVar5 = ((en2) obj).n;
                            if (fibVar5 != null && fibVar5.K) {
                                j = this.I.getDuration();
                                break;
                            }
                        }
                    }
                    fib fibVar6 = this.d;
                    if (fibVar6.K) {
                        j = getDuration();
                    } else {
                        j = fibVar6.C;
                    }
                    rqe rqeVar = this.J;
                    if (rqeVar == null) {
                        maxCount = 1;
                    } else {
                        maxCount = rqeVar.getMaxCount();
                    }
                    fib fibVar7 = this.d;
                    if (fibVar7.C != 0) {
                        f = Math.min(1.0f, ((float) Math.min(j, maxCount * 59000)) / ((float) this.d.C));
                    }
                    fibVar7.F = f;
                }
            }
            fibVar.y = null;
            fibVar.z = null;
            fibVar.A = null;
            fibVar.B = null;
            fibVar.D = 0L;
            fibVar.C = 0L;
            fibVar.E = 0.0f;
            fibVar.F = 1.0f;
        }
        q(this.d, true);
    }

    public final void q(fib fibVar, boolean z) {
        boolean z2;
        String str;
        float f;
        float f2;
        float f3;
        yff yffVar = this.H;
        if (yffVar != null) {
            yffVar.f0();
            this.H.l0();
            this.H = null;
        }
        if (fibVar != null) {
            rqe rqeVar = this.J;
            boolean z3 = false;
            if (rqeVar != null) {
                String str2 = fibVar.y;
                String str3 = fibVar.A;
                String str4 = fibVar.B;
                long j = fibVar.C;
                long j2 = fibVar.D;
                float f4 = fibVar.E;
                float f5 = fibVar.F;
                float f6 = fibVar.G;
                if (!TextUtils.equals(rqeVar.S, str2)) {
                    jqe jqeVar = rqeVar.e0;
                    if (jqeVar != null) {
                        jqeVar.a();
                        rqeVar.e0 = null;
                        rqeVar.b0 = false;
                    }
                    rqeVar.S = str2;
                    rqeVar.v();
                }
                rqeVar.S = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                rqeVar.R = !isEmpty;
                if (isEmpty) {
                    rqeVar.T = false;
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
                if (rqeVar.R) {
                    rqeVar.V = j;
                    rqeVar.U = j2 - (((float) j) * f4);
                    rqeVar.W = f4;
                    rqeVar.a0 = f5;
                    rqeVar.c0 = f6;
                    float f7 = 0.0f;
                    if (str != null) {
                        StaticLayout staticLayout = new StaticLayout(str, rqeVar.P0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        rqeVar.Q0 = staticLayout;
                        if (staticLayout.getLineCount() > 0) {
                            f2 = rqeVar.Q0.getLineWidth(0);
                        } else {
                            f2 = 0.0f;
                        }
                        rqeVar.R0 = f2;
                        if (rqeVar.Q0.getLineCount() > 0) {
                            f3 = rqeVar.Q0.getLineLeft(0);
                        } else {
                            f3 = 0.0f;
                        }
                        rqeVar.S0 = f3;
                    } else {
                        rqeVar.R0 = 0.0f;
                        rqeVar.Q0 = null;
                    }
                    if (str4 != null) {
                        StaticLayout staticLayout2 = new StaticLayout(str4, rqeVar.T0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        rqeVar.U0 = staticLayout2;
                        if (staticLayout2.getLineCount() > 0) {
                            f = rqeVar.U0.getLineWidth(0);
                        } else {
                            f = 0.0f;
                        }
                        rqeVar.V0 = f;
                        if (rqeVar.U0.getLineCount() > 0) {
                            f7 = rqeVar.U0.getLineLeft(0);
                        }
                        rqeVar.W0 = f7;
                    } else {
                        rqeVar.V0 = 0.0f;
                        rqeVar.U0 = null;
                    }
                }
                if (!z) {
                    z2 = true;
                    rqeVar.i0.g(rqeVar.R, true);
                } else {
                    z2 = true;
                }
                rqeVar.invalidate();
            } else {
                z2 = true;
            }
            if (fibVar.y != null) {
                yff yffVar2 = new yff();
                this.H = yffVar2;
                yffVar2.H = z2;
                yffVar2.N = new hj8(this, (byte) 2);
                yffVar2.i0(Uri.fromFile(new File(fibVar.y)), "other");
                b();
                if (this.e != null && getDuration() > 0) {
                    long duration = fibVar.Z * ((float) getDuration());
                    this.e.p0(duration, false);
                    this.J.setProgress(duration);
                }
                z2 = true;
                w(true);
            }
            rlb rlbVar = ((hlb) this).G0;
            wkb wkbVar = rlbVar.z1;
            if (wkbVar != null) {
                fib fibVar2 = rlbVar.O1;
                if (fibVar2 != null && fibVar2.y != null) {
                    z3 = z2;
                }
                wkbVar.setHasAudio(z3);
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
        fib fibVar = this.d;
        int i2 = fibVar.A0;
        Paint paint = this.a0;
        if (i2 != 0 && fibVar.B0 != 0) {
            float f = i;
            fib fibVar2 = this.d;
            int i3 = fibVar2.A0;
            this.b0 = i3;
            int i4 = fibVar2.B0;
            this.c0 = i4;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{i3, i4}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            udf udfVar = this.n;
            if (udfVar != null) {
                int i5 = this.b0;
                int i6 = this.c0;
                mk4 mk4Var = udfVar.b;
                if (mk4Var == null) {
                    udfVar.n = i5;
                    udfVar.r = i6;
                } else {
                    mk4Var.f(i5, i6);
                }
            }
            cj8 cj8Var = this.s;
            if (cj8Var != null) {
                int i7 = this.b0;
                int i8 = this.c0;
                mk4 mk4Var2 = cj8Var.p0;
                if (mk4Var2 != null) {
                    mk4Var2.f(i7, i8);
                } else {
                    cj8Var.N0 = i7;
                    cj8Var.O0 = i8;
                }
            }
        } else {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                new fs0(this, i, (byte) 3).a(tlh.b(bitmap, true));
            } else {
                paint.setShader(null);
            }
        }
        invalidate();
    }

    public final void s(fib fibVar, uz9 uz9Var, boolean z) {
        yff yffVar;
        if (fibVar != null && fibVar.o0 != null) {
            yff yffVar2 = this.y;
            if (yffVar2 != null) {
                yffVar2.l0();
                this.y = null;
            }
            yff yffVar3 = new yff();
            this.y = yffVar3;
            yffVar3.H = true;
            yffVar3.N = new xa8(this, (byte) 8);
            this.y.i0(Uri.fromFile(fibVar.o0), "other");
            b();
            this.x = uz9Var;
            if (uz9Var != null && (yffVar = this.y) != null) {
                yffVar.z0(uz9Var.z0);
            }
            this.J.t(fibVar.o0.getAbsolutePath(), fibVar.q0, fibVar.r0, fibVar.s0, fibVar.t0, fibVar.u0, z);
            y(true);
            return;
        }
        yff yffVar4 = this.y;
        if (yffVar4 != null) {
            yffVar4.f0();
            this.y.l0();
            this.y = null;
        }
        rqe rqeVar = this.J;
        if (rqeVar != null) {
            rqeVar.setRoundNull(z);
        }
        this.x = null;
        nm.r(this.O);
    }

    public void set(fib fibVar) {
        n(fibVar, null, 0L);
    }

    public void setAllowCropping(boolean z) {
        this.o0 = z;
    }

    public void setCollageView(fn2 fn2Var) {
        this.I = fn2Var;
    }

    public void setCropEditorDrawing(j53 j53Var) {
        if (this.E0 != j53Var) {
            this.E0 = j53Var;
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

    public void setVideoTimelineView(rqe rqeVar) {
        this.J = rqeVar;
        if (rqeVar != null) {
            rqeVar.setDelegate(new v87(this, (byte) 11));
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            set(null);
        }
    }

    public final void t(fib fibVar, ufb ufbVar, long j) {
        tn0 tn0Var;
        long j2;
        boolean z;
        ArrayList arrayList;
        yn0 yn0Var;
        float f = 0.0f;
        if (fibVar != null && !fibVar.v()) {
            yff yffVar = this.e;
            if (yffVar != null) {
                yffVar.l0();
                this.e = null;
            }
            yff yffVar2 = new yff();
            this.e = yffVar2;
            yffVar2.H = true;
            yffVar2.N = new cc7((Object) this, (Object) fibVar, (Object) new Runnable[]{ufbVar}, false, (byte) 5);
            udf udfVar = this.n;
            if (udfVar != null) {
                udfVar.clearAnimation();
                udf udfVar2 = this.n;
                mk4 mk4Var = udfVar2.b;
                if (mk4Var != null) {
                    mk4Var.postRunnable(new kk4(mk4Var, (byte) 0));
                }
                udfVar2.a = null;
                removeView(this.n);
                this.n = null;
            }
            this.n = new udf(this.e, getContext());
            this.K.e();
            udf udfVar3 = this.n;
            if (fibVar.u) {
                tn0Var = null;
            } else {
                tn0Var = this.K;
            }
            udfVar3.s = tn0Var;
            mk4 mk4Var2 = udfVar3.b;
            if (mk4Var2 != null && (yn0Var = mk4Var2.M) != null) {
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
                udf udfVar4 = this.n;
                if (ufbVar != null) {
                    f = 1.0f;
                }
                udfVar4.setAlpha(f);
                addView(this.n, euh.e(-2, -2, 51));
            }
            mc7 mc7Var = new mc7(this, (byte) 19);
            eib eibVar = fibVar.d1;
            if (eibVar != null) {
                mc7Var.a(eibVar);
            } else if (fibVar.K && Build.VERSION.SDK_INT >= 24) {
                Utilities.e.b(new bib(fibVar, mc7Var, (byte) 1));
            } else {
                ?? obj = new Object();
                fibVar.d1 = obj;
                mc7Var.a(obj);
            }
            File file = fibVar.Z0;
            if (file == null) {
                file = fibVar.L;
            }
            this.e.i0(Uri.fromFile(file), "other");
            this.e.t0(this.D0.isEmpty());
            this.e.r0(true);
            if (fibVar.h) {
                j2 = (fibVar.Z * ((float) fibVar.h0)) + ((float) j);
            } else {
                j2 = j;
            }
            int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i > 0) {
                this.e.p0(j2, false);
            }
            b();
            w(true);
            if (fibVar.u && (arrayList = fibVar.v) != null && arrayList.size() == 1 && ((dc7) fibVar.v.get(0)).D == 5) {
                z = true;
            } else {
                z = false;
            }
            rqe rqeVar = this.J;
            File file2 = fibVar.Z0;
            if (file2 == null) {
                file2 = fibVar.L;
            }
            rqeVar.u(z, file2.getAbsolutePath(), getDuration(), fibVar.P);
            this.J.setVideoLeft(fibVar.Z);
            this.J.setVideoRight(fibVar.a0);
            rqe rqeVar2 = this.J;
            if (rqeVar2 != null && i > 0) {
                rqeVar2.setProgress(j2);
                return;
            }
            return;
        }
        yff yffVar3 = this.e;
        if (yffVar3 != null) {
            yffVar3.f0();
            this.e.l0();
            this.e = null;
        }
        p20 p20Var2 = this.L;
        if (p20Var2 != null && p20Var2.g) {
            p20Var2.a(null);
        } else {
            udf udfVar5 = this.n;
            if (udfVar5 != null) {
                udfVar5.clearAnimation();
                this.n.animate().alpha(0.0f).withEndAction(new sw8(this, (byte) 5)).start();
            }
        }
        rqe rqeVar3 = this.J;
        if (rqeVar3 != null) {
            rqeVar3.u(false, null, 1L, 0.0f);
        }
        nm.r(this.O);
        if (ufbVar != null) {
            nm.h3(ufbVar);
        }
    }

    public final void u(fib fibVar) {
        Drawable drawable = this.W;
        this.V = drawable;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        if (fibVar == null) {
            this.W = null;
            return;
        }
        long j = fibVar.z0;
        if (j != Long.MIN_VALUE) {
            Drawable d = d(this.W, fibVar.a, j, fibVar.y0);
            fibVar.x0 = d;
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
        fib fibVar;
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
                f = lvh.a(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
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
                float width = fibVar.i0 / getWidth();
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
                        rlb rlbVar = ((hlb) this).G0;
                        rlbVar.s1.a(true, false, rlbVar.m0);
                        rlbVar.s1.b(rlbVar.g1.getText());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tw8.w(boolean):void");
    }

    public final void x(int i, boolean z) {
        HashSet hashSet = this.D0;
        if (z) {
            hashSet.add(Integer.valueOf(i));
        } else {
            hashSet.remove(Integer.valueOf(i));
        }
        yff yffVar = this.e;
        if (yffVar != null) {
            yffVar.t0(hashSet.isEmpty());
        }
        fn2 fn2Var = this.I;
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
                this.y.t0(this.D0.isEmpty());
                this.y.r0(true);
                uz9 uz9Var = this.x;
                if (uz9Var != null && !uz9Var.G0) {
                    uz9Var.G0 = true;
                    uz9Var.H0.g(true, true);
                    uz9Var.invalidate();
                }
                long S2 = this.y.S();
                if (z && this.y.U() != -9223372036854775807L) {
                    float U = ((float) S2) / ((float) this.y.U());
                    fib fibVar = this.d;
                    if ((U < fibVar.s0 || U > fibVar.t0) && System.currentTimeMillis() - this.N > 500) {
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
            fib fibVar2 = this.d;
            float f2 = fibVar2.t0;
            float f3 = fibVar2.s0;
            long j = (f2 - f3) * ((float) fibVar2.q0);
            long j2 = fibVar2.r0;
            if (S >= j2 && S <= j + j2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!c0 || !z2) {
                z3 = false;
            }
            long j3 = (S - j2) + (f3 * f);
            uz9 uz9Var2 = this.x;
            if (uz9Var2 != null && uz9Var2.G0 != z2) {
                uz9Var2.G0 = z2;
                uz9Var2.invalidate();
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
