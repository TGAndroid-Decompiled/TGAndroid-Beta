package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraView;
public abstract class ul2 extends FrameLayout implements iw5 {
    public final int E;
    public final LinearGradient F;
    public final Matrix G;
    public final tl0 H;
    public final ql2 I;
    public final mm J;
    public final mm[] K;
    public final mm L;
    public final float[] M;
    public final float[] N;
    public Object O;
    public Object P;
    public final RectF Q;
    private final Path R;
    public Drawable S;
    public boolean T;
    public Runnable U;
    public boolean V;
    public float W;
    public final FrameLayout a;
    public float a0;
    public final j63 b;
    public float b0;
    public final c29 c;
    public float c0;
    public CameraView d;
    public float d0;
    public Object e;
    public float e0;
    public kl2 f;
    public boolean f0;
    public boolean g0;
    public final ArrayList h;
    public tl2 h0;
    public tl2 i0;
    public ql2 j0;
    public tl2 k0;
    public boolean l0;
    public Runnable m0;
    public final ArrayList n;
    public Runnable n0;
    public boolean o0;
    public long p0;
    public boolean q0;
    public tl2 r;
    public boolean r0;
    public tl2 s;
    public hwb s0;
    public zp8 t0;
    public boolean u0;
    public long v0;
    public final Paint w;
    public boolean w0;
    private final Path x;
    public final ql2 x0;
    public final float[] y;

    public ul2(Activity activity, tl0 tl0Var, FrameLayout frameLayout, j63 j63Var) {
        super(activity);
        this.c = new c29(new ql2(this, (byte) 1));
        this.f = new kl2(".");
        ArrayList arrayList = new ArrayList();
        this.h = arrayList;
        this.n = new ArrayList();
        Paint paint = new Paint(1);
        this.w = paint;
        this.x = new Path();
        this.y = new float[8];
        this.I = new ql2(this, (byte) 2);
        v43 v43Var = v43.h;
        this.J = new mm(this, 0L, 320L, v43Var);
        this.K = new mm[]{new mm(this, 0L, 320L, v43Var), new mm(this, 0L, 320L, v43Var), new mm(this, 0L, 320L, v43Var), new mm(this, 0L, 320L, v43Var), new mm(this, 0L, 320L, v43Var)};
        this.L = new mm(this, 0L, 320L, v43Var);
        this.M = new float[5];
        this.N = new float[5];
        this.Q = new RectF();
        this.R = new Path();
        this.T = true;
        this.r0 = true;
        this.u0 = true;
        this.x0 = new ql2(this, (byte) 3);
        this.H = tl0Var;
        this.a = frameLayout;
        this.b = j63Var;
        setBackgroundColor(-14737633);
        tl2 tl2Var = new tl2(this);
        tl2Var.b((jl2) this.f.e.get(0), false);
        tl2Var.m = true;
        if (this.l0) {
            tl2Var.c.I();
        }
        arrayList.add(tl2Var);
        this.r = tl2Var;
        this.s = null;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setStrokeWidth(hl.M(8.0f));
        int M = hl.M(300.0f);
        this.E = M;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, M, 0.0f, new int[]{0, -1, -1, 0}, new float[]{0.0f, 0.2f, 0.8f, 1.0f}, Shader.TileMode.CLAMP);
        this.F = linearGradient;
        this.G = new Matrix();
        paint.setShader(linearGradient);
        setWillNotDraw(false);
    }

    public static void c(Canvas canvas, Drawable drawable, RectF rectF, float f) {
        if (drawable == null) {
            return;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        float max = Math.max(rectF.width() / intrinsicWidth, rectF.height() / intrinsicHeight);
        canvas.save();
        canvas.translate(rectF.centerX(), rectF.centerY());
        canvas.clipRect((-rectF.width()) / 2.0f, (-rectF.height()) / 2.0f, rectF.width() / 2.0f, rectF.height() / 2.0f);
        canvas.scale(max, max);
        canvas.translate((-intrinsicWidth) / 2.0f, (-intrinsicHeight) / 2.0f);
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.draw(canvas);
        if (f > 0.0f) {
            canvas.drawColor(xrb.p1(drawable.getAlpha() * f, -16777216));
        }
        canvas.restore();
    }

    public final boolean a() {
        if (this.h0 == null) {
            return false;
        }
        this.h0 = null;
        this.f0 = false;
        invalidate();
        ql2 ql2Var = this.j0;
        if (ql2Var != null) {
            hl.r(ql2Var);
            this.j0 = null;
            return true;
        }
        return true;
    }

    public final void b() {
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((tl2) obj).a(null);
        }
        q();
    }

    public final void d(android.graphics.Canvas r8, android.graphics.RectF r9, defpackage.tl2 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul2.d(android.graphics.Canvas, android.graphics.RectF, tl2):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        RecordingCanvas recordingCanvas;
        double d;
        float[] fArr;
        float[] fArr2;
        float f;
        ArrayList arrayList;
        float f2;
        float f3;
        RectF rectF;
        float f4;
        tl0 tl0Var;
        float f5;
        float f6;
        float f7;
        float f8;
        tl2 tl2Var;
        float f9;
        int i;
        if (this.O != null && Build.VERSION.SDK_INT >= 29 && canvas.isHardwareAccelerated()) {
            RenderNode g = rm0.g(this.O);
            g.setPosition(0, 0, getWidth(), getHeight());
            recordingCanvas = g.beginRecording();
        } else {
            recordingCanvas = canvas;
        }
        super.dispatchDraw(recordingCanvas);
        boolean i2 = i();
        mm mmVar = this.J;
        mm[] mmVarArr = this.K;
        float f10 = 0.0f;
        if (!i2 && !this.g0 && !this.f0) {
            float f11 = mmVar.c;
            kl2 kl2Var = this.f;
            if (f11 == kl2Var.c && mmVarArr[0].c == kl2Var.d[0]) {
                c29 c29Var = this.c;
                if (!c29Var.b && c29Var.d.c <= 0.0f) {
                    setCameraNeedsBlur(false);
                    h(canvas);
                    return;
                }
            }
        }
        if (this.o0) {
            setCameraNeedsBlur(false);
        }
        recordingCanvas.drawColor(-14737633);
        float d2 = this.L.d(this.f0);
        float e = mmVar.e(false, this.f.c);
        int i3 = 0;
        while (true) {
            d = e;
            int i4 = (i3 > Math.ceil(d) ? 1 : (i3 == Math.ceil(d) ? 0 : -1));
            fArr = this.N;
            fArr2 = this.M;
            if (i4 >= 0) {
                break;
            }
            fArr2[i3] = getMeasuredWidth();
            fArr[i3] = 0.0f;
            i3++;
        }
        int i5 = this.f.c;
        while (true) {
            f = 1.0f;
            if (i5 >= mmVarArr.length) {
                break;
            }
            mmVarArr[i5].e(false, 1.0f);
            i5++;
        }
        int i6 = 0;
        boolean z = false;
        float f12 = 0.0f;
        while (true) {
            arrayList = this.h;
            f2 = f;
            int size = arrayList.size();
            f3 = f10;
            rectF = this.Q;
            if (i6 >= size) {
                break;
            }
            tl2 tl2Var2 = (tl2) arrayList.get(i6);
            jl2 jl2Var = tl2Var2.h;
            int i7 = jl2Var.c;
            float f13 = d2;
            int i8 = jl2Var.b;
            float f14 = e;
            mm[] mmVarArr2 = mmVarArr;
            float e2 = mmVarArr[i7].e(false, jl2Var.a.d[i7]);
            if (!this.g0 && !this.f0) {
                i = i7;
                rectF.set((getMeasuredWidth() / e2) * i8, (getMeasuredHeight() / f14) * i7, (getMeasuredWidth() / e2) * (i8 + 1), (getMeasuredHeight() / f14) * (i + 1));
            } else {
                i = i7;
                hl.W1(tl2Var2.l, tl2Var2.j, tl2Var2.k, rectF);
            }
            fArr2[i] = Math.min(fArr2[i], rectF.left);
            fArr[i] = Math.max(fArr[i], rectF.right);
            f12 = Math.max(f12, rectF.bottom);
            if (f13 <= f3 || tl2Var2 != this.i0) {
                if (this.o0 && tl2Var2.d != null) {
                    z = true;
                }
                d(recordingCanvas, rectF, tl2Var2);
            }
            i6++;
            f = f2;
            f10 = f3;
            d2 = f13;
            e = f14;
            mmVarArr = mmVarArr2;
        }
        float f15 = d2;
        float f16 = e;
        mm[] mmVarArr3 = mmVarArr;
        int i9 = 0;
        while (true) {
            ArrayList arrayList2 = this.n;
            if (i9 >= arrayList2.size()) {
                break;
            }
            tl2 tl2Var3 = (tl2) arrayList2.get(i9);
            jl2 jl2Var2 = tl2Var3.h;
            int i10 = jl2Var2.c;
            int i11 = jl2Var2.b;
            mm mmVar2 = mmVarArr3[i10];
            int[] iArr = this.f.d;
            int i12 = i9;
            if (i10 >= iArr.length) {
                f9 = f2;
            } else {
                f9 = iArr[i10];
            }
            float e3 = mmVar2.e(false, f9);
            rectF.set((getMeasuredWidth() / e3) * i11, (getMeasuredHeight() / f16) * i10, (getMeasuredWidth() / e3) * (i11 + 1), (i10 + 1) * (getMeasuredHeight() / f16));
            fArr2[i10] = Math.min(fArr2[i10], rectF.left);
            fArr[i10] = Math.max(fArr[i10], rectF.right);
            f12 = Math.max(f12, rectF.bottom);
            if (this.o0 && tl2Var3.d != null) {
                z = true;
            }
            d(recordingCanvas, rectF, tl2Var3);
            i9 = i12 + 1;
        }
        if (!this.f0) {
            int i13 = 0;
            while (i13 < Math.ceil(d)) {
                if (fArr2[i13] >= f3) {
                    rectF.set(f3, (getMeasuredHeight() / f16) * i13, fArr2[i13], (getMeasuredHeight() / f16) * (i13 + 1));
                    d(recordingCanvas, rectF, null);
                }
                if (fArr[i13] < getMeasuredWidth()) {
                    rectF.set(fArr[i13], (getMeasuredHeight() / f16) * i13, getMeasuredWidth(), (getMeasuredHeight() / f16) * (i13 + 1));
                    d(recordingCanvas, rectF, null);
                }
                i13++;
                f3 = 0.0f;
            }
            if (f12 < getMeasuredHeight()) {
                f4 = 0.0f;
                rectF.set(0.0f, f12, getMeasuredWidth(), getMeasuredHeight());
                d(recordingCanvas, rectF, null);
            } else {
                f4 = 0.0f;
            }
        } else {
            f4 = f3;
        }
        if (f15 > f4 && (tl2Var = this.i0) != null) {
            jl2 jl2Var3 = tl2Var.h;
            int i14 = jl2Var3.c;
            int i15 = jl2Var3.b;
            float e4 = mmVarArr3[i14].e(false, this.f.d[i14]);
            if (this.f0) {
                hl.W1(tl2Var.l, tl2Var.j, tl2Var.k, rectF);
            } else {
                rectF.set((getMeasuredWidth() / e4) * i15, (getMeasuredHeight() / f16) * i14, (getMeasuredWidth() / e4) * (i15 + 1), (getMeasuredHeight() / f16) * (i14 + 1));
            }
            recordingCanvas.save();
            recordingCanvas.translate(hl.S1(this.b0, this.d0, tl2Var.l) * f15, hl.S1(this.c0, this.e0, tl2Var.l) * f15);
            d(recordingCanvas, rectF, tl2Var);
            recordingCanvas.restore();
        }
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            tl2 tl2Var4 = (tl2) arrayList.get(i16);
            jl2 jl2Var4 = tl2Var4.h;
            float e5 = tl2Var4.b.e(false, 0.0f);
            if (e5 > 0.0f) {
                int i17 = jl2Var4.c;
                int i18 = jl2Var4.c;
                int i19 = jl2Var4.b;
                float e6 = mmVarArr3[i17].e(false, jl2Var4.a.d[i17]);
                if (!this.g0 && !this.f0) {
                    rectF.set((getMeasuredWidth() / e6) * i19, (getMeasuredHeight() / f16) * i18, (getMeasuredWidth() / e6) * (i19 + 1), (getMeasuredHeight() / f16) * (i18 + 1));
                } else {
                    hl.W1(tl2Var4.l, tl2Var4.j, tl2Var4.k, rectF);
                }
                RectF rectF2 = hl.P;
                rectF2.set(rectF);
                rectF2.inset(hl.M(4.0f), hl.M(4.0f));
                Matrix matrix = this.G;
                matrix.reset();
                float f17 = rectF.left;
                int i20 = this.E;
                matrix.postTranslate(hl.S1(((float) Math.sqrt((i20 * i20) << 1)) * (-1.4f), (float) Math.sqrt((rectF.height() * rectF.height()) + (rectF.width() * rectF.width())), f2 - e5) + f17, 0.0f);
                matrix.postRotate(-25.0f);
                this.F.setLocalMatrix(matrix);
                Paint paint = this.w;
                paint.setAlpha(255);
                this.x.rewind();
                jl2 jl2Var5 = tl2Var4.h;
                if (jl2Var5.b == 0 && jl2Var5.c == 0) {
                    f5 = hl.M(8.0f);
                } else {
                    f5 = 0.0f;
                }
                float[] fArr3 = this.y;
                fArr3[1] = f5;
                fArr3[0] = f5;
                jl2 jl2Var6 = tl2Var4.h;
                if (jl2Var6.b == jl2Var6.a.b - 1 && jl2Var6.c == 0) {
                    f6 = hl.M(8.0f);
                } else {
                    f6 = 0.0f;
                }
                fArr3[2] = f6;
                fArr3[1] = f6;
                jl2 jl2Var7 = tl2Var4.h;
                int i21 = jl2Var7.b;
                kl2 kl2Var2 = jl2Var7.a;
                if (i21 == kl2Var2.b - 1 && jl2Var7.c == kl2Var2.c - 1) {
                    f7 = hl.M(8.0f);
                } else {
                    f7 = 0.0f;
                }
                fArr3[4] = f7;
                fArr3[3] = f7;
                jl2 jl2Var8 = tl2Var4.h;
                if (jl2Var8.b == 0 && jl2Var8.c == jl2Var8.a.c - 1) {
                    f8 = hl.M(8.0f);
                } else {
                    f8 = 0.0f;
                }
                fArr3[6] = f8;
                fArr3[5] = f8;
                this.x.addRoundRect(rectF2, fArr3, Path.Direction.CW);
                recordingCanvas.drawPath(this.x, paint);
            }
        }
        if (z && (tl0Var = this.H) != null) {
            tl0Var.d();
        }
        h(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul2.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.d && hl.m0) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void e(RectF rectF) {
        tl2 tl2Var = this.k0;
        if (tl2Var != null) {
            jl2 jl2Var = tl2Var.h;
            kl2 kl2Var = jl2Var.a;
            int i = jl2Var.b;
            int i2 = jl2Var.c;
            float f = kl2Var.c;
            float e = this.K[i2].e(false, kl2Var.d[i2]);
            rectF.set((getMeasuredWidth() / e) * i, (getMeasuredHeight() / f) * i2, (getMeasuredWidth() / e) * (i + 1), (getMeasuredHeight() / f) * (i2 + 1));
            return;
        }
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override
    public final void f(Canvas canvas, float f) {
        tl2 tl2Var = this.k0;
        if (tl2Var != null) {
            jl2 jl2Var = tl2Var.h;
            kl2 kl2Var = jl2Var.a;
            int i = jl2Var.b;
            int i2 = jl2Var.c;
            float f2 = kl2Var.c;
            float e = this.K[i2].e(false, kl2Var.d[i2]);
            float measuredWidth = (getMeasuredWidth() / e) * i;
            float measuredHeight = (getMeasuredHeight() / f2) * i2;
            float measuredWidth2 = (getMeasuredWidth() / e) * (i + 1);
            float measuredHeight2 = (getMeasuredHeight() / f2) * (i2 + 1);
            RectF rectF = this.Q;
            rectF.set(measuredWidth, measuredHeight, measuredWidth2, measuredHeight2);
            d(canvas, rectF, this.k0);
        }
    }

    public final void g(float f, Canvas canvas, RectF rectF, View view) {
        c29 c29Var;
        TextureView textureView;
        Bitmap bitmap;
        if (view != null) {
            float max = Math.max(rectF.width() / view.getWidth(), rectF.height() / view.getHeight());
            canvas.save();
            canvas.translate(rectF.centerX(), rectF.centerY());
            canvas.clipRect((-rectF.width()) / 2.0f, (-rectF.height()) / 2.0f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            canvas.scale(max, max);
            canvas.translate((-view.getWidth()) / 2.0f, (-view.getHeight()) / 2.0f);
            if (hl.m0) {
                if (view instanceof TextureView) {
                    textureView = (TextureView) view;
                } else if (view instanceof CameraView) {
                    textureView = ((CameraView) view).getTextureView();
                } else {
                    textureView = null;
                }
                if (textureView != null && (bitmap = textureView.getBitmap()) != null) {
                    canvas.scale(view.getWidth() / bitmap.getWidth(), view.getHeight() / bitmap.getHeight());
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                }
            } else {
                view.draw(canvas);
            }
            if (f > 0.0f) {
                canvas.drawColor(xrb.p1(view.getAlpha() * f, -16777216));
            }
            canvas.restore();
            if (view == this.d && (c29Var = this.c) != null) {
                c29Var.a(canvas, rectF);
            }
        }
    }

    public Object getBlurRenderNode() {
        Shader.TileMode tileMode;
        if (this.O == null && Build.VERSION.SDK_INT >= 31) {
            this.O = new RenderNode("CameraViewRenderNode");
            RenderNode renderNode = new RenderNode("CameraViewRenderNodeBlur");
            this.P = renderNode;
            tileMode = Shader.TileMode.DECAL;
            renderNode.setRenderEffect(RenderEffect.createBlurEffect(hl.M(32.0f), hl.M(32.0f), tileMode));
        }
        return this.P;
    }

    public ArrayList<zbb> getContent() {
        ArrayList<zbb> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            zbb zbbVar = ((tl2) obj).n;
            if (zbbVar != null) {
                arrayList.add(zbbVar);
            }
        }
        return arrayList;
    }

    public tl2 getCurrent() {
        return this.r;
    }

    public long getDuration() {
        tl2 mainPart;
        zbb zbbVar;
        if (!this.o0 || (mainPart = getMainPart()) == null || (zbbVar = mainPart.n) == null) {
            return 1L;
        }
        return Math.max(Math.min((zbbVar.W - zbbVar.V) * ((float) zbbVar.h0), 59500L), 1L);
    }

    public int getFilledCount() {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                if (((tl2) arrayList.get(i)).n != null) {
                    i2++;
                }
                i++;
            } else {
                return i2;
            }
        }
    }

    public float getFilledProgress() {
        return getFilledCount() / getTotalCount();
    }

    public kl2 getLayout() {
        return this.f;
    }

    public tl2 getMainPart() {
        tl2 tl2Var = null;
        if (!this.o0) {
            return null;
        }
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        long j = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            tl2 tl2Var2 = (tl2) obj;
            zbb zbbVar = tl2Var2.n;
            if (zbbVar != null && zbbVar.K) {
                long j2 = zbbVar.h0;
                sl2 sl2Var = tl2Var2.d;
                if (sl2Var != null && sl2Var.getDuration() > 0) {
                    j2 = tl2Var2.d.getDuration();
                }
                if (j2 > j) {
                    tl2Var = tl2Var2;
                    j = j2;
                }
            }
        }
        return tl2Var;
    }

    public tl2 getNext() {
        return this.s;
    }

    public ArrayList<Integer> getOrder() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.h;
            if (i < arrayList2.size()) {
                i = se4.g(((tl2) arrayList2.get(i)).a, i, 1, arrayList);
            } else {
                return arrayList;
            }
        }
    }

    public long getPosition() {
        if (!this.o0) {
            return 0L;
        }
        if (!this.r0) {
            return this.v0;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - this.p0;
        if (j > getDuration()) {
            this.p0 = currentTimeMillis - (j % getDuration());
        }
        return j;
    }

    public long getPositionWithOffset() {
        long j = 0;
        if (!this.o0) {
            return 0L;
        }
        getPosition();
        tl2 mainPart = getMainPart();
        if (mainPart != null) {
            zbb zbbVar = mainPart.n;
            j = zbbVar.X + (zbbVar.V * ((float) zbbVar.h0));
        }
        return getPosition() + j;
    }

    public int getTotalCount() {
        return this.h.size();
    }

    public final void h(Canvas canvas) {
        if (this.O != null && Build.VERSION.SDK_INT >= 29 && canvas.isHardwareAccelerated()) {
            RenderNode g = rm0.g(this.O);
            g.endRecording();
            canvas.drawRenderNode(g);
            Object obj = this.P;
            if (obj != null) {
                RenderNode g2 = rm0.g(obj);
                g2.setPosition(0, 0, getWidth(), getHeight());
                g2.beginRecording().drawRenderNode(g);
                g2.endRecording();
            }
        }
    }

    public final boolean i() {
        if (this.f.e.size() > 1) {
            return true;
        }
        return false;
    }

    public final void j(RectF rectF, jl2 jl2Var) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            Point point = hl.q;
            measuredWidth = point.x;
            measuredHeight = point.y;
        }
        kl2 kl2Var = jl2Var.a;
        int[] iArr = kl2Var.d;
        int i = jl2Var.c;
        float f = measuredWidth / iArr[i];
        int i2 = jl2Var.b;
        float f2 = measuredHeight / kl2Var.c;
        rectF.set(i2 * f, i * f2, f * (i2 + 1), f2 * (i + 1));
    }

    public final void k(RectF rectF, jl2 jl2Var) {
        boolean z;
        boolean z2;
        boolean z3;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            Point point = hl.q;
            int i = point.x;
            measuredHeight = point.y;
            measuredWidth = i;
        }
        j(rectF, jl2Var);
        float f = rectF.left;
        boolean z4 = false;
        if (f <= 0.0f) {
            z = true;
        } else {
            z = false;
        }
        float f2 = rectF.top;
        if (f2 <= 0.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        float f3 = measuredWidth;
        if (rectF.right >= f3) {
            z3 = true;
        } else {
            z3 = false;
        }
        float f4 = measuredHeight;
        if (rectF.bottom >= f4) {
            z4 = true;
        }
        if (z && z3 && !z2 && !z4) {
            rectF.offset(0.0f, f4 - f2);
        } else if (z2 && z4 && !z && !z3) {
            rectF.offset(0.0f, f3 - f);
        } else {
            if (z3 && !z) {
                rectF.offset(rectF.width(), 0.0f);
            }
            if (z4 && !z2) {
                rectF.offset(0.0f, rectF.height());
            }
        }
    }

    public final boolean l(zbb zbbVar) {
        if (zbbVar.K) {
            ArrayList arrayList = this.h;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                zbb zbbVar2 = ((tl2) obj).n;
                if (zbbVar2 != null && zbbVar2.K && zbbVar2.P > 0.0f) {
                    zbbVar.P = 0.0f;
                    break;
                }
            }
        }
        tl2 tl2Var = this.r;
        if (tl2Var != null) {
            tl2Var.a(zbbVar);
        }
        q();
        requestLayout();
        if (this.r != null) {
            return false;
        }
        return true;
    }

    public final void m(long j, boolean z) {
        if (this.o0) {
            long k = Utilities.k(j, getDuration(), 0L);
            if (!this.r0) {
                this.v0 = k;
            }
            this.p0 = System.currentTimeMillis() - k;
            this.q0 = z;
            if (this.o0) {
                ql2 ql2Var = this.x0;
                hl.r(ql2Var);
                ql2Var.run();
            }
        }
    }

    public final void n(zbb zbbVar) {
        if (zbbVar != null && zbbVar.T != null) {
            o(zbbVar.S);
            int i = 0;
            while (true) {
                ArrayList arrayList = this.h;
                if (i < arrayList.size()) {
                    ((tl2) arrayList.get(i)).a((zbb) zbbVar.T.get(i));
                    i++;
                } else {
                    return;
                }
            }
        } else {
            b();
        }
    }

    public final void o(kl2 kl2Var) {
        jl2 jl2Var;
        tl2 tl2Var;
        if (kl2Var == null) {
            kl2Var = new kl2(".");
        }
        ArrayList arrayList = kl2Var.e;
        this.f = kl2Var;
        ql2 ql2Var = this.I;
        hl.r(ql2Var);
        int i = 0;
        while (true) {
            int size = arrayList.size();
            ArrayList arrayList2 = this.h;
            if (i < Math.max(size, arrayList2.size())) {
                if (i < arrayList.size()) {
                    jl2Var = (jl2) arrayList.get(i);
                } else {
                    jl2Var = null;
                }
                if (i < arrayList2.size()) {
                    tl2Var = (tl2) arrayList2.get(i);
                } else {
                    tl2Var = null;
                }
                if (tl2Var == null && jl2Var != null) {
                    tl2 tl2Var2 = new tl2(this);
                    if (this.l0) {
                        tl2Var2.c.I();
                    }
                    tl2Var2.b(jl2Var, true);
                    arrayList2.add(tl2Var2);
                } else if (jl2Var != null) {
                    tl2Var.b(jl2Var, true);
                } else if (tl2Var != null) {
                    this.n.add(tl2Var);
                    arrayList2.remove(tl2Var);
                    tl2Var.b(null, true);
                    i--;
                }
                i++;
            } else {
                q();
                invalidate();
                hl.e3(ql2Var, 360L);
                return;
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                ((tl2) arrayList.get(i)).c.I();
                i++;
            } else {
                this.l0 = true;
                return;
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                ((tl2) arrayList.get(i)).c.K();
                i++;
            } else {
                this.l0 = false;
                hl.r(this.x0);
                return;
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        tl2 tl2Var;
        zbb zbbVar;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt == this.d) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            } else {
                int i6 = 0;
                while (true) {
                    ArrayList arrayList = this.h;
                    if (i6 < arrayList.size()) {
                        if (childAt == ((tl2) arrayList.get(i6)).e) {
                            tl2Var = (tl2) arrayList.get(i6);
                            break;
                        }
                        i6++;
                    } else {
                        tl2Var = null;
                        break;
                    }
                }
                if (tl2Var != null && (zbbVar = tl2Var.n) != null && (i3 = zbbVar.k0) > 0 && (i4 = zbbVar.l0) > 0) {
                    if (zbbVar.Q % 90 == 1) {
                        i4 = i3;
                        i3 = i4;
                    }
                    float f = i3;
                    float f2 = i4;
                    float min = Math.min(1.0f, Math.max(f / size, f2 / size2));
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((int) (f * min), 1073741824), View.MeasureSpec.makeMeasureSpec((int) (f2 * min), 1073741824));
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                }
            }
        }
    }

    public final void p() {
        boolean z;
        CameraView cameraView = this.d;
        boolean z2 = false;
        if (cameraView != null && this.V) {
            z = true;
        } else {
            z = false;
        }
        if (this.e != null) {
            z2 = true;
        }
        if (z == z2) {
            return;
        }
        if (z) {
            this.e = cameraView.getBlurRenderNode();
        } else {
            this.e = null;
        }
    }

    public final void q() {
        ArrayList arrayList;
        boolean z;
        this.r = null;
        this.s = null;
        int i = 0;
        while (true) {
            arrayList = this.h;
            if (i >= arrayList.size()) {
                break;
            }
            tl2 tl2Var = (tl2) arrayList.get(i);
            if (tl2Var.n == null) {
                if (this.r == null) {
                    this.r = tl2Var;
                } else {
                    this.s = tl2Var;
                    break;
                }
            }
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            tl2 tl2Var2 = (tl2) arrayList.get(i2);
            if (tl2Var2 == this.r) {
                z = true;
            } else {
                z = false;
            }
            tl2Var2.m = z;
        }
    }

    public void setCameraNeedsBlur(boolean z) {
        if (this.V == z) {
            return;
        }
        this.V = z;
        p();
    }

    public void setCameraThumb(Drawable drawable) {
        this.S = drawable;
        invalidate();
    }

    public void setCameraThumbVisible(boolean z) {
        this.T = z;
        invalidate();
    }

    public void setCameraView(CameraView cameraView) {
        CameraView cameraView2 = this.d;
        if (cameraView2 != cameraView && cameraView2 != null) {
            cameraView2.unlistenDraw(new ql2(this, (byte) 1));
            hl.C2(this.d);
            this.d = null;
            p();
        }
        this.d = cameraView;
        if (cameraView != null) {
            addView(cameraView, rwe.e(-1, -1, 119));
        }
        CameraView cameraView3 = this.d;
        if (cameraView3 != null) {
            cameraView3.unlistenDraw(new ql2(this, (byte) 1));
        }
        this.d = cameraView;
        if (cameraView != null) {
            cameraView.listenDraw(new ql2(this, (byte) 1));
        }
        p();
        invalidate();
    }

    public void setCancelGestures(Runnable runnable) {
        this.m0 = runnable;
    }

    public void setMuted(boolean z) {
        if (this.w0 == z) {
            return;
        }
        this.w0 = z;
    }

    public void setOnCameraThumbClick(Runnable runnable) {
        this.U = runnable;
    }

    public void setPlaying(boolean z) {
        boolean z2 = this.u0;
        this.u0 = true;
        if (this.r0 != z) {
            this.r0 = z;
            if (!z) {
                this.v0 = getPosition();
            } else if (z2) {
                m(this.v0, false);
            } else {
                this.q0 = false;
            }
            if (this.o0) {
                ql2 ql2Var = this.x0;
                hl.r(ql2Var);
                ql2Var.run();
            }
        }
    }

    public void setPreview(boolean z) {
        if (this.o0 != z) {
            this.o0 = z;
            ArrayList arrayList = this.h;
            int i = 0;
            if (z) {
                tl0 tl0Var = this.H;
                if (tl0Var != null) {
                    tl0Var.d();
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((tl2) arrayList.get(i2)).a = i2;
                }
            }
            this.q0 = false;
            this.v0 = 0L;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                tl2 tl2Var = (tl2) obj;
                sl2 sl2Var = tl2Var.d;
                if (sl2Var != null) {
                    sl2Var.setAudioEnabled(z, true);
                    if (z && !this.r0) {
                        tl2Var.d.pause();
                    } else {
                        tl2Var.d.play();
                    }
                }
            }
            ql2 ql2Var = this.x0;
            hl.r(ql2Var);
            if (z) {
                this.p0 = System.currentTimeMillis();
                hl.e3(ql2Var, 1000.0f / hl.r);
            }
        }
    }

    public void setPreviewView(zp8 zp8Var) {
        this.t0 = zp8Var;
    }

    public void setResetState(Runnable runnable) {
        this.n0 = runnable;
    }

    @Override
    public void setScrimHidden(boolean z) {
        se4.a(this, z);
    }

    public void setTimelineView(hwb hwbVar) {
        this.s0 = hwbVar;
    }
}
