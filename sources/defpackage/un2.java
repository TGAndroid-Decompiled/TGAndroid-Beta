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
public abstract class un2 extends FrameLayout implements f16 {
    public final int E;
    public final LinearGradient F;
    public final Matrix G;
    public final an0 H;
    public final qn2 I;
    public final gn J;
    public final gn[] K;
    public final gn L;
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
    public final n83 b;
    public float b0;
    public final p99 c;
    public float c0;
    public CameraView d;
    public float d0;
    public Object e;
    public float e0;
    public kn2 f;
    public boolean f0;
    public boolean g0;
    public final ArrayList h;
    public tn2 h0;
    public tn2 i0;
    public qn2 j0;
    public tn2 k0;
    public boolean l0;
    public Runnable m0;
    public final ArrayList n;
    public Runnable n0;
    public boolean o0;
    public long p0;
    public boolean q0;
    public tn2 r;
    public boolean r0;
    public tn2 s;
    public m5c s0;
    public cx8 t0;
    public boolean u0;
    public long v0;
    public final Paint w;
    public boolean w0;
    private final Path x;
    public final qn2 x0;
    public final float[] y;

    public un2(Activity activity, an0 an0Var, FrameLayout frameLayout, n83 n83Var) {
        super(activity);
        this.c = new p99(new qn2(this, (byte) 1));
        this.f = new kn2(".");
        ArrayList arrayList = new ArrayList();
        this.h = arrayList;
        this.n = new ArrayList();
        Paint paint = new Paint(1);
        this.w = paint;
        this.x = new Path();
        this.y = new float[8];
        this.I = new qn2(this, (byte) 2);
        a73 a73Var = a73.h;
        this.J = new gn(this, 0L, 320L, a73Var);
        this.K = new gn[]{new gn(this, 0L, 320L, a73Var), new gn(this, 0L, 320L, a73Var), new gn(this, 0L, 320L, a73Var), new gn(this, 0L, 320L, a73Var), new gn(this, 0L, 320L, a73Var)};
        this.L = new gn(this, 0L, 320L, a73Var);
        this.M = new float[5];
        this.N = new float[5];
        this.Q = new RectF();
        this.R = new Path();
        this.T = true;
        this.r0 = true;
        this.u0 = true;
        this.x0 = new qn2(this, (byte) 3);
        this.H = an0Var;
        this.a = frameLayout;
        this.b = n83Var;
        setBackgroundColor(-14737633);
        tn2 tn2Var = new tn2(this);
        tn2Var.b((jn2) this.f.e.get(0), false);
        tn2Var.m = true;
        if (this.l0) {
            tn2Var.c.H();
        }
        arrayList.add(tn2Var);
        this.r = tn2Var;
        this.s = null;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setStrokeWidth(bm.M(8.0f));
        int M = bm.M(300.0f);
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
            canvas.drawColor(p0c.p1(drawable.getAlpha() * f, -16777216));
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
        qn2 qn2Var = this.j0;
        if (qn2Var != null) {
            bm.r(qn2Var);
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
            ((tn2) obj).a(null);
        }
        q();
    }

    public final void d(android.graphics.Canvas r8, android.graphics.RectF r9, defpackage.tn2 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.un2.d(android.graphics.Canvas, android.graphics.RectF, tn2):void");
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
        an0 an0Var;
        float f5;
        float f6;
        float f7;
        float f8;
        tn2 tn2Var;
        float f9;
        int i;
        if (this.O != null && Build.VERSION.SDK_INT >= 29 && canvas.isHardwareAccelerated()) {
            RenderNode f10 = yn0.f(this.O);
            f10.setPosition(0, 0, getWidth(), getHeight());
            recordingCanvas = f10.beginRecording();
        } else {
            recordingCanvas = canvas;
        }
        super.dispatchDraw(recordingCanvas);
        boolean i2 = i();
        gn gnVar = this.J;
        gn[] gnVarArr = this.K;
        float f11 = 0.0f;
        if (!i2 && !this.g0 && !this.f0) {
            float f12 = gnVar.c;
            kn2 kn2Var = this.f;
            if (f12 == kn2Var.c && gnVarArr[0].c == kn2Var.d[0]) {
                p99 p99Var = this.c;
                if (!p99Var.b && p99Var.d.c <= 0.0f) {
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
        float e = this.L.e(this.f0);
        float f13 = gnVar.f(false, this.f.c);
        int i3 = 0;
        while (true) {
            d = f13;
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
            if (i5 >= gnVarArr.length) {
                break;
            }
            gnVarArr[i5].f(false, 1.0f);
            i5++;
        }
        int i6 = 0;
        boolean z = false;
        float f14 = 0.0f;
        while (true) {
            arrayList = this.h;
            f2 = f;
            int size = arrayList.size();
            f3 = f11;
            rectF = this.Q;
            if (i6 >= size) {
                break;
            }
            tn2 tn2Var2 = (tn2) arrayList.get(i6);
            jn2 jn2Var = tn2Var2.h;
            int i7 = jn2Var.c;
            float f15 = e;
            int i8 = jn2Var.b;
            float f16 = f13;
            gn[] gnVarArr2 = gnVarArr;
            float f17 = gnVarArr[i7].f(false, jn2Var.a.d[i7]);
            if (!this.g0 && !this.f0) {
                i = i7;
                rectF.set((getMeasuredWidth() / f17) * i8, (getMeasuredHeight() / f16) * i7, (getMeasuredWidth() / f17) * (i8 + 1), (getMeasuredHeight() / f16) * (i + 1));
            } else {
                i = i7;
                bm.Z1(tn2Var2.l, tn2Var2.j, tn2Var2.k, rectF);
            }
            fArr2[i] = Math.min(fArr2[i], rectF.left);
            fArr[i] = Math.max(fArr[i], rectF.right);
            f14 = Math.max(f14, rectF.bottom);
            if (f15 <= f3 || tn2Var2 != this.i0) {
                if (this.o0 && tn2Var2.d != null) {
                    z = true;
                }
                d(recordingCanvas, rectF, tn2Var2);
            }
            i6++;
            f = f2;
            f11 = f3;
            e = f15;
            f13 = f16;
            gnVarArr = gnVarArr2;
        }
        float f18 = e;
        float f19 = f13;
        gn[] gnVarArr3 = gnVarArr;
        int i9 = 0;
        while (true) {
            ArrayList arrayList2 = this.n;
            if (i9 >= arrayList2.size()) {
                break;
            }
            tn2 tn2Var3 = (tn2) arrayList2.get(i9);
            jn2 jn2Var2 = tn2Var3.h;
            int i10 = jn2Var2.c;
            int i11 = jn2Var2.b;
            gn gnVar2 = gnVarArr3[i10];
            int[] iArr = this.f.d;
            int i12 = i9;
            if (i10 >= iArr.length) {
                f9 = f2;
            } else {
                f9 = iArr[i10];
            }
            float f20 = gnVar2.f(false, f9);
            rectF.set((getMeasuredWidth() / f20) * i11, (getMeasuredHeight() / f19) * i10, (getMeasuredWidth() / f20) * (i11 + 1), (i10 + 1) * (getMeasuredHeight() / f19));
            fArr2[i10] = Math.min(fArr2[i10], rectF.left);
            fArr[i10] = Math.max(fArr[i10], rectF.right);
            f14 = Math.max(f14, rectF.bottom);
            if (this.o0 && tn2Var3.d != null) {
                z = true;
            }
            d(recordingCanvas, rectF, tn2Var3);
            i9 = i12 + 1;
        }
        if (!this.f0) {
            int i13 = 0;
            while (i13 < Math.ceil(d)) {
                if (fArr2[i13] >= f3) {
                    rectF.set(f3, (getMeasuredHeight() / f19) * i13, fArr2[i13], (getMeasuredHeight() / f19) * (i13 + 1));
                    d(recordingCanvas, rectF, null);
                }
                if (fArr[i13] < getMeasuredWidth()) {
                    rectF.set(fArr[i13], (getMeasuredHeight() / f19) * i13, getMeasuredWidth(), (getMeasuredHeight() / f19) * (i13 + 1));
                    d(recordingCanvas, rectF, null);
                }
                i13++;
                f3 = 0.0f;
            }
            if (f14 < getMeasuredHeight()) {
                f4 = 0.0f;
                rectF.set(0.0f, f14, getMeasuredWidth(), getMeasuredHeight());
                d(recordingCanvas, rectF, null);
            } else {
                f4 = 0.0f;
            }
        } else {
            f4 = f3;
        }
        if (f18 > f4 && (tn2Var = this.i0) != null) {
            jn2 jn2Var3 = tn2Var.h;
            int i14 = jn2Var3.c;
            int i15 = jn2Var3.b;
            float f21 = gnVarArr3[i14].f(false, this.f.d[i14]);
            if (this.f0) {
                bm.Z1(tn2Var.l, tn2Var.j, tn2Var.k, rectF);
            } else {
                rectF.set((getMeasuredWidth() / f21) * i15, (getMeasuredHeight() / f19) * i14, (getMeasuredWidth() / f21) * (i15 + 1), (getMeasuredHeight() / f19) * (i14 + 1));
            }
            recordingCanvas.save();
            recordingCanvas.translate(bm.V1(this.b0, this.d0, tn2Var.l) * f18, bm.V1(this.c0, this.e0, tn2Var.l) * f18);
            d(recordingCanvas, rectF, tn2Var);
            recordingCanvas.restore();
        }
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            tn2 tn2Var4 = (tn2) arrayList.get(i16);
            jn2 jn2Var4 = tn2Var4.h;
            float f22 = tn2Var4.b.f(false, 0.0f);
            if (f22 > 0.0f) {
                int i17 = jn2Var4.c;
                int i18 = jn2Var4.c;
                int i19 = jn2Var4.b;
                float f23 = gnVarArr3[i17].f(false, jn2Var4.a.d[i17]);
                if (!this.g0 && !this.f0) {
                    rectF.set((getMeasuredWidth() / f23) * i19, (getMeasuredHeight() / f19) * i18, (getMeasuredWidth() / f23) * (i19 + 1), (getMeasuredHeight() / f19) * (i18 + 1));
                } else {
                    bm.Z1(tn2Var4.l, tn2Var4.j, tn2Var4.k, rectF);
                }
                RectF rectF2 = bm.P;
                rectF2.set(rectF);
                rectF2.inset(bm.M(4.0f), bm.M(4.0f));
                Matrix matrix = this.G;
                matrix.reset();
                float f24 = rectF.left;
                int i20 = this.E;
                matrix.postTranslate(bm.V1(((float) Math.sqrt((i20 * i20) << 1)) * (-1.4f), (float) Math.sqrt((rectF.height() * rectF.height()) + (rectF.width() * rectF.width())), f2 - f22) + f24, 0.0f);
                matrix.postRotate(-25.0f);
                this.F.setLocalMatrix(matrix);
                Paint paint = this.w;
                paint.setAlpha(255);
                this.x.rewind();
                jn2 jn2Var5 = tn2Var4.h;
                if (jn2Var5.b == 0 && jn2Var5.c == 0) {
                    f5 = bm.M(8.0f);
                } else {
                    f5 = 0.0f;
                }
                float[] fArr3 = this.y;
                fArr3[1] = f5;
                fArr3[0] = f5;
                jn2 jn2Var6 = tn2Var4.h;
                if (jn2Var6.b == jn2Var6.a.b - 1 && jn2Var6.c == 0) {
                    f6 = bm.M(8.0f);
                } else {
                    f6 = 0.0f;
                }
                fArr3[2] = f6;
                fArr3[1] = f6;
                jn2 jn2Var7 = tn2Var4.h;
                int i21 = jn2Var7.b;
                kn2 kn2Var2 = jn2Var7.a;
                if (i21 == kn2Var2.b - 1 && jn2Var7.c == kn2Var2.c - 1) {
                    f7 = bm.M(8.0f);
                } else {
                    f7 = 0.0f;
                }
                fArr3[4] = f7;
                fArr3[3] = f7;
                jn2 jn2Var8 = tn2Var4.h;
                if (jn2Var8.b == 0 && jn2Var8.c == jn2Var8.a.c - 1) {
                    f8 = bm.M(8.0f);
                } else {
                    f8 = 0.0f;
                }
                fArr3[6] = f8;
                fArr3[5] = f8;
                this.x.addRoundRect(rectF2, fArr3, Path.Direction.CW);
                recordingCanvas.drawPath(this.x, paint);
            }
        }
        if (z && (an0Var = this.H) != null) {
            an0Var.d();
        }
        h(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.un2.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.d && bm.n0) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void e(RectF rectF) {
        tn2 tn2Var = this.k0;
        if (tn2Var != null) {
            jn2 jn2Var = tn2Var.h;
            kn2 kn2Var = jn2Var.a;
            int i = jn2Var.b;
            int i2 = jn2Var.c;
            float f = kn2Var.c;
            float f2 = this.K[i2].f(false, kn2Var.d[i2]);
            rectF.set((getMeasuredWidth() / f2) * i, (getMeasuredHeight() / f) * i2, (getMeasuredWidth() / f2) * (i + 1), (getMeasuredHeight() / f) * (i2 + 1));
            return;
        }
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override
    public final void f(Canvas canvas, float f) {
        tn2 tn2Var = this.k0;
        if (tn2Var != null) {
            jn2 jn2Var = tn2Var.h;
            kn2 kn2Var = jn2Var.a;
            int i = jn2Var.b;
            int i2 = jn2Var.c;
            float f2 = kn2Var.c;
            float f3 = this.K[i2].f(false, kn2Var.d[i2]);
            float measuredWidth = (getMeasuredWidth() / f3) * i;
            float measuredHeight = (getMeasuredHeight() / f2) * i2;
            float measuredWidth2 = (getMeasuredWidth() / f3) * (i + 1);
            float measuredHeight2 = (getMeasuredHeight() / f2) * (i2 + 1);
            RectF rectF = this.Q;
            rectF.set(measuredWidth, measuredHeight, measuredWidth2, measuredHeight2);
            d(canvas, rectF, this.k0);
        }
    }

    public final void g(float f, Canvas canvas, RectF rectF, View view) {
        p99 p99Var;
        TextureView textureView;
        Bitmap bitmap;
        if (view != null) {
            float max = Math.max(rectF.width() / view.getWidth(), rectF.height() / view.getHeight());
            canvas.save();
            canvas.translate(rectF.centerX(), rectF.centerY());
            canvas.clipRect((-rectF.width()) / 2.0f, (-rectF.height()) / 2.0f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            canvas.scale(max, max);
            canvas.translate((-view.getWidth()) / 2.0f, (-view.getHeight()) / 2.0f);
            if (bm.n0) {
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
                canvas.drawColor(p0c.p1(view.getAlpha() * f, -16777216));
            }
            canvas.restore();
            if (view == this.d && (p99Var = this.c) != null) {
                p99Var.a(canvas, rectF);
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
            renderNode.setRenderEffect(RenderEffect.createBlurEffect(bm.M(32.0f), bm.M(32.0f), tileMode));
        }
        return this.P;
    }

    public ArrayList<hkb> getContent() {
        ArrayList<hkb> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            hkb hkbVar = ((tn2) obj).n;
            if (hkbVar != null) {
                arrayList.add(hkbVar);
            }
        }
        return arrayList;
    }

    public tn2 getCurrent() {
        return this.r;
    }

    public long getDuration() {
        tn2 mainPart;
        hkb hkbVar;
        if (!this.o0 || (mainPart = getMainPart()) == null || (hkbVar = mainPart.n) == null) {
            return 1L;
        }
        return Math.max(Math.min((hkbVar.W - hkbVar.V) * ((float) hkbVar.h0), 59500L), 1L);
    }

    public int getFilledCount() {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                if (((tn2) arrayList.get(i)).n != null) {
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

    public kn2 getLayout() {
        return this.f;
    }

    public tn2 getMainPart() {
        tn2 tn2Var = null;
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
            tn2 tn2Var2 = (tn2) obj;
            hkb hkbVar = tn2Var2.n;
            if (hkbVar != null && hkbVar.K) {
                long j2 = hkbVar.h0;
                sn2 sn2Var = tn2Var2.d;
                if (sn2Var != null && sn2Var.getDuration() > 0) {
                    j2 = tn2Var2.d.getDuration();
                }
                if (j2 > j) {
                    tn2Var = tn2Var2;
                    j = j2;
                }
            }
        }
        return tn2Var;
    }

    public tn2 getNext() {
        return this.s;
    }

    public ArrayList<Integer> getOrder() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.h;
            if (i < arrayList2.size()) {
                i = ho4.g(((tn2) arrayList2.get(i)).a, i, 1, arrayList);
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
        tn2 mainPart = getMainPart();
        if (mainPart != null) {
            hkb hkbVar = mainPart.n;
            j = hkbVar.X + (hkbVar.V * ((float) hkbVar.h0));
        }
        return getPosition() + j;
    }

    public int getTotalCount() {
        return this.h.size();
    }

    public final void h(Canvas canvas) {
        if (this.O != null && Build.VERSION.SDK_INT >= 29 && canvas.isHardwareAccelerated()) {
            RenderNode f = yn0.f(this.O);
            f.endRecording();
            canvas.drawRenderNode(f);
            Object obj = this.P;
            if (obj != null) {
                RenderNode f2 = yn0.f(obj);
                f2.setPosition(0, 0, getWidth(), getHeight());
                f2.beginRecording().drawRenderNode(f);
                f2.endRecording();
            }
        }
    }

    public final boolean i() {
        if (this.f.e.size() > 1) {
            return true;
        }
        return false;
    }

    public final void j(RectF rectF, jn2 jn2Var) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            Point point = bm.q;
            measuredWidth = point.x;
            measuredHeight = point.y;
        }
        kn2 kn2Var = jn2Var.a;
        int[] iArr = kn2Var.d;
        int i = jn2Var.c;
        float f = measuredWidth / iArr[i];
        int i2 = jn2Var.b;
        float f2 = measuredHeight / kn2Var.c;
        rectF.set(i2 * f, i * f2, f * (i2 + 1), f2 * (i + 1));
    }

    public final void k(RectF rectF, jn2 jn2Var) {
        boolean z;
        boolean z2;
        boolean z3;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            Point point = bm.q;
            int i = point.x;
            measuredHeight = point.y;
            measuredWidth = i;
        }
        j(rectF, jn2Var);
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

    public final boolean l(hkb hkbVar) {
        if (hkbVar.K) {
            ArrayList arrayList = this.h;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                hkb hkbVar2 = ((tn2) obj).n;
                if (hkbVar2 != null && hkbVar2.K && hkbVar2.P > 0.0f) {
                    hkbVar.P = 0.0f;
                    break;
                }
            }
        }
        tn2 tn2Var = this.r;
        if (tn2Var != null) {
            tn2Var.a(hkbVar);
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
                qn2 qn2Var = this.x0;
                bm.r(qn2Var);
                qn2Var.run();
            }
        }
    }

    public final void n(hkb hkbVar) {
        if (hkbVar != null && hkbVar.T != null) {
            o(hkbVar.S);
            int i = 0;
            while (true) {
                ArrayList arrayList = this.h;
                if (i < arrayList.size()) {
                    ((tn2) arrayList.get(i)).a((hkb) hkbVar.T.get(i));
                    i++;
                } else {
                    return;
                }
            }
        } else {
            b();
        }
    }

    public final void o(kn2 kn2Var) {
        jn2 jn2Var;
        tn2 tn2Var;
        if (kn2Var == null) {
            kn2Var = new kn2(".");
        }
        ArrayList arrayList = kn2Var.e;
        this.f = kn2Var;
        qn2 qn2Var = this.I;
        bm.r(qn2Var);
        int i = 0;
        while (true) {
            int size = arrayList.size();
            ArrayList arrayList2 = this.h;
            if (i < Math.max(size, arrayList2.size())) {
                if (i < arrayList.size()) {
                    jn2Var = (jn2) arrayList.get(i);
                } else {
                    jn2Var = null;
                }
                if (i < arrayList2.size()) {
                    tn2Var = (tn2) arrayList2.get(i);
                } else {
                    tn2Var = null;
                }
                if (tn2Var == null && jn2Var != null) {
                    tn2 tn2Var2 = new tn2(this);
                    if (this.l0) {
                        tn2Var2.c.H();
                    }
                    tn2Var2.b(jn2Var, true);
                    arrayList2.add(tn2Var2);
                } else if (jn2Var != null) {
                    tn2Var.b(jn2Var, true);
                } else if (tn2Var != null) {
                    this.n.add(tn2Var);
                    arrayList2.remove(tn2Var);
                    tn2Var.b(null, true);
                    i--;
                }
                i++;
            } else {
                q();
                invalidate();
                bm.h3(qn2Var, 360L);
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
                ((tn2) arrayList.get(i)).c.H();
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
                ((tn2) arrayList.get(i)).c.J();
                i++;
            } else {
                this.l0 = false;
                bm.r(this.x0);
                return;
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        tn2 tn2Var;
        hkb hkbVar;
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
                        if (childAt == ((tn2) arrayList.get(i6)).e) {
                            tn2Var = (tn2) arrayList.get(i6);
                            break;
                        }
                        i6++;
                    } else {
                        tn2Var = null;
                        break;
                    }
                }
                if (tn2Var != null && (hkbVar = tn2Var.n) != null && (i3 = hkbVar.k0) > 0 && (i4 = hkbVar.l0) > 0) {
                    if (hkbVar.Q % 90 == 1) {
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
            tn2 tn2Var = (tn2) arrayList.get(i);
            if (tn2Var.n == null) {
                if (this.r == null) {
                    this.r = tn2Var;
                } else {
                    this.s = tn2Var;
                    break;
                }
            }
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            tn2 tn2Var2 = (tn2) arrayList.get(i2);
            if (tn2Var2 == this.r) {
                z = true;
            } else {
                z = false;
            }
            tn2Var2.m = z;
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
            cameraView2.unlistenDraw(new qn2(this, (byte) 1));
            bm.F2(this.d);
            this.d = null;
            p();
        }
        this.d = cameraView;
        if (cameraView != null) {
            addView(cameraView, n6f.e(-1, -1, 119));
        }
        CameraView cameraView3 = this.d;
        if (cameraView3 != null) {
            cameraView3.unlistenDraw(new qn2(this, (byte) 1));
        }
        this.d = cameraView;
        if (cameraView != null) {
            cameraView.listenDraw(new qn2(this, (byte) 1));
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
                qn2 qn2Var = this.x0;
                bm.r(qn2Var);
                qn2Var.run();
            }
        }
    }

    public void setPreview(boolean z) {
        if (this.o0 != z) {
            this.o0 = z;
            ArrayList arrayList = this.h;
            int i = 0;
            if (z) {
                an0 an0Var = this.H;
                if (an0Var != null) {
                    an0Var.d();
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((tn2) arrayList.get(i2)).a = i2;
                }
            }
            this.q0 = false;
            this.v0 = 0L;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                tn2 tn2Var = (tn2) obj;
                sn2 sn2Var = tn2Var.d;
                if (sn2Var != null) {
                    sn2Var.setAudioEnabled(z, true);
                    if (z && !this.r0) {
                        tn2Var.d.pause();
                    } else {
                        tn2Var.d.play();
                    }
                }
            }
            qn2 qn2Var = this.x0;
            bm.r(qn2Var);
            if (z) {
                this.p0 = System.currentTimeMillis();
                bm.h3(qn2Var, 1000.0f / bm.r);
            }
        }
    }

    public void setPreviewView(cx8 cx8Var) {
        this.t0 = cx8Var;
    }

    public void setResetState(Runnable runnable) {
        this.n0 = runnable;
    }

    @Override
    public void setScrimHidden(boolean z) {
        ho4.a(this, z);
    }

    public void setTimelineView(m5c m5cVar) {
        this.s0 = m5cVar;
    }
}
