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
public abstract class fn2 extends FrameLayout implements ry5 {
    public final int E;
    public final LinearGradient F;
    public final Matrix G;
    public final wm0 H;
    public final bn2 I;
    public final zm J;
    public final zm[] K;
    public final zm L;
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
    public final b83 b;
    public float b0;
    public final q59 c;
    public float c0;
    public CameraView d;
    public float d0;
    public Object e;
    public float e0;
    public vm2 f;
    public boolean f0;
    public boolean g0;
    public final ArrayList h;
    public en2 h0;
    public en2 i0;
    public bn2 j0;
    public en2 k0;
    public boolean l0;
    public Runnable m0;
    public final ArrayList n;
    public Runnable n0;
    public boolean o0;
    public long p0;
    public boolean q0;
    public en2 r;
    public boolean r0;
    public en2 s;
    public e0c s0;
    public jt8 t0;
    public boolean u0;
    public long v0;
    public final Paint w;
    public boolean w0;
    private final Path x;
    public final bn2 x0;
    public final float[] y;

    public fn2(Activity activity, wm0 wm0Var, FrameLayout frameLayout, b83 b83Var) {
        super(activity);
        this.c = new q59(new bn2(this, (byte) 1));
        this.f = new vm2(".");
        ArrayList arrayList = new ArrayList();
        this.h = arrayList;
        this.n = new ArrayList();
        Paint paint = new Paint(1);
        this.w = paint;
        this.x = new Path();
        this.y = new float[8];
        this.I = new bn2(this, (byte) 2);
        n63 n63Var = n63.h;
        this.J = new zm(this, 0L, 320L, n63Var);
        this.K = new zm[]{new zm(this, 0L, 320L, n63Var), new zm(this, 0L, 320L, n63Var), new zm(this, 0L, 320L, n63Var), new zm(this, 0L, 320L, n63Var), new zm(this, 0L, 320L, n63Var)};
        this.L = new zm(this, 0L, 320L, n63Var);
        this.M = new float[5];
        this.N = new float[5];
        this.Q = new RectF();
        this.R = new Path();
        this.T = true;
        this.r0 = true;
        this.u0 = true;
        this.x0 = new bn2(this, (byte) 3);
        this.H = wm0Var;
        this.a = frameLayout;
        this.b = b83Var;
        setBackgroundColor(-14737633);
        en2 en2Var = new en2(this);
        en2Var.b((um2) this.f.e.get(0), false);
        en2Var.m = true;
        if (this.l0) {
            en2Var.c.I();
        }
        arrayList.add(en2Var);
        this.r = en2Var;
        this.s = null;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setStrokeWidth(ul.M(8.0f));
        int M = ul.M(300.0f);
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
            canvas.drawColor(svb.r1(drawable.getAlpha() * f, -16777216));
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
        bn2 bn2Var = this.j0;
        if (bn2Var != null) {
            ul.r(bn2Var);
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
            ((en2) obj).a(null);
        }
        q();
    }

    @Override
    public final void d(RectF rectF) {
        en2 en2Var = this.k0;
        if (en2Var != null) {
            um2 um2Var = en2Var.h;
            vm2 vm2Var = um2Var.a;
            int i = um2Var.b;
            int i2 = um2Var.c;
            float f = vm2Var.c;
            float e = this.K[i2].e(false, vm2Var.d[i2]);
            rectF.set((getMeasuredWidth() / e) * i, (getMeasuredHeight() / f) * i2, (getMeasuredWidth() / e) * (i + 1), (getMeasuredHeight() / f) * (i2 + 1));
            return;
        }
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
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
        wm0 wm0Var;
        float f5;
        float f6;
        float f7;
        float f8;
        en2 en2Var;
        float f9;
        int i;
        if (this.O != null && Build.VERSION.SDK_INT >= 29 && canvas.isHardwareAccelerated()) {
            RenderNode f10 = un0.f(this.O);
            f10.setPosition(0, 0, getWidth(), getHeight());
            recordingCanvas = f10.beginRecording();
        } else {
            recordingCanvas = canvas;
        }
        super.dispatchDraw(recordingCanvas);
        boolean i2 = i();
        zm zmVar = this.J;
        zm[] zmVarArr = this.K;
        float f11 = 0.0f;
        if (!i2 && !this.g0 && !this.f0) {
            float f12 = zmVar.c;
            vm2 vm2Var = this.f;
            if (f12 == vm2Var.c && zmVarArr[0].c == vm2Var.d[0]) {
                q59 q59Var = this.c;
                if (!q59Var.b && q59Var.d.c <= 0.0f) {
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
        float e = zmVar.e(false, this.f.c);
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
            if (i5 >= zmVarArr.length) {
                break;
            }
            zmVarArr[i5].e(false, 1.0f);
            i5++;
        }
        int i6 = 0;
        boolean z = false;
        float f13 = 0.0f;
        while (true) {
            arrayList = this.h;
            f2 = f;
            int size = arrayList.size();
            f3 = f11;
            rectF = this.Q;
            if (i6 >= size) {
                break;
            }
            en2 en2Var2 = (en2) arrayList.get(i6);
            um2 um2Var = en2Var2.h;
            int i7 = um2Var.c;
            float f14 = d2;
            int i8 = um2Var.b;
            float f15 = e;
            zm[] zmVarArr2 = zmVarArr;
            float e2 = zmVarArr[i7].e(false, um2Var.a.d[i7]);
            if (!this.g0 && !this.f0) {
                i = i7;
                rectF.set((getMeasuredWidth() / e2) * i8, (getMeasuredHeight() / f15) * i7, (getMeasuredWidth() / e2) * (i8 + 1), (getMeasuredHeight() / f15) * (i + 1));
            } else {
                i = i7;
                ul.X1(en2Var2.l, en2Var2.j, en2Var2.k, rectF);
            }
            fArr2[i] = Math.min(fArr2[i], rectF.left);
            fArr[i] = Math.max(fArr[i], rectF.right);
            f13 = Math.max(f13, rectF.bottom);
            if (f14 <= f3 || en2Var2 != this.i0) {
                if (this.o0 && en2Var2.d != null) {
                    z = true;
                }
                f(recordingCanvas, rectF, en2Var2);
            }
            i6++;
            f = f2;
            f11 = f3;
            d2 = f14;
            e = f15;
            zmVarArr = zmVarArr2;
        }
        float f16 = d2;
        float f17 = e;
        zm[] zmVarArr3 = zmVarArr;
        int i9 = 0;
        while (true) {
            ArrayList arrayList2 = this.n;
            if (i9 >= arrayList2.size()) {
                break;
            }
            en2 en2Var3 = (en2) arrayList2.get(i9);
            um2 um2Var2 = en2Var3.h;
            int i10 = um2Var2.c;
            int i11 = um2Var2.b;
            zm zmVar2 = zmVarArr3[i10];
            int[] iArr = this.f.d;
            int i12 = i9;
            if (i10 >= iArr.length) {
                f9 = f2;
            } else {
                f9 = iArr[i10];
            }
            float e3 = zmVar2.e(false, f9);
            rectF.set((getMeasuredWidth() / e3) * i11, (getMeasuredHeight() / f17) * i10, (getMeasuredWidth() / e3) * (i11 + 1), (i10 + 1) * (getMeasuredHeight() / f17));
            fArr2[i10] = Math.min(fArr2[i10], rectF.left);
            fArr[i10] = Math.max(fArr[i10], rectF.right);
            f13 = Math.max(f13, rectF.bottom);
            if (this.o0 && en2Var3.d != null) {
                z = true;
            }
            f(recordingCanvas, rectF, en2Var3);
            i9 = i12 + 1;
        }
        if (!this.f0) {
            int i13 = 0;
            while (i13 < Math.ceil(d)) {
                if (fArr2[i13] >= f3) {
                    rectF.set(f3, (getMeasuredHeight() / f17) * i13, fArr2[i13], (getMeasuredHeight() / f17) * (i13 + 1));
                    f(recordingCanvas, rectF, null);
                }
                if (fArr[i13] < getMeasuredWidth()) {
                    rectF.set(fArr[i13], (getMeasuredHeight() / f17) * i13, getMeasuredWidth(), (getMeasuredHeight() / f17) * (i13 + 1));
                    f(recordingCanvas, rectF, null);
                }
                i13++;
                f3 = 0.0f;
            }
            if (f13 < getMeasuredHeight()) {
                f4 = 0.0f;
                rectF.set(0.0f, f13, getMeasuredWidth(), getMeasuredHeight());
                f(recordingCanvas, rectF, null);
            } else {
                f4 = 0.0f;
            }
        } else {
            f4 = f3;
        }
        if (f16 > f4 && (en2Var = this.i0) != null) {
            um2 um2Var3 = en2Var.h;
            int i14 = um2Var3.c;
            int i15 = um2Var3.b;
            float e4 = zmVarArr3[i14].e(false, this.f.d[i14]);
            if (this.f0) {
                ul.X1(en2Var.l, en2Var.j, en2Var.k, rectF);
            } else {
                rectF.set((getMeasuredWidth() / e4) * i15, (getMeasuredHeight() / f17) * i14, (getMeasuredWidth() / e4) * (i15 + 1), (getMeasuredHeight() / f17) * (i14 + 1));
            }
            recordingCanvas.save();
            recordingCanvas.translate(ul.T1(this.b0, this.d0, en2Var.l) * f16, ul.T1(this.c0, this.e0, en2Var.l) * f16);
            f(recordingCanvas, rectF, en2Var);
            recordingCanvas.restore();
        }
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            en2 en2Var4 = (en2) arrayList.get(i16);
            um2 um2Var4 = en2Var4.h;
            float e5 = en2Var4.b.e(false, 0.0f);
            if (e5 > 0.0f) {
                int i17 = um2Var4.c;
                int i18 = um2Var4.c;
                int i19 = um2Var4.b;
                float e6 = zmVarArr3[i17].e(false, um2Var4.a.d[i17]);
                if (!this.g0 && !this.f0) {
                    rectF.set((getMeasuredWidth() / e6) * i19, (getMeasuredHeight() / f17) * i18, (getMeasuredWidth() / e6) * (i19 + 1), (getMeasuredHeight() / f17) * (i18 + 1));
                } else {
                    ul.X1(en2Var4.l, en2Var4.j, en2Var4.k, rectF);
                }
                RectF rectF2 = ul.P;
                rectF2.set(rectF);
                rectF2.inset(ul.M(4.0f), ul.M(4.0f));
                Matrix matrix = this.G;
                matrix.reset();
                float f18 = rectF.left;
                int i20 = this.E;
                matrix.postTranslate(ul.T1(((float) Math.sqrt((i20 * i20) << 1)) * (-1.4f), (float) Math.sqrt((rectF.height() * rectF.height()) + (rectF.width() * rectF.width())), f2 - e5) + f18, 0.0f);
                matrix.postRotate(-25.0f);
                this.F.setLocalMatrix(matrix);
                Paint paint = this.w;
                paint.setAlpha(255);
                this.x.rewind();
                um2 um2Var5 = en2Var4.h;
                if (um2Var5.b == 0 && um2Var5.c == 0) {
                    f5 = ul.M(8.0f);
                } else {
                    f5 = 0.0f;
                }
                float[] fArr3 = this.y;
                fArr3[1] = f5;
                fArr3[0] = f5;
                um2 um2Var6 = en2Var4.h;
                if (um2Var6.b == um2Var6.a.b - 1 && um2Var6.c == 0) {
                    f6 = ul.M(8.0f);
                } else {
                    f6 = 0.0f;
                }
                fArr3[2] = f6;
                fArr3[1] = f6;
                um2 um2Var7 = en2Var4.h;
                int i21 = um2Var7.b;
                vm2 vm2Var2 = um2Var7.a;
                if (i21 == vm2Var2.b - 1 && um2Var7.c == vm2Var2.c - 1) {
                    f7 = ul.M(8.0f);
                } else {
                    f7 = 0.0f;
                }
                fArr3[4] = f7;
                fArr3[3] = f7;
                um2 um2Var8 = en2Var4.h;
                if (um2Var8.b == 0 && um2Var8.c == um2Var8.a.c - 1) {
                    f8 = ul.M(8.0f);
                } else {
                    f8 = 0.0f;
                }
                fArr3[6] = f8;
                fArr3[5] = f8;
                this.x.addRoundRect(rectF2, fArr3, Path.Direction.CW);
                recordingCanvas.drawPath(this.x, paint);
            }
        }
        if (z && (wm0Var = this.H) != null) {
            wm0Var.d();
        }
        h(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fn2.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.d && ul.n0) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void e(Canvas canvas, float f) {
        en2 en2Var = this.k0;
        if (en2Var != null) {
            um2 um2Var = en2Var.h;
            vm2 vm2Var = um2Var.a;
            int i = um2Var.b;
            int i2 = um2Var.c;
            float f2 = vm2Var.c;
            float e = this.K[i2].e(false, vm2Var.d[i2]);
            float measuredWidth = (getMeasuredWidth() / e) * i;
            float measuredHeight = (getMeasuredHeight() / f2) * i2;
            float measuredWidth2 = (getMeasuredWidth() / e) * (i + 1);
            float measuredHeight2 = (getMeasuredHeight() / f2) * (i2 + 1);
            RectF rectF = this.Q;
            rectF.set(measuredWidth, measuredHeight, measuredWidth2, measuredHeight2);
            f(canvas, rectF, this.k0);
        }
    }

    public final void f(android.graphics.Canvas r8, android.graphics.RectF r9, defpackage.en2 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fn2.f(android.graphics.Canvas, android.graphics.RectF, en2):void");
    }

    public final void g(float f, Canvas canvas, RectF rectF, View view) {
        q59 q59Var;
        TextureView textureView;
        Bitmap bitmap;
        if (view != null) {
            float max = Math.max(rectF.width() / view.getWidth(), rectF.height() / view.getHeight());
            canvas.save();
            canvas.translate(rectF.centerX(), rectF.centerY());
            canvas.clipRect((-rectF.width()) / 2.0f, (-rectF.height()) / 2.0f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            canvas.scale(max, max);
            canvas.translate((-view.getWidth()) / 2.0f, (-view.getHeight()) / 2.0f);
            if (ul.n0) {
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
                canvas.drawColor(svb.r1(view.getAlpha() * f, -16777216));
            }
            canvas.restore();
            if (view == this.d && (q59Var = this.c) != null) {
                q59Var.a(canvas, rectF);
            }
        }
    }

    public Object getBlurRenderNode() {
        if (this.O == null && Build.VERSION.SDK_INT >= 31) {
            this.O = new RenderNode("CameraViewRenderNode");
            RenderNode renderNode = new RenderNode("CameraViewRenderNodeBlur");
            this.P = renderNode;
            renderNode.setRenderEffect(RenderEffect.createBlurEffect(ul.M(32.0f), ul.M(32.0f), un0.i()));
        }
        return this.P;
    }

    public ArrayList<ufb> getContent() {
        ArrayList<ufb> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ufb ufbVar = ((en2) obj).n;
            if (ufbVar != null) {
                arrayList.add(ufbVar);
            }
        }
        return arrayList;
    }

    public en2 getCurrent() {
        return this.r;
    }

    public long getDuration() {
        en2 mainPart;
        ufb ufbVar;
        if (!this.o0 || (mainPart = getMainPart()) == null || (ufbVar = mainPart.n) == null) {
            return 1L;
        }
        return Math.max(Math.min((ufbVar.W - ufbVar.V) * ((float) ufbVar.h0), 59500L), 1L);
    }

    public int getFilledCount() {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                if (((en2) arrayList.get(i)).n != null) {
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

    public vm2 getLayout() {
        return this.f;
    }

    public en2 getMainPart() {
        en2 en2Var = null;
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
            en2 en2Var2 = (en2) obj;
            ufb ufbVar = en2Var2.n;
            if (ufbVar != null && ufbVar.K) {
                long j2 = ufbVar.h0;
                dn2 dn2Var = en2Var2.d;
                if (dn2Var != null && dn2Var.getDuration() > 0) {
                    j2 = en2Var2.d.getDuration();
                }
                if (j2 > j) {
                    en2Var = en2Var2;
                    j = j2;
                }
            }
        }
        return en2Var;
    }

    public en2 getNext() {
        return this.s;
    }

    public ArrayList<Integer> getOrder() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.h;
            if (i < arrayList2.size()) {
                i = xg4.g(((en2) arrayList2.get(i)).a, i, 1, arrayList);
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
        en2 mainPart = getMainPart();
        if (mainPart != null) {
            ufb ufbVar = mainPart.n;
            j = ufbVar.X + (ufbVar.V * ((float) ufbVar.h0));
        }
        return getPosition() + j;
    }

    public int getTotalCount() {
        return this.h.size();
    }

    public final void h(Canvas canvas) {
        if (this.O != null && Build.VERSION.SDK_INT >= 29 && canvas.isHardwareAccelerated()) {
            RenderNode f = un0.f(this.O);
            f.endRecording();
            canvas.drawRenderNode(f);
            Object obj = this.P;
            if (obj != null) {
                RenderNode f2 = un0.f(obj);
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

    public final void j(RectF rectF, um2 um2Var) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            Point point = ul.q;
            measuredWidth = point.x;
            measuredHeight = point.y;
        }
        vm2 vm2Var = um2Var.a;
        int[] iArr = vm2Var.d;
        int i = um2Var.c;
        float f = measuredWidth / iArr[i];
        int i2 = um2Var.b;
        float f2 = measuredHeight / vm2Var.c;
        rectF.set(i2 * f, i * f2, f * (i2 + 1), f2 * (i + 1));
    }

    public final void k(RectF rectF, um2 um2Var) {
        boolean z;
        boolean z2;
        boolean z3;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            Point point = ul.q;
            int i = point.x;
            measuredHeight = point.y;
            measuredWidth = i;
        }
        j(rectF, um2Var);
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

    public final boolean l(ufb ufbVar) {
        if (ufbVar.K) {
            ArrayList arrayList = this.h;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                ufb ufbVar2 = ((en2) obj).n;
                if (ufbVar2 != null && ufbVar2.K && ufbVar2.P > 0.0f) {
                    ufbVar.P = 0.0f;
                    break;
                }
            }
        }
        en2 en2Var = this.r;
        if (en2Var != null) {
            en2Var.a(ufbVar);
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
                bn2 bn2Var = this.x0;
                ul.r(bn2Var);
                bn2Var.run();
            }
        }
    }

    public final void n(ufb ufbVar) {
        if (ufbVar != null && ufbVar.T != null) {
            o(ufbVar.S);
            int i = 0;
            while (true) {
                ArrayList arrayList = this.h;
                if (i < arrayList.size()) {
                    ((en2) arrayList.get(i)).a((ufb) ufbVar.T.get(i));
                    i++;
                } else {
                    return;
                }
            }
        } else {
            b();
        }
    }

    public final void o(vm2 vm2Var) {
        um2 um2Var;
        en2 en2Var;
        if (vm2Var == null) {
            vm2Var = new vm2(".");
        }
        ArrayList arrayList = vm2Var.e;
        this.f = vm2Var;
        bn2 bn2Var = this.I;
        ul.r(bn2Var);
        int i = 0;
        while (true) {
            int size = arrayList.size();
            ArrayList arrayList2 = this.h;
            if (i < Math.max(size, arrayList2.size())) {
                if (i < arrayList.size()) {
                    um2Var = (um2) arrayList.get(i);
                } else {
                    um2Var = null;
                }
                if (i < arrayList2.size()) {
                    en2Var = (en2) arrayList2.get(i);
                } else {
                    en2Var = null;
                }
                if (en2Var == null && um2Var != null) {
                    en2 en2Var2 = new en2(this);
                    if (this.l0) {
                        en2Var2.c.I();
                    }
                    en2Var2.b(um2Var, true);
                    arrayList2.add(en2Var2);
                } else if (um2Var != null) {
                    en2Var.b(um2Var, true);
                } else if (en2Var != null) {
                    this.n.add(en2Var);
                    arrayList2.remove(en2Var);
                    en2Var.b(null, true);
                    i--;
                }
                i++;
            } else {
                q();
                invalidate();
                ul.f3(bn2Var, 360L);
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
                ((en2) arrayList.get(i)).c.I();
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
                ((en2) arrayList.get(i)).c.K();
                i++;
            } else {
                this.l0 = false;
                ul.r(this.x0);
                return;
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        en2 en2Var;
        ufb ufbVar;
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
                        if (childAt == ((en2) arrayList.get(i6)).e) {
                            en2Var = (en2) arrayList.get(i6);
                            break;
                        }
                        i6++;
                    } else {
                        en2Var = null;
                        break;
                    }
                }
                if (en2Var != null && (ufbVar = en2Var.n) != null && (i3 = ufbVar.k0) > 0 && (i4 = ufbVar.l0) > 0) {
                    if (ufbVar.Q % 90 == 1) {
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
            en2 en2Var = (en2) arrayList.get(i);
            if (en2Var.n == null) {
                if (this.r == null) {
                    this.r = en2Var;
                } else {
                    this.s = en2Var;
                    break;
                }
            }
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            en2 en2Var2 = (en2) arrayList.get(i2);
            if (en2Var2 == this.r) {
                z = true;
            } else {
                z = false;
            }
            en2Var2.m = z;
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
            cameraView2.unlistenDraw(new bn2(this, (byte) 1));
            ul.D2(this.d);
            this.d = null;
            p();
        }
        this.d = cameraView;
        if (cameraView != null) {
            addView(cameraView, n0f.e(-1, -1, 119));
        }
        CameraView cameraView3 = this.d;
        if (cameraView3 != null) {
            cameraView3.unlistenDraw(new bn2(this, (byte) 1));
        }
        this.d = cameraView;
        if (cameraView != null) {
            cameraView.listenDraw(new bn2(this, (byte) 1));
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
                bn2 bn2Var = this.x0;
                ul.r(bn2Var);
                bn2Var.run();
            }
        }
    }

    public void setPreview(boolean z) {
        if (this.o0 != z) {
            this.o0 = z;
            ArrayList arrayList = this.h;
            int i = 0;
            if (z) {
                wm0 wm0Var = this.H;
                if (wm0Var != null) {
                    wm0Var.d();
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((en2) arrayList.get(i2)).a = i2;
                }
            }
            this.q0 = false;
            this.v0 = 0L;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                en2 en2Var = (en2) obj;
                dn2 dn2Var = en2Var.d;
                if (dn2Var != null) {
                    dn2Var.setAudioEnabled(z, true);
                    if (z && !this.r0) {
                        en2Var.d.pause();
                    } else {
                        en2Var.d.play();
                    }
                }
            }
            bn2 bn2Var = this.x0;
            ul.r(bn2Var);
            if (z) {
                this.p0 = System.currentTimeMillis();
                ul.f3(bn2Var, 1000.0f / ul.r);
            }
        }
    }

    public void setPreviewView(jt8 jt8Var) {
        this.t0 = jt8Var;
    }

    public void setResetState(Runnable runnable) {
        this.n0 = runnable;
    }

    @Override
    public void setScrimHidden(boolean z) {
        xg4.a(this, z);
    }

    public void setTimelineView(e0c e0cVar) {
        this.s0 = e0cVar;
    }
}
