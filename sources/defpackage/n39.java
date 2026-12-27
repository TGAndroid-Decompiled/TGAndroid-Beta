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
public abstract class n39 extends FrameLayout {
    public static final int F0 = 0;
    public boolean A0;
    public long B0;
    public Runnable C0;
    public final HashSet D0;
    public e83 E0;
    public rle H;
    public tp2 I;
    public owd J;
    public final po0 K;
    public final e30 L;
    public long M;
    public long N;
    public final m39 O;
    public final m39 P;
    public final m39 Q;
    public utb R;
    public boolean S;
    public final go T;
    public final Paint U;
    public Drawable V;
    public Drawable W;
    public Bitmap a;
    public final Paint a0;
    public final Rect b;
    public int b0;
    public final Rect c;
    public int c0;
    public urb d;
    public final Matrix d0;
    public rle e;
    public final float[] e0;
    public int f;
    public float f0;
    public float g0;
    public int h;
    public float h0;
    public boolean i0;
    public final go j0;
    public boolean k0;
    public final Matrix l0;
    public final Matrix m0;
    public oje n;
    public final Matrix n0;
    public boolean o0;
    public final PointF p0;
    public final PointF q0;
    public TextureView r;
    public float r0;
    public sp8 s;
    public double s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;
    public utb w;
    public final Matrix w0;
    public k7a x;
    public final Matrix x0;
    public rle y;
    public float y0;
    public boolean z0;

    public n39(Activity activity, po0 po0Var, e30 e30Var) {
        super(activity);
        this.b = new Rect();
        this.c = new Rect();
        Paint paint = new Paint(1);
        new m39(this, (byte) 1);
        this.O = new m39(this, (byte) 2);
        this.P = new m39(this, (byte) 3);
        this.Q = new m39(this, (byte) 4);
        this.T = new go(this, 0L, 350L, d93.h);
        this.U = new Paint(7);
        this.a0 = new Paint(1);
        this.d0 = new Matrix();
        this.e0 = new float[2];
        this.i0 = true;
        this.j0 = new go(this, 0L, 320L, d93.g);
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
        this.K = po0Var;
        this.L = e30Var;
        paint.setStrokeWidth(an.M(1.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setShadowLayer(an.M(3.0f), 0.0f, an.M(1.0f), 1073741824);
    }

    public static Drawable d(Drawable drawable, int i, long j, boolean z) {
        TLRPC.WallPaper wallPaper = null;
        if (j == Long.MIN_VALUE) {
            return null;
        }
        if (j >= 0) {
            TLRPC.UserFull c2 = kq7.w1(i).c2(j);
            if (c2 != null) {
                wallPaper = c2.wallpaper;
            }
        } else {
            TLRPC.ChatFull P0 = kq7.w1(i).P0(-j);
            if (P0 != null) {
                wallPaper = P0.wallpaper;
            }
        }
        return e(drawable, i, wallPaper, z);
    }

    public static android.graphics.drawable.Drawable e(android.graphics.drawable.Drawable r5, int r6, org.telegram.tgnet.TLRPC.WallPaper r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n39.e(android.graphics.drawable.Drawable, int, org.telegram.tgnet.TLRPC$WallPaper, boolean):android.graphics.drawable.Drawable");
    }

    public static Drawable f(int i, final b64 b64Var, final boolean z) {
        if (b64Var.m()) {
            ord.G(b64.d(z), b64Var.g(i, z ? 1 : 0), ((a64) b64Var.f.get(z ? 1 : 0)).g, 0, false);
            return new ColorDrawable(-16777216);
        }
        SparseIntArray g = b64Var.g(i, z ? 1 : 0);
        int i2 = ord.ye;
        int i3 = g.get(i2, ord.v0(null, i2, false));
        int i4 = ord.ze;
        int i5 = g.get(i4, ord.v0(null, i4, false));
        int i6 = ord.Ae;
        int i7 = g.get(i6, ord.v0(null, i6, false));
        int i8 = ord.Be;
        int i9 = g.get(i8, ord.v0(null, i8, false));
        final zu7 zu7Var = new zu7();
        zu7Var.v(b64Var.k(z ? 1 : 0).settings.intensity, zu7Var.t);
        zu7Var.q(true, i3, i5, i7, i9);
        zu7Var.x(0);
        final int f = zu7Var.f();
        b64Var.o(z ? 1 : 0, new ResultCallback() {
            @Override
            public final void onComplete(Object obj) {
                Pair pair = (Pair) obj;
                if (pair != null) {
                    long longValue = ((Long) pair.first).longValue();
                    Bitmap bitmap = ((f2f) pair.second).a;
                    b64 b64Var2 = b64.this;
                    if (longValue == b64Var2.i(z ? 1 : 0) && bitmap != null) {
                        int i10 = b64Var2.k(z ? 1 : 0).settings.intensity;
                        zu7 zu7Var2 = zu7Var;
                        zu7Var2.v(i10, bitmap);
                        zu7Var2.w(f);
                        zu7Var2.u(1.0f);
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
        return zu7Var;
    }

    private void setupCollage(urb urbVar) {
        ArrayList<urb> arrayList;
        owd owdVar = this.J;
        if (owdVar != null) {
            if (urbVar != null) {
                arrayList = urbVar.T;
            } else {
                arrayList = null;
            }
            owdVar.setCollage(arrayList);
        }
    }

    private void setupImage(urb urbVar) {
        Utilities.g.b(new wi8(this, urbVar, (byte) 26));
    }

    public abstract void a();

    public final void b() {
        float f;
        float f2;
        rle rleVar = this.e;
        float f3 = 0.0f;
        if (rleVar != null) {
            if (!this.S) {
                urb urbVar = this.d;
                if (urbVar != null) {
                    if (!urbVar.Y) {
                        f2 = urbVar.P;
                    }
                } else {
                    f2 = 1.0f;
                }
                rleVar.B0(f2);
            }
            f2 = 0.0f;
            rleVar.B0(f2);
        }
        rle rleVar2 = this.y;
        if (rleVar2 != null) {
            if (this.S) {
                f = 0.0f;
            } else {
                urb urbVar2 = this.d;
                if (urbVar2 != null) {
                    f = urbVar2.u0;
                } else {
                    f = 1.0f;
                }
            }
            rleVar2.B0(f);
        }
        rle rleVar3 = this.H;
        if (rleVar3 != null) {
            if (!this.S) {
                urb urbVar3 = this.d;
                if (urbVar3 != null) {
                    f3 = urbVar3.G;
                } else {
                    f3 = 1.0f;
                }
            }
            rleVar3.B0(f3);
        }
        tp2 tp2Var = this.I;
        if (tp2Var != null) {
            tp2Var.setMuted(this.S);
        }
    }

    public final void c(Matrix matrix) {
        urb urbVar = this.d;
        if (urbVar == null) {
            return;
        }
        float[] fArr = this.e0;
        fArr[0] = urbVar.k0 / 2.0f;
        fArr[1] = urbVar.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.f0 = fArr[0];
        this.g0 = fArr[1];
        urb urbVar2 = this.d;
        fArr[0] = urbVar2.k0;
        fArr[1] = urbVar2.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.h0 = (float) Math.toDegrees(Math.atan2(fArr[1] - this.g0, fArr[0] - this.f0));
        float f = fArr[0];
        float f2 = fArr[1];
        urb urbVar3 = this.d;
        fArr[0] = urbVar3.k0 / 2.0f;
        fArr[1] = urbVar3.l0;
        matrix.mapPoints(fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        boolean z;
        urb urbVar;
        l17 l17Var;
        if (this.W != null) {
            float f = 0.0f;
            if (this.k0) {
                Path path = new Path();
                RectF rectF = an.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                path.addRoundRect(rectF, an.M(12.0f), an.M(12.0f), Path.Direction.CW);
                canvas.save();
                canvas.clipPath(path);
            }
            Drawable drawable = this.W;
            if (!(drawable instanceof zu7) || ((zu7) drawable).t != null) {
                f = this.T.f(false, 1.0f);
            }
            Drawable drawable2 = this.V;
            if (drawable2 != null && f < 1.0f) {
                drawable2.setAlpha((int) ((1.0f - f) * 255.0f));
                urb.j(canvas, this.V, getWidth(), getHeight());
            }
            this.W.setAlpha((int) (f * 255.0f));
            urb.j(canvas, this.W, getWidth(), getHeight());
            if (this.k0) {
                canvas.restore();
            }
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a0);
        }
        e83 e83Var = this.E0;
        if (e83Var != null) {
            e83Var.d.b(canvas2, true);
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
                    canvas2.translate(urbVar.k0 / 2.0f, urbVar.l0 / 2.0f);
                    canvas2.rotate(-this.d.Q);
                    urb urbVar2 = this.d;
                    int i = urbVar2.k0;
                    int i2 = urbVar2.l0;
                    int i3 = urbVar2.Q;
                    l17 l17Var2 = urbVar2.m0;
                    if (((i3 + l17Var2.k) / 90) % 2 == 1) {
                        i2 = i;
                        i = i2;
                    }
                    float f2 = l17Var2.e;
                    float f3 = l17Var2.f;
                    float f4 = i;
                    float f5 = i2;
                    canvas2.clipRect(((-i) * f2) / 2.0f, ((-i2) * f3) / 2.0f, (f2 * f4) / 2.0f, (f3 * f5) / 2.0f);
                    float f6 = this.d.m0.c;
                    canvas2.scale(f6, f6);
                    l17 l17Var3 = this.d.m0;
                    canvas2.translate(l17Var3.a * f4, l17Var3.b * f5);
                    canvas2.rotate(this.d.m0.d + l17Var.k);
                    if (this.d.m0.l) {
                        canvas2.scale(-1.0f, 1.0f);
                    }
                    canvas2.rotate(this.d.Q);
                    urb urbVar3 = this.d;
                    canvas2.translate((-urbVar3.k0) / 2.0f, (-urbVar3.l0) / 2.0f);
                }
                Paint paint = this.U;
                paint.setAlpha((int) ((1.0f - e) * 255.0f));
                int width = this.a.getWidth();
                int height = this.a.getHeight();
                Rect rect = this.b;
                rect.set(0, 0, width, height);
                urb urbVar4 = this.d;
                int i4 = urbVar4.k0;
                int i5 = urbVar4.l0;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n39.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        urb urbVar;
        urb urbVar2;
        oje ojeVar = this.n;
        if (view == ojeVar && (urbVar2 = this.d) != null && urbVar2.u) {
            return false;
        }
        if ((view == ojeVar || view == this.r) && (urbVar = this.d) != null && urbVar.m0 != null) {
            canvas.save();
            canvas.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
            canvas.concat(this.d.n0);
            urb urbVar3 = this.d;
            if (urbVar3.m0 != null) {
                canvas.translate(urbVar3.k0 / 2.0f, urbVar3.l0 / 2.0f);
                canvas.rotate(-this.d.Q);
                urb urbVar4 = this.d;
                int i = urbVar4.k0;
                int i2 = urbVar4.l0;
                int i3 = urbVar4.Q;
                l17 l17Var = urbVar4.m0;
                if (((i3 + l17Var.k) / 90) % 2 == 1) {
                    i2 = i;
                    i = i2;
                }
                float f = l17Var.e;
                float f2 = l17Var.f;
                canvas.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (i * f) / 2.0f, (i2 * f2) / 2.0f);
                canvas.rotate(this.d.Q);
                urb urbVar5 = this.d;
                canvas.translate((-urbVar5.k0) / 2.0f, (-urbVar5.l0) / 2.0f);
            }
            canvas.concat(this.l0);
            canvas.scale(1.0f / (getWidth() / this.d.i0), 1.0f / (getHeight() / this.d.j0));
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void g(qhe qheVar, View... viewArr) {
        oje ojeVar;
        int M = (int) (an.M(26.0f) * an.p);
        int M2 = (int) (an.M(30.33f) * an.p);
        int M3 = (int) (an.M(4.0f) * an.p);
        ?? r5 = new Bitmap[viewArr.length];
        for (int i = 0; i < viewArr.length; i++) {
            View view = viewArr[i];
            if (view != null && view.getWidth() >= 0 && viewArr[i].getHeight() > 0) {
                View view2 = viewArr[i];
                if (view2 == this && (ojeVar = this.n) != null) {
                    r5[i] = ojeVar.getBitmap();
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
        Utilities.e.b(new yx2(M, M2, M3, r5, qheVar, (byte) 1));
    }

    public int getContentHeight() {
        urb urbVar = this.d;
        if (urbVar == null) {
            return 1;
        }
        return urbVar.l0;
    }

    public int getContentWidth() {
        urb urbVar = this.d;
        if (urbVar == null) {
            return 1;
        }
        return urbVar.k0;
    }

    public long getCurrentPosition() {
        rle rleVar = this.e;
        if (rleVar != null) {
            return rleVar.S();
        }
        rle rleVar2 = this.y;
        if (rleVar2 != null) {
            return rleVar2.S();
        }
        rle rleVar3 = this.H;
        if (rleVar3 != null) {
            return rleVar3.S();
        }
        return 0L;
    }

    public long getDuration() {
        urb urbVar = this.d;
        if (urbVar != null) {
            double d = urbVar.i;
            if (d >= 0.0d) {
                return (long) (d * 1000.0d);
            }
        }
        rle rleVar = this.e;
        if (rleVar != null && rleVar.U() != -9223372036854775807L) {
            return this.e.U();
        }
        return 1L;
    }

    public int getOrientation() {
        urb urbVar = this.d;
        if (urbVar == null) {
            return 0;
        }
        return urbVar.Q;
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

    public oje getTextureView() {
        return this.n;
    }

    public abstract void h();

    public final boolean i() {
        urb urbVar;
        if (this.I != null && (urbVar = this.d) != null && urbVar.v()) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        return !this.D0.contains(-9982);
    }

    public final void k(defpackage.urb r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n39.k(urb):void");
    }

    public final void l(urb urbVar) {
        this.d = urbVar;
        if (urbVar == null) {
            setupImage(null);
            u(null);
            this.a0.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (urbVar.K) {
            setupImage(urbVar);
            if (urbVar.A0 == 0 && urbVar.B0 == 0) {
                urbVar.y(new m39(this, (byte) 5));
            } else {
                r();
            }
        } else {
            setupImage(urbVar);
            r();
        }
        a();
        u(urbVar);
        q(urbVar, false);
        s(urbVar, null, false);
    }

    public final void m(long j) {
        rle rleVar = this.e;
        if (rleVar != null) {
            rleVar.p0(j, false);
        } else if (i()) {
            this.I.m(j, false);
        } else {
            rle rleVar2 = this.y;
            if (rleVar2 != null) {
                rleVar2.p0(j, false);
            } else {
                rle rleVar3 = this.H;
                if (rleVar3 != null) {
                    rleVar3.p0(j, false);
                }
            }
        }
        w(true);
        y(true);
    }

    public final void n(urb urbVar, lpb lpbVar, long j) {
        this.d = urbVar;
        if (urbVar == null) {
            t(null, lpbVar, j);
            setupImage(null);
            setupCollage(null);
            u(null);
            this.a0.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (urbVar.v()) {
            setupImage(null);
            t(null, lpbVar, j);
            setupCollage(urbVar);
        } else if (urbVar.K) {
            setupImage(urbVar);
            setupCollage(null);
            t(urbVar, lpbVar, j);
            if (urbVar.A0 == 0 && urbVar.B0 == 0) {
                urbVar.y(new m39(this, (byte) 0));
            } else {
                r();
            }
        } else {
            setupCollage(null);
            t(null, lpbVar, 0L);
            setupImage(urbVar);
            r();
        }
        a();
        u(urbVar);
        q(urbVar, false);
        s(urbVar, null, false);
    }

    public final void o(TextureView textureView, sp8 sp8Var) {
        TextureView textureView2 = this.r;
        if (textureView2 != null) {
            removeView(textureView2);
            this.r = null;
        }
        this.s = sp8Var;
        this.r = textureView;
        if (sp8Var != null) {
            int i = this.b0;
            int i2 = this.c0;
            do4 do4Var = sp8Var.p0;
            if (do4Var != null) {
                do4Var.f(i, i2);
            } else {
                sp8Var.N0 = i;
                sp8Var.O0 = i2;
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

    public final void p(vh7 vh7Var) {
        long j;
        int maxCount;
        urb urbVar = this.d;
        if (urbVar != null) {
            urbVar.j = true;
            float f = 1.0f;
            if (vh7Var != null) {
                int i = vh7Var.K1;
                if (vh7Var.k != null) {
                    TLRPC.Document I0 = vh7Var.I0();
                    if (I0 != null && I0.id != 0) {
                        this.d.z = new TLRPC.TL_inputDocument();
                        TLRPC.InputDocument inputDocument = this.d.z;
                        inputDocument.id = I0.id;
                        inputDocument.file_reference = I0.file_reference;
                        inputDocument.access_hash = I0.access_hash;
                    }
                    int i2 = 0;
                    if (!TextUtils.isEmpty(vh7Var.k.attachPath)) {
                        this.d.y = vh7Var.k.attachPath;
                    } else {
                        hk4.I(i);
                        File M = hk4.M(I0, null, false, true);
                        if (M == null || !M.exists()) {
                            hk4.I(i);
                            M = hk4.M(I0, null, true, true);
                            if (M != null && M.exists()) {
                                this.d.y = M.getAbsolutePath();
                            } else {
                                urb urbVar2 = this.d;
                                urbVar2.y = null;
                                urbVar2.z = null;
                                urbVar2.A = null;
                                urbVar2.B = null;
                                urbVar2.D = 0L;
                                urbVar2.C = 0L;
                                urbVar2.E = 0.0f;
                                urbVar2.F = 1.0f;
                                return;
                            }
                        }
                        this.d.y = M.getAbsolutePath();
                    }
                    urb urbVar3 = this.d;
                    urbVar3.A = null;
                    urbVar3.B = null;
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
                    urb urbVar4 = this.d;
                    urbVar4.D = 0L;
                    if (urbVar4.K) {
                        urbVar4.D = urbVar4.Z * ((float) getDuration());
                    }
                    this.d.E = 0.0f;
                    if (i()) {
                        ArrayList arrayList2 = this.I.h;
                        int size2 = arrayList2.size();
                        while (i2 < size2) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            urb urbVar5 = ((sp2) obj).n;
                            if (urbVar5 != null && urbVar5.K) {
                                j = this.I.getDuration();
                                break;
                            }
                        }
                    }
                    urb urbVar6 = this.d;
                    if (urbVar6.K) {
                        j = getDuration();
                    } else {
                        j = urbVar6.C;
                    }
                    owd owdVar = this.J;
                    if (owdVar == null) {
                        maxCount = 1;
                    } else {
                        maxCount = owdVar.getMaxCount();
                    }
                    urb urbVar7 = this.d;
                    if (urbVar7.C != 0) {
                        f = Math.min(1.0f, ((float) Math.min(j, maxCount * 59000)) / ((float) this.d.C));
                    }
                    urbVar7.F = f;
                }
            }
            urbVar.y = null;
            urbVar.z = null;
            urbVar.A = null;
            urbVar.B = null;
            urbVar.D = 0L;
            urbVar.C = 0L;
            urbVar.E = 0.0f;
            urbVar.F = 1.0f;
        }
        q(this.d, true);
    }

    public final void q(urb urbVar, boolean z) {
        boolean z2;
        String str;
        float f;
        float f2;
        float f3;
        rle rleVar = this.H;
        if (rleVar != null) {
            rleVar.f0();
            this.H.l0();
            this.H = null;
        }
        if (urbVar != null) {
            owd owdVar = this.J;
            boolean z3 = false;
            if (owdVar != null) {
                String str2 = urbVar.y;
                String str3 = urbVar.A;
                String str4 = urbVar.B;
                long j = urbVar.C;
                long j2 = urbVar.D;
                float f4 = urbVar.E;
                float f5 = urbVar.F;
                float f6 = urbVar.G;
                if (!TextUtils.equals(owdVar.S, str2)) {
                    gwd gwdVar = owdVar.e0;
                    if (gwdVar != null) {
                        gwdVar.a();
                        owdVar.e0 = null;
                        owdVar.b0 = false;
                    }
                    owdVar.S = str2;
                    owdVar.v();
                }
                owdVar.S = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                owdVar.R = !isEmpty;
                if (isEmpty) {
                    owdVar.T = false;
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
                if (owdVar.R) {
                    owdVar.V = j;
                    owdVar.U = j2 - (((float) j) * f4);
                    owdVar.W = f4;
                    owdVar.a0 = f5;
                    owdVar.c0 = f6;
                    float f7 = 0.0f;
                    if (str != null) {
                        StaticLayout staticLayout = new StaticLayout(str, owdVar.P0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        owdVar.Q0 = staticLayout;
                        if (staticLayout.getLineCount() > 0) {
                            f2 = owdVar.Q0.getLineWidth(0);
                        } else {
                            f2 = 0.0f;
                        }
                        owdVar.R0 = f2;
                        if (owdVar.Q0.getLineCount() > 0) {
                            f3 = owdVar.Q0.getLineLeft(0);
                        } else {
                            f3 = 0.0f;
                        }
                        owdVar.S0 = f3;
                    } else {
                        owdVar.R0 = 0.0f;
                        owdVar.Q0 = null;
                    }
                    if (str4 != null) {
                        StaticLayout staticLayout2 = new StaticLayout(str4, owdVar.T0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        owdVar.U0 = staticLayout2;
                        if (staticLayout2.getLineCount() > 0) {
                            f = owdVar.U0.getLineWidth(0);
                        } else {
                            f = 0.0f;
                        }
                        owdVar.V0 = f;
                        if (owdVar.U0.getLineCount() > 0) {
                            f7 = owdVar.U0.getLineLeft(0);
                        }
                        owdVar.W0 = f7;
                    } else {
                        owdVar.V0 = 0.0f;
                        owdVar.U0 = null;
                    }
                }
                if (!z) {
                    z2 = true;
                    owdVar.i0.g(owdVar.R, true);
                } else {
                    z2 = true;
                }
                owdVar.invalidate();
            } else {
                z2 = true;
            }
            if (urbVar.y != null) {
                rle rleVar2 = new rle();
                this.H = rleVar2;
                rleVar2.H = z2;
                rleVar2.N = new zo4(this, (byte) 29);
                rleVar2.i0(Uri.fromFile(new File(urbVar.y)), "other");
                b();
                if (this.e != null && getDuration() > 0) {
                    long duration = urbVar.Z * ((float) getDuration());
                    this.e.p0(duration, false);
                    this.J.setProgress(duration);
                }
                z2 = true;
                w(true);
            }
            lvb lvbVar = ((bvb) this).G0;
            qub qubVar = lvbVar.z1;
            if (qubVar != null) {
                urb urbVar2 = lvbVar.O1;
                if (urbVar2 != null && urbVar2.y != null) {
                    z3 = z2;
                }
                qubVar.setHasAudio(z3);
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
            i = an.q.y;
        }
        urb urbVar = this.d;
        int i2 = urbVar.A0;
        Paint paint = this.a0;
        if (i2 != 0 && urbVar.B0 != 0) {
            float f = i;
            urb urbVar2 = this.d;
            int i3 = urbVar2.A0;
            this.b0 = i3;
            int i4 = urbVar2.B0;
            this.c0 = i4;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{i3, i4}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            oje ojeVar = this.n;
            if (ojeVar != null) {
                int i5 = this.b0;
                int i6 = this.c0;
                do4 do4Var = ojeVar.b;
                if (do4Var == null) {
                    ojeVar.n = i5;
                    ojeVar.r = i6;
                } else {
                    do4Var.f(i5, i6);
                }
            }
            sp8 sp8Var = this.s;
            if (sp8Var != null) {
                int i7 = this.b0;
                int i8 = this.c0;
                do4 do4Var2 = sp8Var.p0;
                if (do4Var2 != null) {
                    do4Var2.f(i7, i8);
                } else {
                    sp8Var.N0 = i7;
                    sp8Var.O0 = i8;
                }
            }
        } else {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                new dt0(this, i, (byte) 3).a(irg.b(bitmap, true));
            } else {
                paint.setShader(null);
            }
        }
        invalidate();
    }

    public final void s(urb urbVar, k7a k7aVar, boolean z) {
        rle rleVar;
        if (urbVar != null && urbVar.o0 != null) {
            rle rleVar2 = this.y;
            if (rleVar2 != null) {
                rleVar2.l0();
                this.y = null;
            }
            rle rleVar3 = new rle();
            this.y = rleVar3;
            rleVar3.H = true;
            rleVar3.N = new zl8(this, (byte) 6);
            this.y.i0(Uri.fromFile(urbVar.o0), "other");
            b();
            this.x = k7aVar;
            if (k7aVar != null && (rleVar = this.y) != null) {
                rleVar.z0(k7aVar.z0);
            }
            this.J.t(urbVar.o0.getAbsolutePath(), urbVar.q0, urbVar.r0, urbVar.s0, urbVar.t0, urbVar.u0, z);
            y(true);
            return;
        }
        rle rleVar4 = this.y;
        if (rleVar4 != null) {
            rleVar4.f0();
            this.y.l0();
            this.y = null;
        }
        owd owdVar = this.J;
        if (owdVar != null) {
            owdVar.setRoundNull(z);
        }
        this.x = null;
        an.r(this.O);
    }

    public void set(urb urbVar) {
        n(urbVar, null, 0L);
    }

    public void setAllowCropping(boolean z) {
        this.o0 = z;
    }

    public void setCollageView(tp2 tp2Var) {
        this.I = tp2Var;
    }

    public void setCropEditorDrawing(e83 e83Var) {
        if (this.E0 != e83Var) {
            this.E0 = e83Var;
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

    public void setVideoTimelineView(owd owdVar) {
        this.J = owdVar;
        if (owdVar != null) {
            owdVar.setDelegate(new kc5(this, (byte) 20));
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            set(null);
        }
    }

    public final void t(urb urbVar, lpb lpbVar, long j) {
        po0 po0Var;
        boolean z;
        ArrayList arrayList;
        uo0 uo0Var;
        float f = 0.0f;
        if (urbVar != null && !urbVar.v()) {
            rle rleVar = this.e;
            if (rleVar != null) {
                rleVar.l0();
                this.e = null;
            }
            rle rleVar2 = new rle();
            this.e = rleVar2;
            rleVar2.H = true;
            rleVar2.N = new sh8(this, urbVar, new Runnable[]{lpbVar}, (byte) 1);
            oje ojeVar = this.n;
            if (ojeVar != null) {
                ojeVar.clearAnimation();
                oje ojeVar2 = this.n;
                do4 do4Var = ojeVar2.b;
                if (do4Var != null) {
                    do4Var.postRunnable(new bo4(do4Var, (byte) 0));
                }
                ojeVar2.a = null;
                removeView(this.n);
                this.n = null;
            }
            this.n = new oje(this.e, getContext());
            this.K.e();
            oje ojeVar3 = this.n;
            if (urbVar.u) {
                po0Var = null;
            } else {
                po0Var = this.K;
            }
            ojeVar3.s = po0Var;
            do4 do4Var2 = ojeVar3.b;
            if (do4Var2 != null && (uo0Var = do4Var2.M) != null) {
                po0 po0Var2 = uo0Var.t;
                if (po0Var2 != null && po0Var2.m != null) {
                    po0Var2.m = null;
                }
                uo0Var.t = po0Var;
                if (po0Var != null && po0Var.m != uo0Var) {
                    po0Var.m = uo0Var;
                    po0Var.d();
                }
            }
            this.n.setOpaque(false);
            a();
            e30 e30Var = this.L;
            if (e30Var != null && e30Var.g) {
                e30Var.a(this.n);
            } else {
                oje ojeVar4 = this.n;
                if (lpbVar != null) {
                    f = 1.0f;
                }
                ojeVar4.setAlpha(f);
                addView(this.n, tzg.e(-2, -2, 51));
            }
            gi7 gi7Var = new gi7(this, (byte) 19);
            trb trbVar = urbVar.d1;
            if (trbVar != null) {
                gi7Var.a(trbVar);
            } else if (urbVar.K && Build.VERSION.SDK_INT >= 24) {
                Utilities.e.b(new qrb(urbVar, gi7Var, (byte) 1));
            } else {
                ?? obj = new Object();
                urbVar.d1 = obj;
                gi7Var.a(obj);
            }
            File file = urbVar.Z0;
            if (file == null) {
                file = urbVar.L;
            }
            this.e.i0(Uri.fromFile(file), "other");
            this.e.t0(this.D0.isEmpty());
            this.e.r0(true);
            if (urbVar.h) {
                j = (urbVar.Z * ((float) urbVar.h0)) + ((float) j);
            }
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i > 0) {
                this.e.p0(j, false);
            }
            b();
            w(true);
            if (urbVar.u && (arrayList = urbVar.v) != null && arrayList.size() == 1 && ((vh7) urbVar.v.get(0)).D == 5) {
                z = true;
            } else {
                z = false;
            }
            owd owdVar = this.J;
            File file2 = urbVar.Z0;
            if (file2 == null) {
                file2 = urbVar.L;
            }
            owdVar.u(z, file2.getAbsolutePath(), getDuration(), urbVar.P);
            this.J.setVideoLeft(urbVar.Z);
            this.J.setVideoRight(urbVar.a0);
            owd owdVar2 = this.J;
            if (owdVar2 != null && i > 0) {
                owdVar2.setProgress(j);
                return;
            }
            return;
        }
        rle rleVar3 = this.e;
        if (rleVar3 != null) {
            rleVar3.f0();
            this.e.l0();
            this.e = null;
        }
        e30 e30Var2 = this.L;
        if (e30Var2 != null && e30Var2.g) {
            e30Var2.a(null);
        } else {
            oje ojeVar5 = this.n;
            if (ojeVar5 != null) {
                ojeVar5.clearAnimation();
                this.n.animate().alpha(0.0f).withEndAction(new m39(this, (byte) 6)).start();
            }
        }
        owd owdVar3 = this.J;
        if (owdVar3 != null) {
            owdVar3.u(false, null, 1L, 0.0f);
        }
        an.r(this.O);
        if (lpbVar != null) {
            an.h3(lpbVar);
        }
    }

    public final void u(urb urbVar) {
        Drawable drawable = this.W;
        this.V = drawable;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        if (urbVar == null) {
            this.W = null;
            return;
        }
        long j = urbVar.z0;
        if (j != Long.MIN_VALUE) {
            Drawable d = d(this.W, urbVar.a, j, urbVar.y0);
            urbVar.x0 = d;
            this.W = d;
            if (this.V != d) {
                this.V = null;
            }
            if (d != null) {
                d.setCallback(this);
            }
            po0 po0Var = this.K;
            if (po0Var != null) {
                Drawable drawable2 = this.W;
                if (drawable2 != null) {
                    if (drawable2 instanceof BitmapDrawable) {
                        po0Var.f(((BitmapDrawable) drawable2).getBitmap(), false);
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
                        po0Var.f(createBitmap, true);
                    }
                } else {
                    po0Var.f(null, false);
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
        urb urbVar;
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
                f = w0h.a(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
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
                float width = urbVar.i0 / getWidth();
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
                                an.c4(this);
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
                                an.c4(this);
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
                        lvb lvbVar = ((bvb) this).G0;
                        lvbVar.s1.a(true, false, lvbVar.m0);
                        lvbVar.s1.b(lvbVar.g1.getText());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n39.w(boolean):void");
    }

    public final void x(int i, boolean z) {
        HashSet hashSet = this.D0;
        if (z) {
            hashSet.add(Integer.valueOf(i));
        } else {
            hashSet.remove(Integer.valueOf(i));
        }
        rle rleVar = this.e;
        if (rleVar != null) {
            rleVar.t0(hashSet.isEmpty());
        }
        tp2 tp2Var = this.I;
        if (tp2Var != null) {
            tp2Var.setPlaying(hashSet.isEmpty());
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
                k7a k7aVar = this.x;
                if (k7aVar != null && !k7aVar.G0) {
                    k7aVar.G0 = true;
                    k7aVar.H0.g(true, true);
                    k7aVar.invalidate();
                }
                long S2 = this.y.S();
                if (z && this.y.U() != -9223372036854775807L) {
                    float U = ((float) S2) / ((float) this.y.U());
                    urb urbVar = this.d;
                    if ((U < urbVar.s0 || U > urbVar.t0) && System.currentTimeMillis() - this.N > 500) {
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
            urb urbVar2 = this.d;
            float f2 = urbVar2.t0;
            float f3 = urbVar2.s0;
            long j = (f2 - f3) * ((float) urbVar2.q0);
            long j2 = urbVar2.r0;
            if (S >= j2 && S <= j + j2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!c0 || !z2) {
                z3 = false;
            }
            long j3 = (S - j2) + (f3 * f);
            k7a k7aVar2 = this.x;
            if (k7aVar2 != null && k7aVar2.G0 != z2) {
                k7aVar2.G0 = z2;
                k7aVar2.invalidate();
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
