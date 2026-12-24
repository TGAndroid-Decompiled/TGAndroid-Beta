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
public abstract class bq2 extends FrameLayout implements f76 {
    public final xp2 A0;
    public final int H;
    public final LinearGradient I;
    public final Matrix J;
    public final to0 K;
    public final xp2 L;
    public final io M;
    public final io[] N;
    public final io O;
    public final float[] P;
    public final float[] Q;
    public Object R;
    public Object S;
    public final RectF T;
    private final Path U;
    public Drawable V;
    public boolean W;
    public final FrameLayout a;
    public Runnable a0;
    public final cb3 b;
    public boolean b0;
    public final hg9 c;
    public float c0;
    public CameraView d;
    public float d0;
    public Object e;
    public float e0;
    public rp2 f;
    public float f0;
    public float g0;
    public final ArrayList h;
    public float h0;
    public boolean i0;
    public boolean j0;
    public aq2 k0;
    public aq2 l0;
    public xp2 m0;
    public final ArrayList n;
    public aq2 n0;
    public boolean o0;
    public Runnable p0;
    public Runnable q0;
    public aq2 r;
    public boolean r0;
    public aq2 s;
    public long s0;
    public boolean t0;
    public boolean u0;
    public kdc v0;
    public final Paint w;
    public s39 w0;
    private final Path x;
    public boolean x0;
    public final float[] y;
    public long y0;
    public boolean z0;

    public bq2(Activity activity, to0 to0Var, FrameLayout frameLayout, cb3 cb3Var) {
        super(activity);
        this.c = new hg9(new xp2(this, (byte) 1));
        this.f = new rp2(".");
        ArrayList arrayList = new ArrayList();
        this.h = arrayList;
        this.n = new ArrayList();
        Paint paint = new Paint(1);
        this.w = paint;
        this.x = new Path();
        this.y = new float[8];
        this.L = new xp2(this, (byte) 2);
        m93 m93Var = m93.h;
        this.M = new io(this, 0L, 320L, m93Var);
        this.N = new io[]{new io(this, 0L, 320L, m93Var), new io(this, 0L, 320L, m93Var), new io(this, 0L, 320L, m93Var), new io(this, 0L, 320L, m93Var), new io(this, 0L, 320L, m93Var)};
        this.O = new io(this, 0L, 320L, m93Var);
        this.P = new float[5];
        this.Q = new float[5];
        this.T = new RectF();
        this.U = new Path();
        this.W = true;
        this.u0 = true;
        this.x0 = true;
        this.A0 = new xp2(this, (byte) 3);
        this.K = to0Var;
        this.a = frameLayout;
        this.b = cb3Var;
        setBackgroundColor(-14737633);
        aq2 aq2Var = new aq2(this);
        aq2Var.b((qp2) this.f.e.get(0), false);
        aq2Var.m = true;
        if (this.o0) {
            aq2Var.c.H();
        }
        arrayList.add(aq2Var);
        this.r = aq2Var;
        this.s = null;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setStrokeWidth(cn.M(8.0f));
        int M = cn.M(300.0f);
        this.H = M;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, M, 0.0f, new int[]{0, -1, -1, 0}, new float[]{0.0f, 0.2f, 0.8f, 1.0f}, Shader.TileMode.CLAMP);
        this.I = linearGradient;
        this.J = new Matrix();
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
            canvas.drawColor(l8c.q1(drawable.getAlpha() * f, -16777216));
        }
        canvas.restore();
    }

    public final boolean a() {
        if (this.k0 == null) {
            return false;
        }
        this.k0 = null;
        this.i0 = false;
        invalidate();
        xp2 xp2Var = this.m0;
        if (xp2Var != null) {
            cn.r(xp2Var);
            this.m0 = null;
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
            ((aq2) obj).a(null);
        }
        q();
    }

    @Override
    public final void d(RectF rectF) {
        aq2 aq2Var = this.n0;
        if (aq2Var != null) {
            qp2 qp2Var = aq2Var.h;
            rp2 rp2Var = qp2Var.a;
            int i = qp2Var.b;
            int i2 = qp2Var.c;
            float f = rp2Var.c;
            float f2 = this.N[i2].f(false, rp2Var.d[i2]);
            rectF.set((getMeasuredWidth() / f2) * i, (getMeasuredHeight() / f) * i2, (getMeasuredWidth() / f2) * (i + 1), (getMeasuredHeight() / f) * (i2 + 1));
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
        to0 to0Var;
        float f5;
        float f6;
        float f7;
        float f8;
        aq2 aq2Var;
        float f9;
        int i;
        if (this.R != null && Build.VERSION.SDK_INT >= 29 && canvas.isHardwareAccelerated()) {
            RenderNode f10 = po0.f(this.R);
            f10.setPosition(0, 0, getWidth(), getHeight());
            recordingCanvas = f10.beginRecording();
        } else {
            recordingCanvas = canvas;
        }
        super.dispatchDraw(recordingCanvas);
        boolean i2 = i();
        io ioVar = this.M;
        io[] ioVarArr = this.N;
        float f11 = 0.0f;
        if (!i2 && !this.j0 && !this.i0) {
            float f12 = ioVar.c;
            rp2 rp2Var = this.f;
            if (f12 == rp2Var.c && ioVarArr[0].c == rp2Var.d[0]) {
                hg9 hg9Var = this.c;
                if (!hg9Var.b && hg9Var.d.c <= 0.0f) {
                    setCameraNeedsBlur(false);
                    h(canvas);
                    return;
                }
            }
        }
        if (this.r0) {
            setCameraNeedsBlur(false);
        }
        recordingCanvas.drawColor(-14737633);
        float e = this.O.e(this.i0);
        float f13 = ioVar.f(false, this.f.c);
        int i3 = 0;
        while (true) {
            d = f13;
            int i4 = (i3 > Math.ceil(d) ? 1 : (i3 == Math.ceil(d) ? 0 : -1));
            fArr = this.Q;
            fArr2 = this.P;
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
            if (i5 >= ioVarArr.length) {
                break;
            }
            ioVarArr[i5].f(false, 1.0f);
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
            rectF = this.T;
            if (i6 >= size) {
                break;
            }
            aq2 aq2Var2 = (aq2) arrayList.get(i6);
            qp2 qp2Var = aq2Var2.h;
            int i7 = qp2Var.c;
            float f15 = e;
            int i8 = qp2Var.b;
            float f16 = f13;
            io[] ioVarArr2 = ioVarArr;
            float f17 = ioVarArr[i7].f(false, qp2Var.a.d[i7]);
            if (!this.j0 && !this.i0) {
                i = i7;
                rectF.set((getMeasuredWidth() / f17) * i8, (getMeasuredHeight() / f16) * i7, (getMeasuredWidth() / f17) * (i8 + 1), (getMeasuredHeight() / f16) * (i + 1));
            } else {
                i = i7;
                cn.Z1(aq2Var2.l, aq2Var2.j, aq2Var2.k, rectF);
            }
            fArr2[i] = Math.min(fArr2[i], rectF.left);
            fArr[i] = Math.max(fArr[i], rectF.right);
            f14 = Math.max(f14, rectF.bottom);
            if (f15 <= f3 || aq2Var2 != this.l0) {
                if (this.r0 && aq2Var2.d != null) {
                    z = true;
                }
                f(recordingCanvas, rectF, aq2Var2);
            }
            i6++;
            f = f2;
            f11 = f3;
            e = f15;
            f13 = f16;
            ioVarArr = ioVarArr2;
        }
        float f18 = e;
        float f19 = f13;
        io[] ioVarArr3 = ioVarArr;
        int i9 = 0;
        while (true) {
            ArrayList arrayList2 = this.n;
            if (i9 >= arrayList2.size()) {
                break;
            }
            aq2 aq2Var3 = (aq2) arrayList2.get(i9);
            qp2 qp2Var2 = aq2Var3.h;
            int i10 = qp2Var2.c;
            int i11 = qp2Var2.b;
            io ioVar2 = ioVarArr3[i10];
            int[] iArr = this.f.d;
            int i12 = i9;
            if (i10 >= iArr.length) {
                f9 = f2;
            } else {
                f9 = iArr[i10];
            }
            float f20 = ioVar2.f(false, f9);
            rectF.set((getMeasuredWidth() / f20) * i11, (getMeasuredHeight() / f19) * i10, (getMeasuredWidth() / f20) * (i11 + 1), (i10 + 1) * (getMeasuredHeight() / f19));
            fArr2[i10] = Math.min(fArr2[i10], rectF.left);
            fArr[i10] = Math.max(fArr[i10], rectF.right);
            f14 = Math.max(f14, rectF.bottom);
            if (this.r0 && aq2Var3.d != null) {
                z = true;
            }
            f(recordingCanvas, rectF, aq2Var3);
            i9 = i12 + 1;
        }
        if (!this.i0) {
            int i13 = 0;
            while (i13 < Math.ceil(d)) {
                if (fArr2[i13] >= f3) {
                    rectF.set(f3, (getMeasuredHeight() / f19) * i13, fArr2[i13], (getMeasuredHeight() / f19) * (i13 + 1));
                    f(recordingCanvas, rectF, null);
                }
                if (fArr[i13] < getMeasuredWidth()) {
                    rectF.set(fArr[i13], (getMeasuredHeight() / f19) * i13, getMeasuredWidth(), (getMeasuredHeight() / f19) * (i13 + 1));
                    f(recordingCanvas, rectF, null);
                }
                i13++;
                f3 = 0.0f;
            }
            if (f14 < getMeasuredHeight()) {
                f4 = 0.0f;
                rectF.set(0.0f, f14, getMeasuredWidth(), getMeasuredHeight());
                f(recordingCanvas, rectF, null);
            } else {
                f4 = 0.0f;
            }
        } else {
            f4 = f3;
        }
        if (f18 > f4 && (aq2Var = this.l0) != null) {
            qp2 qp2Var3 = aq2Var.h;
            int i14 = qp2Var3.c;
            int i15 = qp2Var3.b;
            float f21 = ioVarArr3[i14].f(false, this.f.d[i14]);
            if (this.i0) {
                cn.Z1(aq2Var.l, aq2Var.j, aq2Var.k, rectF);
            } else {
                rectF.set((getMeasuredWidth() / f21) * i15, (getMeasuredHeight() / f19) * i14, (getMeasuredWidth() / f21) * (i15 + 1), (getMeasuredHeight() / f19) * (i14 + 1));
            }
            recordingCanvas.save();
            recordingCanvas.translate(cn.V1(this.e0, this.g0, aq2Var.l) * f18, cn.V1(this.f0, this.h0, aq2Var.l) * f18);
            f(recordingCanvas, rectF, aq2Var);
            recordingCanvas.restore();
        }
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            aq2 aq2Var4 = (aq2) arrayList.get(i16);
            qp2 qp2Var4 = aq2Var4.h;
            float f22 = aq2Var4.b.f(false, 0.0f);
            if (f22 > 0.0f) {
                int i17 = qp2Var4.c;
                int i18 = qp2Var4.c;
                int i19 = qp2Var4.b;
                float f23 = ioVarArr3[i17].f(false, qp2Var4.a.d[i17]);
                if (!this.j0 && !this.i0) {
                    rectF.set((getMeasuredWidth() / f23) * i19, (getMeasuredHeight() / f19) * i18, (getMeasuredWidth() / f23) * (i19 + 1), (getMeasuredHeight() / f19) * (i18 + 1));
                } else {
                    cn.Z1(aq2Var4.l, aq2Var4.j, aq2Var4.k, rectF);
                }
                RectF rectF2 = cn.P;
                rectF2.set(rectF);
                rectF2.inset(cn.M(4.0f), cn.M(4.0f));
                Matrix matrix = this.J;
                matrix.reset();
                float f24 = rectF.left;
                int i20 = this.H;
                matrix.postTranslate(cn.V1(((float) Math.sqrt((i20 * i20) << 1)) * (-1.4f), (float) Math.sqrt((rectF.height() * rectF.height()) + (rectF.width() * rectF.width())), f2 - f22) + f24, 0.0f);
                matrix.postRotate(-25.0f);
                this.I.setLocalMatrix(matrix);
                Paint paint = this.w;
                paint.setAlpha(255);
                this.x.rewind();
                qp2 qp2Var5 = aq2Var4.h;
                if (qp2Var5.b == 0 && qp2Var5.c == 0) {
                    f5 = cn.M(8.0f);
                } else {
                    f5 = 0.0f;
                }
                float[] fArr3 = this.y;
                fArr3[1] = f5;
                fArr3[0] = f5;
                qp2 qp2Var6 = aq2Var4.h;
                if (qp2Var6.b == qp2Var6.a.b - 1 && qp2Var6.c == 0) {
                    f6 = cn.M(8.0f);
                } else {
                    f6 = 0.0f;
                }
                fArr3[2] = f6;
                fArr3[1] = f6;
                qp2 qp2Var7 = aq2Var4.h;
                int i21 = qp2Var7.b;
                rp2 rp2Var2 = qp2Var7.a;
                if (i21 == rp2Var2.b - 1 && qp2Var7.c == rp2Var2.c - 1) {
                    f7 = cn.M(8.0f);
                } else {
                    f7 = 0.0f;
                }
                fArr3[4] = f7;
                fArr3[3] = f7;
                qp2 qp2Var8 = aq2Var4.h;
                if (qp2Var8.b == 0 && qp2Var8.c == qp2Var8.a.c - 1) {
                    f8 = cn.M(8.0f);
                } else {
                    f8 = 0.0f;
                }
                fArr3[6] = f8;
                fArr3[5] = f8;
                this.x.addRoundRect(rectF2, fArr3, Path.Direction.CW);
                recordingCanvas.drawPath(this.x, paint);
            }
        }
        if (z && (to0Var = this.K) != null) {
            to0Var.d();
        }
        h(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bq2.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.d && cn.n0) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void e(Canvas canvas, float f) {
        aq2 aq2Var = this.n0;
        if (aq2Var != null) {
            qp2 qp2Var = aq2Var.h;
            rp2 rp2Var = qp2Var.a;
            int i = qp2Var.b;
            int i2 = qp2Var.c;
            float f2 = rp2Var.c;
            float f3 = this.N[i2].f(false, rp2Var.d[i2]);
            float measuredWidth = (getMeasuredWidth() / f3) * i;
            float measuredHeight = (getMeasuredHeight() / f2) * i2;
            float measuredWidth2 = (getMeasuredWidth() / f3) * (i + 1);
            float measuredHeight2 = (getMeasuredHeight() / f2) * (i2 + 1);
            RectF rectF = this.T;
            rectF.set(measuredWidth, measuredHeight, measuredWidth2, measuredHeight2);
            f(canvas, rectF, this.n0);
        }
    }

    public final void f(android.graphics.Canvas r8, android.graphics.RectF r9, defpackage.aq2 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bq2.f(android.graphics.Canvas, android.graphics.RectF, aq2):void");
    }

    public final void g(float f, Canvas canvas, RectF rectF, View view) {
        hg9 hg9Var;
        TextureView textureView;
        Bitmap bitmap;
        if (view != null) {
            float max = Math.max(rectF.width() / view.getWidth(), rectF.height() / view.getHeight());
            canvas.save();
            canvas.translate(rectF.centerX(), rectF.centerY());
            canvas.clipRect((-rectF.width()) / 2.0f, (-rectF.height()) / 2.0f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            canvas.scale(max, max);
            canvas.translate((-view.getWidth()) / 2.0f, (-view.getHeight()) / 2.0f);
            if (cn.n0) {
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
                canvas.drawColor(l8c.q1(view.getAlpha() * f, -16777216));
            }
            canvas.restore();
            if (view == this.d && (hg9Var = this.c) != null) {
                hg9Var.a(canvas, rectF);
            }
        }
    }

    public Object getBlurRenderNode() {
        if (this.R == null && Build.VERSION.SDK_INT >= 31) {
            this.R = new RenderNode("CameraViewRenderNode");
            RenderNode renderNode = new RenderNode("CameraViewRenderNodeBlur");
            this.S = renderNode;
            renderNode.setRenderEffect(RenderEffect.createBlurEffect(cn.M(32.0f), cn.M(32.0f), po0.i()));
        }
        return this.S;
    }

    public ArrayList<bsb> getContent() {
        ArrayList<bsb> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            bsb bsbVar = ((aq2) obj).n;
            if (bsbVar != null) {
                arrayList.add(bsbVar);
            }
        }
        return arrayList;
    }

    public aq2 getCurrent() {
        return this.r;
    }

    public long getDuration() {
        aq2 mainPart;
        bsb bsbVar;
        if (!this.r0 || (mainPart = getMainPart()) == null || (bsbVar = mainPart.n) == null) {
            return 1L;
        }
        return Math.max(Math.min((bsbVar.W - bsbVar.V) * ((float) bsbVar.h0), 59500L), 1L);
    }

    public int getFilledCount() {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                if (((aq2) arrayList.get(i)).n != null) {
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

    public rp2 getLayout() {
        return this.f;
    }

    public aq2 getMainPart() {
        aq2 aq2Var = null;
        if (!this.r0) {
            return null;
        }
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        long j = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            aq2 aq2Var2 = (aq2) obj;
            bsb bsbVar = aq2Var2.n;
            if (bsbVar != null && bsbVar.K) {
                long j2 = bsbVar.h0;
                zp2 zp2Var = aq2Var2.d;
                if (zp2Var != null && zp2Var.getDuration() > 0) {
                    j2 = aq2Var2.d.getDuration();
                }
                if (j2 > j) {
                    aq2Var = aq2Var2;
                    j = j2;
                }
            }
        }
        return aq2Var;
    }

    public aq2 getNext() {
        return this.s;
    }

    public ArrayList<Integer> getOrder() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.h;
            if (i < arrayList2.size()) {
                i = yz6.e(((aq2) arrayList2.get(i)).a, i, 1, arrayList);
            } else {
                return arrayList;
            }
        }
    }

    public long getPosition() {
        if (!this.r0) {
            return 0L;
        }
        if (!this.u0) {
            return this.y0;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - this.s0;
        if (j > getDuration()) {
            this.s0 = currentTimeMillis - (j % getDuration());
        }
        return j;
    }

    public long getPositionWithOffset() {
        long j = 0;
        if (!this.r0) {
            return 0L;
        }
        getPosition();
        aq2 mainPart = getMainPart();
        if (mainPart != null) {
            bsb bsbVar = mainPart.n;
            j = bsbVar.X + (bsbVar.V * ((float) bsbVar.h0));
        }
        return getPosition() + j;
    }

    public int getTotalCount() {
        return this.h.size();
    }

    public final void h(Canvas canvas) {
        if (this.R != null && Build.VERSION.SDK_INT >= 29 && canvas.isHardwareAccelerated()) {
            RenderNode f = po0.f(this.R);
            f.endRecording();
            canvas.drawRenderNode(f);
            Object obj = this.S;
            if (obj != null) {
                RenderNode f2 = po0.f(obj);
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

    public final void j(RectF rectF, qp2 qp2Var) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            Point point = cn.q;
            measuredWidth = point.x;
            measuredHeight = point.y;
        }
        rp2 rp2Var = qp2Var.a;
        int[] iArr = rp2Var.d;
        int i = qp2Var.c;
        float f = measuredWidth / iArr[i];
        int i2 = qp2Var.b;
        float f2 = measuredHeight / rp2Var.c;
        rectF.set(i2 * f, i * f2, f * (i2 + 1), f2 * (i + 1));
    }

    public final void k(RectF rectF, qp2 qp2Var) {
        boolean z;
        boolean z2;
        boolean z3;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            Point point = cn.q;
            int i = point.x;
            measuredHeight = point.y;
            measuredWidth = i;
        }
        j(rectF, qp2Var);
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

    public final boolean l(bsb bsbVar) {
        if (bsbVar.K) {
            ArrayList arrayList = this.h;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                bsb bsbVar2 = ((aq2) obj).n;
                if (bsbVar2 != null && bsbVar2.K && bsbVar2.P > 0.0f) {
                    bsbVar.P = 0.0f;
                    break;
                }
            }
        }
        aq2 aq2Var = this.r;
        if (aq2Var != null) {
            aq2Var.a(bsbVar);
        }
        q();
        requestLayout();
        if (this.r != null) {
            return false;
        }
        return true;
    }

    public final void m(long j, boolean z) {
        if (this.r0) {
            long k = Utilities.k(j, getDuration(), 0L);
            if (!this.u0) {
                this.y0 = k;
            }
            this.s0 = System.currentTimeMillis() - k;
            this.t0 = z;
            if (this.r0) {
                xp2 xp2Var = this.A0;
                cn.r(xp2Var);
                xp2Var.run();
            }
        }
    }

    public final void n(bsb bsbVar) {
        if (bsbVar != null && bsbVar.T != null) {
            o(bsbVar.S);
            int i = 0;
            while (true) {
                ArrayList arrayList = this.h;
                if (i < arrayList.size()) {
                    ((aq2) arrayList.get(i)).a((bsb) bsbVar.T.get(i));
                    i++;
                } else {
                    return;
                }
            }
        } else {
            b();
        }
    }

    public final void o(rp2 rp2Var) {
        qp2 qp2Var;
        aq2 aq2Var;
        if (rp2Var == null) {
            rp2Var = new rp2(".");
        }
        ArrayList arrayList = rp2Var.e;
        this.f = rp2Var;
        xp2 xp2Var = this.L;
        cn.r(xp2Var);
        int i = 0;
        while (true) {
            int size = arrayList.size();
            ArrayList arrayList2 = this.h;
            if (i < Math.max(size, arrayList2.size())) {
                if (i < arrayList.size()) {
                    qp2Var = (qp2) arrayList.get(i);
                } else {
                    qp2Var = null;
                }
                if (i < arrayList2.size()) {
                    aq2Var = (aq2) arrayList2.get(i);
                } else {
                    aq2Var = null;
                }
                if (aq2Var == null && qp2Var != null) {
                    aq2 aq2Var2 = new aq2(this);
                    if (this.o0) {
                        aq2Var2.c.H();
                    }
                    aq2Var2.b(qp2Var, true);
                    arrayList2.add(aq2Var2);
                } else if (qp2Var != null) {
                    aq2Var.b(qp2Var, true);
                } else if (aq2Var != null) {
                    this.n.add(aq2Var);
                    arrayList2.remove(aq2Var);
                    aq2Var.b(null, true);
                    i--;
                }
                i++;
            } else {
                q();
                invalidate();
                cn.h3(xp2Var, 360L);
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
                ((aq2) arrayList.get(i)).c.H();
                i++;
            } else {
                this.o0 = true;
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
                ((aq2) arrayList.get(i)).c.J();
                i++;
            } else {
                this.o0 = false;
                cn.r(this.A0);
                return;
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        aq2 aq2Var;
        bsb bsbVar;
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
                        if (childAt == ((aq2) arrayList.get(i6)).e) {
                            aq2Var = (aq2) arrayList.get(i6);
                            break;
                        }
                        i6++;
                    } else {
                        aq2Var = null;
                        break;
                    }
                }
                if (aq2Var != null && (bsbVar = aq2Var.n) != null && (i3 = bsbVar.k0) > 0 && (i4 = bsbVar.l0) > 0) {
                    if (bsbVar.Q % 90 == 1) {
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
        if (cameraView != null && this.b0) {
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
            aq2 aq2Var = (aq2) arrayList.get(i);
            if (aq2Var.n == null) {
                if (this.r == null) {
                    this.r = aq2Var;
                } else {
                    this.s = aq2Var;
                    break;
                }
            }
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            aq2 aq2Var2 = (aq2) arrayList.get(i2);
            if (aq2Var2 == this.r) {
                z = true;
            } else {
                z = false;
            }
            aq2Var2.m = z;
        }
    }

    public void setCameraNeedsBlur(boolean z) {
        if (this.b0 == z) {
            return;
        }
        this.b0 = z;
        p();
    }

    public void setCameraThumb(Drawable drawable) {
        this.V = drawable;
        invalidate();
    }

    public void setCameraThumbVisible(boolean z) {
        this.W = z;
        invalidate();
    }

    public void setCameraView(CameraView cameraView) {
        CameraView cameraView2 = this.d;
        if (cameraView2 != cameraView && cameraView2 != null) {
            cameraView2.unlistenDraw(new xp2(this, (byte) 1));
            cn.F2(this.d);
            this.d = null;
            p();
        }
        this.d = cameraView;
        if (cameraView != null) {
            addView(cameraView, mgf.e(-1, -1, 119));
        }
        CameraView cameraView3 = this.d;
        if (cameraView3 != null) {
            cameraView3.unlistenDraw(new xp2(this, (byte) 1));
        }
        this.d = cameraView;
        if (cameraView != null) {
            cameraView.listenDraw(new xp2(this, (byte) 1));
        }
        p();
        invalidate();
    }

    public void setCancelGestures(Runnable runnable) {
        this.p0 = runnable;
    }

    public void setMuted(boolean z) {
        if (this.z0 == z) {
            return;
        }
        this.z0 = z;
    }

    public void setOnCameraThumbClick(Runnable runnable) {
        this.a0 = runnable;
    }

    public void setPlaying(boolean z) {
        boolean z2 = this.x0;
        this.x0 = true;
        if (this.u0 != z) {
            this.u0 = z;
            if (!z) {
                this.y0 = getPosition();
            } else if (z2) {
                m(this.y0, false);
            } else {
                this.t0 = false;
            }
            if (this.r0) {
                xp2 xp2Var = this.A0;
                cn.r(xp2Var);
                xp2Var.run();
            }
        }
    }

    public void setPreview(boolean z) {
        if (this.r0 != z) {
            this.r0 = z;
            ArrayList arrayList = this.h;
            int i = 0;
            if (z) {
                to0 to0Var = this.K;
                if (to0Var != null) {
                    to0Var.d();
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((aq2) arrayList.get(i2)).a = i2;
                }
            }
            this.t0 = false;
            this.y0 = 0L;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                aq2 aq2Var = (aq2) obj;
                zp2 zp2Var = aq2Var.d;
                if (zp2Var != null) {
                    zp2Var.setAudioEnabled(z, true);
                    if (z && !this.u0) {
                        aq2Var.d.pause();
                    } else {
                        aq2Var.d.play();
                    }
                }
            }
            xp2 xp2Var = this.A0;
            cn.r(xp2Var);
            if (z) {
                this.s0 = System.currentTimeMillis();
                cn.h3(xp2Var, 1000.0f / cn.r);
            }
        }
    }

    public void setPreviewView(s39 s39Var) {
        this.w0 = s39Var;
    }

    public void setResetState(Runnable runnable) {
        this.q0 = runnable;
    }

    @Override
    public void setScrimHidden(boolean z) {
        rl4.b(this, z);
    }

    public void setTimelineView(kdc kdcVar) {
        this.v0 = kdcVar;
    }
}
