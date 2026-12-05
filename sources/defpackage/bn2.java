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
public abstract class bn2 extends FrameLayout implements my5 {
    public final int E;
    public final LinearGradient F;
    public final Matrix G;
    public final rm0 H;
    public final xm2 I;
    public final um J;
    public final um[] K;
    public final um L;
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
    public final w73 b;
    public float b0;
    public final h59 c;
    public float c0;
    public CameraView d;
    public float d0;
    public Object e;
    public float e0;
    public rm2 f;
    public boolean f0;
    public boolean g0;
    public final ArrayList h;
    public an2 h0;
    public an2 i0;
    public xm2 j0;
    public an2 k0;
    public boolean l0;
    public Runnable m0;
    public final ArrayList n;
    public Runnable n0;
    public boolean o0;
    public long p0;
    public boolean q0;
    public an2 r;
    public boolean r0;
    public an2 s;
    public xzb s0;
    public dt8 t0;
    public boolean u0;
    public long v0;
    public final Paint w;
    public boolean w0;
    private final Path x;
    public final xm2 x0;
    public final float[] y;

    public bn2(Activity activity, rm0 rm0Var, FrameLayout frameLayout, w73 w73Var) {
        super(activity);
        this.c = new h59(new xm2(this, (byte) 1));
        this.f = new rm2(".");
        ArrayList arrayList = new ArrayList();
        this.h = arrayList;
        this.n = new ArrayList();
        Paint paint = new Paint(1);
        this.w = paint;
        this.x = new Path();
        this.y = new float[8];
        this.I = new xm2(this, (byte) 2);
        j63 j63Var = j63.h;
        this.J = new um(this, 0L, 320L, j63Var);
        this.K = new um[]{new um(this, 0L, 320L, j63Var), new um(this, 0L, 320L, j63Var), new um(this, 0L, 320L, j63Var), new um(this, 0L, 320L, j63Var), new um(this, 0L, 320L, j63Var)};
        this.L = new um(this, 0L, 320L, j63Var);
        this.M = new float[5];
        this.N = new float[5];
        this.Q = new RectF();
        this.R = new Path();
        this.T = true;
        this.r0 = true;
        this.u0 = true;
        this.x0 = new xm2(this, (byte) 3);
        this.H = rm0Var;
        this.a = frameLayout;
        this.b = w73Var;
        setBackgroundColor(-14737633);
        an2 an2Var = new an2(this);
        an2Var.b((qm2) this.f.e.get(0), false);
        an2Var.m = true;
        if (this.l0) {
            an2Var.c.I();
        }
        arrayList.add(an2Var);
        this.r = an2Var;
        this.s = null;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setStrokeWidth(pl.M(8.0f));
        int M = pl.M(300.0f);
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
            canvas.drawColor(lvb.p1(drawable.getAlpha() * f, -16777216));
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
        xm2 xm2Var = this.j0;
        if (xm2Var != null) {
            pl.r(xm2Var);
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
            ((an2) obj).a(null);
        }
        q();
    }

    public final void d(android.graphics.Canvas r8, android.graphics.RectF r9, defpackage.an2 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bn2.d(android.graphics.Canvas, android.graphics.RectF, an2):void");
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
        rm0 rm0Var;
        float f5;
        float f6;
        float f7;
        float f8;
        an2 an2Var;
        float f9;
        int i;
        if (this.O != null && Build.VERSION.SDK_INT >= 29 && canvas.isHardwareAccelerated()) {
            RenderNode g = pn0.g(this.O);
            g.setPosition(0, 0, getWidth(), getHeight());
            recordingCanvas = g.beginRecording();
        } else {
            recordingCanvas = canvas;
        }
        super.dispatchDraw(recordingCanvas);
        boolean i2 = i();
        um umVar = this.J;
        um[] umVarArr = this.K;
        float f10 = 0.0f;
        if (!i2 && !this.g0 && !this.f0) {
            float f11 = umVar.c;
            rm2 rm2Var = this.f;
            if (f11 == rm2Var.c && umVarArr[0].c == rm2Var.d[0]) {
                h59 h59Var = this.c;
                if (!h59Var.b && h59Var.d.c <= 0.0f) {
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
        float e = umVar.e(false, this.f.c);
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
            if (i5 >= umVarArr.length) {
                break;
            }
            umVarArr[i5].e(false, 1.0f);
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
            an2 an2Var2 = (an2) arrayList.get(i6);
            qm2 qm2Var = an2Var2.h;
            int i7 = qm2Var.c;
            float f13 = d2;
            int i8 = qm2Var.b;
            float f14 = e;
            um[] umVarArr2 = umVarArr;
            float e2 = umVarArr[i7].e(false, qm2Var.a.d[i7]);
            if (!this.g0 && !this.f0) {
                i = i7;
                rectF.set((getMeasuredWidth() / e2) * i8, (getMeasuredHeight() / f14) * i7, (getMeasuredWidth() / e2) * (i8 + 1), (getMeasuredHeight() / f14) * (i + 1));
            } else {
                i = i7;
                pl.X1(an2Var2.l, an2Var2.j, an2Var2.k, rectF);
            }
            fArr2[i] = Math.min(fArr2[i], rectF.left);
            fArr[i] = Math.max(fArr[i], rectF.right);
            f12 = Math.max(f12, rectF.bottom);
            if (f13 <= f3 || an2Var2 != this.i0) {
                if (this.o0 && an2Var2.d != null) {
                    z = true;
                }
                d(recordingCanvas, rectF, an2Var2);
            }
            i6++;
            f = f2;
            f10 = f3;
            d2 = f13;
            e = f14;
            umVarArr = umVarArr2;
        }
        float f15 = d2;
        float f16 = e;
        um[] umVarArr3 = umVarArr;
        int i9 = 0;
        while (true) {
            ArrayList arrayList2 = this.n;
            if (i9 >= arrayList2.size()) {
                break;
            }
            an2 an2Var3 = (an2) arrayList2.get(i9);
            qm2 qm2Var2 = an2Var3.h;
            int i10 = qm2Var2.c;
            int i11 = qm2Var2.b;
            um umVar2 = umVarArr3[i10];
            int[] iArr = this.f.d;
            int i12 = i9;
            if (i10 >= iArr.length) {
                f9 = f2;
            } else {
                f9 = iArr[i10];
            }
            float e3 = umVar2.e(false, f9);
            rectF.set((getMeasuredWidth() / e3) * i11, (getMeasuredHeight() / f16) * i10, (getMeasuredWidth() / e3) * (i11 + 1), (i10 + 1) * (getMeasuredHeight() / f16));
            fArr2[i10] = Math.min(fArr2[i10], rectF.left);
            fArr[i10] = Math.max(fArr[i10], rectF.right);
            f12 = Math.max(f12, rectF.bottom);
            if (this.o0 && an2Var3.d != null) {
                z = true;
            }
            d(recordingCanvas, rectF, an2Var3);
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
        if (f15 > f4 && (an2Var = this.i0) != null) {
            qm2 qm2Var3 = an2Var.h;
            int i14 = qm2Var3.c;
            int i15 = qm2Var3.b;
            float e4 = umVarArr3[i14].e(false, this.f.d[i14]);
            if (this.f0) {
                pl.X1(an2Var.l, an2Var.j, an2Var.k, rectF);
            } else {
                rectF.set((getMeasuredWidth() / e4) * i15, (getMeasuredHeight() / f16) * i14, (getMeasuredWidth() / e4) * (i15 + 1), (getMeasuredHeight() / f16) * (i14 + 1));
            }
            recordingCanvas.save();
            recordingCanvas.translate(pl.T1(this.b0, this.d0, an2Var.l) * f15, pl.T1(this.c0, this.e0, an2Var.l) * f15);
            d(recordingCanvas, rectF, an2Var);
            recordingCanvas.restore();
        }
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            an2 an2Var4 = (an2) arrayList.get(i16);
            qm2 qm2Var4 = an2Var4.h;
            float e5 = an2Var4.b.e(false, 0.0f);
            if (e5 > 0.0f) {
                int i17 = qm2Var4.c;
                int i18 = qm2Var4.c;
                int i19 = qm2Var4.b;
                float e6 = umVarArr3[i17].e(false, qm2Var4.a.d[i17]);
                if (!this.g0 && !this.f0) {
                    rectF.set((getMeasuredWidth() / e6) * i19, (getMeasuredHeight() / f16) * i18, (getMeasuredWidth() / e6) * (i19 + 1), (getMeasuredHeight() / f16) * (i18 + 1));
                } else {
                    pl.X1(an2Var4.l, an2Var4.j, an2Var4.k, rectF);
                }
                RectF rectF2 = pl.P;
                rectF2.set(rectF);
                rectF2.inset(pl.M(4.0f), pl.M(4.0f));
                Matrix matrix = this.G;
                matrix.reset();
                float f17 = rectF.left;
                int i20 = this.E;
                matrix.postTranslate(pl.T1(((float) Math.sqrt((i20 * i20) << 1)) * (-1.4f), (float) Math.sqrt((rectF.height() * rectF.height()) + (rectF.width() * rectF.width())), f2 - e5) + f17, 0.0f);
                matrix.postRotate(-25.0f);
                this.F.setLocalMatrix(matrix);
                Paint paint = this.w;
                paint.setAlpha(255);
                this.x.rewind();
                qm2 qm2Var5 = an2Var4.h;
                if (qm2Var5.b == 0 && qm2Var5.c == 0) {
                    f5 = pl.M(8.0f);
                } else {
                    f5 = 0.0f;
                }
                float[] fArr3 = this.y;
                fArr3[1] = f5;
                fArr3[0] = f5;
                qm2 qm2Var6 = an2Var4.h;
                if (qm2Var6.b == qm2Var6.a.b - 1 && qm2Var6.c == 0) {
                    f6 = pl.M(8.0f);
                } else {
                    f6 = 0.0f;
                }
                fArr3[2] = f6;
                fArr3[1] = f6;
                qm2 qm2Var7 = an2Var4.h;
                int i21 = qm2Var7.b;
                rm2 rm2Var2 = qm2Var7.a;
                if (i21 == rm2Var2.b - 1 && qm2Var7.c == rm2Var2.c - 1) {
                    f7 = pl.M(8.0f);
                } else {
                    f7 = 0.0f;
                }
                fArr3[4] = f7;
                fArr3[3] = f7;
                qm2 qm2Var8 = an2Var4.h;
                if (qm2Var8.b == 0 && qm2Var8.c == qm2Var8.a.c - 1) {
                    f8 = pl.M(8.0f);
                } else {
                    f8 = 0.0f;
                }
                fArr3[6] = f8;
                fArr3[5] = f8;
                this.x.addRoundRect(rectF2, fArr3, Path.Direction.CW);
                recordingCanvas.drawPath(this.x, paint);
            }
        }
        if (z && (rm0Var = this.H) != null) {
            rm0Var.d();
        }
        h(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bn2.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.d && pl.n0) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void e(RectF rectF) {
        an2 an2Var = this.k0;
        if (an2Var != null) {
            qm2 qm2Var = an2Var.h;
            rm2 rm2Var = qm2Var.a;
            int i = qm2Var.b;
            int i2 = qm2Var.c;
            float f = rm2Var.c;
            float e = this.K[i2].e(false, rm2Var.d[i2]);
            rectF.set((getMeasuredWidth() / e) * i, (getMeasuredHeight() / f) * i2, (getMeasuredWidth() / e) * (i + 1), (getMeasuredHeight() / f) * (i2 + 1));
            return;
        }
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override
    public final void f(Canvas canvas, float f) {
        an2 an2Var = this.k0;
        if (an2Var != null) {
            qm2 qm2Var = an2Var.h;
            rm2 rm2Var = qm2Var.a;
            int i = qm2Var.b;
            int i2 = qm2Var.c;
            float f2 = rm2Var.c;
            float e = this.K[i2].e(false, rm2Var.d[i2]);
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
        h59 h59Var;
        TextureView textureView;
        Bitmap bitmap;
        if (view != null) {
            float max = Math.max(rectF.width() / view.getWidth(), rectF.height() / view.getHeight());
            canvas.save();
            canvas.translate(rectF.centerX(), rectF.centerY());
            canvas.clipRect((-rectF.width()) / 2.0f, (-rectF.height()) / 2.0f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            canvas.scale(max, max);
            canvas.translate((-view.getWidth()) / 2.0f, (-view.getHeight()) / 2.0f);
            if (pl.n0) {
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
                canvas.drawColor(lvb.p1(view.getAlpha() * f, -16777216));
            }
            canvas.restore();
            if (view == this.d && (h59Var = this.c) != null) {
                h59Var.a(canvas, rectF);
            }
        }
    }

    public Object getBlurRenderNode() {
        if (this.O == null && Build.VERSION.SDK_INT >= 31) {
            this.O = new RenderNode("CameraViewRenderNode");
            RenderNode renderNode = new RenderNode("CameraViewRenderNodeBlur");
            this.P = renderNode;
            renderNode.setRenderEffect(RenderEffect.createBlurEffect(pl.M(32.0f), pl.M(32.0f), pn0.i()));
        }
        return this.P;
    }

    public ArrayList<lfb> getContent() {
        ArrayList<lfb> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            lfb lfbVar = ((an2) obj).n;
            if (lfbVar != null) {
                arrayList.add(lfbVar);
            }
        }
        return arrayList;
    }

    public an2 getCurrent() {
        return this.r;
    }

    public long getDuration() {
        an2 mainPart;
        lfb lfbVar;
        if (!this.o0 || (mainPart = getMainPart()) == null || (lfbVar = mainPart.n) == null) {
            return 1L;
        }
        return Math.max(Math.min((lfbVar.W - lfbVar.V) * ((float) lfbVar.h0), 59500L), 1L);
    }

    public int getFilledCount() {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                if (((an2) arrayList.get(i)).n != null) {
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

    public rm2 getLayout() {
        return this.f;
    }

    public an2 getMainPart() {
        an2 an2Var = null;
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
            an2 an2Var2 = (an2) obj;
            lfb lfbVar = an2Var2.n;
            if (lfbVar != null && lfbVar.K) {
                long j2 = lfbVar.h0;
                zm2 zm2Var = an2Var2.d;
                if (zm2Var != null && zm2Var.getDuration() > 0) {
                    j2 = an2Var2.d.getDuration();
                }
                if (j2 > j) {
                    an2Var = an2Var2;
                    j = j2;
                }
            }
        }
        return an2Var;
    }

    public an2 getNext() {
        return this.s;
    }

    public ArrayList<Integer> getOrder() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.h;
            if (i < arrayList2.size()) {
                i = tg4.g(((an2) arrayList2.get(i)).a, i, 1, arrayList);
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
        an2 mainPart = getMainPart();
        if (mainPart != null) {
            lfb lfbVar = mainPart.n;
            j = lfbVar.X + (lfbVar.V * ((float) lfbVar.h0));
        }
        return getPosition() + j;
    }

    public int getTotalCount() {
        return this.h.size();
    }

    public final void h(Canvas canvas) {
        if (this.O != null && Build.VERSION.SDK_INT >= 29 && canvas.isHardwareAccelerated()) {
            RenderNode g = pn0.g(this.O);
            g.endRecording();
            canvas.drawRenderNode(g);
            Object obj = this.P;
            if (obj != null) {
                RenderNode g2 = pn0.g(obj);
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

    public final void j(RectF rectF, qm2 qm2Var) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            Point point = pl.q;
            measuredWidth = point.x;
            measuredHeight = point.y;
        }
        rm2 rm2Var = qm2Var.a;
        int[] iArr = rm2Var.d;
        int i = qm2Var.c;
        float f = measuredWidth / iArr[i];
        int i2 = qm2Var.b;
        float f2 = measuredHeight / rm2Var.c;
        rectF.set(i2 * f, i * f2, f * (i2 + 1), f2 * (i + 1));
    }

    public final void k(RectF rectF, qm2 qm2Var) {
        boolean z;
        boolean z2;
        boolean z3;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            Point point = pl.q;
            int i = point.x;
            measuredHeight = point.y;
            measuredWidth = i;
        }
        j(rectF, qm2Var);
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

    public final boolean l(lfb lfbVar) {
        if (lfbVar.K) {
            ArrayList arrayList = this.h;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                lfb lfbVar2 = ((an2) obj).n;
                if (lfbVar2 != null && lfbVar2.K && lfbVar2.P > 0.0f) {
                    lfbVar.P = 0.0f;
                    break;
                }
            }
        }
        an2 an2Var = this.r;
        if (an2Var != null) {
            an2Var.a(lfbVar);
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
                xm2 xm2Var = this.x0;
                pl.r(xm2Var);
                xm2Var.run();
            }
        }
    }

    public final void n(lfb lfbVar) {
        if (lfbVar != null && lfbVar.T != null) {
            o(lfbVar.S);
            int i = 0;
            while (true) {
                ArrayList arrayList = this.h;
                if (i < arrayList.size()) {
                    ((an2) arrayList.get(i)).a((lfb) lfbVar.T.get(i));
                    i++;
                } else {
                    return;
                }
            }
        } else {
            b();
        }
    }

    public final void o(rm2 rm2Var) {
        qm2 qm2Var;
        an2 an2Var;
        if (rm2Var == null) {
            rm2Var = new rm2(".");
        }
        ArrayList arrayList = rm2Var.e;
        this.f = rm2Var;
        xm2 xm2Var = this.I;
        pl.r(xm2Var);
        int i = 0;
        while (true) {
            int size = arrayList.size();
            ArrayList arrayList2 = this.h;
            if (i < Math.max(size, arrayList2.size())) {
                if (i < arrayList.size()) {
                    qm2Var = (qm2) arrayList.get(i);
                } else {
                    qm2Var = null;
                }
                if (i < arrayList2.size()) {
                    an2Var = (an2) arrayList2.get(i);
                } else {
                    an2Var = null;
                }
                if (an2Var == null && qm2Var != null) {
                    an2 an2Var2 = new an2(this);
                    if (this.l0) {
                        an2Var2.c.I();
                    }
                    an2Var2.b(qm2Var, true);
                    arrayList2.add(an2Var2);
                } else if (qm2Var != null) {
                    an2Var.b(qm2Var, true);
                } else if (an2Var != null) {
                    this.n.add(an2Var);
                    arrayList2.remove(an2Var);
                    an2Var.b(null, true);
                    i--;
                }
                i++;
            } else {
                q();
                invalidate();
                pl.f3(xm2Var, 360L);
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
                ((an2) arrayList.get(i)).c.I();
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
                ((an2) arrayList.get(i)).c.K();
                i++;
            } else {
                this.l0 = false;
                pl.r(this.x0);
                return;
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        an2 an2Var;
        lfb lfbVar;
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
                        if (childAt == ((an2) arrayList.get(i6)).e) {
                            an2Var = (an2) arrayList.get(i6);
                            break;
                        }
                        i6++;
                    } else {
                        an2Var = null;
                        break;
                    }
                }
                if (an2Var != null && (lfbVar = an2Var.n) != null && (i3 = lfbVar.k0) > 0 && (i4 = lfbVar.l0) > 0) {
                    if (lfbVar.Q % 90 == 1) {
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
            an2 an2Var = (an2) arrayList.get(i);
            if (an2Var.n == null) {
                if (this.r == null) {
                    this.r = an2Var;
                } else {
                    this.s = an2Var;
                    break;
                }
            }
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            an2 an2Var2 = (an2) arrayList.get(i2);
            if (an2Var2 == this.r) {
                z = true;
            } else {
                z = false;
            }
            an2Var2.m = z;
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
            cameraView2.unlistenDraw(new xm2(this, (byte) 1));
            pl.D2(this.d);
            this.d = null;
            p();
        }
        this.d = cameraView;
        if (cameraView != null) {
            addView(cameraView, j0f.e(-1, -1, 119));
        }
        CameraView cameraView3 = this.d;
        if (cameraView3 != null) {
            cameraView3.unlistenDraw(new xm2(this, (byte) 1));
        }
        this.d = cameraView;
        if (cameraView != null) {
            cameraView.listenDraw(new xm2(this, (byte) 1));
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
                xm2 xm2Var = this.x0;
                pl.r(xm2Var);
                xm2Var.run();
            }
        }
    }

    public void setPreview(boolean z) {
        if (this.o0 != z) {
            this.o0 = z;
            ArrayList arrayList = this.h;
            int i = 0;
            if (z) {
                rm0 rm0Var = this.H;
                if (rm0Var != null) {
                    rm0Var.d();
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((an2) arrayList.get(i2)).a = i2;
                }
            }
            this.q0 = false;
            this.v0 = 0L;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                an2 an2Var = (an2) obj;
                zm2 zm2Var = an2Var.d;
                if (zm2Var != null) {
                    zm2Var.setAudioEnabled(z, true);
                    if (z && !this.r0) {
                        an2Var.d.pause();
                    } else {
                        an2Var.d.play();
                    }
                }
            }
            xm2 xm2Var = this.x0;
            pl.r(xm2Var);
            if (z) {
                this.p0 = System.currentTimeMillis();
                pl.f3(xm2Var, 1000.0f / pl.r);
            }
        }
    }

    public void setPreviewView(dt8 dt8Var) {
        this.t0 = dt8Var;
    }

    public void setResetState(Runnable runnable) {
        this.n0 = runnable;
    }

    @Override
    public void setScrimHidden(boolean z) {
        tg4.a(this, z);
    }

    public void setTimelineView(xzb xzbVar) {
        this.s0 = xzbVar;
    }
}
