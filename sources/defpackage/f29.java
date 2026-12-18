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
public abstract class f29 extends FrameLayout {
    public static final int F0 = 0;
    public boolean A0;
    public long B0;
    public Runnable C0;
    public final HashSet D0;
    public j73 E0;
    public b0d H;
    public zo2 I;
    public fbc J;
    public final tn0 K;
    public final f20 L;
    public long M;
    public long N;
    public final d29 O;
    public final d29 P;
    public final d29 Q;
    public zrb R;
    public boolean S;
    public final hn T;
    public final Paint U;
    public Drawable V;
    public Drawable W;
    public Bitmap a;
    public final Paint a0;
    public final Rect b;
    public int b0;
    public final Rect c;
    public int c0;
    public aqb d;
    public final Matrix d0;
    public b0d e;
    public final float[] e0;
    public int f;
    public float f0;
    public float g0;
    public int h;
    public float h0;
    public boolean i0;
    public final hn j0;
    public boolean k0;
    public final Matrix l0;
    public final Matrix m0;
    public xxc n;
    public final Matrix n0;
    public boolean o0;
    public final PointF p0;
    public final PointF q0;
    public TextureView r;
    public float r0;
    public ko8 s;
    public double s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;
    public zrb w;
    public final Matrix w0;
    public d6a x;
    public final Matrix x0;
    public b0d y;
    public float y0;
    public boolean z0;

    public f29(Activity activity, tn0 tn0Var, f20 f20Var) {
        super(activity);
        this.b = new Rect();
        this.c = new Rect();
        Paint paint = new Paint(1);
        new d29(this, (byte) 1);
        this.O = new d29(this, (byte) 2);
        this.P = new d29(this, (byte) 3);
        this.Q = new d29(this, (byte) 4);
        this.T = new hn(this, 0L, 350L, i83.h);
        this.U = new Paint(7);
        this.a0 = new Paint(1);
        this.d0 = new Matrix();
        this.e0 = new float[2];
        this.i0 = true;
        this.j0 = new hn(this, 0L, 320L, i83.g);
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
        this.L = f20Var;
        paint.setStrokeWidth(cm.M(1.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setShadowLayer(cm.M(3.0f), 0.0f, cm.M(1.0f), 1073741824);
    }

    public static Drawable d(Drawable drawable, int i, long j, boolean z) {
        TLRPC.WallPaper wallPaper = null;
        if (j == Long.MIN_VALUE) {
            return null;
        }
        if (j >= 0) {
            TLRPC.UserFull Y1 = ep7.s1(i).Y1(j);
            if (Y1 != null) {
                wallPaper = Y1.wallpaper;
            }
        } else {
            TLRPC.ChatFull N0 = ep7.s1(i).N0(-j);
            if (N0 != null) {
                wallPaper = N0.wallpaper;
            }
        }
        return e(drawable, i, wallPaper, z);
    }

    public static android.graphics.drawable.Drawable e(android.graphics.drawable.Drawable r5, int r6, org.telegram.tgnet.TLRPC.WallPaper r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f29.e(android.graphics.drawable.Drawable, int, org.telegram.tgnet.TLRPC$WallPaper, boolean):android.graphics.drawable.Drawable");
    }

    public static Drawable f(int i, final a54 a54Var, final boolean z) {
        if (a54Var.l()) {
            j6c.F(a54.d(z), a54Var.g(i, z ? 1 : 0), ((z44) a54Var.f.get(z ? 1 : 0)).g, 0, false);
            return new ColorDrawable(-16777216);
        }
        SparseIntArray g = a54Var.g(i, z ? 1 : 0);
        int i2 = j6c.ye;
        int i3 = g.get(i2, j6c.v0(null, i2, false));
        int i4 = j6c.ze;
        int i5 = g.get(i4, j6c.v0(null, i4, false));
        int i6 = j6c.Ae;
        int i7 = g.get(i6, j6c.v0(null, i6, false));
        int i8 = j6c.Be;
        int i9 = g.get(i8, j6c.v0(null, i8, false));
        final rt7 rt7Var = new rt7();
        rt7Var.v(a54Var.j(z ? 1 : 0).settings.intensity, rt7Var.t);
        rt7Var.q(true, i3, i5, i7, i9);
        rt7Var.x(0);
        final int f = rt7Var.f();
        a54Var.n(z ? 1 : 0, new ResultCallback() {
            @Override
            public final void onComplete(Object obj) {
                Pair pair = (Pair) obj;
                if (pair != null) {
                    long longValue = ((Long) pair.first).longValue();
                    Bitmap bitmap = ((jgd) pair.second).a;
                    a54 a54Var2 = a54.this;
                    if (longValue == a54Var2.h(z ? 1 : 0) && bitmap != null) {
                        int i10 = a54Var2.j(z ? 1 : 0).settings.intensity;
                        rt7 rt7Var2 = rt7Var;
                        rt7Var2.v(i10, bitmap);
                        rt7Var2.w(f);
                        rt7Var2.u(1.0f);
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
        return rt7Var;
    }

    private void setupCollage(aqb aqbVar) {
        ArrayList<aqb> arrayList;
        fbc fbcVar = this.J;
        if (fbcVar != null) {
            if (aqbVar != null) {
                arrayList = aqbVar.T;
            } else {
                arrayList = null;
            }
            fbcVar.setCollage(arrayList);
        }
    }

    private void setupImage(aqb aqbVar) {
        Utilities.g.b(new ik8(this, aqbVar, (byte) 23));
    }

    public abstract void a();

    public final void b() {
        float f;
        float f2;
        b0d b0dVar = this.e;
        float f3 = 0.0f;
        if (b0dVar != null) {
            if (!this.S) {
                aqb aqbVar = this.d;
                if (aqbVar != null) {
                    if (!aqbVar.Y) {
                        f2 = aqbVar.P;
                    }
                } else {
                    f2 = 1.0f;
                }
                b0dVar.B0(f2);
            }
            f2 = 0.0f;
            b0dVar.B0(f2);
        }
        b0d b0dVar2 = this.y;
        if (b0dVar2 != null) {
            if (this.S) {
                f = 0.0f;
            } else {
                aqb aqbVar2 = this.d;
                if (aqbVar2 != null) {
                    f = aqbVar2.u0;
                } else {
                    f = 1.0f;
                }
            }
            b0dVar2.B0(f);
        }
        b0d b0dVar3 = this.H;
        if (b0dVar3 != null) {
            if (!this.S) {
                aqb aqbVar3 = this.d;
                if (aqbVar3 != null) {
                    f3 = aqbVar3.G;
                } else {
                    f3 = 1.0f;
                }
            }
            b0dVar3.B0(f3);
        }
        zo2 zo2Var = this.I;
        if (zo2Var != null) {
            zo2Var.setMuted(this.S);
        }
    }

    public final void c(Matrix matrix) {
        aqb aqbVar = this.d;
        if (aqbVar == null) {
            return;
        }
        float[] fArr = this.e0;
        fArr[0] = aqbVar.k0 / 2.0f;
        fArr[1] = aqbVar.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.f0 = fArr[0];
        this.g0 = fArr[1];
        aqb aqbVar2 = this.d;
        fArr[0] = aqbVar2.k0;
        fArr[1] = aqbVar2.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.h0 = (float) Math.toDegrees(Math.atan2(fArr[1] - this.g0, fArr[0] - this.f0));
        float f = fArr[0];
        float f2 = fArr[1];
        aqb aqbVar3 = this.d;
        fArr[0] = aqbVar3.k0 / 2.0f;
        fArr[1] = aqbVar3.l0;
        matrix.mapPoints(fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        boolean z;
        aqb aqbVar;
        h07 h07Var;
        if (this.W != null) {
            float f = 0.0f;
            if (this.k0) {
                Path path = new Path();
                RectF rectF = cm.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                path.addRoundRect(rectF, cm.M(12.0f), cm.M(12.0f), Path.Direction.CW);
                canvas.save();
                canvas.clipPath(path);
            }
            Drawable drawable = this.W;
            if (!(drawable instanceof rt7) || ((rt7) drawable).t != null) {
                f = this.T.e(false, 1.0f);
            }
            Drawable drawable2 = this.V;
            if (drawable2 != null && f < 1.0f) {
                drawable2.setAlpha((int) ((1.0f - f) * 255.0f));
                aqb.j(canvas, this.V, getWidth(), getHeight());
            }
            this.W.setAlpha((int) (f * 255.0f));
            aqb.j(canvas, this.W, getWidth(), getHeight());
            if (this.k0) {
                canvas.restore();
            }
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a0);
        }
        j73 j73Var = this.E0;
        if (j73Var != null) {
            j73Var.d.b(canvas2, true);
        } else if (this.i0 && this.d != null && !i()) {
            if (this.a == null) {
                z = true;
            } else {
                z = false;
            }
            float d = this.j0.d(z);
            if (this.a != null) {
                canvas2.save();
                canvas2.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
                canvas2.concat(this.d.n0);
                if (this.d.m0 != null) {
                    canvas2.translate(aqbVar.k0 / 2.0f, aqbVar.l0 / 2.0f);
                    canvas2.rotate(-this.d.Q);
                    aqb aqbVar2 = this.d;
                    int i = aqbVar2.k0;
                    int i2 = aqbVar2.l0;
                    int i3 = aqbVar2.Q;
                    h07 h07Var2 = aqbVar2.m0;
                    if (((i3 + h07Var2.k) / 90) % 2 == 1) {
                        i2 = i;
                        i = i2;
                    }
                    float f2 = h07Var2.e;
                    float f3 = h07Var2.f;
                    float f4 = i;
                    float f5 = i2;
                    canvas2.clipRect(((-i) * f2) / 2.0f, ((-i2) * f3) / 2.0f, (f2 * f4) / 2.0f, (f3 * f5) / 2.0f);
                    float f6 = this.d.m0.c;
                    canvas2.scale(f6, f6);
                    h07 h07Var3 = this.d.m0;
                    canvas2.translate(h07Var3.a * f4, h07Var3.b * f5);
                    canvas2.rotate(this.d.m0.d + h07Var.k);
                    if (this.d.m0.l) {
                        canvas2.scale(-1.0f, 1.0f);
                    }
                    canvas2.rotate(this.d.Q);
                    aqb aqbVar3 = this.d;
                    canvas2.translate((-aqbVar3.k0) / 2.0f, (-aqbVar3.l0) / 2.0f);
                }
                Paint paint = this.U;
                paint.setAlpha((int) ((1.0f - d) * 255.0f));
                int width = this.a.getWidth();
                int height = this.a.getHeight();
                Rect rect = this.b;
                rect.set(0, 0, width, height);
                aqb aqbVar4 = this.d;
                int i4 = aqbVar4.k0;
                int i5 = aqbVar4.l0;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f29.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        aqb aqbVar;
        aqb aqbVar2;
        xxc xxcVar = this.n;
        if (view == xxcVar && (aqbVar2 = this.d) != null && aqbVar2.u) {
            return false;
        }
        if ((view == xxcVar || view == this.r) && (aqbVar = this.d) != null && aqbVar.m0 != null) {
            canvas.save();
            canvas.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
            canvas.concat(this.d.n0);
            aqb aqbVar3 = this.d;
            if (aqbVar3.m0 != null) {
                canvas.translate(aqbVar3.k0 / 2.0f, aqbVar3.l0 / 2.0f);
                canvas.rotate(-this.d.Q);
                aqb aqbVar4 = this.d;
                int i = aqbVar4.k0;
                int i2 = aqbVar4.l0;
                int i3 = aqbVar4.Q;
                h07 h07Var = aqbVar4.m0;
                if (((i3 + h07Var.k) / 90) % 2 == 1) {
                    i2 = i;
                    i = i2;
                }
                float f = h07Var.e;
                float f2 = h07Var.f;
                canvas.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (i * f) / 2.0f, (i2 * f2) / 2.0f);
                canvas.rotate(this.d.Q);
                aqb aqbVar5 = this.d;
                canvas.translate((-aqbVar5.k0) / 2.0f, (-aqbVar5.l0) / 2.0f);
            }
            canvas.concat(this.l0);
            canvas.scale(1.0f / (getWidth() / this.d.i0), 1.0f / (getHeight() / this.d.j0));
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void g(yvc yvcVar, View... viewArr) {
        xxc xxcVar;
        int M = (int) (cm.M(26.0f) * cm.p);
        int M2 = (int) (cm.M(30.33f) * cm.p);
        int M3 = (int) (cm.M(4.0f) * cm.p);
        ?? r5 = new Bitmap[viewArr.length];
        for (int i = 0; i < viewArr.length; i++) {
            View view = viewArr[i];
            if (view != null && view.getWidth() >= 0 && viewArr[i].getHeight() > 0) {
                View view2 = viewArr[i];
                if (view2 == this && (xxcVar = this.n) != null) {
                    r5[i] = xxcVar.getBitmap();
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
        Utilities.e.b(new dx2(M, M2, M3, r5, yvcVar, (byte) 1));
    }

    public int getContentHeight() {
        aqb aqbVar = this.d;
        if (aqbVar == null) {
            return 1;
        }
        return aqbVar.l0;
    }

    public int getContentWidth() {
        aqb aqbVar = this.d;
        if (aqbVar == null) {
            return 1;
        }
        return aqbVar.k0;
    }

    public long getCurrentPosition() {
        b0d b0dVar = this.e;
        if (b0dVar != null) {
            return b0dVar.S();
        }
        b0d b0dVar2 = this.y;
        if (b0dVar2 != null) {
            return b0dVar2.S();
        }
        b0d b0dVar3 = this.H;
        if (b0dVar3 != null) {
            return b0dVar3.S();
        }
        return 0L;
    }

    public long getDuration() {
        aqb aqbVar = this.d;
        if (aqbVar != null) {
            double d = aqbVar.i;
            if (d >= 0.0d) {
                return (long) (d * 1000.0d);
            }
        }
        b0d b0dVar = this.e;
        if (b0dVar != null && b0dVar.U() != -9223372036854775807L) {
            return this.e.U();
        }
        return 1L;
    }

    public int getOrientation() {
        aqb aqbVar = this.d;
        if (aqbVar == null) {
            return 0;
        }
        return aqbVar.Q;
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

    public xxc getTextureView() {
        return this.n;
    }

    public abstract void h();

    public final boolean i() {
        aqb aqbVar;
        if (this.I != null && (aqbVar = this.d) != null && aqbVar.v()) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        return !this.D0.contains(-9982);
    }

    public final void k(defpackage.aqb r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f29.k(aqb):void");
    }

    public final void l(aqb aqbVar) {
        this.d = aqbVar;
        if (aqbVar == null) {
            setupImage(null);
            u(null);
            this.a0.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (aqbVar.K) {
            setupImage(aqbVar);
            if (aqbVar.A0 == 0 && aqbVar.B0 == 0) {
                aqbVar.y(new pr8((gtb) this, (byte) 18));
            } else {
                r();
            }
        } else {
            setupImage(aqbVar);
            r();
        }
        a();
        u(aqbVar);
        q(aqbVar, false);
        s(aqbVar, null, false);
    }

    public final void m(long j) {
        b0d b0dVar = this.e;
        if (b0dVar != null) {
            b0dVar.p0(j, false);
        } else if (i()) {
            this.I.m(j, false);
        } else {
            b0d b0dVar2 = this.y;
            if (b0dVar2 != null) {
                b0dVar2.p0(j, false);
            } else {
                b0d b0dVar3 = this.H;
                if (b0dVar3 != null) {
                    b0dVar3.p0(j, false);
                }
            }
        }
        w(true);
        y(true);
    }

    public final void n(aqb aqbVar, hob hobVar, long j) {
        this.d = aqbVar;
        if (aqbVar == null) {
            t(null, hobVar, j);
            setupImage(null);
            setupCollage(null);
            u(null);
            this.a0.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (aqbVar.v()) {
            setupImage(null);
            t(null, hobVar, j);
            setupCollage(aqbVar);
        } else if (aqbVar.K) {
            setupImage(aqbVar);
            setupCollage(null);
            t(aqbVar, hobVar, j);
            if (aqbVar.A0 == 0 && aqbVar.B0 == 0) {
                aqbVar.y(new d29(this, (byte) 0));
            } else {
                r();
            }
        } else {
            setupCollage(null);
            t(null, hobVar, 0L);
            setupImage(aqbVar);
            r();
        }
        a();
        u(aqbVar);
        q(aqbVar, false);
        s(aqbVar, null, false);
    }

    public final void o(TextureView textureView, ko8 ko8Var) {
        TextureView textureView2 = this.r;
        if (textureView2 != null) {
            removeView(textureView2);
            this.r = null;
        }
        this.s = ko8Var;
        this.r = textureView;
        if (ko8Var != null) {
            int i = this.b0;
            int i2 = this.c0;
            gn4 gn4Var = ko8Var.p0;
            if (gn4Var != null) {
                gn4Var.f(i, i2);
            } else {
                ko8Var.N0 = i;
                ko8Var.O0 = i2;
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

    public final void p(ug7 ug7Var) {
        long j;
        int maxCount;
        aqb aqbVar = this.d;
        if (aqbVar != null) {
            aqbVar.j = true;
            float f = 1.0f;
            if (ug7Var != null) {
                int i = ug7Var.K1;
                if (ug7Var.k != null) {
                    TLRPC.Document F02 = ug7Var.F0();
                    if (F02 != null && F02.id != 0) {
                        this.d.z = new TLRPC.TL_inputDocument();
                        TLRPC.InputDocument inputDocument = this.d.z;
                        inputDocument.id = F02.id;
                        inputDocument.file_reference = F02.file_reference;
                        inputDocument.access_hash = F02.access_hash;
                    }
                    int i2 = 0;
                    if (!TextUtils.isEmpty(ug7Var.k.attachPath)) {
                        this.d.y = ug7Var.k.attachPath;
                    } else {
                        kj4.H(i);
                        File L = kj4.L(F02, null, false, true);
                        if (L == null || !L.exists()) {
                            kj4.H(i);
                            L = kj4.L(F02, null, true, true);
                            if (L != null && L.exists()) {
                                this.d.y = L.getAbsolutePath();
                            } else {
                                aqb aqbVar2 = this.d;
                                aqbVar2.y = null;
                                aqbVar2.z = null;
                                aqbVar2.A = null;
                                aqbVar2.B = null;
                                aqbVar2.D = 0L;
                                aqbVar2.C = 0L;
                                aqbVar2.E = 0.0f;
                                aqbVar2.F = 1.0f;
                                return;
                            }
                        }
                        this.d.y = L.getAbsolutePath();
                    }
                    aqb aqbVar3 = this.d;
                    aqbVar3.A = null;
                    aqbVar3.B = null;
                    if (F02 != null) {
                        ArrayList<TLRPC.DocumentAttribute> arrayList = F02.attributes;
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
                    aqb aqbVar4 = this.d;
                    aqbVar4.D = 0L;
                    if (aqbVar4.K) {
                        aqbVar4.D = aqbVar4.Z * ((float) getDuration());
                    }
                    this.d.E = 0.0f;
                    if (i()) {
                        ArrayList arrayList2 = this.I.h;
                        int size2 = arrayList2.size();
                        while (i2 < size2) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            aqb aqbVar5 = ((yo2) obj).n;
                            if (aqbVar5 != null && aqbVar5.K) {
                                j = this.I.getDuration();
                                break;
                            }
                        }
                    }
                    aqb aqbVar6 = this.d;
                    if (aqbVar6.K) {
                        j = getDuration();
                    } else {
                        j = aqbVar6.C;
                    }
                    fbc fbcVar = this.J;
                    if (fbcVar == null) {
                        maxCount = 1;
                    } else {
                        maxCount = fbcVar.getMaxCount();
                    }
                    aqb aqbVar7 = this.d;
                    if (aqbVar7.C != 0) {
                        f = Math.min(1.0f, ((float) Math.min(j, maxCount * 59000)) / ((float) this.d.C));
                    }
                    aqbVar7.F = f;
                }
            }
            aqbVar.y = null;
            aqbVar.z = null;
            aqbVar.A = null;
            aqbVar.B = null;
            aqbVar.D = 0L;
            aqbVar.C = 0L;
            aqbVar.E = 0.0f;
            aqbVar.F = 1.0f;
        }
        q(this.d, true);
    }

    public final void q(aqb aqbVar, boolean z) {
        boolean z2;
        String str;
        float f;
        float f2;
        float f3;
        b0d b0dVar = this.H;
        if (b0dVar != null) {
            b0dVar.f0();
            this.H.l0();
            this.H = null;
        }
        if (aqbVar != null) {
            fbc fbcVar = this.J;
            boolean z3 = false;
            if (fbcVar != null) {
                String str2 = aqbVar.y;
                String str3 = aqbVar.A;
                String str4 = aqbVar.B;
                long j = aqbVar.C;
                long j2 = aqbVar.D;
                float f4 = aqbVar.E;
                float f5 = aqbVar.F;
                float f6 = aqbVar.G;
                if (!TextUtils.equals(fbcVar.S, str2)) {
                    yac yacVar = fbcVar.e0;
                    if (yacVar != null) {
                        yacVar.a();
                        fbcVar.e0 = null;
                        fbcVar.b0 = false;
                    }
                    fbcVar.S = str2;
                    fbcVar.p();
                }
                fbcVar.S = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                fbcVar.R = !isEmpty;
                if (isEmpty) {
                    fbcVar.T = false;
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
                if (fbcVar.R) {
                    fbcVar.V = j;
                    fbcVar.U = j2 - (((float) j) * f4);
                    fbcVar.W = f4;
                    fbcVar.a0 = f5;
                    fbcVar.c0 = f6;
                    float f7 = 0.0f;
                    if (str != null) {
                        StaticLayout staticLayout = new StaticLayout(str, fbcVar.P0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        fbcVar.Q0 = staticLayout;
                        if (staticLayout.getLineCount() > 0) {
                            f2 = fbcVar.Q0.getLineWidth(0);
                        } else {
                            f2 = 0.0f;
                        }
                        fbcVar.R0 = f2;
                        if (fbcVar.Q0.getLineCount() > 0) {
                            f3 = fbcVar.Q0.getLineLeft(0);
                        } else {
                            f3 = 0.0f;
                        }
                        fbcVar.S0 = f3;
                    } else {
                        fbcVar.R0 = 0.0f;
                        fbcVar.Q0 = null;
                    }
                    if (str4 != null) {
                        StaticLayout staticLayout2 = new StaticLayout(str4, fbcVar.T0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        fbcVar.U0 = staticLayout2;
                        if (staticLayout2.getLineCount() > 0) {
                            f = fbcVar.U0.getLineWidth(0);
                        } else {
                            f = 0.0f;
                        }
                        fbcVar.V0 = f;
                        if (fbcVar.U0.getLineCount() > 0) {
                            f7 = fbcVar.U0.getLineLeft(0);
                        }
                        fbcVar.W0 = f7;
                    } else {
                        fbcVar.V0 = 0.0f;
                        fbcVar.U0 = null;
                    }
                }
                if (!z) {
                    z2 = true;
                    fbcVar.i0.f(fbcVar.R, true);
                } else {
                    z2 = true;
                }
                fbcVar.invalidate();
            } else {
                z2 = true;
            }
            if (aqbVar.y != null) {
                b0d b0dVar2 = new b0d();
                this.H = b0dVar2;
                b0dVar2.H = z2;
                b0dVar2.N = new br4(this, (byte) 28);
                b0dVar2.i0(Uri.fromFile(new File(aqbVar.y)), "other");
                b();
                if (this.e != null && getDuration() > 0) {
                    long duration = aqbVar.Z * ((float) getDuration());
                    this.e.p0(duration, false);
                    this.J.setProgress(duration);
                }
                z2 = true;
                w(true);
            }
            qtb qtbVar = ((gtb) this).G0;
            vsb vsbVar = qtbVar.z1;
            if (vsbVar != null) {
                aqb aqbVar2 = qtbVar.O1;
                if (aqbVar2 != null && aqbVar2.y != null) {
                    z3 = z2;
                }
                vsbVar.setHasAudio(z3);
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
            i = cm.q.y;
        }
        aqb aqbVar = this.d;
        int i2 = aqbVar.A0;
        Paint paint = this.a0;
        if (i2 != 0 && aqbVar.B0 != 0) {
            float f = i;
            aqb aqbVar2 = this.d;
            int i3 = aqbVar2.A0;
            this.b0 = i3;
            int i4 = aqbVar2.B0;
            this.c0 = i4;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{i3, i4}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            xxc xxcVar = this.n;
            if (xxcVar != null) {
                int i5 = this.b0;
                int i6 = this.c0;
                gn4 gn4Var = xxcVar.b;
                if (gn4Var == null) {
                    xxcVar.n = i5;
                    xxcVar.r = i6;
                } else {
                    gn4Var.f(i5, i6);
                }
            }
            ko8 ko8Var = this.s;
            if (ko8Var != null) {
                int i7 = this.b0;
                int i8 = this.c0;
                gn4 gn4Var2 = ko8Var.p0;
                if (gn4Var2 != null) {
                    gn4Var2.f(i7, i8);
                } else {
                    ko8Var.N0 = i7;
                    ko8Var.O0 = i8;
                }
            }
        } else {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                new is0(this, i, (byte) 4).a(l5f.b(bitmap, true));
            } else {
                paint.setShader(null);
            }
        }
        invalidate();
    }

    public final void s(aqb aqbVar, d6a d6aVar, boolean z) {
        b0d b0dVar;
        if (aqbVar != null && aqbVar.o0 != null) {
            b0d b0dVar2 = this.y;
            if (b0dVar2 != null) {
                b0dVar2.l0();
                this.y = null;
            }
            b0d b0dVar3 = new b0d();
            this.y = b0dVar3;
            b0dVar3.H = true;
            b0dVar3.N = new it8(this, (byte) 2);
            this.y.i0(Uri.fromFile(aqbVar.o0), "other");
            b();
            this.x = d6aVar;
            if (d6aVar != null && (b0dVar = this.y) != null) {
                b0dVar.z0(d6aVar.z0);
            }
            this.J.n(aqbVar.o0.getAbsolutePath(), aqbVar.q0, aqbVar.r0, aqbVar.s0, aqbVar.t0, aqbVar.u0, z);
            y(true);
            return;
        }
        b0d b0dVar4 = this.y;
        if (b0dVar4 != null) {
            b0dVar4.f0();
            this.y.l0();
            this.y = null;
        }
        fbc fbcVar = this.J;
        if (fbcVar != null) {
            fbcVar.setRoundNull(z);
        }
        this.x = null;
        cm.r(this.O);
    }

    public void set(aqb aqbVar) {
        n(aqbVar, null, 0L);
    }

    public void setAllowCropping(boolean z) {
        this.o0 = z;
    }

    public void setCollageView(zo2 zo2Var) {
        this.I = zo2Var;
    }

    public void setCropEditorDrawing(j73 j73Var) {
        if (this.E0 != j73Var) {
            this.E0 = j73Var;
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

    public void setVideoTimelineView(fbc fbcVar) {
        this.J = fbcVar;
        if (fbcVar != null) {
            fbcVar.setDelegate(new hn4(this, (byte) 28));
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            set(null);
        }
    }

    public final void t(aqb aqbVar, hob hobVar, long j) {
        tn0 tn0Var;
        long j2;
        boolean z;
        ArrayList arrayList;
        yn0 yn0Var;
        float f = 0.0f;
        if (aqbVar != null && !aqbVar.v()) {
            b0d b0dVar = this.e;
            if (b0dVar != null) {
                b0dVar.l0();
                this.e = null;
            }
            b0d b0dVar2 = new b0d();
            this.e = b0dVar2;
            b0dVar2.H = true;
            b0dVar2.N = new e29(this, aqbVar, new Runnable[]{hobVar}, (byte) 0);
            xxc xxcVar = this.n;
            if (xxcVar != null) {
                xxcVar.clearAnimation();
                xxc xxcVar2 = this.n;
                gn4 gn4Var = xxcVar2.b;
                if (gn4Var != null) {
                    gn4Var.postRunnable(new en4(gn4Var, (byte) 0));
                }
                xxcVar2.a = null;
                removeView(this.n);
                this.n = null;
            }
            this.n = new xxc(this.e, getContext());
            this.K.e();
            xxc xxcVar3 = this.n;
            if (aqbVar.u) {
                tn0Var = null;
            } else {
                tn0Var = this.K;
            }
            xxcVar3.s = tn0Var;
            gn4 gn4Var2 = xxcVar3.b;
            if (gn4Var2 != null && (yn0Var = gn4Var2.M) != null) {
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
            f20 f20Var = this.L;
            if (f20Var != null && f20Var.g) {
                f20Var.a(this.n);
            } else {
                xxc xxcVar4 = this.n;
                if (hobVar != null) {
                    f = 1.0f;
                }
                xxcVar4.setAlpha(f);
                addView(this.n, zdf.e(-2, -2, 51));
            }
            hi7 hi7Var = new hi7(this, (byte) 18);
            zpb zpbVar = aqbVar.d1;
            if (zpbVar != null) {
                hi7Var.a(zpbVar);
            } else if (aqbVar.K && Build.VERSION.SDK_INT >= 24) {
                Utilities.e.b(new wpb(aqbVar, hi7Var, (byte) 1));
            } else {
                ?? obj = new Object();
                aqbVar.d1 = obj;
                hi7Var.a(obj);
            }
            File file = aqbVar.Z0;
            if (file == null) {
                file = aqbVar.L;
            }
            this.e.i0(Uri.fromFile(file), "other");
            this.e.t0(this.D0.isEmpty());
            this.e.r0(true);
            if (aqbVar.h) {
                j2 = (aqbVar.Z * ((float) aqbVar.h0)) + ((float) j);
            } else {
                j2 = j;
            }
            int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i > 0) {
                this.e.p0(j2, false);
            }
            b();
            w(true);
            if (aqbVar.u && (arrayList = aqbVar.v) != null && arrayList.size() == 1 && ((ug7) aqbVar.v.get(0)).D == 5) {
                z = true;
            } else {
                z = false;
            }
            fbc fbcVar = this.J;
            File file2 = aqbVar.Z0;
            if (file2 == null) {
                file2 = aqbVar.L;
            }
            fbcVar.o(z, file2.getAbsolutePath(), getDuration(), aqbVar.P);
            this.J.setVideoLeft(aqbVar.Z);
            this.J.setVideoRight(aqbVar.a0);
            fbc fbcVar2 = this.J;
            if (fbcVar2 != null && i > 0) {
                fbcVar2.setProgress(j2);
                return;
            }
            return;
        }
        b0d b0dVar3 = this.e;
        if (b0dVar3 != null) {
            b0dVar3.f0();
            this.e.l0();
            this.e = null;
        }
        f20 f20Var2 = this.L;
        if (f20Var2 != null && f20Var2.g) {
            f20Var2.a(null);
        } else {
            xxc xxcVar5 = this.n;
            if (xxcVar5 != null) {
                xxcVar5.clearAnimation();
                this.n.animate().alpha(0.0f).withEndAction(new d29(this, (byte) 5)).start();
            }
        }
        fbc fbcVar3 = this.J;
        if (fbcVar3 != null) {
            fbcVar3.o(false, null, 1L, 0.0f);
        }
        cm.r(this.O);
        if (hobVar != null) {
            cm.f3(hobVar);
        }
    }

    public final void u(aqb aqbVar) {
        Drawable drawable = this.W;
        this.V = drawable;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        if (aqbVar == null) {
            this.W = null;
            return;
        }
        long j = aqbVar.z0;
        if (j != Long.MIN_VALUE) {
            Drawable d = d(this.W, aqbVar.a, j, aqbVar.y0);
            aqbVar.x0 = d;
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
        aqb aqbVar;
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
                f = cff.a(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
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
                float width = aqbVar.i0 / getWidth();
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
                                cm.Z3(this);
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
                                cm.Z3(this);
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
                        qtb qtbVar = ((gtb) this).G0;
                        qtbVar.s1.a(true, false, qtbVar.m0);
                        qtbVar.s1.b(qtbVar.g1.getText());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f29.w(boolean):void");
    }

    public final void x(int i, boolean z) {
        HashSet hashSet = this.D0;
        if (z) {
            hashSet.add(Integer.valueOf(i));
        } else {
            hashSet.remove(Integer.valueOf(i));
        }
        b0d b0dVar = this.e;
        if (b0dVar != null) {
            b0dVar.t0(hashSet.isEmpty());
        }
        zo2 zo2Var = this.I;
        if (zo2Var != null) {
            zo2Var.setPlaying(hashSet.isEmpty());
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
                d6a d6aVar = this.x;
                if (d6aVar != null && !d6aVar.G0) {
                    d6aVar.G0 = true;
                    d6aVar.H0.f(true, true);
                    d6aVar.invalidate();
                }
                long S2 = this.y.S();
                if (z && this.y.U() != -9223372036854775807L) {
                    float U = ((float) S2) / ((float) this.y.U());
                    aqb aqbVar = this.d;
                    if ((U < aqbVar.s0 || U > aqbVar.t0) && System.currentTimeMillis() - this.N > 500) {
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
            aqb aqbVar2 = this.d;
            float f2 = aqbVar2.t0;
            float f3 = aqbVar2.s0;
            long j = (f2 - f3) * ((float) aqbVar2.q0);
            long j2 = aqbVar2.r0;
            if (S >= j2 && S <= j + j2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!c0 || !z2) {
                z3 = false;
            }
            long j3 = (S - j2) + (f3 * f);
            d6a d6aVar2 = this.x;
            if (d6aVar2 != null && d6aVar2.G0 != z2) {
                d6aVar2.G0 = z2;
                d6aVar2.invalidate();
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
