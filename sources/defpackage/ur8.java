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
public abstract class ur8 extends FrameLayout {
    public static final int F0 = 0;
    public boolean A0;
    public long B0;
    public Runnable C0;
    public final HashSet D0;
    public u33 E0;
    public bof H;
    public rl2 I;
    public oze J;
    public final nn0 K;
    public final k20 L;
    public long M;
    public long N;
    public final tr8 O;
    public final tr8 P;
    public final tr8 Q;
    public xcb R;
    public boolean S;
    public final un T;
    public final Paint U;
    public Drawable V;
    public Drawable W;
    public Bitmap a;
    public final Paint a0;
    public final Rect b;
    public int b0;
    public final Rect c;
    public int c0;
    public bbb d;
    public final Matrix d0;
    public bof e;
    public final float[] e0;
    public int f;
    public float f0;
    public float g0;
    public int h;
    public float h0;
    public boolean i0;
    public final un j0;
    public boolean k0;
    public final Matrix l0;
    public final Matrix m0;
    public xlf n;
    public final Matrix n0;
    public boolean o0;
    public final PointF p0;
    public final PointF q0;
    public TextureView r;
    public float r0;
    public ge8 s;
    public double s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;
    public xcb w;
    public final Matrix w0;
    public wt9 x;
    public final Matrix x0;
    public bof y;
    public float y0;
    public boolean z0;

    public ur8(Activity activity, nn0 nn0Var, k20 k20Var) {
        super(activity);
        this.b = new Rect();
        this.c = new Rect();
        Paint paint = new Paint(1);
        new tr8(this, (byte) 1);
        this.O = new tr8(this, (byte) 2);
        this.P = new tr8(this, (byte) 3);
        this.Q = new tr8(this, (byte) 4);
        this.T = new un(this, 0L, 350L, t43.h);
        this.U = new Paint(7);
        this.a0 = new Paint(1);
        this.d0 = new Matrix();
        this.e0 = new float[2];
        this.i0 = true;
        this.j0 = new un(this, 0L, 320L, t43.g);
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
        this.K = nn0Var;
        this.L = k20Var;
        paint.setStrokeWidth(pm.M(1.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setShadowLayer(pm.M(3.0f), 0.0f, pm.M(1.0f), 1073741824);
    }

    public static Drawable d(Drawable drawable, int i, long j, boolean z) {
        ibd ibdVar = null;
        if (j == Long.MIN_VALUE) {
            return null;
        }
        if (j >= 0) {
            t8d c2 = gg7.w1(i).c2(j);
            if (c2 != null) {
                ibdVar = c2.wallpaper;
            }
        } else {
            lqb P0 = gg7.w1(i).P0(-j);
            if (P0 != null) {
                ibdVar = P0.wallpaper;
            }
        }
        return e(drawable, i, ibdVar, z);
    }

    public static android.graphics.drawable.Drawable e(android.graphics.drawable.Drawable r5, int r6, defpackage.ibd r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ur8.e(android.graphics.drawable.Drawable, int, ibd, boolean):android.graphics.drawable.Drawable");
    }

    public static Drawable f(int i, final e14 e14Var, final boolean z) {
        if (e14Var.m()) {
            ave.G(e14.d(z), e14Var.g(i, z ? 1 : 0), ((d14) e14Var.f.get(z ? 1 : 0)).g, 0, false);
            return new ColorDrawable(-16777216);
        }
        SparseIntArray g = e14Var.g(i, z ? 1 : 0);
        int i2 = ave.ye;
        int i3 = g.get(i2, ave.v0(null, i2, false));
        int i4 = ave.ze;
        int i5 = g.get(i4, ave.v0(null, i4, false));
        int i6 = ave.Ae;
        int i7 = g.get(i6, ave.v0(null, i6, false));
        int i8 = ave.Be;
        int i9 = g.get(i8, ave.v0(null, i8, false));
        final vk7 vk7Var = new vk7();
        vk7Var.v(e14Var.k(z ? 1 : 0).settings.intensity, vk7Var.t);
        vk7Var.q(true, i3, i5, i7, i9);
        vk7Var.x(0);
        final int f = vk7Var.f();
        e14Var.o(z ? 1 : 0, new ResultCallback() {
            @Override
            public final void onComplete(Object obj) {
                Pair pair = (Pair) obj;
                if (pair != null) {
                    long longValue = ((Long) pair.first).longValue();
                    Bitmap bitmap = ((e4g) pair.second).a;
                    e14 e14Var2 = e14.this;
                    if (longValue == e14Var2.i(z ? 1 : 0) && bitmap != null) {
                        int i10 = e14Var2.k(z ? 1 : 0).settings.intensity;
                        vk7 vk7Var2 = vk7Var;
                        vk7Var2.v(i10, bitmap);
                        vk7Var2.w(f);
                        vk7Var2.u(1.0f);
                    }
                }
            }

            @Override
            public final void onError(Throwable th) {
            }

            @Override
            public final void onError(jxb jxbVar) {
            }
        });
        return vk7Var;
    }

    private void setupCollage(bbb bbbVar) {
        ArrayList<bbb> arrayList;
        oze ozeVar = this.J;
        if (ozeVar != null) {
            if (bbbVar != null) {
                arrayList = bbbVar.T;
            } else {
                arrayList = null;
            }
            ozeVar.setCollage(arrayList);
        }
    }

    private void setupImage(bbb bbbVar) {
        Utilities.g.b(new y78(this, bbbVar, (byte) 28));
    }

    public abstract void a();

    public final void b() {
        float f;
        float f2;
        bof bofVar = this.e;
        float f3 = 0.0f;
        if (bofVar != null) {
            if (!this.S) {
                bbb bbbVar = this.d;
                if (bbbVar != null) {
                    if (!bbbVar.Y) {
                        f2 = bbbVar.P;
                    }
                } else {
                    f2 = 1.0f;
                }
                bofVar.B0(f2);
            }
            f2 = 0.0f;
            bofVar.B0(f2);
        }
        bof bofVar2 = this.y;
        if (bofVar2 != null) {
            if (this.S) {
                f = 0.0f;
            } else {
                bbb bbbVar2 = this.d;
                if (bbbVar2 != null) {
                    f = bbbVar2.u0;
                } else {
                    f = 1.0f;
                }
            }
            bofVar2.B0(f);
        }
        bof bofVar3 = this.H;
        if (bofVar3 != null) {
            if (!this.S) {
                bbb bbbVar3 = this.d;
                if (bbbVar3 != null) {
                    f3 = bbbVar3.G;
                } else {
                    f3 = 1.0f;
                }
            }
            bofVar3.B0(f3);
        }
        rl2 rl2Var = this.I;
        if (rl2Var != null) {
            rl2Var.setMuted(this.S);
        }
    }

    public final void c(Matrix matrix) {
        bbb bbbVar = this.d;
        if (bbbVar == null) {
            return;
        }
        float[] fArr = this.e0;
        fArr[0] = bbbVar.k0 / 2.0f;
        fArr[1] = bbbVar.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.f0 = fArr[0];
        this.g0 = fArr[1];
        bbb bbbVar2 = this.d;
        fArr[0] = bbbVar2.k0;
        fArr[1] = bbbVar2.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.h0 = (float) Math.toDegrees(Math.atan2(fArr[1] - this.g0, fArr[0] - this.f0));
        float f = fArr[0];
        float f2 = fArr[1];
        bbb bbbVar3 = this.d;
        fArr[0] = bbbVar3.k0 / 2.0f;
        fArr[1] = bbbVar3.l0;
        matrix.mapPoints(fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        boolean z;
        bbb bbbVar;
        wr6 wr6Var;
        if (this.W != null) {
            float f = 0.0f;
            if (this.k0) {
                Path path = new Path();
                RectF rectF = pm.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                path.addRoundRect(rectF, pm.M(12.0f), pm.M(12.0f), Path.Direction.CW);
                canvas.save();
                canvas.clipPath(path);
            }
            Drawable drawable = this.W;
            if (!(drawable instanceof vk7) || ((vk7) drawable).t != null) {
                f = this.T.f(false, 1.0f);
            }
            Drawable drawable2 = this.V;
            if (drawable2 != null && f < 1.0f) {
                drawable2.setAlpha((int) ((1.0f - f) * 255.0f));
                bbb.j(canvas, this.V, getWidth(), getHeight());
            }
            this.W.setAlpha((int) (f * 255.0f));
            bbb.j(canvas, this.W, getWidth(), getHeight());
            if (this.k0) {
                canvas.restore();
            }
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a0);
        }
        u33 u33Var = this.E0;
        if (u33Var != null) {
            u33Var.d.b(canvas2, true);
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
                    canvas2.translate(bbbVar.k0 / 2.0f, bbbVar.l0 / 2.0f);
                    canvas2.rotate(-this.d.Q);
                    bbb bbbVar2 = this.d;
                    int i = bbbVar2.k0;
                    int i2 = bbbVar2.l0;
                    int i3 = bbbVar2.Q;
                    wr6 wr6Var2 = bbbVar2.m0;
                    if (((i3 + wr6Var2.k) / 90) % 2 == 1) {
                        i2 = i;
                        i = i2;
                    }
                    float f2 = wr6Var2.e;
                    float f3 = wr6Var2.f;
                    float f4 = i;
                    float f5 = i2;
                    canvas2.clipRect(((-i) * f2) / 2.0f, ((-i2) * f3) / 2.0f, (f2 * f4) / 2.0f, (f3 * f5) / 2.0f);
                    float f6 = this.d.m0.c;
                    canvas2.scale(f6, f6);
                    wr6 wr6Var3 = this.d.m0;
                    canvas2.translate(wr6Var3.a * f4, wr6Var3.b * f5);
                    canvas2.rotate(this.d.m0.d + wr6Var.k);
                    if (this.d.m0.l) {
                        canvas2.scale(-1.0f, 1.0f);
                    }
                    canvas2.rotate(this.d.Q);
                    bbb bbbVar3 = this.d;
                    canvas2.translate((-bbbVar3.k0) / 2.0f, (-bbbVar3.l0) / 2.0f);
                }
                Paint paint = this.U;
                paint.setAlpha((int) ((1.0f - e) * 255.0f));
                int width = this.a.getWidth();
                int height = this.a.getHeight();
                Rect rect = this.b;
                rect.set(0, 0, width, height);
                bbb bbbVar4 = this.d;
                int i4 = bbbVar4.k0;
                int i5 = bbbVar4.l0;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ur8.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        bbb bbbVar;
        bbb bbbVar2;
        xlf xlfVar = this.n;
        if (view == xlfVar && (bbbVar2 = this.d) != null && bbbVar2.u) {
            return false;
        }
        if ((view == xlfVar || view == this.r) && (bbbVar = this.d) != null && bbbVar.m0 != null) {
            canvas.save();
            canvas.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
            canvas.concat(this.d.n0);
            bbb bbbVar3 = this.d;
            if (bbbVar3.m0 != null) {
                canvas.translate(bbbVar3.k0 / 2.0f, bbbVar3.l0 / 2.0f);
                canvas.rotate(-this.d.Q);
                bbb bbbVar4 = this.d;
                int i = bbbVar4.k0;
                int i2 = bbbVar4.l0;
                int i3 = bbbVar4.Q;
                wr6 wr6Var = bbbVar4.m0;
                if (((i3 + wr6Var.k) / 90) % 2 == 1) {
                    i2 = i;
                    i = i2;
                }
                float f = wr6Var.e;
                float f2 = wr6Var.f;
                canvas.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (i * f) / 2.0f, (i2 * f2) / 2.0f);
                canvas.rotate(this.d.Q);
                bbb bbbVar5 = this.d;
                canvas.translate((-bbbVar5.k0) / 2.0f, (-bbbVar5.l0) / 2.0f);
            }
            canvas.concat(this.l0);
            canvas.scale(1.0f / (getWidth() / this.d.i0), 1.0f / (getHeight() / this.d.j0));
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void g(yjf yjfVar, View... viewArr) {
        xlf xlfVar;
        int M = (int) (pm.M(26.0f) * pm.p);
        int M2 = (int) (pm.M(30.33f) * pm.p);
        int M3 = (int) (pm.M(4.0f) * pm.p);
        ?? r5 = new Bitmap[viewArr.length];
        for (int i = 0; i < viewArr.length; i++) {
            View view = viewArr[i];
            if (view != null && view.getWidth() >= 0 && viewArr[i].getHeight() > 0) {
                View view2 = viewArr[i];
                if (view2 == this && (xlfVar = this.n) != null) {
                    r5[i] = xlfVar.getBitmap();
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
        Utilities.e.b(new st2(M, M2, M3, r5, yjfVar, (byte) 1));
    }

    public int getContentHeight() {
        bbb bbbVar = this.d;
        if (bbbVar == null) {
            return 1;
        }
        return bbbVar.l0;
    }

    public int getContentWidth() {
        bbb bbbVar = this.d;
        if (bbbVar == null) {
            return 1;
        }
        return bbbVar.k0;
    }

    public long getCurrentPosition() {
        bof bofVar = this.e;
        if (bofVar != null) {
            return bofVar.S();
        }
        bof bofVar2 = this.y;
        if (bofVar2 != null) {
            return bofVar2.S();
        }
        bof bofVar3 = this.H;
        if (bofVar3 != null) {
            return bofVar3.S();
        }
        return 0L;
    }

    public long getDuration() {
        bbb bbbVar = this.d;
        if (bbbVar != null) {
            double d = bbbVar.i;
            if (d >= 0.0d) {
                return (long) (d * 1000.0d);
            }
        }
        bof bofVar = this.e;
        if (bofVar != null && bofVar.U() != -9223372036854775807L) {
            return this.e.U();
        }
        return 1L;
    }

    public int getOrientation() {
        bbb bbbVar = this.d;
        if (bbbVar == null) {
            return 0;
        }
        return bbbVar.Q;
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

    public xlf getTextureView() {
        return this.n;
    }

    public abstract void h();

    public final boolean i() {
        bbb bbbVar;
        if (this.I != null && (bbbVar = this.d) != null && bbbVar.v()) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        return !this.D0.contains(-9982);
    }

    public final void k(defpackage.bbb r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ur8.k(bbb):void");
    }

    public final void l(bbb bbbVar) {
        this.d = bbbVar;
        if (bbbVar == null) {
            setupImage(null);
            u(null);
            this.a0.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (bbbVar.K) {
            setupImage(bbbVar);
            if (bbbVar.A0 == 0 && bbbVar.B0 == 0) {
                bbbVar.y(new ke8((deb) this, (byte) 25));
            } else {
                r();
            }
        } else {
            setupImage(bbbVar);
            r();
        }
        a();
        u(bbbVar);
        q(bbbVar, false);
        s(bbbVar, null, false);
    }

    public final void m(long j) {
        bof bofVar = this.e;
        if (bofVar != null) {
            bofVar.p0(j, false);
        } else if (i()) {
            this.I.m(j, false);
        } else {
            bof bofVar2 = this.y;
            if (bofVar2 != null) {
                bofVar2.p0(j, false);
            } else {
                bof bofVar3 = this.H;
                if (bofVar3 != null) {
                    bofVar3.p0(j, false);
                }
            }
        }
        w(true);
        y(true);
    }

    public final void n(bbb bbbVar, q8b q8bVar, long j) {
        this.d = bbbVar;
        if (bbbVar == null) {
            t(null, q8bVar, j);
            setupImage(null);
            setupCollage(null);
            u(null);
            this.a0.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (bbbVar.v()) {
            setupImage(null);
            t(null, q8bVar, j);
            setupCollage(bbbVar);
        } else if (bbbVar.K) {
            setupImage(bbbVar);
            setupCollage(null);
            t(bbbVar, q8bVar, j);
            if (bbbVar.A0 == 0 && bbbVar.B0 == 0) {
                bbbVar.y(new tr8(this, (byte) 0));
            } else {
                r();
            }
        } else {
            setupCollage(null);
            t(null, q8bVar, 0L);
            setupImage(bbbVar);
            r();
        }
        a();
        u(bbbVar);
        q(bbbVar, false);
        s(bbbVar, null, false);
    }

    public final void o(TextureView textureView, ge8 ge8Var) {
        TextureView textureView2 = this.r;
        if (textureView2 != null) {
            removeView(textureView2);
            this.r = null;
        }
        this.s = ge8Var;
        this.r = textureView;
        if (ge8Var != null) {
            int i = this.b0;
            int i2 = this.c0;
            ci4 ci4Var = ge8Var.p0;
            if (ci4Var != null) {
                ci4Var.f(i, i2);
            } else {
                ge8Var.N0 = i;
                ge8Var.O0 = i2;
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

    public final void p(z77 z77Var) {
        long j;
        int maxCount;
        bbb bbbVar = this.d;
        if (bbbVar != null) {
            bbbVar.j = true;
            float f = 1.0f;
            if (z77Var != null) {
                int i = z77Var.K1;
                if (z77Var.k != null) {
                    TLRPC.Document I0 = z77Var.I0();
                    int i2 = 0;
                    if (I0 != null && I0.id != 0) {
                        this.d.z = new d1c((byte) 0);
                        c1c c1cVar = this.d.z;
                        c1cVar.id = I0.id;
                        c1cVar.file_reference = I0.file_reference;
                        c1cVar.access_hash = I0.access_hash;
                    }
                    if (!TextUtils.isEmpty(z77Var.k.attachPath)) {
                        this.d.y = z77Var.k.attachPath;
                    } else {
                        le4.I(i);
                        File M = le4.M(I0, null, false, true);
                        if (M == null || !M.exists()) {
                            le4.I(i);
                            M = le4.M(I0, null, true, true);
                            if (M != null && M.exists()) {
                                this.d.y = M.getAbsolutePath();
                            } else {
                                bbb bbbVar2 = this.d;
                                bbbVar2.y = null;
                                bbbVar2.z = null;
                                bbbVar2.A = null;
                                bbbVar2.B = null;
                                bbbVar2.D = 0L;
                                bbbVar2.C = 0L;
                                bbbVar2.E = 0.0f;
                                bbbVar2.F = 1.0f;
                                return;
                            }
                        }
                        this.d.y = M.getAbsolutePath();
                    }
                    bbb bbbVar3 = this.d;
                    bbbVar3.A = null;
                    bbbVar3.B = null;
                    if (I0 != null) {
                        ArrayList<jvb> arrayList = I0.attributes;
                        int size = arrayList.size();
                        int i3 = 0;
                        while (true) {
                            if (i3 >= size) {
                                break;
                            }
                            jvb jvbVar = arrayList.get(i3);
                            i3++;
                            jvb jvbVar2 = jvbVar;
                            if (jvbVar2 instanceof TLRPC.TL_documentAttributeAudio) {
                                this.d.A = jvbVar2.performer;
                                if (!TextUtils.isEmpty(jvbVar2.title)) {
                                    this.d.B = jvbVar2.title;
                                }
                                this.d.C = (long) (jvbVar2.duration * 1000.0d);
                            } else if (jvbVar2 instanceof mvb) {
                                this.d.B = jvbVar2.file_name;
                            }
                        }
                    }
                    bbb bbbVar4 = this.d;
                    bbbVar4.D = 0L;
                    if (bbbVar4.K) {
                        bbbVar4.D = bbbVar4.Z * ((float) getDuration());
                    }
                    this.d.E = 0.0f;
                    if (i()) {
                        ArrayList arrayList2 = this.I.h;
                        int size2 = arrayList2.size();
                        while (i2 < size2) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            bbb bbbVar5 = ((ql2) obj).n;
                            if (bbbVar5 != null && bbbVar5.K) {
                                j = this.I.getDuration();
                                break;
                            }
                        }
                    }
                    bbb bbbVar6 = this.d;
                    if (bbbVar6.K) {
                        j = getDuration();
                    } else {
                        j = bbbVar6.C;
                    }
                    oze ozeVar = this.J;
                    if (ozeVar == null) {
                        maxCount = 1;
                    } else {
                        maxCount = ozeVar.getMaxCount();
                    }
                    bbb bbbVar7 = this.d;
                    if (bbbVar7.C != 0) {
                        f = Math.min(1.0f, ((float) Math.min(j, maxCount * 59000)) / ((float) this.d.C));
                    }
                    bbbVar7.F = f;
                }
            }
            bbbVar.y = null;
            bbbVar.z = null;
            bbbVar.A = null;
            bbbVar.B = null;
            bbbVar.D = 0L;
            bbbVar.C = 0L;
            bbbVar.E = 0.0f;
            bbbVar.F = 1.0f;
        }
        q(this.d, true);
    }

    public final void q(bbb bbbVar, boolean z) {
        boolean z2;
        String str;
        float f;
        float f2;
        float f3;
        bof bofVar = this.H;
        if (bofVar != null) {
            bofVar.f0();
            this.H.l0();
            this.H = null;
        }
        if (bbbVar != null) {
            oze ozeVar = this.J;
            boolean z3 = false;
            if (ozeVar != null) {
                String str2 = bbbVar.y;
                String str3 = bbbVar.A;
                String str4 = bbbVar.B;
                long j = bbbVar.C;
                long j2 = bbbVar.D;
                float f4 = bbbVar.E;
                float f5 = bbbVar.F;
                float f6 = bbbVar.G;
                if (!TextUtils.equals(ozeVar.S, str2)) {
                    gze gzeVar = ozeVar.e0;
                    if (gzeVar != null) {
                        gzeVar.a();
                        ozeVar.e0 = null;
                        ozeVar.b0 = false;
                    }
                    ozeVar.S = str2;
                    ozeVar.v();
                }
                ozeVar.S = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                ozeVar.R = !isEmpty;
                if (isEmpty) {
                    ozeVar.T = false;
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
                if (ozeVar.R) {
                    ozeVar.V = j;
                    ozeVar.U = j2 - (((float) j) * f4);
                    ozeVar.W = f4;
                    ozeVar.a0 = f5;
                    ozeVar.c0 = f6;
                    float f7 = 0.0f;
                    if (str != null) {
                        StaticLayout staticLayout = new StaticLayout(str, ozeVar.P0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        ozeVar.Q0 = staticLayout;
                        if (staticLayout.getLineCount() > 0) {
                            f2 = ozeVar.Q0.getLineWidth(0);
                        } else {
                            f2 = 0.0f;
                        }
                        ozeVar.R0 = f2;
                        if (ozeVar.Q0.getLineCount() > 0) {
                            f3 = ozeVar.Q0.getLineLeft(0);
                        } else {
                            f3 = 0.0f;
                        }
                        ozeVar.S0 = f3;
                    } else {
                        ozeVar.R0 = 0.0f;
                        ozeVar.Q0 = null;
                    }
                    if (str4 != null) {
                        StaticLayout staticLayout2 = new StaticLayout(str4, ozeVar.T0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        ozeVar.U0 = staticLayout2;
                        if (staticLayout2.getLineCount() > 0) {
                            f = ozeVar.U0.getLineWidth(0);
                        } else {
                            f = 0.0f;
                        }
                        ozeVar.V0 = f;
                        if (ozeVar.U0.getLineCount() > 0) {
                            f7 = ozeVar.U0.getLineLeft(0);
                        }
                        ozeVar.W0 = f7;
                    } else {
                        ozeVar.V0 = 0.0f;
                        ozeVar.U0 = null;
                    }
                }
                if (!z) {
                    z2 = true;
                    ozeVar.i0.g(ozeVar.R, true);
                } else {
                    z2 = true;
                }
                ozeVar.invalidate();
            } else {
                z2 = true;
            }
            if (bbbVar.y != null) {
                bof bofVar2 = new bof();
                this.H = bofVar2;
                bofVar2.H = z2;
                bofVar2.N = new je8(this, (byte) 3);
                bofVar2.i0(Uri.fromFile(new File(bbbVar.y)), "other");
                b();
                if (this.e != null && getDuration() > 0) {
                    long duration = bbbVar.Z * ((float) getDuration());
                    this.e.p0(duration, false);
                    this.J.setProgress(duration);
                }
                z2 = true;
                w(true);
            }
            neb nebVar = ((deb) this).G0;
            sdb sdbVar = nebVar.z1;
            if (sdbVar != null) {
                bbb bbbVar2 = nebVar.O1;
                if (bbbVar2 != null && bbbVar2.y != null) {
                    z3 = z2;
                }
                sdbVar.setHasAudio(z3);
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
            i = pm.q.y;
        }
        bbb bbbVar = this.d;
        int i2 = bbbVar.A0;
        Paint paint = this.a0;
        if (i2 != 0 && bbbVar.B0 != 0) {
            float f = i;
            bbb bbbVar2 = this.d;
            int i3 = bbbVar2.A0;
            this.b0 = i3;
            int i4 = bbbVar2.B0;
            this.c0 = i4;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{i3, i4}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            xlf xlfVar = this.n;
            if (xlfVar != null) {
                int i5 = this.b0;
                int i6 = this.c0;
                ci4 ci4Var = xlfVar.b;
                if (ci4Var == null) {
                    xlfVar.n = i5;
                    xlfVar.r = i6;
                } else {
                    ci4Var.f(i5, i6);
                }
            }
            ge8 ge8Var = this.s;
            if (ge8Var != null) {
                int i7 = this.b0;
                int i8 = this.c0;
                ci4 ci4Var2 = ge8Var.p0;
                if (ci4Var2 != null) {
                    ci4Var2.f(i7, i8);
                } else {
                    ge8Var.N0 = i7;
                    ge8Var.O0 = i8;
                }
            }
        } else {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                new xr0(this, i, (byte) 3).a(luh.b(bitmap, true));
            } else {
                paint.setShader(null);
            }
        }
        invalidate();
    }

    public final void s(bbb bbbVar, wt9 wt9Var, boolean z) {
        bof bofVar;
        if (bbbVar != null && bbbVar.o0 != null) {
            bof bofVar2 = this.y;
            if (bofVar2 != null) {
                bofVar2.l0();
                this.y = null;
            }
            bof bofVar3 = new bof();
            this.y = bofVar3;
            bofVar3.H = true;
            bofVar3.N = new fx6(this, (byte) 14);
            this.y.i0(Uri.fromFile(bbbVar.o0), "other");
            b();
            this.x = wt9Var;
            if (wt9Var != null && (bofVar = this.y) != null) {
                bofVar.z0(wt9Var.z0);
            }
            this.J.t(bbbVar.o0.getAbsolutePath(), bbbVar.q0, bbbVar.r0, bbbVar.s0, bbbVar.t0, bbbVar.u0, z);
            y(true);
            return;
        }
        bof bofVar4 = this.y;
        if (bofVar4 != null) {
            bofVar4.f0();
            this.y.l0();
            this.y = null;
        }
        oze ozeVar = this.J;
        if (ozeVar != null) {
            ozeVar.setRoundNull(z);
        }
        this.x = null;
        pm.r(this.O);
    }

    public void set(bbb bbbVar) {
        n(bbbVar, null, 0L);
    }

    public void setAllowCropping(boolean z) {
        this.o0 = z;
    }

    public void setCollageView(rl2 rl2Var) {
        this.I = rl2Var;
    }

    public void setCropEditorDrawing(u33 u33Var) {
        if (this.E0 != u33Var) {
            this.E0 = u33Var;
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

    public void setVideoTimelineView(oze ozeVar) {
        this.J = ozeVar;
        if (ozeVar != null) {
            ozeVar.setDelegate(new g88(this, (byte) 8));
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            set(null);
        }
    }

    public final void t(bbb bbbVar, q8b q8bVar, long j) {
        nn0 nn0Var;
        long j2;
        boolean z;
        ArrayList arrayList;
        sn0 sn0Var;
        float f = 0.0f;
        if (bbbVar != null && !bbbVar.v()) {
            bof bofVar = this.e;
            if (bofVar != null) {
                bofVar.l0();
                this.e = null;
            }
            bof bofVar2 = new bof();
            this.e = bofVar2;
            bofVar2.H = true;
            bofVar2.N = new c27(this, bbbVar, new Runnable[]{q8bVar}, (byte) 8);
            xlf xlfVar = this.n;
            if (xlfVar != null) {
                xlfVar.clearAnimation();
                xlf xlfVar2 = this.n;
                ci4 ci4Var = xlfVar2.b;
                if (ci4Var != null) {
                    ci4Var.postRunnable(new ai4(ci4Var, (byte) 0));
                }
                xlfVar2.a = null;
                removeView(this.n);
                this.n = null;
            }
            this.n = new xlf(this.e, getContext());
            this.K.e();
            xlf xlfVar3 = this.n;
            if (bbbVar.u) {
                nn0Var = null;
            } else {
                nn0Var = this.K;
            }
            xlfVar3.s = nn0Var;
            ci4 ci4Var2 = xlfVar3.b;
            if (ci4Var2 != null && (sn0Var = ci4Var2.M) != null) {
                nn0 nn0Var2 = sn0Var.t;
                if (nn0Var2 != null && nn0Var2.m != null) {
                    nn0Var2.m = null;
                }
                sn0Var.t = nn0Var;
                if (nn0Var != null && nn0Var.m != sn0Var) {
                    nn0Var.m = sn0Var;
                    nn0Var.d();
                }
            }
            this.n.setOpaque(false);
            a();
            k20 k20Var = this.L;
            if (k20Var != null && k20Var.g) {
                k20Var.a(this.n);
            } else {
                xlf xlfVar4 = this.n;
                if (q8bVar != null) {
                    f = 1.0f;
                }
                xlfVar4.setAlpha(f);
                addView(this.n, g2i.e(-2, -2, 51));
            }
            i87 i87Var = new i87(this, (byte) 19);
            abb abbVar = bbbVar.d1;
            if (abbVar != null) {
                i87Var.a(abbVar);
            } else if (bbbVar.K && Build.VERSION.SDK_INT >= 24) {
                Utilities.e.b(new xab(bbbVar, i87Var, (byte) 1));
            } else {
                ?? obj = new Object();
                bbbVar.d1 = obj;
                i87Var.a(obj);
            }
            File file = bbbVar.Z0;
            if (file == null) {
                file = bbbVar.L;
            }
            this.e.i0(Uri.fromFile(file), "other");
            this.e.t0(this.D0.isEmpty());
            this.e.r0(true);
            if (bbbVar.h) {
                j2 = (bbbVar.Z * ((float) bbbVar.h0)) + ((float) j);
            } else {
                j2 = j;
            }
            int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i > 0) {
                this.e.p0(j2, false);
            }
            b();
            w(true);
            if (bbbVar.u && (arrayList = bbbVar.v) != null && arrayList.size() == 1 && ((z77) bbbVar.v.get(0)).D == 5) {
                z = true;
            } else {
                z = false;
            }
            oze ozeVar = this.J;
            File file2 = bbbVar.Z0;
            if (file2 == null) {
                file2 = bbbVar.L;
            }
            ozeVar.u(z, file2.getAbsolutePath(), getDuration(), bbbVar.P);
            this.J.setVideoLeft(bbbVar.Z);
            this.J.setVideoRight(bbbVar.a0);
            oze ozeVar2 = this.J;
            if (ozeVar2 != null && i > 0) {
                ozeVar2.setProgress(j2);
                return;
            }
            return;
        }
        bof bofVar3 = this.e;
        if (bofVar3 != null) {
            bofVar3.f0();
            this.e.l0();
            this.e = null;
        }
        k20 k20Var2 = this.L;
        if (k20Var2 != null && k20Var2.g) {
            k20Var2.a(null);
        } else {
            xlf xlfVar5 = this.n;
            if (xlfVar5 != null) {
                xlfVar5.clearAnimation();
                this.n.animate().alpha(0.0f).withEndAction(new tr8(this, (byte) 5)).start();
            }
        }
        oze ozeVar3 = this.J;
        if (ozeVar3 != null) {
            ozeVar3.u(false, null, 1L, 0.0f);
        }
        pm.r(this.O);
        if (q8bVar != null) {
            pm.h3(q8bVar);
        }
    }

    public final void u(bbb bbbVar) {
        Drawable drawable = this.W;
        this.V = drawable;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        if (bbbVar == null) {
            this.W = null;
            return;
        }
        long j = bbbVar.z0;
        if (j != Long.MIN_VALUE) {
            Drawable d = d(this.W, bbbVar.a, j, bbbVar.y0);
            bbbVar.x0 = d;
            this.W = d;
            if (this.V != d) {
                this.V = null;
            }
            if (d != null) {
                d.setCallback(this);
            }
            nn0 nn0Var = this.K;
            if (nn0Var != null) {
                Drawable drawable2 = this.W;
                if (drawable2 != null) {
                    if (drawable2 instanceof BitmapDrawable) {
                        nn0Var.f(((BitmapDrawable) drawable2).getBitmap(), false);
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
                        nn0Var.f(createBitmap, true);
                    }
                } else {
                    nn0Var.f(null, false);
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
        bbb bbbVar;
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
                f = n3i.a(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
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
                float width = bbbVar.i0 / getWidth();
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
                                pm.c4(this);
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
                                pm.c4(this);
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
                        neb nebVar = ((deb) this).G0;
                        nebVar.s1.a(true, false, nebVar.m0);
                        nebVar.s1.b(nebVar.g1.getText());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ur8.w(boolean):void");
    }

    public final void x(int i, boolean z) {
        HashSet hashSet = this.D0;
        if (z) {
            hashSet.add(Integer.valueOf(i));
        } else {
            hashSet.remove(Integer.valueOf(i));
        }
        bof bofVar = this.e;
        if (bofVar != null) {
            bofVar.t0(hashSet.isEmpty());
        }
        rl2 rl2Var = this.I;
        if (rl2Var != null) {
            rl2Var.setPlaying(hashSet.isEmpty());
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
                wt9 wt9Var = this.x;
                if (wt9Var != null && !wt9Var.G0) {
                    wt9Var.G0 = true;
                    wt9Var.H0.g(true, true);
                    wt9Var.invalidate();
                }
                long S2 = this.y.S();
                if (z && this.y.U() != -9223372036854775807L) {
                    float U = ((float) S2) / ((float) this.y.U());
                    bbb bbbVar = this.d;
                    if ((U < bbbVar.s0 || U > bbbVar.t0) && System.currentTimeMillis() - this.N > 500) {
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
            bbb bbbVar2 = this.d;
            float f2 = bbbVar2.t0;
            float f3 = bbbVar2.s0;
            long j = (f2 - f3) * ((float) bbbVar2.q0);
            long j2 = bbbVar2.r0;
            if (S >= j2 && S <= j + j2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!c0 || !z2) {
                z3 = false;
            }
            long j3 = (S - j2) + (f3 * f);
            wt9 wt9Var2 = this.x;
            if (wt9Var2 != null && wt9Var2.G0 != z2) {
                wt9Var2.G0 = z2;
                wt9Var2.invalidate();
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
