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
public abstract class rl2 extends FrameLayout implements vx5 {
    public final ol2 A0;
    public final int H;
    public final LinearGradient I;
    public final Matrix J;
    public final nn0 K;
    public final ol2 L;
    public final un M;
    public final un[] N;
    public final un O;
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
    public final j63 b;
    public boolean b0;
    public final m39 c;
    public float c0;
    public CameraView d;
    public float d0;
    public Object e;
    public float e0;
    public il2 f;
    public float f0;
    public float g0;
    public final ArrayList h;
    public float h0;
    public boolean i0;
    public boolean j0;
    public ql2 k0;
    public ql2 l0;
    public ol2 m0;
    public final ArrayList n;
    public ql2 n0;
    public boolean o0;
    public Runnable p0;
    public Runnable q0;
    public ql2 r;
    public boolean r0;
    public ql2 s;
    public long s0;
    public boolean t0;
    public boolean u0;
    public oze v0;
    public final Paint w;
    public ur8 w0;
    private final Path x;
    public boolean x0;
    public final float[] y;
    public long y0;
    public boolean z0;

    public rl2(Activity activity, nn0 nn0Var, FrameLayout frameLayout, j63 j63Var) {
        super(activity);
        this.c = new m39(new ol2(this, (byte) 1));
        this.f = new il2(".");
        ArrayList arrayList = new ArrayList();
        this.h = arrayList;
        this.n = new ArrayList();
        Paint paint = new Paint(1);
        this.w = paint;
        this.x = new Path();
        this.y = new float[8];
        this.L = new ol2(this, (byte) 2);
        t43 t43Var = t43.h;
        this.M = new un(this, 0L, 320L, t43Var);
        this.N = new un[]{new un(this, 0L, 320L, t43Var), new un(this, 0L, 320L, t43Var), new un(this, 0L, 320L, t43Var), new un(this, 0L, 320L, t43Var), new un(this, 0L, 320L, t43Var)};
        this.O = new un(this, 0L, 320L, t43Var);
        this.P = new float[5];
        this.Q = new float[5];
        this.T = new RectF();
        this.U = new Path();
        this.W = true;
        this.u0 = true;
        this.x0 = true;
        this.A0 = new ol2(this, (byte) 3);
        this.K = nn0Var;
        this.a = frameLayout;
        this.b = j63Var;
        setBackgroundColor(-14737633);
        ql2 ql2Var = new ql2(this);
        ql2Var.b((hl2) this.f.e.get(0), false);
        ql2Var.m = true;
        if (this.o0) {
            ql2Var.c.H();
        }
        arrayList.add(ql2Var);
        this.r = ql2Var;
        this.s = null;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setStrokeWidth(pm.M(8.0f));
        int M = pm.M(300.0f);
        this.H = M;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, M, 0.0f, new int[]{0, -1, -1, 0}, new float[]{0.0f, 0.2f, 0.8f, 1.0f}, Shader.TileMode.CLAMP);
        this.I = linearGradient;
        this.J = new Matrix();
        paint.setShader(linearGradient);
        setWillNotDraw(false);
    }

    public static void e(Canvas canvas, Drawable drawable, RectF rectF, float f) {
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
            canvas.drawColor(ave.q1(drawable.getAlpha() * f, -16777216));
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
        ol2 ol2Var = this.m0;
        if (ol2Var != null) {
            pm.r(ol2Var);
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
            ((ql2) obj).a(null);
        }
        q();
    }

    @Override
    public final void c(RectF rectF) {
        ql2 ql2Var = this.n0;
        if (ql2Var != null) {
            hl2 hl2Var = ql2Var.h;
            il2 il2Var = hl2Var.a;
            int i = hl2Var.b;
            int i2 = hl2Var.c;
            float f = il2Var.c;
            float f2 = this.N[i2].f(false, il2Var.d[i2]);
            rectF.set((getMeasuredWidth() / f2) * i, (getMeasuredHeight() / f) * i2, (getMeasuredWidth() / f2) * (i + 1), (getMeasuredHeight() / f) * (i2 + 1));
            return;
        }
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override
    public final void d(Canvas canvas, float f) {
        ql2 ql2Var = this.n0;
        if (ql2Var != null) {
            hl2 hl2Var = ql2Var.h;
            il2 il2Var = hl2Var.a;
            int i = hl2Var.b;
            int i2 = hl2Var.c;
            float f2 = il2Var.c;
            float f3 = this.N[i2].f(false, il2Var.d[i2]);
            float measuredWidth = (getMeasuredWidth() / f3) * i;
            float measuredHeight = (getMeasuredHeight() / f2) * i2;
            float measuredWidth2 = (getMeasuredWidth() / f3) * (i + 1);
            float measuredHeight2 = (getMeasuredHeight() / f2) * (i2 + 1);
            RectF rectF = this.T;
            rectF.set(measuredWidth, measuredHeight, measuredWidth2, measuredHeight2);
            f(canvas, rectF, this.n0);
        }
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
        nn0 nn0Var;
        float f5;
        float f6;
        float f7;
        float f8;
        ql2 ql2Var;
        float f9;
        int i;
        if (this.R != null && Build.VERSION.SDK_INT >= 29 && canvas.isHardwareAccelerated()) {
            RenderNode h = jn0.h(this.R);
            h.setPosition(0, 0, getWidth(), getHeight());
            recordingCanvas = h.beginRecording();
        } else {
            recordingCanvas = canvas;
        }
        super.dispatchDraw(recordingCanvas);
        boolean i2 = i();
        un unVar = this.M;
        un[] unVarArr = this.N;
        float f10 = 0.0f;
        if (!i2 && !this.j0 && !this.i0) {
            float f11 = unVar.c;
            il2 il2Var = this.f;
            if (f11 == il2Var.c && unVarArr[0].c == il2Var.d[0]) {
                m39 m39Var = this.c;
                if (!m39Var.b && m39Var.d.c <= 0.0f) {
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
        float f12 = unVar.f(false, this.f.c);
        int i3 = 0;
        while (true) {
            d = f12;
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
            if (i5 >= unVarArr.length) {
                break;
            }
            unVarArr[i5].f(false, 1.0f);
            i5++;
        }
        int i6 = 0;
        boolean z = false;
        float f13 = 0.0f;
        while (true) {
            arrayList = this.h;
            f2 = f;
            int size = arrayList.size();
            f3 = f10;
            rectF = this.T;
            if (i6 >= size) {
                break;
            }
            ql2 ql2Var2 = (ql2) arrayList.get(i6);
            hl2 hl2Var = ql2Var2.h;
            int i7 = hl2Var.c;
            float f14 = e;
            int i8 = hl2Var.b;
            float f15 = f12;
            un[] unVarArr2 = unVarArr;
            float f16 = unVarArr[i7].f(false, hl2Var.a.d[i7]);
            if (!this.j0 && !this.i0) {
                i = i7;
                rectF.set((getMeasuredWidth() / f16) * i8, (getMeasuredHeight() / f15) * i7, (getMeasuredWidth() / f16) * (i8 + 1), (getMeasuredHeight() / f15) * (i + 1));
            } else {
                i = i7;
                pm.Z1(ql2Var2.l, ql2Var2.j, ql2Var2.k, rectF);
            }
            fArr2[i] = Math.min(fArr2[i], rectF.left);
            fArr[i] = Math.max(fArr[i], rectF.right);
            f13 = Math.max(f13, rectF.bottom);
            if (f14 <= f3 || ql2Var2 != this.l0) {
                if (this.r0 && ql2Var2.d != null) {
                    z = true;
                }
                f(recordingCanvas, rectF, ql2Var2);
            }
            i6++;
            f = f2;
            f10 = f3;
            e = f14;
            f12 = f15;
            unVarArr = unVarArr2;
        }
        float f17 = e;
        float f18 = f12;
        un[] unVarArr3 = unVarArr;
        int i9 = 0;
        while (true) {
            ArrayList arrayList2 = this.n;
            if (i9 >= arrayList2.size()) {
                break;
            }
            ql2 ql2Var3 = (ql2) arrayList2.get(i9);
            hl2 hl2Var2 = ql2Var3.h;
            int i10 = hl2Var2.c;
            int i11 = hl2Var2.b;
            un unVar2 = unVarArr3[i10];
            int[] iArr = this.f.d;
            int i12 = i9;
            if (i10 >= iArr.length) {
                f9 = f2;
            } else {
                f9 = iArr[i10];
            }
            float f19 = unVar2.f(false, f9);
            rectF.set((getMeasuredWidth() / f19) * i11, (getMeasuredHeight() / f18) * i10, (getMeasuredWidth() / f19) * (i11 + 1), (i10 + 1) * (getMeasuredHeight() / f18));
            fArr2[i10] = Math.min(fArr2[i10], rectF.left);
            fArr[i10] = Math.max(fArr[i10], rectF.right);
            f13 = Math.max(f13, rectF.bottom);
            if (this.r0 && ql2Var3.d != null) {
                z = true;
            }
            f(recordingCanvas, rectF, ql2Var3);
            i9 = i12 + 1;
        }
        if (!this.i0) {
            int i13 = 0;
            while (i13 < Math.ceil(d)) {
                if (fArr2[i13] >= f3) {
                    rectF.set(f3, (getMeasuredHeight() / f18) * i13, fArr2[i13], (getMeasuredHeight() / f18) * (i13 + 1));
                    f(recordingCanvas, rectF, null);
                }
                if (fArr[i13] < getMeasuredWidth()) {
                    rectF.set(fArr[i13], (getMeasuredHeight() / f18) * i13, getMeasuredWidth(), (getMeasuredHeight() / f18) * (i13 + 1));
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
        if (f17 > f4 && (ql2Var = this.l0) != null) {
            hl2 hl2Var3 = ql2Var.h;
            int i14 = hl2Var3.c;
            int i15 = hl2Var3.b;
            float f20 = unVarArr3[i14].f(false, this.f.d[i14]);
            if (this.i0) {
                pm.Z1(ql2Var.l, ql2Var.j, ql2Var.k, rectF);
            } else {
                rectF.set((getMeasuredWidth() / f20) * i15, (getMeasuredHeight() / f18) * i14, (getMeasuredWidth() / f20) * (i15 + 1), (getMeasuredHeight() / f18) * (i14 + 1));
            }
            recordingCanvas.save();
            recordingCanvas.translate(pm.V1(this.e0, this.g0, ql2Var.l) * f17, pm.V1(this.f0, this.h0, ql2Var.l) * f17);
            f(recordingCanvas, rectF, ql2Var);
            recordingCanvas.restore();
        }
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            ql2 ql2Var4 = (ql2) arrayList.get(i16);
            hl2 hl2Var4 = ql2Var4.h;
            float f21 = ql2Var4.b.f(false, 0.0f);
            if (f21 > 0.0f) {
                int i17 = hl2Var4.c;
                int i18 = hl2Var4.c;
                int i19 = hl2Var4.b;
                float f22 = unVarArr3[i17].f(false, hl2Var4.a.d[i17]);
                if (!this.j0 && !this.i0) {
                    rectF.set((getMeasuredWidth() / f22) * i19, (getMeasuredHeight() / f18) * i18, (getMeasuredWidth() / f22) * (i19 + 1), (getMeasuredHeight() / f18) * (i18 + 1));
                } else {
                    pm.Z1(ql2Var4.l, ql2Var4.j, ql2Var4.k, rectF);
                }
                RectF rectF2 = pm.P;
                rectF2.set(rectF);
                rectF2.inset(pm.M(4.0f), pm.M(4.0f));
                Matrix matrix = this.J;
                matrix.reset();
                float f23 = rectF.left;
                int i20 = this.H;
                matrix.postTranslate(pm.V1(((float) Math.sqrt((i20 * i20) << 1)) * (-1.4f), (float) Math.sqrt((rectF.height() * rectF.height()) + (rectF.width() * rectF.width())), f2 - f21) + f23, 0.0f);
                matrix.postRotate(-25.0f);
                this.I.setLocalMatrix(matrix);
                Paint paint = this.w;
                paint.setAlpha(255);
                this.x.rewind();
                hl2 hl2Var5 = ql2Var4.h;
                if (hl2Var5.b == 0 && hl2Var5.c == 0) {
                    f5 = pm.M(8.0f);
                } else {
                    f5 = 0.0f;
                }
                float[] fArr3 = this.y;
                fArr3[1] = f5;
                fArr3[0] = f5;
                hl2 hl2Var6 = ql2Var4.h;
                if (hl2Var6.b == hl2Var6.a.b - 1 && hl2Var6.c == 0) {
                    f6 = pm.M(8.0f);
                } else {
                    f6 = 0.0f;
                }
                fArr3[2] = f6;
                fArr3[1] = f6;
                hl2 hl2Var7 = ql2Var4.h;
                int i21 = hl2Var7.b;
                il2 il2Var2 = hl2Var7.a;
                if (i21 == il2Var2.b - 1 && hl2Var7.c == il2Var2.c - 1) {
                    f7 = pm.M(8.0f);
                } else {
                    f7 = 0.0f;
                }
                fArr3[4] = f7;
                fArr3[3] = f7;
                hl2 hl2Var8 = ql2Var4.h;
                if (hl2Var8.b == 0 && hl2Var8.c == hl2Var8.a.c - 1) {
                    f8 = pm.M(8.0f);
                } else {
                    f8 = 0.0f;
                }
                fArr3[6] = f8;
                fArr3[5] = f8;
                this.x.addRoundRect(rectF2, fArr3, Path.Direction.CW);
                recordingCanvas.drawPath(this.x, paint);
            }
        }
        if (z && (nn0Var = this.K) != null) {
            nn0Var.d();
        }
        h(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl2.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.d && pm.n0) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void f(android.graphics.Canvas r8, android.graphics.RectF r9, defpackage.ql2 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl2.f(android.graphics.Canvas, android.graphics.RectF, ql2):void");
    }

    public final void g(float f, Canvas canvas, RectF rectF, View view) {
        m39 m39Var;
        TextureView textureView;
        Bitmap bitmap;
        if (view != null) {
            float max = Math.max(rectF.width() / view.getWidth(), rectF.height() / view.getHeight());
            canvas.save();
            canvas.translate(rectF.centerX(), rectF.centerY());
            canvas.clipRect((-rectF.width()) / 2.0f, (-rectF.height()) / 2.0f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            canvas.scale(max, max);
            canvas.translate((-view.getWidth()) / 2.0f, (-view.getHeight()) / 2.0f);
            if (pm.n0) {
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
                canvas.drawColor(ave.q1(view.getAlpha() * f, -16777216));
            }
            canvas.restore();
            if (view == this.d && (m39Var = this.c) != null) {
                m39Var.a(canvas, rectF);
            }
        }
    }

    public Object getBlurRenderNode() {
        Shader.TileMode tileMode;
        if (this.R == null && Build.VERSION.SDK_INT >= 31) {
            this.R = new RenderNode("CameraViewRenderNode");
            RenderNode renderNode = new RenderNode("CameraViewRenderNodeBlur");
            this.S = renderNode;
            tileMode = Shader.TileMode.DECAL;
            renderNode.setRenderEffect(RenderEffect.createBlurEffect(pm.M(32.0f), pm.M(32.0f), tileMode));
        }
        return this.S;
    }

    public ArrayList<bbb> getContent() {
        ArrayList<bbb> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            bbb bbbVar = ((ql2) obj).n;
            if (bbbVar != null) {
                arrayList.add(bbbVar);
            }
        }
        return arrayList;
    }

    public ql2 getCurrent() {
        return this.r;
    }

    public long getDuration() {
        ql2 mainPart;
        bbb bbbVar;
        if (!this.r0 || (mainPart = getMainPart()) == null || (bbbVar = mainPart.n) == null) {
            return 1L;
        }
        return Math.max(Math.min((bbbVar.W - bbbVar.V) * ((float) bbbVar.h0), 59500L), 1L);
    }

    public int getFilledCount() {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                if (((ql2) arrayList.get(i)).n != null) {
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

    public il2 getLayout() {
        return this.f;
    }

    public ql2 getMainPart() {
        ql2 ql2Var = null;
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
            ql2 ql2Var2 = (ql2) obj;
            bbb bbbVar = ql2Var2.n;
            if (bbbVar != null && bbbVar.K) {
                long j2 = bbbVar.h0;
                bx bxVar = ql2Var2.d;
                if (bxVar != null && bxVar.getDuration() > 0) {
                    j2 = ql2Var2.d.getDuration();
                }
                if (j2 > j) {
                    ql2Var = ql2Var2;
                    j = j2;
                }
            }
        }
        return ql2Var;
    }

    public ql2 getNext() {
        return this.s;
    }

    public ArrayList<Integer> getOrder() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.h;
            if (i < arrayList2.size()) {
                i = zo6.h(((ql2) arrayList2.get(i)).a, i, 1, arrayList);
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
        ql2 mainPart = getMainPart();
        if (mainPart != null) {
            bbb bbbVar = mainPart.n;
            j = bbbVar.X + (bbbVar.V * ((float) bbbVar.h0));
        }
        return getPosition() + j;
    }

    public int getTotalCount() {
        return this.h.size();
    }

    public final void h(Canvas canvas) {
        if (this.R != null && Build.VERSION.SDK_INT >= 29 && canvas.isHardwareAccelerated()) {
            RenderNode h = jn0.h(this.R);
            h.endRecording();
            canvas.drawRenderNode(h);
            Object obj = this.S;
            if (obj != null) {
                RenderNode h2 = jn0.h(obj);
                h2.setPosition(0, 0, getWidth(), getHeight());
                h2.beginRecording().drawRenderNode(h);
                h2.endRecording();
            }
        }
    }

    public final boolean i() {
        if (this.f.e.size() > 1) {
            return true;
        }
        return false;
    }

    public final void j(RectF rectF, hl2 hl2Var) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            Point point = pm.q;
            measuredWidth = point.x;
            measuredHeight = point.y;
        }
        il2 il2Var = hl2Var.a;
        int[] iArr = il2Var.d;
        int i = hl2Var.c;
        float f = measuredWidth / iArr[i];
        int i2 = hl2Var.b;
        float f2 = measuredHeight / il2Var.c;
        rectF.set(i2 * f, i * f2, f * (i2 + 1), f2 * (i + 1));
    }

    public final void k(RectF rectF, hl2 hl2Var) {
        boolean z;
        boolean z2;
        boolean z3;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            Point point = pm.q;
            int i = point.x;
            measuredHeight = point.y;
            measuredWidth = i;
        }
        j(rectF, hl2Var);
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

    public final boolean l(bbb bbbVar) {
        if (bbbVar.K) {
            ArrayList arrayList = this.h;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                bbb bbbVar2 = ((ql2) obj).n;
                if (bbbVar2 != null && bbbVar2.K && bbbVar2.P > 0.0f) {
                    bbbVar.P = 0.0f;
                    break;
                }
            }
        }
        ql2 ql2Var = this.r;
        if (ql2Var != null) {
            ql2Var.a(bbbVar);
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
                ol2 ol2Var = this.A0;
                pm.r(ol2Var);
                ol2Var.run();
            }
        }
    }

    public final void n(bbb bbbVar) {
        if (bbbVar != null && bbbVar.T != null) {
            o(bbbVar.S);
            int i = 0;
            while (true) {
                ArrayList arrayList = this.h;
                if (i < arrayList.size()) {
                    ((ql2) arrayList.get(i)).a((bbb) bbbVar.T.get(i));
                    i++;
                } else {
                    return;
                }
            }
        } else {
            b();
        }
    }

    public final void o(il2 il2Var) {
        hl2 hl2Var;
        ql2 ql2Var;
        if (il2Var == null) {
            il2Var = new il2(".");
        }
        ArrayList arrayList = il2Var.e;
        this.f = il2Var;
        ol2 ol2Var = this.L;
        pm.r(ol2Var);
        int i = 0;
        while (true) {
            int size = arrayList.size();
            ArrayList arrayList2 = this.h;
            if (i < Math.max(size, arrayList2.size())) {
                if (i < arrayList.size()) {
                    hl2Var = (hl2) arrayList.get(i);
                } else {
                    hl2Var = null;
                }
                if (i < arrayList2.size()) {
                    ql2Var = (ql2) arrayList2.get(i);
                } else {
                    ql2Var = null;
                }
                if (ql2Var == null && hl2Var != null) {
                    ql2 ql2Var2 = new ql2(this);
                    if (this.o0) {
                        ql2Var2.c.H();
                    }
                    ql2Var2.b(hl2Var, true);
                    arrayList2.add(ql2Var2);
                } else if (hl2Var != null) {
                    ql2Var.b(hl2Var, true);
                } else if (ql2Var != null) {
                    this.n.add(ql2Var);
                    arrayList2.remove(ql2Var);
                    ql2Var.b(null, true);
                    i--;
                }
                i++;
            } else {
                q();
                invalidate();
                pm.i3(ol2Var, 360L);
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
                ((ql2) arrayList.get(i)).c.H();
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
                ((ql2) arrayList.get(i)).c.J();
                i++;
            } else {
                this.o0 = false;
                pm.r(this.A0);
                return;
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ql2 ql2Var;
        bbb bbbVar;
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
                        if (childAt == ((ql2) arrayList.get(i6)).e) {
                            ql2Var = (ql2) arrayList.get(i6);
                            break;
                        }
                        i6++;
                    } else {
                        ql2Var = null;
                        break;
                    }
                }
                if (ql2Var != null && (bbbVar = ql2Var.n) != null && (i3 = bbbVar.k0) > 0 && (i4 = bbbVar.l0) > 0) {
                    if (bbbVar.Q % 90 == 1) {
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
            ql2 ql2Var = (ql2) arrayList.get(i);
            if (ql2Var.n == null) {
                if (this.r == null) {
                    this.r = ql2Var;
                } else {
                    this.s = ql2Var;
                    break;
                }
            }
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ql2 ql2Var2 = (ql2) arrayList.get(i2);
            if (ql2Var2 == this.r) {
                z = true;
            } else {
                z = false;
            }
            ql2Var2.m = z;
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
            cameraView2.unlistenDraw(new ol2(this, (byte) 1));
            pm.F2(this.d);
            this.d = null;
            p();
        }
        this.d = cameraView;
        if (cameraView != null) {
            addView(cameraView, g2i.e(-1, -1, 119));
        }
        CameraView cameraView3 = this.d;
        if (cameraView3 != null) {
            cameraView3.unlistenDraw(new ol2(this, (byte) 1));
        }
        this.d = cameraView;
        if (cameraView != null) {
            cameraView.listenDraw(new ol2(this, (byte) 1));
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
                ol2 ol2Var = this.A0;
                pm.r(ol2Var);
                ol2Var.run();
            }
        }
    }

    public void setPreview(boolean z) {
        if (this.r0 != z) {
            this.r0 = z;
            ArrayList arrayList = this.h;
            int i = 0;
            if (z) {
                nn0 nn0Var = this.K;
                if (nn0Var != null) {
                    nn0Var.d();
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((ql2) arrayList.get(i2)).a = i2;
                }
            }
            this.t0 = false;
            this.y0 = 0L;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ql2 ql2Var = (ql2) obj;
                bx bxVar = ql2Var.d;
                if (bxVar != null) {
                    bxVar.setAudioEnabled(z, true);
                    if (z && !this.u0) {
                        ql2Var.d.pause();
                    } else {
                        ql2Var.d.play();
                    }
                }
            }
            ol2 ol2Var = this.A0;
            pm.r(ol2Var);
            if (z) {
                this.s0 = System.currentTimeMillis();
                pm.i3(ol2Var, 1000.0f / pm.r);
            }
        }
    }

    public void setPreviewView(ur8 ur8Var) {
        this.w0 = ur8Var;
    }

    public void setResetState(Runnable runnable) {
        this.q0 = runnable;
    }

    @Override
    public void setScrimHidden(boolean z) {
        of4.a(this, z);
    }

    public void setTimelineView(oze ozeVar) {
        this.v0 = ozeVar;
    }
}
