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
public abstract class ap8 extends FrameLayout {
    public static final int C0 = 0;
    public final HashSet A0;
    public s43 B0;
    public mic E;
    public rm2 F;
    public mvb G;
    public final tm0 H;
    public final n10 I;
    public long J;
    public long K;
    public final zo8 L;
    public final zo8 M;
    public final zo8 N;
    public bdb O;
    public boolean P;
    public final mn Q;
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
    public zab d;
    public float d0;
    public mic e;
    public float e0;
    public int f;
    public boolean f0;
    public final mn g0;
    public int h;
    public boolean h0;
    public final Matrix i0;
    public final Matrix j0;
    public final Matrix k0;
    public boolean l0;
    public final PointF m0;
    public mhc n;
    public final PointF n0;
    public float o0;
    public double p0;
    public boolean q0;
    public TextureView r;
    public boolean r0;
    public kb8 s;
    public boolean s0;
    public final Matrix t0;
    public final Matrix u0;
    public float v0;
    public bdb w;
    public boolean w0;
    public hs9 x;
    public boolean x0;
    public mic y;
    public long y0;
    public Runnable z0;

    public ap8(Activity activity, tm0 tm0Var, n10 n10Var) {
        super(activity);
        this.b = new Rect();
        this.c = new Rect();
        Paint paint = new Paint(1);
        new zo8(this, (byte) 1);
        this.L = new zo8(this, (byte) 2);
        this.M = new zo8(this, (byte) 3);
        this.N = new zo8(this, (byte) 4);
        this.Q = new mn(this, 0L, 350L, r53.h);
        this.R = new Paint(7);
        this.U = new Paint(1);
        this.a0 = new Matrix();
        this.b0 = new float[2];
        this.f0 = true;
        this.g0 = new mn(this, 0L, 320L, r53.g);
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
        this.H = tm0Var;
        this.I = n10Var;
        paint.setStrokeWidth(hm.L(1.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setShadowLayer(hm.L(3.0f), 0.0f, hm.L(1.0f), 1073741824);
    }

    public static Drawable d(Drawable drawable, int i, long j, boolean z) {
        TLRPC.WallPaper wallPaper = null;
        if (j == Long.MIN_VALUE) {
            return null;
        }
        if (j >= 0) {
            TLRPC.UserFull Z1 = ye7.t1(i).Z1(j);
            if (Z1 != null) {
                wallPaper = Z1.wallpaper;
            }
        } else {
            TLRPC.ChatFull O0 = ye7.t1(i).O0(-j);
            if (O0 != null) {
                wallPaper = O0.wallpaper;
            }
        }
        return e(drawable, i, wallPaper, z);
    }

    public static android.graphics.drawable.Drawable e(android.graphics.drawable.Drawable r5, int r6, org.telegram.tgnet.TLRPC.WallPaper r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap8.e(android.graphics.drawable.Drawable, int, org.telegram.tgnet.TLRPC$WallPaper, boolean):android.graphics.drawable.Drawable");
    }

    public static Drawable f(int i, final j04 j04Var, final boolean z) {
        if (j04Var.l()) {
            brb.I(j04.d(z), j04Var.g(i, z ? 1 : 0), ((i04) j04Var.f.get(z ? 1 : 0)).g, 0, false);
            return new ColorDrawable(-16777216);
        }
        SparseIntArray g = j04Var.g(i, z ? 1 : 0);
        int i2 = brb.Ee;
        int i3 = g.get(i2, brb.w0(null, i2, false));
        int i4 = brb.Fe;
        int i5 = g.get(i4, brb.w0(null, i4, false));
        int i6 = brb.Ge;
        int i7 = g.get(i6, brb.w0(null, i6, false));
        int i8 = brb.He;
        int i9 = g.get(i8, brb.w0(null, i8, false));
        final lj7 lj7Var = new lj7();
        lj7Var.g = false;
        lj7Var.r(j04Var.j(z ? 1 : 0).settings.intensity, lj7Var.u);
        lj7Var.n(true, i3, i5, i7, i9);
        lj7Var.t(0);
        final int f = lj7Var.f();
        j04Var.n(z ? 1 : 0, new ResultCallback() {
            @Override
            public final void onComplete(Object obj) {
                Pair pair = (Pair) obj;
                if (pair != null) {
                    long longValue = ((Long) pair.first).longValue();
                    Bitmap bitmap = ((fyc) pair.second).a;
                    j04 j04Var2 = j04.this;
                    if (longValue == j04Var2.h(z ? 1 : 0) && bitmap != null) {
                        int i10 = j04Var2.j(z ? 1 : 0).settings.intensity;
                        lj7 lj7Var2 = lj7Var;
                        lj7Var2.r(i10, bitmap);
                        lj7Var2.s(f);
                        lj7Var2.q(1.0f);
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
        return lj7Var;
    }

    private void setupCollage(zab zabVar) {
        ArrayList<zab> arrayList;
        mvb mvbVar = this.G;
        if (mvbVar != null) {
            if (zabVar != null) {
                arrayList = zabVar.T;
            } else {
                arrayList = null;
            }
            mvbVar.setCollage(arrayList);
        }
    }

    private void setupImage(zab zabVar) {
        Utilities.g.c(new h78(this, zabVar, (byte) 21));
    }

    public abstract void a();

    public final void b() {
        float f;
        float f2;
        mic micVar = this.e;
        float f3 = 0.0f;
        if (micVar != null) {
            if (!this.P) {
                zab zabVar = this.d;
                if (zabVar != null) {
                    if (!zabVar.Y) {
                        f2 = zabVar.P;
                    }
                } else {
                    f2 = 1.0f;
                }
                micVar.A0(f2);
            }
            f2 = 0.0f;
            micVar.A0(f2);
        }
        mic micVar2 = this.y;
        if (micVar2 != null) {
            if (this.P) {
                f = 0.0f;
            } else {
                zab zabVar2 = this.d;
                if (zabVar2 != null) {
                    f = zabVar2.u0;
                } else {
                    f = 1.0f;
                }
            }
            micVar2.A0(f);
        }
        mic micVar3 = this.E;
        if (micVar3 != null) {
            if (!this.P) {
                zab zabVar3 = this.d;
                if (zabVar3 != null) {
                    f3 = zabVar3.G;
                } else {
                    f3 = 1.0f;
                }
            }
            micVar3.A0(f3);
        }
        rm2 rm2Var = this.F;
        if (rm2Var != null) {
            rm2Var.setMuted(this.P);
        }
    }

    public final void c(Matrix matrix) {
        zab zabVar = this.d;
        if (zabVar == null) {
            return;
        }
        float[] fArr = this.b0;
        fArr[0] = zabVar.k0 / 2.0f;
        fArr[1] = zabVar.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.c0 = fArr[0];
        this.d0 = fArr[1];
        zab zabVar2 = this.d;
        fArr[0] = zabVar2.k0;
        fArr[1] = zabVar2.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.e0 = (float) Math.toDegrees(Math.atan2(fArr[1] - this.d0, fArr[0] - this.c0));
        float f = fArr[0];
        float f2 = fArr[1];
        zab zabVar3 = this.d;
        fArr[0] = zabVar3.k0 / 2.0f;
        fArr[1] = zabVar3.l0;
        matrix.mapPoints(fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        boolean z;
        zab zabVar;
        dq6 dq6Var;
        if (this.T != null) {
            float f = 0.0f;
            if (this.h0) {
                Path path = new Path();
                RectF rectF = hm.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                path.addRoundRect(rectF, hm.L(12.0f), hm.L(12.0f), Path.Direction.CW);
                canvas.save();
                canvas.clipPath(path);
            }
            Drawable drawable = this.T;
            if (!(drawable instanceof lj7) || ((lj7) drawable).u != null) {
                f = this.Q.e(false, 1.0f);
            }
            Drawable drawable2 = this.S;
            if (drawable2 != null && f < 1.0f) {
                drawable2.setAlpha((int) ((1.0f - f) * 255.0f));
                zab.j(canvas, this.S, getWidth(), getHeight());
            }
            this.T.setAlpha((int) (f * 255.0f));
            zab.j(canvas, this.T, getWidth(), getHeight());
            if (this.h0) {
                canvas.restore();
            }
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.U);
        }
        s43 s43Var = this.B0;
        if (s43Var != null) {
            s43Var.d.b(canvas2, true);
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
                    canvas2.translate(zabVar.k0 / 2.0f, zabVar.l0 / 2.0f);
                    canvas2.rotate(-this.d.Q);
                    zab zabVar2 = this.d;
                    int i = zabVar2.k0;
                    int i2 = zabVar2.l0;
                    int i3 = zabVar2.Q;
                    dq6 dq6Var2 = zabVar2.m0;
                    if (((i3 + dq6Var2.k) / 90) % 2 == 1) {
                        i2 = i;
                        i = i2;
                    }
                    float f2 = dq6Var2.e;
                    float f3 = dq6Var2.f;
                    float f4 = i;
                    float f5 = i2;
                    canvas2.clipRect(((-i) * f2) / 2.0f, ((-i2) * f3) / 2.0f, (f2 * f4) / 2.0f, (f3 * f5) / 2.0f);
                    float f6 = this.d.m0.c;
                    canvas2.scale(f6, f6);
                    dq6 dq6Var3 = this.d.m0;
                    canvas2.translate(dq6Var3.a * f4, dq6Var3.b * f5);
                    canvas2.rotate(this.d.m0.d + dq6Var.k);
                    if (this.d.m0.l) {
                        canvas2.scale(-1.0f, 1.0f);
                    }
                    canvas2.rotate(this.d.Q);
                    zab zabVar3 = this.d;
                    canvas2.translate((-zabVar3.k0) / 2.0f, (-zabVar3.l0) / 2.0f);
                }
                Paint paint = this.R;
                paint.setAlpha((int) ((1.0f - d) * 255.0f));
                int width = this.a.getWidth();
                int height = this.a.getHeight();
                Rect rect = this.b;
                rect.set(0, 0, width, height);
                zab zabVar4 = this.d;
                int i4 = zabVar4.k0;
                int i5 = zabVar4.l0;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap8.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        zab zabVar;
        zab zabVar2;
        mhc mhcVar = this.n;
        if (view == mhcVar && (zabVar2 = this.d) != null && zabVar2.u) {
            return false;
        }
        if ((view == mhcVar || view == this.r) && (zabVar = this.d) != null && zabVar.m0 != null) {
            canvas.save();
            canvas.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
            canvas.concat(this.d.n0);
            zab zabVar3 = this.d;
            if (zabVar3.m0 != null) {
                canvas.translate(zabVar3.k0 / 2.0f, zabVar3.l0 / 2.0f);
                canvas.rotate(-this.d.Q);
                zab zabVar4 = this.d;
                int i = zabVar4.k0;
                int i2 = zabVar4.l0;
                int i3 = zabVar4.Q;
                dq6 dq6Var = zabVar4.m0;
                if (((i3 + dq6Var.k) / 90) % 2 == 1) {
                    i2 = i;
                    i = i2;
                }
                float f = dq6Var.e;
                float f2 = dq6Var.f;
                canvas.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (i * f) / 2.0f, (i2 * f2) / 2.0f);
                canvas.rotate(this.d.Q);
                zab zabVar5 = this.d;
                canvas.translate((-zabVar5.k0) / 2.0f, (-zabVar5.l0) / 2.0f);
            }
            canvas.concat(this.i0);
            canvas.scale(1.0f / (getWidth() / this.d.i0), 1.0f / (getHeight() / this.d.j0));
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void g(rfc rfcVar, View... viewArr) {
        mhc mhcVar;
        int L = (int) (hm.L(26.0f) * hm.p);
        int L2 = (int) (hm.L(30.33f) * hm.p);
        int L3 = (int) (hm.L(4.0f) * hm.p);
        ?? r5 = new Bitmap[viewArr.length];
        for (int i = 0; i < viewArr.length; i++) {
            View view = viewArr[i];
            if (view != null && view.getWidth() >= 0 && viewArr[i].getHeight() > 0) {
                View view2 = viewArr[i];
                if (view2 == this && (mhcVar = this.n) != null) {
                    r5[i] = mhcVar.getBitmap();
                } else if (view2 instanceof TextureView) {
                    r5[i] = ((TextureView) view2).getBitmap();
                } else if ((view2 instanceof ViewGroup) && ((ViewGroup) view2).getChildCount() > 0) {
                    r5[i] = Bitmap.createBitmap(L, L2, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(r5[i]);
                    canvas.save();
                    float max = Math.max(L / viewArr[i].getWidth(), L2 / viewArr[i].getHeight());
                    canvas.scale(max, max);
                    viewArr[i].draw(canvas);
                    canvas.restore();
                }
            }
        }
        Utilities.e.c(new nu2(L, L2, L3, r5, rfcVar, (byte) 1));
    }

    public int getContentHeight() {
        zab zabVar = this.d;
        if (zabVar == null) {
            return 1;
        }
        return zabVar.l0;
    }

    public int getContentWidth() {
        zab zabVar = this.d;
        if (zabVar == null) {
            return 1;
        }
        return zabVar.k0;
    }

    public long getCurrentPosition() {
        mic micVar = this.e;
        if (micVar != null) {
            return micVar.S();
        }
        mic micVar2 = this.y;
        if (micVar2 != null) {
            return micVar2.S();
        }
        mic micVar3 = this.E;
        if (micVar3 != null) {
            return micVar3.S();
        }
        return 0L;
    }

    public long getDuration() {
        zab zabVar = this.d;
        if (zabVar != null) {
            double d = zabVar.i;
            if (d >= 0.0d) {
                return (long) (d * 1000.0d);
            }
        }
        mic micVar = this.e;
        if (micVar != null && micVar.U() != -9223372036854775807L) {
            return this.e.U();
        }
        return 1L;
    }

    public int getOrientation() {
        zab zabVar = this.d;
        if (zabVar == null) {
            return 0;
        }
        return zabVar.Q;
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

    public mhc getTextureView() {
        return this.n;
    }

    public abstract void h();

    public final boolean i() {
        zab zabVar;
        if (this.F != null && (zabVar = this.d) != null && zabVar.v()) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        return !this.A0.contains(-9982);
    }

    public final void k(defpackage.zab r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap8.k(zab):void");
    }

    public final void l(zab zabVar) {
        this.d = zabVar;
        if (zabVar == null) {
            setupImage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (zabVar.K) {
            setupImage(zabVar);
            if (zabVar.A0 == 0 && zabVar.B0 == 0) {
                zabVar.y(new zo8(this, (byte) 5));
            } else {
                r();
            }
        } else {
            setupImage(zabVar);
            r();
        }
        a();
        u(zabVar);
        q(zabVar, false);
        s(zabVar, null, false);
    }

    public final void m(long j) {
        mic micVar = this.e;
        if (micVar != null) {
            micVar.p0(j, false);
        } else if (i()) {
            this.F.m(j, false);
        } else {
            mic micVar2 = this.y;
            if (micVar2 != null) {
                micVar2.p0(j, false);
            } else {
                mic micVar3 = this.E;
                if (micVar3 != null) {
                    micVar3.p0(j, false);
                }
            }
        }
        w(true);
        y(true);
    }

    public final void n(zab zabVar, wbb wbbVar, long j) {
        this.d = zabVar;
        if (zabVar == null) {
            t(null, wbbVar, j);
            setupImage(null);
            setupCollage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (zabVar.v()) {
            setupImage(null);
            t(null, wbbVar, j);
            setupCollage(zabVar);
        } else if (zabVar.K) {
            setupImage(zabVar);
            setupCollage(null);
            t(zabVar, wbbVar, j);
            if (zabVar.A0 == 0 && zabVar.B0 == 0) {
                zabVar.y(new zo8(this, (byte) 0));
            } else {
                r();
            }
        } else {
            setupCollage(null);
            t(null, wbbVar, 0L);
            setupImage(zabVar);
            r();
        }
        a();
        u(zabVar);
        q(zabVar, false);
        s(zabVar, null, false);
    }

    public final void o(TextureView textureView, kb8 kb8Var) {
        TextureView textureView2 = this.r;
        if (textureView2 != null) {
            removeView(textureView2);
            this.r = null;
        }
        this.s = kb8Var;
        this.r = textureView;
        if (kb8Var != null) {
            int i = this.V;
            int i2 = this.W;
            vg4 vg4Var = kb8Var.m0;
            if (vg4Var != null) {
                vg4Var.f(i, i2);
            } else {
                kb8Var.K0 = i;
                kb8Var.L0 = i2;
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

    public final void p(s67 s67Var) {
        long j;
        int maxCount;
        zab zabVar = this.d;
        if (zabVar != null) {
            zabVar.j = true;
            float f = 1.0f;
            if (s67Var != null) {
                int i = s67Var.K1;
                if (s67Var.k != null) {
                    TLRPC.Document F0 = s67Var.F0();
                    if (F0 != null && F0.id != 0) {
                        this.d.z = new TLRPC.TL_inputDocument();
                        TLRPC.InputDocument inputDocument = this.d.z;
                        inputDocument.id = F0.id;
                        inputDocument.file_reference = F0.file_reference;
                        inputDocument.access_hash = F0.access_hash;
                    }
                    int i2 = 0;
                    if (!TextUtils.isEmpty(s67Var.k.attachPath)) {
                        this.d.y = s67Var.k.attachPath;
                    } else {
                        ad4.G(i);
                        File J = ad4.J(F0, null, false, true);
                        if (J == null || !J.exists()) {
                            ad4.G(i);
                            J = ad4.J(F0, null, true, true);
                            if (J != null && J.exists()) {
                                this.d.y = J.getAbsolutePath();
                            } else {
                                zab zabVar2 = this.d;
                                zabVar2.y = null;
                                zabVar2.z = null;
                                zabVar2.A = null;
                                zabVar2.B = null;
                                zabVar2.D = 0L;
                                zabVar2.C = 0L;
                                zabVar2.E = 0.0f;
                                zabVar2.F = 1.0f;
                                return;
                            }
                        }
                        this.d.y = J.getAbsolutePath();
                    }
                    zab zabVar3 = this.d;
                    zabVar3.A = null;
                    zabVar3.B = null;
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
                    zab zabVar4 = this.d;
                    zabVar4.D = 0L;
                    if (zabVar4.K) {
                        zabVar4.D = zabVar4.Z * ((float) getDuration());
                    }
                    this.d.E = 0.0f;
                    if (i()) {
                        ArrayList arrayList2 = this.F.h;
                        int size2 = arrayList2.size();
                        while (i2 < size2) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            zab zabVar5 = ((qm2) obj).n;
                            if (zabVar5 != null && zabVar5.K) {
                                j = this.F.getDuration();
                                break;
                            }
                        }
                    }
                    zab zabVar6 = this.d;
                    if (zabVar6.K) {
                        j = getDuration();
                    } else {
                        j = zabVar6.C;
                    }
                    mvb mvbVar = this.G;
                    if (mvbVar == null) {
                        maxCount = 1;
                    } else {
                        maxCount = mvbVar.getMaxCount();
                    }
                    zab zabVar7 = this.d;
                    if (zabVar7.C != 0) {
                        f = Math.min(1.0f, ((float) Math.min(j, maxCount * 59000)) / ((float) this.d.C));
                    }
                    zabVar7.F = f;
                }
            }
            zabVar.y = null;
            zabVar.z = null;
            zabVar.A = null;
            zabVar.B = null;
            zabVar.D = 0L;
            zabVar.C = 0L;
            zabVar.E = 0.0f;
            zabVar.F = 1.0f;
        }
        q(this.d, true);
    }

    public final void q(zab zabVar, boolean z) {
        boolean z2;
        String str;
        float f;
        float f2;
        float f3;
        mic micVar = this.E;
        if (micVar != null) {
            micVar.f0();
            this.E.l0();
            this.E = null;
        }
        if (zabVar != null) {
            mvb mvbVar = this.G;
            boolean z3 = false;
            if (mvbVar != null) {
                String str2 = zabVar.y;
                String str3 = zabVar.A;
                String str4 = zabVar.B;
                long j = zabVar.C;
                long j2 = zabVar.D;
                float f4 = zabVar.E;
                float f5 = zabVar.F;
                float f6 = zabVar.G;
                if (!TextUtils.equals(mvbVar.P, str2)) {
                    fvb fvbVar = mvbVar.b0;
                    if (fvbVar != null) {
                        fvbVar.a();
                        mvbVar.b0 = null;
                        mvbVar.V = false;
                    }
                    mvbVar.P = str2;
                    mvbVar.p();
                }
                mvbVar.P = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                mvbVar.O = !isEmpty;
                if (isEmpty) {
                    mvbVar.Q = false;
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
                if (mvbVar.O) {
                    mvbVar.S = j;
                    mvbVar.R = j2 - (((float) j) * f4);
                    mvbVar.T = f4;
                    mvbVar.U = f5;
                    mvbVar.W = f6;
                    float f7 = 0.0f;
                    if (str != null) {
                        StaticLayout staticLayout = new StaticLayout(str, mvbVar.M0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        mvbVar.N0 = staticLayout;
                        if (staticLayout.getLineCount() > 0) {
                            f2 = mvbVar.N0.getLineWidth(0);
                        } else {
                            f2 = 0.0f;
                        }
                        mvbVar.O0 = f2;
                        if (mvbVar.N0.getLineCount() > 0) {
                            f3 = mvbVar.N0.getLineLeft(0);
                        } else {
                            f3 = 0.0f;
                        }
                        mvbVar.P0 = f3;
                    } else {
                        mvbVar.O0 = 0.0f;
                        mvbVar.N0 = null;
                    }
                    if (str4 != null) {
                        StaticLayout staticLayout2 = new StaticLayout(str4, mvbVar.Q0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        mvbVar.R0 = staticLayout2;
                        if (staticLayout2.getLineCount() > 0) {
                            f = mvbVar.R0.getLineWidth(0);
                        } else {
                            f = 0.0f;
                        }
                        mvbVar.S0 = f;
                        if (mvbVar.R0.getLineCount() > 0) {
                            f7 = mvbVar.R0.getLineLeft(0);
                        }
                        mvbVar.T0 = f7;
                    } else {
                        mvbVar.S0 = 0.0f;
                        mvbVar.R0 = null;
                    }
                }
                if (!z) {
                    z2 = true;
                    mvbVar.f0.f(mvbVar.O, true);
                } else {
                    z2 = true;
                }
                mvbVar.invalidate();
            } else {
                z2 = true;
            }
            if (zabVar.y != null) {
                mic micVar2 = new mic();
                this.E = micVar2;
                micVar2.E = z2;
                micVar2.K = new a54(this, (byte) 25);
                micVar2.i0(Uri.fromFile(new File(zabVar.y)), "other");
                b();
                if (this.e != null && getDuration() > 0) {
                    long duration = zabVar.Z * ((float) getDuration());
                    this.e.p0(duration, false);
                    this.G.setProgress(duration);
                }
                z2 = true;
                w(true);
            }
            seb sebVar = ((heb) this).D0;
            wdb wdbVar = sebVar.w1;
            if (wdbVar != null) {
                zab zabVar2 = sebVar.L1;
                if (zabVar2 != null && zabVar2.y != null) {
                    z3 = z2;
                }
                wdbVar.setHasAudio(z3);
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
            i = hm.q.y;
        }
        zab zabVar = this.d;
        int i2 = zabVar.A0;
        Paint paint = this.U;
        if (i2 != 0 && zabVar.B0 != 0) {
            float f = i;
            zab zabVar2 = this.d;
            int i3 = zabVar2.A0;
            this.V = i3;
            int i4 = zabVar2.B0;
            this.W = i4;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{i3, i4}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            mhc mhcVar = this.n;
            if (mhcVar != null) {
                int i5 = this.V;
                int i6 = this.W;
                vg4 vg4Var = mhcVar.b;
                if (vg4Var == null) {
                    mhcVar.n = i5;
                    mhcVar.r = i6;
                } else {
                    vg4Var.f(i5, i6);
                }
            }
            kb8 kb8Var = this.s;
            if (kb8Var != null) {
                int i7 = this.V;
                int i8 = this.W;
                vg4 vg4Var2 = kb8Var.m0;
                if (vg4Var2 != null) {
                    vg4Var2.f(i7, i8);
                } else {
                    kb8Var.K0 = i7;
                    kb8Var.L0 = i8;
                }
            }
        } else {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                new jr0(this, i, (byte) 3).a(lme.b(bitmap, true));
            } else {
                paint.setShader(null);
            }
        }
        invalidate();
    }

    public final void s(zab zabVar, hs9 hs9Var, boolean z) {
        mic micVar;
        if (zabVar != null && zabVar.o0 != null) {
            mic micVar2 = this.y;
            if (micVar2 != null) {
                micVar2.l0();
                this.y = null;
            }
            mic micVar3 = new mic();
            this.y = micVar3;
            micVar3.E = true;
            micVar3.K = new dj4(this, (byte) 29);
            this.y.i0(Uri.fromFile(zabVar.o0), "other");
            b();
            this.x = hs9Var;
            if (hs9Var != null && (micVar = this.y) != null) {
                micVar.z0(hs9Var.w0);
            }
            this.G.n(zabVar.o0.getAbsolutePath(), zabVar.q0, zabVar.r0, zabVar.s0, zabVar.t0, zabVar.u0, z);
            y(true);
            return;
        }
        mic micVar4 = this.y;
        if (micVar4 != null) {
            micVar4.f0();
            this.y.l0();
            this.y = null;
        }
        mvb mvbVar = this.G;
        if (mvbVar != null) {
            mvbVar.setRoundNull(z);
        }
        this.x = null;
        hm.r(this.L);
    }

    public void set(zab zabVar) {
        n(zabVar, null, 0L);
    }

    public void setAllowCropping(boolean z) {
        this.l0 = z;
    }

    public void setCollageView(rm2 rm2Var) {
        this.F = rm2Var;
    }

    public void setCropEditorDrawing(s43 s43Var) {
        if (this.B0 != s43Var) {
            this.B0 = s43Var;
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

    public void setVideoTimelineView(mvb mvbVar) {
        this.G = mvbVar;
        if (mvbVar != null) {
            mvbVar.setDelegate(new ci4(this, (byte) 27));
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            set(null);
        }
    }

    public final void t(zab zabVar, wbb wbbVar, long j) {
        tm0 tm0Var;
        boolean z;
        ArrayList arrayList;
        ym0 ym0Var;
        float f = 0.0f;
        if (zabVar != null && !zabVar.v()) {
            mic micVar = this.e;
            if (micVar != null) {
                micVar.l0();
                this.e = null;
            }
            mic micVar2 = new mic();
            this.e = micVar2;
            micVar2.E = true;
            micVar2.K = new wn3((ViewGroup) this, (Object) zabVar, (Object) new Runnable[]{wbbVar}, (byte) 25);
            mhc mhcVar = this.n;
            if (mhcVar != null) {
                mhcVar.clearAnimation();
                mhc mhcVar2 = this.n;
                vg4 vg4Var = mhcVar2.b;
                if (vg4Var != null) {
                    vg4Var.postRunnable(new tg4(vg4Var, (byte) 0));
                }
                mhcVar2.a = null;
                removeView(this.n);
                this.n = null;
            }
            this.n = new mhc(this.e, getContext());
            this.H.e();
            mhc mhcVar3 = this.n;
            if (zabVar.u) {
                tm0Var = null;
            } else {
                tm0Var = this.H;
            }
            mhcVar3.s = tm0Var;
            vg4 vg4Var2 = mhcVar3.b;
            if (vg4Var2 != null && (ym0Var = vg4Var2.J) != null) {
                tm0 tm0Var2 = ym0Var.t;
                if (tm0Var2 != null && tm0Var2.m != null) {
                    tm0Var2.m = null;
                }
                ym0Var.t = tm0Var;
                if (tm0Var != null && tm0Var.m != ym0Var) {
                    tm0Var.m = ym0Var;
                    tm0Var.d();
                }
            }
            this.n.setOpaque(false);
            a();
            n10 n10Var = this.I;
            if (n10Var != null && n10Var.g) {
                n10Var.a(this.n);
            } else {
                mhc mhcVar4 = this.n;
                if (wbbVar != null) {
                    f = 1.0f;
                }
                mhcVar4.setAlpha(f);
                addView(this.n, dve.e(-2, -2, 51));
            }
            nk7 nk7Var = new nk7(this, (byte) 18);
            yab yabVar = zabVar.d1;
            if (yabVar != null) {
                nk7Var.a(yabVar);
            } else if (zabVar.K && Build.VERSION.SDK_INT >= 24) {
                Utilities.e.c(new vab(zabVar, nk7Var, (byte) 1));
            } else {
                ?? obj = new Object();
                zabVar.d1 = obj;
                nk7Var.a(obj);
            }
            File file = zabVar.Z0;
            if (file == null) {
                file = zabVar.L;
            }
            this.e.i0(Uri.fromFile(file), "other");
            this.e.t0(this.A0.isEmpty());
            this.e.r0(true);
            if (zabVar.h) {
                j = (zabVar.Z * ((float) zabVar.h0)) + ((float) j);
            }
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i > 0) {
                this.e.p0(j, false);
            }
            b();
            w(true);
            if (zabVar.u && (arrayList = zabVar.v) != null && arrayList.size() == 1 && ((s67) zabVar.v.get(0)).D == 5) {
                z = true;
            } else {
                z = false;
            }
            mvb mvbVar = this.G;
            File file2 = zabVar.Z0;
            if (file2 == null) {
                file2 = zabVar.L;
            }
            mvbVar.o(z, file2.getAbsolutePath(), getDuration(), zabVar.P);
            this.G.setVideoLeft(zabVar.Z);
            this.G.setVideoRight(zabVar.a0);
            mvb mvbVar2 = this.G;
            if (mvbVar2 != null && i > 0) {
                mvbVar2.setProgress(j);
                return;
            }
            return;
        }
        mic micVar3 = this.e;
        if (micVar3 != null) {
            micVar3.f0();
            this.e.l0();
            this.e = null;
        }
        n10 n10Var2 = this.I;
        if (n10Var2 != null && n10Var2.g) {
            n10Var2.a(null);
        } else {
            mhc mhcVar5 = this.n;
            if (mhcVar5 != null) {
                mhcVar5.clearAnimation();
                this.n.animate().alpha(0.0f).withEndAction(new zo8(this, (byte) 6)).start();
            }
        }
        mvb mvbVar3 = this.G;
        if (mvbVar3 != null) {
            mvbVar3.o(false, null, 1L, 0.0f);
        }
        hm.r(this.L);
        if (wbbVar != null) {
            hm.c3(wbbVar);
        }
    }

    public final void u(zab zabVar) {
        Drawable drawable = this.T;
        this.S = drawable;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        if (zabVar == null) {
            this.T = null;
            return;
        }
        long j = zabVar.z0;
        if (j != Long.MIN_VALUE) {
            Drawable d = d(this.T, zabVar.a, j, zabVar.y0);
            zabVar.x0 = d;
            this.T = d;
            if (this.S != d) {
                this.S = null;
            }
            if (d != null) {
                d.setCallback(this);
            }
            tm0 tm0Var = this.H;
            if (tm0Var != null) {
                Drawable drawable2 = this.T;
                if (drawable2 != null) {
                    if (drawable2 instanceof BitmapDrawable) {
                        tm0Var.f(((BitmapDrawable) drawable2).getBitmap(), false);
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
                        tm0Var.f(createBitmap, true);
                    }
                } else {
                    tm0Var.f(null, false);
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
        zab zabVar;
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
                f = nwe.a(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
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
                float width = zabVar.i0 / getWidth();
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
                                hm.W3(this);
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
                                hm.W3(this);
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
                        seb sebVar = ((heb) this).D0;
                        sebVar.p1.a(true, false, sebVar.j0);
                        sebVar.p1.b(sebVar.d1.getText());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap8.w(boolean):void");
    }

    public final void x(int i, boolean z) {
        HashSet hashSet = this.A0;
        if (z) {
            hashSet.add(Integer.valueOf(i));
        } else {
            hashSet.remove(Integer.valueOf(i));
        }
        mic micVar = this.e;
        if (micVar != null) {
            micVar.t0(hashSet.isEmpty());
        }
        rm2 rm2Var = this.F;
        if (rm2Var != null) {
            rm2Var.setPlaying(hashSet.isEmpty());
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
                hs9 hs9Var = this.x;
                if (hs9Var != null && !hs9Var.D0) {
                    hs9Var.D0 = true;
                    hs9Var.E0.f(true, true);
                    hs9Var.invalidate();
                }
                long S2 = this.y.S();
                if (z && this.y.U() != -9223372036854775807L) {
                    float U = ((float) S2) / ((float) this.y.U());
                    zab zabVar = this.d;
                    if ((U < zabVar.s0 || U > zabVar.t0) && System.currentTimeMillis() - this.K > 500) {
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
            zab zabVar2 = this.d;
            float f2 = zabVar2.t0;
            float f3 = zabVar2.s0;
            long j = (f2 - f3) * ((float) zabVar2.q0);
            long j2 = zabVar2.r0;
            if (S >= j2 && S <= j + j2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!c0 || !z2) {
                z3 = false;
            }
            long j3 = (S - j2) + (f3 * f);
            hs9 hs9Var2 = this.x;
            if (hs9Var2 != null && hs9Var2.D0 != z2) {
                hs9Var2.D0 = z2;
                hs9Var2.invalidate();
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
