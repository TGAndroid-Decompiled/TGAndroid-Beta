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
public abstract class s39 extends FrameLayout {
    public static final int F0 = 0;
    public boolean A0;
    public long B0;
    public Runnable C0;
    public final HashSet D0;
    public n83 E0;
    public m2d H;
    public bq2 I;
    public kdc J;
    public final to0 K;
    public final g30 L;
    public long M;
    public long N;
    public final q39 O;
    public final q39 P;
    public final q39 Q;
    public bub R;
    public boolean S;
    public final io T;
    public final Paint U;
    public Drawable V;
    public Drawable W;
    public Bitmap a;
    public final Paint a0;
    public final Rect b;
    public int b0;
    public final Rect c;
    public int c0;
    public bsb d;
    public final Matrix d0;
    public m2d e;
    public final float[] e0;
    public int f;
    public float f0;
    public float g0;
    public int h;
    public float h0;
    public boolean i0;
    public final io j0;
    public boolean k0;
    public final Matrix l0;
    public final Matrix m0;
    public j0d n;
    public final Matrix n0;
    public boolean o0;
    public final PointF p0;
    public final PointF q0;
    public TextureView r;
    public float r0;
    public wp8 s;
    public double s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;
    public bub w;
    public final Matrix w0;
    public r7a x;
    public final Matrix x0;
    public m2d y;
    public float y0;
    public boolean z0;

    public s39(Activity activity, to0 to0Var, g30 g30Var) {
        super(activity);
        this.b = new Rect();
        this.c = new Rect();
        Paint paint = new Paint(1);
        new q39(this, (byte) 1);
        this.O = new q39(this, (byte) 2);
        this.P = new q39(this, (byte) 3);
        this.Q = new q39(this, (byte) 4);
        this.T = new io(this, 0L, 350L, m93.h);
        this.U = new Paint(7);
        this.a0 = new Paint(1);
        this.d0 = new Matrix();
        this.e0 = new float[2];
        this.i0 = true;
        this.j0 = new io(this, 0L, 320L, m93.g);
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
        this.K = to0Var;
        this.L = g30Var;
        paint.setStrokeWidth(cn.M(1.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setShadowLayer(cn.M(3.0f), 0.0f, cn.M(1.0f), 1073741824);
    }

    public static Drawable d(Drawable drawable, int i, long j, boolean z) {
        TLRPC.WallPaper wallPaper = null;
        if (j == Long.MIN_VALUE) {
            return null;
        }
        if (j >= 0) {
            TLRPC.UserFull b2 = pq7.v1(i).b2(j);
            if (b2 != null) {
                wallPaper = b2.wallpaper;
            }
        } else {
            TLRPC.ChatFull O0 = pq7.v1(i).O0(-j);
            if (O0 != null) {
                wallPaper = O0.wallpaper;
            }
        }
        return e(drawable, i, wallPaper, z);
    }

    public static android.graphics.drawable.Drawable e(android.graphics.drawable.Drawable r5, int r6, org.telegram.tgnet.TLRPC.WallPaper r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s39.e(android.graphics.drawable.Drawable, int, org.telegram.tgnet.TLRPC$WallPaper, boolean):android.graphics.drawable.Drawable");
    }

    public static Drawable f(int i, final h64 h64Var, final boolean z) {
        if (h64Var.m()) {
            l8c.G(h64.d(z), h64Var.g(i, z ? 1 : 0), ((g64) h64Var.f.get(z ? 1 : 0)).g, 0, false);
            return new ColorDrawable(-16777216);
        }
        SparseIntArray g = h64Var.g(i, z ? 1 : 0);
        int i2 = l8c.ye;
        int i3 = g.get(i2, l8c.v0(null, i2, false));
        int i4 = l8c.ze;
        int i5 = g.get(i4, l8c.v0(null, i4, false));
        int i6 = l8c.Ae;
        int i7 = g.get(i6, l8c.v0(null, i6, false));
        int i8 = l8c.Be;
        int i9 = g.get(i8, l8c.v0(null, i8, false));
        final dv7 dv7Var = new dv7();
        dv7Var.v(h64Var.k(z ? 1 : 0).settings.intensity, dv7Var.t);
        dv7Var.q(true, i3, i5, i7, i9);
        dv7Var.x(0);
        final int f = dv7Var.f();
        h64Var.o(z ? 1 : 0, new ResultCallback() {
            @Override
            public final void onComplete(Object obj) {
                Pair pair = (Pair) obj;
                if (pair != null) {
                    long longValue = ((Long) pair.first).longValue();
                    Bitmap bitmap = ((xid) pair.second).a;
                    h64 h64Var2 = h64.this;
                    if (longValue == h64Var2.i(z ? 1 : 0) && bitmap != null) {
                        int i10 = h64Var2.k(z ? 1 : 0).settings.intensity;
                        dv7 dv7Var2 = dv7Var;
                        dv7Var2.v(i10, bitmap);
                        dv7Var2.w(f);
                        dv7Var2.u(1.0f);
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
        return dv7Var;
    }

    private void setupCollage(bsb bsbVar) {
        ArrayList<bsb> arrayList;
        kdc kdcVar = this.J;
        if (kdcVar != null) {
            if (bsbVar != null) {
                arrayList = bsbVar.T;
            } else {
                arrayList = null;
            }
            kdcVar.setCollage(arrayList);
        }
    }

    private void setupImage(bsb bsbVar) {
        Utilities.g.b(new bj8(this, bsbVar, (byte) 26));
    }

    public abstract void a();

    public final void b() {
        float f;
        float f2;
        m2d m2dVar = this.e;
        float f3 = 0.0f;
        if (m2dVar != null) {
            if (!this.S) {
                bsb bsbVar = this.d;
                if (bsbVar != null) {
                    if (!bsbVar.Y) {
                        f2 = bsbVar.P;
                    }
                } else {
                    f2 = 1.0f;
                }
                m2dVar.B0(f2);
            }
            f2 = 0.0f;
            m2dVar.B0(f2);
        }
        m2d m2dVar2 = this.y;
        if (m2dVar2 != null) {
            if (this.S) {
                f = 0.0f;
            } else {
                bsb bsbVar2 = this.d;
                if (bsbVar2 != null) {
                    f = bsbVar2.u0;
                } else {
                    f = 1.0f;
                }
            }
            m2dVar2.B0(f);
        }
        m2d m2dVar3 = this.H;
        if (m2dVar3 != null) {
            if (!this.S) {
                bsb bsbVar3 = this.d;
                if (bsbVar3 != null) {
                    f3 = bsbVar3.G;
                } else {
                    f3 = 1.0f;
                }
            }
            m2dVar3.B0(f3);
        }
        bq2 bq2Var = this.I;
        if (bq2Var != null) {
            bq2Var.setMuted(this.S);
        }
    }

    public final void c(Matrix matrix) {
        bsb bsbVar = this.d;
        if (bsbVar == null) {
            return;
        }
        float[] fArr = this.e0;
        fArr[0] = bsbVar.k0 / 2.0f;
        fArr[1] = bsbVar.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.f0 = fArr[0];
        this.g0 = fArr[1];
        bsb bsbVar2 = this.d;
        fArr[0] = bsbVar2.k0;
        fArr[1] = bsbVar2.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.h0 = (float) Math.toDegrees(Math.atan2(fArr[1] - this.g0, fArr[0] - this.f0));
        float f = fArr[0];
        float f2 = fArr[1];
        bsb bsbVar3 = this.d;
        fArr[0] = bsbVar3.k0 / 2.0f;
        fArr[1] = bsbVar3.l0;
        matrix.mapPoints(fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        boolean z;
        bsb bsbVar;
        s17 s17Var;
        if (this.W != null) {
            float f = 0.0f;
            if (this.k0) {
                Path path = new Path();
                RectF rectF = cn.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                path.addRoundRect(rectF, cn.M(12.0f), cn.M(12.0f), Path.Direction.CW);
                canvas.save();
                canvas.clipPath(path);
            }
            Drawable drawable = this.W;
            if (!(drawable instanceof dv7) || ((dv7) drawable).t != null) {
                f = this.T.f(false, 1.0f);
            }
            Drawable drawable2 = this.V;
            if (drawable2 != null && f < 1.0f) {
                drawable2.setAlpha((int) ((1.0f - f) * 255.0f));
                bsb.j(canvas, this.V, getWidth(), getHeight());
            }
            this.W.setAlpha((int) (f * 255.0f));
            bsb.j(canvas, this.W, getWidth(), getHeight());
            if (this.k0) {
                canvas.restore();
            }
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a0);
        }
        n83 n83Var = this.E0;
        if (n83Var != null) {
            n83Var.d.b(canvas2, true);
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
                    canvas2.translate(bsbVar.k0 / 2.0f, bsbVar.l0 / 2.0f);
                    canvas2.rotate(-this.d.Q);
                    bsb bsbVar2 = this.d;
                    int i = bsbVar2.k0;
                    int i2 = bsbVar2.l0;
                    int i3 = bsbVar2.Q;
                    s17 s17Var2 = bsbVar2.m0;
                    if (((i3 + s17Var2.k) / 90) % 2 == 1) {
                        i2 = i;
                        i = i2;
                    }
                    float f2 = s17Var2.e;
                    float f3 = s17Var2.f;
                    float f4 = i;
                    float f5 = i2;
                    canvas2.clipRect(((-i) * f2) / 2.0f, ((-i2) * f3) / 2.0f, (f2 * f4) / 2.0f, (f3 * f5) / 2.0f);
                    float f6 = this.d.m0.c;
                    canvas2.scale(f6, f6);
                    s17 s17Var3 = this.d.m0;
                    canvas2.translate(s17Var3.a * f4, s17Var3.b * f5);
                    canvas2.rotate(this.d.m0.d + s17Var.k);
                    if (this.d.m0.l) {
                        canvas2.scale(-1.0f, 1.0f);
                    }
                    canvas2.rotate(this.d.Q);
                    bsb bsbVar3 = this.d;
                    canvas2.translate((-bsbVar3.k0) / 2.0f, (-bsbVar3.l0) / 2.0f);
                }
                Paint paint = this.U;
                paint.setAlpha((int) ((1.0f - e) * 255.0f));
                int width = this.a.getWidth();
                int height = this.a.getHeight();
                Rect rect = this.b;
                rect.set(0, 0, width, height);
                bsb bsbVar4 = this.d;
                int i4 = bsbVar4.k0;
                int i5 = bsbVar4.l0;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s39.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        bsb bsbVar;
        bsb bsbVar2;
        j0d j0dVar = this.n;
        if (view == j0dVar && (bsbVar2 = this.d) != null && bsbVar2.u) {
            return false;
        }
        if ((view == j0dVar || view == this.r) && (bsbVar = this.d) != null && bsbVar.m0 != null) {
            canvas.save();
            canvas.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
            canvas.concat(this.d.n0);
            bsb bsbVar3 = this.d;
            if (bsbVar3.m0 != null) {
                canvas.translate(bsbVar3.k0 / 2.0f, bsbVar3.l0 / 2.0f);
                canvas.rotate(-this.d.Q);
                bsb bsbVar4 = this.d;
                int i = bsbVar4.k0;
                int i2 = bsbVar4.l0;
                int i3 = bsbVar4.Q;
                s17 s17Var = bsbVar4.m0;
                if (((i3 + s17Var.k) / 90) % 2 == 1) {
                    i2 = i;
                    i = i2;
                }
                float f = s17Var.e;
                float f2 = s17Var.f;
                canvas.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (i * f) / 2.0f, (i2 * f2) / 2.0f);
                canvas.rotate(this.d.Q);
                bsb bsbVar5 = this.d;
                canvas.translate((-bsbVar5.k0) / 2.0f, (-bsbVar5.l0) / 2.0f);
            }
            canvas.concat(this.l0);
            canvas.scale(1.0f / (getWidth() / this.d.i0), 1.0f / (getHeight() / this.d.j0));
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void g(kyc kycVar, View... viewArr) {
        j0d j0dVar;
        int M = (int) (cn.M(26.0f) * cn.p);
        int M2 = (int) (cn.M(30.33f) * cn.p);
        int M3 = (int) (cn.M(4.0f) * cn.p);
        ?? r5 = new Bitmap[viewArr.length];
        for (int i = 0; i < viewArr.length; i++) {
            View view = viewArr[i];
            if (view != null && view.getWidth() >= 0 && viewArr[i].getHeight() > 0) {
                View view2 = viewArr[i];
                if (view2 == this && (j0dVar = this.n) != null) {
                    r5[i] = j0dVar.getBitmap();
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
        Utilities.e.b(new gy2(M, M2, M3, r5, kycVar, (byte) 1));
    }

    public int getContentHeight() {
        bsb bsbVar = this.d;
        if (bsbVar == null) {
            return 1;
        }
        return bsbVar.l0;
    }

    public int getContentWidth() {
        bsb bsbVar = this.d;
        if (bsbVar == null) {
            return 1;
        }
        return bsbVar.k0;
    }

    public long getCurrentPosition() {
        m2d m2dVar = this.e;
        if (m2dVar != null) {
            return m2dVar.S();
        }
        m2d m2dVar2 = this.y;
        if (m2dVar2 != null) {
            return m2dVar2.S();
        }
        m2d m2dVar3 = this.H;
        if (m2dVar3 != null) {
            return m2dVar3.S();
        }
        return 0L;
    }

    public long getDuration() {
        bsb bsbVar = this.d;
        if (bsbVar != null) {
            double d = bsbVar.i;
            if (d >= 0.0d) {
                return (long) (d * 1000.0d);
            }
        }
        m2d m2dVar = this.e;
        if (m2dVar != null && m2dVar.U() != -9223372036854775807L) {
            return this.e.U();
        }
        return 1L;
    }

    public int getOrientation() {
        bsb bsbVar = this.d;
        if (bsbVar == null) {
            return 0;
        }
        return bsbVar.Q;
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

    public j0d getTextureView() {
        return this.n;
    }

    public abstract void h();

    public final boolean i() {
        bsb bsbVar;
        if (this.I != null && (bsbVar = this.d) != null && bsbVar.v()) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        return !this.D0.contains(-9982);
    }

    public final void k(defpackage.bsb r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s39.k(bsb):void");
    }

    public final void l(bsb bsbVar) {
        this.d = bsbVar;
        if (bsbVar == null) {
            setupImage(null);
            u(null);
            this.a0.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (bsbVar.K) {
            setupImage(bsbVar);
            if (bsbVar.A0 == 0 && bsbVar.B0 == 0) {
                bsbVar.y(new q39(this, (byte) 5));
            } else {
                r();
            }
        } else {
            setupImage(bsbVar);
            r();
        }
        a();
        u(bsbVar);
        q(bsbVar, false);
        s(bsbVar, null, false);
    }

    public final void m(long j) {
        m2d m2dVar = this.e;
        if (m2dVar != null) {
            m2dVar.p0(j, false);
        } else if (i()) {
            this.I.m(j, false);
        } else {
            m2d m2dVar2 = this.y;
            if (m2dVar2 != null) {
                m2dVar2.p0(j, false);
            } else {
                m2d m2dVar3 = this.H;
                if (m2dVar3 != null) {
                    m2dVar3.p0(j, false);
                }
            }
        }
        w(true);
        y(true);
    }

    public final void n(bsb bsbVar, rpb rpbVar, long j) {
        this.d = bsbVar;
        if (bsbVar == null) {
            t(null, rpbVar, j);
            setupImage(null);
            setupCollage(null);
            u(null);
            this.a0.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (bsbVar.v()) {
            setupImage(null);
            t(null, rpbVar, j);
            setupCollage(bsbVar);
        } else if (bsbVar.K) {
            setupImage(bsbVar);
            setupCollage(null);
            t(bsbVar, rpbVar, j);
            if (bsbVar.A0 == 0 && bsbVar.B0 == 0) {
                bsbVar.y(new q39(this, (byte) 0));
            } else {
                r();
            }
        } else {
            setupCollage(null);
            t(null, rpbVar, 0L);
            setupImage(bsbVar);
            r();
        }
        a();
        u(bsbVar);
        q(bsbVar, false);
        s(bsbVar, null, false);
    }

    public final void o(TextureView textureView, wp8 wp8Var) {
        TextureView textureView2 = this.r;
        if (textureView2 != null) {
            removeView(textureView2);
            this.r = null;
        }
        this.s = wp8Var;
        this.r = textureView;
        if (wp8Var != null) {
            int i = this.b0;
            int i2 = this.c0;
            ko4 ko4Var = wp8Var.p0;
            if (ko4Var != null) {
                ko4Var.f(i, i2);
            } else {
                wp8Var.N0 = i;
                wp8Var.O0 = i2;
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

    public final void p(fi7 fi7Var) {
        long j;
        int maxCount;
        bsb bsbVar = this.d;
        if (bsbVar != null) {
            bsbVar.j = true;
            float f = 1.0f;
            if (fi7Var != null) {
                int i = fi7Var.K1;
                if (fi7Var.k != null) {
                    TLRPC.Document I0 = fi7Var.I0();
                    if (I0 != null && I0.id != 0) {
                        this.d.z = new TLRPC.TL_inputDocument();
                        TLRPC.InputDocument inputDocument = this.d.z;
                        inputDocument.id = I0.id;
                        inputDocument.file_reference = I0.file_reference;
                        inputDocument.access_hash = I0.access_hash;
                    }
                    int i2 = 0;
                    if (!TextUtils.isEmpty(fi7Var.k.attachPath)) {
                        this.d.y = fi7Var.k.attachPath;
                    } else {
                        ok4.I(i);
                        File M = ok4.M(I0, null, false, true);
                        if (M == null || !M.exists()) {
                            ok4.I(i);
                            M = ok4.M(I0, null, true, true);
                            if (M != null && M.exists()) {
                                this.d.y = M.getAbsolutePath();
                            } else {
                                bsb bsbVar2 = this.d;
                                bsbVar2.y = null;
                                bsbVar2.z = null;
                                bsbVar2.A = null;
                                bsbVar2.B = null;
                                bsbVar2.D = 0L;
                                bsbVar2.C = 0L;
                                bsbVar2.E = 0.0f;
                                bsbVar2.F = 1.0f;
                                return;
                            }
                        }
                        this.d.y = M.getAbsolutePath();
                    }
                    bsb bsbVar3 = this.d;
                    bsbVar3.A = null;
                    bsbVar3.B = null;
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
                    bsb bsbVar4 = this.d;
                    bsbVar4.D = 0L;
                    if (bsbVar4.K) {
                        bsbVar4.D = bsbVar4.Z * ((float) getDuration());
                    }
                    this.d.E = 0.0f;
                    if (i()) {
                        ArrayList arrayList2 = this.I.h;
                        int size2 = arrayList2.size();
                        while (i2 < size2) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            bsb bsbVar5 = ((aq2) obj).n;
                            if (bsbVar5 != null && bsbVar5.K) {
                                j = this.I.getDuration();
                                break;
                            }
                        }
                    }
                    bsb bsbVar6 = this.d;
                    if (bsbVar6.K) {
                        j = getDuration();
                    } else {
                        j = bsbVar6.C;
                    }
                    kdc kdcVar = this.J;
                    if (kdcVar == null) {
                        maxCount = 1;
                    } else {
                        maxCount = kdcVar.getMaxCount();
                    }
                    bsb bsbVar7 = this.d;
                    if (bsbVar7.C != 0) {
                        f = Math.min(1.0f, ((float) Math.min(j, maxCount * 59000)) / ((float) this.d.C));
                    }
                    bsbVar7.F = f;
                }
            }
            bsbVar.y = null;
            bsbVar.z = null;
            bsbVar.A = null;
            bsbVar.B = null;
            bsbVar.D = 0L;
            bsbVar.C = 0L;
            bsbVar.E = 0.0f;
            bsbVar.F = 1.0f;
        }
        q(this.d, true);
    }

    public final void q(bsb bsbVar, boolean z) {
        boolean z2;
        String str;
        float f;
        float f2;
        float f3;
        m2d m2dVar = this.H;
        if (m2dVar != null) {
            m2dVar.f0();
            this.H.l0();
            this.H = null;
        }
        if (bsbVar != null) {
            kdc kdcVar = this.J;
            boolean z3 = false;
            if (kdcVar != null) {
                String str2 = bsbVar.y;
                String str3 = bsbVar.A;
                String str4 = bsbVar.B;
                long j = bsbVar.C;
                long j2 = bsbVar.D;
                float f4 = bsbVar.E;
                float f5 = bsbVar.F;
                float f6 = bsbVar.G;
                if (!TextUtils.equals(kdcVar.S, str2)) {
                    cdc cdcVar = kdcVar.e0;
                    if (cdcVar != null) {
                        cdcVar.a();
                        kdcVar.e0 = null;
                        kdcVar.b0 = false;
                    }
                    kdcVar.S = str2;
                    kdcVar.v();
                }
                kdcVar.S = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                kdcVar.R = !isEmpty;
                if (isEmpty) {
                    kdcVar.T = false;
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
                if (kdcVar.R) {
                    kdcVar.V = j;
                    kdcVar.U = j2 - (((float) j) * f4);
                    kdcVar.W = f4;
                    kdcVar.a0 = f5;
                    kdcVar.c0 = f6;
                    float f7 = 0.0f;
                    if (str != null) {
                        StaticLayout staticLayout = new StaticLayout(str, kdcVar.P0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        kdcVar.Q0 = staticLayout;
                        if (staticLayout.getLineCount() > 0) {
                            f2 = kdcVar.Q0.getLineWidth(0);
                        } else {
                            f2 = 0.0f;
                        }
                        kdcVar.R0 = f2;
                        if (kdcVar.Q0.getLineCount() > 0) {
                            f3 = kdcVar.Q0.getLineLeft(0);
                        } else {
                            f3 = 0.0f;
                        }
                        kdcVar.S0 = f3;
                    } else {
                        kdcVar.R0 = 0.0f;
                        kdcVar.Q0 = null;
                    }
                    if (str4 != null) {
                        StaticLayout staticLayout2 = new StaticLayout(str4, kdcVar.T0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        kdcVar.U0 = staticLayout2;
                        if (staticLayout2.getLineCount() > 0) {
                            f = kdcVar.U0.getLineWidth(0);
                        } else {
                            f = 0.0f;
                        }
                        kdcVar.V0 = f;
                        if (kdcVar.U0.getLineCount() > 0) {
                            f7 = kdcVar.U0.getLineLeft(0);
                        }
                        kdcVar.W0 = f7;
                    } else {
                        kdcVar.V0 = 0.0f;
                        kdcVar.U0 = null;
                    }
                }
                if (!z) {
                    z2 = true;
                    kdcVar.i0.g(kdcVar.R, true);
                } else {
                    z2 = true;
                }
                kdcVar.invalidate();
            } else {
                z2 = true;
            }
            if (bsbVar.y != null) {
                m2d m2dVar2 = new m2d();
                this.H = m2dVar2;
                m2dVar2.H = z2;
                m2dVar2.N = new dw8(this, z2 ? (byte) 1 : (byte) 0);
                m2dVar2.i0(Uri.fromFile(new File(bsbVar.y)), "other");
                b();
                if (this.e != null && getDuration() > 0) {
                    long duration = bsbVar.Z * ((float) getDuration());
                    this.e.p0(duration, false);
                    this.J.setProgress(duration);
                }
                z2 = true;
                w(true);
            }
            svb svbVar = ((ivb) this).G0;
            xub xubVar = svbVar.z1;
            if (xubVar != null) {
                bsb bsbVar2 = svbVar.O1;
                if (bsbVar2 != null && bsbVar2.y != null) {
                    z3 = z2;
                }
                xubVar.setHasAudio(z3);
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
            i = cn.q.y;
        }
        bsb bsbVar = this.d;
        int i2 = bsbVar.A0;
        Paint paint = this.a0;
        if (i2 != 0 && bsbVar.B0 != 0) {
            float f = i;
            bsb bsbVar2 = this.d;
            int i3 = bsbVar2.A0;
            this.b0 = i3;
            int i4 = bsbVar2.B0;
            this.c0 = i4;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{i3, i4}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            j0d j0dVar = this.n;
            if (j0dVar != null) {
                int i5 = this.b0;
                int i6 = this.c0;
                ko4 ko4Var = j0dVar.b;
                if (ko4Var == null) {
                    j0dVar.n = i5;
                    j0dVar.r = i6;
                } else {
                    ko4Var.f(i5, i6);
                }
            }
            wp8 wp8Var = this.s;
            if (wp8Var != null) {
                int i7 = this.b0;
                int i8 = this.c0;
                ko4 ko4Var2 = wp8Var.p0;
                if (ko4Var2 != null) {
                    ko4Var2.f(i7, i8);
                } else {
                    wp8Var.N0 = i7;
                    wp8Var.O0 = i8;
                }
            }
        } else {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                new it0(this, i, (byte) 3).a(y7f.b(bitmap, true));
            } else {
                paint.setShader(null);
            }
        }
        invalidate();
    }

    public final void s(bsb bsbVar, r7a r7aVar, boolean z) {
        m2d m2dVar;
        if (bsbVar != null && bsbVar.o0 != null) {
            m2d m2dVar2 = this.y;
            if (m2dVar2 != null) {
                m2dVar2.l0();
                this.y = null;
            }
            m2d m2dVar3 = new m2d();
            this.y = m2dVar3;
            m2dVar3.H = true;
            m2dVar3.N = new r39(this, (byte) 0);
            this.y.i0(Uri.fromFile(bsbVar.o0), "other");
            b();
            this.x = r7aVar;
            if (r7aVar != null && (m2dVar = this.y) != null) {
                m2dVar.z0(r7aVar.z0);
            }
            this.J.t(bsbVar.o0.getAbsolutePath(), bsbVar.q0, bsbVar.r0, bsbVar.s0, bsbVar.t0, bsbVar.u0, z);
            y(true);
            return;
        }
        m2d m2dVar4 = this.y;
        if (m2dVar4 != null) {
            m2dVar4.f0();
            this.y.l0();
            this.y = null;
        }
        kdc kdcVar = this.J;
        if (kdcVar != null) {
            kdcVar.setRoundNull(z);
        }
        this.x = null;
        cn.r(this.O);
    }

    public void set(bsb bsbVar) {
        n(bsbVar, null, 0L);
    }

    public void setAllowCropping(boolean z) {
        this.o0 = z;
    }

    public void setCollageView(bq2 bq2Var) {
        this.I = bq2Var;
    }

    public void setCropEditorDrawing(n83 n83Var) {
        if (this.E0 != n83Var) {
            this.E0 = n83Var;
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

    public void setVideoTimelineView(kdc kdcVar) {
        this.J = kdcVar;
        if (kdcVar != null) {
            kdcVar.setDelegate(new lo4(this, (byte) 29));
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            set(null);
        }
    }

    public final void t(bsb bsbVar, rpb rpbVar, long j) {
        to0 to0Var;
        boolean z;
        ArrayList arrayList;
        yo0 yo0Var;
        float f = 0.0f;
        if (bsbVar != null && !bsbVar.v()) {
            m2d m2dVar = this.e;
            if (m2dVar != null) {
                m2dVar.l0();
                this.e = null;
            }
            m2d m2dVar2 = new m2d();
            this.e = m2dVar2;
            m2dVar2.H = true;
            m2dVar2.N = new xh8(this, bsbVar, new Runnable[]{rpbVar}, (byte) 1);
            j0d j0dVar = this.n;
            if (j0dVar != null) {
                j0dVar.clearAnimation();
                j0d j0dVar2 = this.n;
                ko4 ko4Var = j0dVar2.b;
                if (ko4Var != null) {
                    ko4Var.postRunnable(new io4(ko4Var, (byte) 0));
                }
                j0dVar2.a = null;
                removeView(this.n);
                this.n = null;
            }
            this.n = new j0d(this.e, getContext());
            this.K.e();
            j0d j0dVar3 = this.n;
            if (bsbVar.u) {
                to0Var = null;
            } else {
                to0Var = this.K;
            }
            j0dVar3.s = to0Var;
            ko4 ko4Var2 = j0dVar3.b;
            if (ko4Var2 != null && (yo0Var = ko4Var2.M) != null) {
                to0 to0Var2 = yo0Var.t;
                if (to0Var2 != null && to0Var2.m != null) {
                    to0Var2.m = null;
                }
                yo0Var.t = to0Var;
                if (to0Var != null && to0Var.m != yo0Var) {
                    to0Var.m = yo0Var;
                    to0Var.d();
                }
            }
            this.n.setOpaque(false);
            a();
            g30 g30Var = this.L;
            if (g30Var != null && g30Var.g) {
                g30Var.a(this.n);
            } else {
                j0d j0dVar4 = this.n;
                if (rpbVar != null) {
                    f = 1.0f;
                }
                j0dVar4.setAlpha(f);
                addView(this.n, mgf.e(-2, -2, 51));
            }
            sj7 sj7Var = new sj7(this, (byte) 18);
            asb asbVar = bsbVar.d1;
            if (asbVar != null) {
                sj7Var.a(asbVar);
            } else if (bsbVar.K && Build.VERSION.SDK_INT >= 24) {
                Utilities.e.b(new xrb(bsbVar, sj7Var, (byte) 1));
            } else {
                ?? obj = new Object();
                bsbVar.d1 = obj;
                sj7Var.a(obj);
            }
            File file = bsbVar.Z0;
            if (file == null) {
                file = bsbVar.L;
            }
            this.e.i0(Uri.fromFile(file), "other");
            this.e.t0(this.D0.isEmpty());
            this.e.r0(true);
            if (bsbVar.h) {
                j = (bsbVar.Z * ((float) bsbVar.h0)) + ((float) j);
            }
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i > 0) {
                this.e.p0(j, false);
            }
            b();
            w(true);
            if (bsbVar.u && (arrayList = bsbVar.v) != null && arrayList.size() == 1 && ((fi7) bsbVar.v.get(0)).D == 5) {
                z = true;
            } else {
                z = false;
            }
            kdc kdcVar = this.J;
            File file2 = bsbVar.Z0;
            if (file2 == null) {
                file2 = bsbVar.L;
            }
            kdcVar.u(z, file2.getAbsolutePath(), getDuration(), bsbVar.P);
            this.J.setVideoLeft(bsbVar.Z);
            this.J.setVideoRight(bsbVar.a0);
            kdc kdcVar2 = this.J;
            if (kdcVar2 != null && i > 0) {
                kdcVar2.setProgress(j);
                return;
            }
            return;
        }
        m2d m2dVar3 = this.e;
        if (m2dVar3 != null) {
            m2dVar3.f0();
            this.e.l0();
            this.e = null;
        }
        g30 g30Var2 = this.L;
        if (g30Var2 != null && g30Var2.g) {
            g30Var2.a(null);
        } else {
            j0d j0dVar5 = this.n;
            if (j0dVar5 != null) {
                j0dVar5.clearAnimation();
                this.n.animate().alpha(0.0f).withEndAction(new q39(this, (byte) 6)).start();
            }
        }
        kdc kdcVar3 = this.J;
        if (kdcVar3 != null) {
            kdcVar3.u(false, null, 1L, 0.0f);
        }
        cn.r(this.O);
        if (rpbVar != null) {
            cn.g3(rpbVar);
        }
    }

    public final void u(bsb bsbVar) {
        Drawable drawable = this.W;
        this.V = drawable;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        if (bsbVar == null) {
            this.W = null;
            return;
        }
        long j = bsbVar.z0;
        if (j != Long.MIN_VALUE) {
            Drawable d = d(this.W, bsbVar.a, j, bsbVar.y0);
            bsbVar.x0 = d;
            this.W = d;
            if (this.V != d) {
                this.V = null;
            }
            if (d != null) {
                d.setCallback(this);
            }
            to0 to0Var = this.K;
            if (to0Var != null) {
                Drawable drawable2 = this.W;
                if (drawable2 != null) {
                    if (drawable2 instanceof BitmapDrawable) {
                        to0Var.f(((BitmapDrawable) drawable2).getBitmap(), false);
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
                        to0Var.f(createBitmap, true);
                    }
                } else {
                    to0Var.f(null, false);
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
        bsb bsbVar;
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
                f = phf.a(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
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
                float width = bsbVar.i0 / getWidth();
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
                                cn.b4(this);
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
                                cn.b4(this);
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
                        svb svbVar = ((ivb) this).G0;
                        svbVar.s1.a(true, false, svbVar.m0);
                        svbVar.s1.b(svbVar.g1.getText());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s39.w(boolean):void");
    }

    public final void x(int i, boolean z) {
        HashSet hashSet = this.D0;
        if (z) {
            hashSet.add(Integer.valueOf(i));
        } else {
            hashSet.remove(Integer.valueOf(i));
        }
        m2d m2dVar = this.e;
        if (m2dVar != null) {
            m2dVar.t0(hashSet.isEmpty());
        }
        bq2 bq2Var = this.I;
        if (bq2Var != null) {
            bq2Var.setPlaying(hashSet.isEmpty());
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
                r7a r7aVar = this.x;
                if (r7aVar != null && !r7aVar.G0) {
                    r7aVar.G0 = true;
                    r7aVar.H0.g(true, true);
                    r7aVar.invalidate();
                }
                long S2 = this.y.S();
                if (z && this.y.U() != -9223372036854775807L) {
                    float U = ((float) S2) / ((float) this.y.U());
                    bsb bsbVar = this.d;
                    if ((U < bsbVar.s0 || U > bsbVar.t0) && System.currentTimeMillis() - this.N > 500) {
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
            bsb bsbVar2 = this.d;
            float f2 = bsbVar2.t0;
            float f3 = bsbVar2.s0;
            long j = (f2 - f3) * ((float) bsbVar2.q0);
            long j2 = bsbVar2.r0;
            if (S >= j2 && S <= j + j2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!c0 || !z2) {
                z3 = false;
            }
            long j3 = (S - j2) + (f3 * f);
            r7a r7aVar2 = this.x;
            if (r7aVar2 != null && r7aVar2.G0 != z2) {
                r7aVar2.G0 = z2;
                r7aVar2.invalidate();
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
