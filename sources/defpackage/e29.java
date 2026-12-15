package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RecordingCanvas;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class e29 extends View {
    public int E;
    public int F;
    public boolean G;
    public boolean H;
    public boolean I;
    public RenderNode J;
    public final ur5[] K;
    public final gn L;
    public final iw M;
    public boolean a;
    public final Object b;
    public final z39[] c;
    public final z39[] d;
    public volatile boolean e;
    public final Paint[] f;
    public n29 h;
    public int n;
    public int r;
    public final d29 s;
    public final d29 w;
    public int x;
    public int y;

    public e29(Context context) {
        super(context);
        boolean z;
        if (Build.VERSION.SDK_INT >= 31) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
        this.b = new Object();
        this.c = new z39[3];
        this.d = new z39[3];
        this.e = false;
        Paint[] paintArr = {new Paint(), new Paint()};
        this.f = paintArr;
        this.s = new d29(this, (byte) 0);
        this.w = new d29(this, (byte) 1);
        this.x = -1;
        this.G = false;
        this.H = false;
        this.I = false;
        this.K = new ur5[3];
        gn gnVar = new gn(this, 0L, 350L, f73.f);
        this.L = gnVar;
        this.M = new iw(this, (byte) 3);
        gnVar.e(true, 1.0f);
        if (this.a) {
            setLayerType(2, null);
            return;
        }
        setLayerType(1, paintArr[0]);
        setLayerType(1, paintArr[1]);
    }

    public static void e(ImageReceiver imageReceiver, Canvas canvas, float f, float f2) {
        if (imageReceiver == null) {
            return;
        }
        int i = imageReceiver.X0[0];
        imageReceiver.q0(0);
        canvas.save();
        canvas.translate(0.0f, f - f2);
        imageReceiver.h(canvas, null);
        canvas.restore();
        canvas.save();
        canvas.scale(1.0f, -1.0f);
        canvas.translate(0.0f, (-f2) - f);
        canvas.scale(1.0f, 2.0f, 0.0f, f2);
        imageReceiver.h(canvas, null);
        canvas.restore();
        imageReceiver.q0(i);
    }

    private float getBlurRadius() {
        int o = joa.o();
        if (o != 1) {
            if (o != 2) {
                return 8.0f;
            }
            return 20.0f;
        }
        return 12.0f;
    }

    private float getRenderNodeScale() {
        return bm.M(1.0f);
    }

    public final void a(int i, Bitmap bitmap) {
        if (i < 2 && bitmap != null && !bitmap.isRecycled()) {
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, this.r / 6.0f, new int[]{0, -1}, new float[]{0.0f, bm.O(56.0f) / this.r}, Shader.TileMode.CLAMP);
            Shader.TileMode tileMode = Shader.TileMode.MIRROR;
            this.f[i].setShader(new ComposeShader(new BitmapShader(bitmap, tileMode, tileMode), linearGradient, PorterDuff.Mode.DST_IN));
        }
    }

    public final boolean b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e29.b():boolean");
    }

    public final void c() {
        RenderNode renderNode;
        n29 n29Var = this.h;
        if (n29Var != null) {
            iw iwVar = this.M;
            ArrayList arrayList = n29Var.l0;
            if (arrayList != null) {
                arrayList.remove(iwVar);
            }
            this.h = null;
        }
        this.e = false;
        a49.a.cancelRunnable(this.s);
        if (Build.VERSION.SDK_INT >= 29 && (renderNode = this.J) != null) {
            renderNode.discardDisplayList();
            this.J = null;
        }
        synchronized (this.b) {
            for (int i = 0; i < 3; i++) {
                z39 z39Var = this.c[i];
                if (z39Var != null) {
                    z39Var.a();
                    this.c[i] = null;
                }
                z39 z39Var2 = this.d[i];
                if (z39Var2 != null) {
                    z39Var2.a();
                    this.d[i] = null;
                }
                ur5 ur5Var = this.K[i];
                if (ur5Var != null) {
                    ur5Var.a(null);
                    this.K[i] = null;
                }
            }
            this.f[0].setShader(null);
            this.f[1].setShader(null);
        }
    }

    public final void d(Canvas canvas, l09 l09Var, float f, float f2, boolean z, float f3, float f4) {
        float f5;
        float f6;
        ImageReceiver imageReceiver;
        Canvas canvas2 = canvas;
        n29 n29Var = this.h;
        if (n29Var != null && n29Var.isAttachedToWindow() && this.h.getVisibility() != 8) {
            if (this.a && Build.VERSION.SDK_INT >= 31) {
                if (canvas2.isHardwareAccelerated()) {
                    if (l09Var == null && getVisibility() == 0 && getAlpha() > 0.0f) {
                        h();
                        ur5[] ur5VarArr = this.K;
                        ur5 ur5Var = ur5VarArr[0];
                        if (ur5Var != null) {
                            ur5Var.a(null);
                        }
                        ur5 ur5Var2 = ur5VarArr[1];
                        if (ur5Var2 != null) {
                            ur5Var2.a(null);
                        }
                        float renderNodeScale = getRenderNodeScale();
                        this.J.setPosition(0, 0, (int) Math.ceil(f / renderNodeScale), (int) Math.ceil((this.r + this.n) / renderNodeScale));
                        RecordingCanvas beginRecording = this.J.beginRecording();
                        float f7 = 1.0f / renderNodeScale;
                        beginRecording.scale(f7, f7);
                        beginRecording.save();
                        beginRecording.translate(-this.y, 0.0f);
                        g(beginRecording, 0);
                        beginRecording.restore();
                        if (this.y != 0) {
                            beginRecording.save();
                            beginRecording.translate((-this.y) + f, 0.0f);
                            g(beginRecording, 1);
                            beginRecording.restore();
                        }
                        this.J.endRecording();
                        this.J.setAlpha(this.L.e(false, 1.0f));
                        canvas2.save();
                        canvas2.scale(renderNodeScale, renderNodeScale);
                        canvas2.drawRenderNode(this.J);
                        canvas2.restore();
                        return;
                    } else if (l09Var != null) {
                        float measuredWidth = f / this.h.getMeasuredWidth();
                        float f8 = this.r * (1.0f - f3) * measuredWidth;
                        float renderNodeScale2 = getRenderNodeScale() * measuredWidth;
                        h();
                        this.J.setPosition(0, 0, (int) Math.ceil(f / renderNodeScale2), (int) Math.ceil((f6 + this.n) / renderNodeScale2));
                        RecordingCanvas beginRecording2 = this.J.beginRecording();
                        float f9 = 1.0f / renderNodeScale2;
                        beginRecording2.scale(f9, f9);
                        qm qmVar = l09Var.e;
                        if (qmVar != null) {
                            imageReceiver = qmVar.k;
                        } else {
                            imageReceiver = l09Var.a;
                        }
                        e(imageReceiver, beginRecording2, f8, f2);
                        if (l09Var.b0 && l09Var.W > 0.0f) {
                            e(l09Var.V, beginRecording2, f8, f2);
                        }
                        this.J.endRecording();
                        this.J.setAlpha(f4);
                        canvas2.translate(0.0f, -f8);
                        canvas2.scale(renderNodeScale2, renderNodeScale2);
                        canvas2.drawRenderNode(this.J);
                        return;
                    } else {
                        return;
                    }
                } else if (l09Var == null && !bm.n0) {
                    this.a = false;
                    setLayerType(1, this.f[0]);
                    setLayerType(1, this.f[1]);
                } else {
                    return;
                }
            }
            if (this.I || this.H || this.G || (this.f[0].getShader() == null && this.f[1].getShader() == null && !this.e)) {
                boolean b = b();
                if (!this.e && b) {
                    this.e = true;
                    ur3 ur3Var = a49.a;
                    ur3Var.cancelRunnable(this.s);
                    ur3Var.postRunnable(this.s);
                }
            }
            if (this.f[0].getShader() != null || this.f[1].getShader() != null) {
                synchronized (this.b) {
                    float f10 = f / this.E;
                    if (z) {
                        canvas2.translate(0.0f, (-f10) * this.F);
                    }
                    canvas2.scale(f10, f10);
                    float f11 = this.n / f10;
                    if (this.f[0].getShader() != null) {
                        canvas2.save();
                        canvas2.translate((-this.y) / f10, 0.0f);
                        canvas2.save();
                        canvas2.scale(1.0f, 2.0f, 0.0f, this.F);
                        float f12 = this.F;
                        f5 = 2.0f;
                        canvas2.drawRect(0.0f, f12, this.E, f12 + f11, this.f[0]);
                        canvas.restore();
                        this.f[0].setAlpha((int) (f4 * 255.0f));
                        float f13 = this.F;
                        canvas2 = canvas;
                        canvas2.drawRect(0.0f, f13 * f3, this.E, f13, this.f[0]);
                        this.f[0].setAlpha(255);
                        canvas2.restore();
                    } else {
                        f5 = 2.0f;
                    }
                    if (this.y != 0 && this.f[1].getShader() != null) {
                        canvas2.save();
                        canvas2.translate(((-this.y) + f) / f10, 0.0f);
                        canvas2.save();
                        canvas2.scale(1.0f, f5, 0.0f, this.F);
                        float f14 = this.F;
                        canvas2.drawRect(0.0f, f14, this.E, f14 + f11, this.f[1]);
                        canvas.restore();
                        this.f[1].setAlpha((int) (f4 * 255.0f));
                        float f15 = this.F;
                        canvas.drawRect(0.0f, f15 * f3, this.E, f15, this.f[1]);
                        this.f[1].setAlpha(255);
                        canvas.restore();
                    }
                }
            }
        }
    }

    public final void f(int i, View view) {
        z39 z39Var = this.c[i];
        if (view != null && !z39Var.e) {
            Canvas canvas = z39Var.a;
            canvas.save();
            canvas.scale(0.16666667f, 0.16666667f);
            canvas.translate(0.0f, this.r - view.getMeasuredHeight());
            view.draw(canvas);
            canvas.restore();
            z39Var.f = true;
        }
        if (i != 0 && (this.y == 0 || i != 1)) {
            return;
        }
        boolean z = view instanceof ur5;
        ur5[] ur5VarArr = this.K;
        if (z) {
            ur5VarArr[i] = (ur5) view;
        } else {
            ur5VarArr[i] = null;
        }
    }

    public final void g(Canvas canvas, int i) {
        View E = this.h.E(this.x + i);
        if (E != null) {
            int measuredHeight = E.getMeasuredHeight();
            canvas.save();
            canvas.translate(0.0f, this.r - measuredHeight);
            E.draw(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(1.0f, -1.0f);
            canvas.translate(0.0f, (-measuredHeight) - this.r);
            canvas.scale(1.0f, 2.0f, 0.0f, measuredHeight);
            E.draw(canvas);
            canvas.restore();
        }
        boolean z = E instanceof ur5;
        ur5[] ur5VarArr = this.K;
        if (z) {
            ur5 ur5Var = (ur5) E;
            ur5VarArr[i] = ur5Var;
            ur5Var.a(this.w);
            return;
        }
        ur5VarArr[i] = null;
    }

    public final void h() {
        BlendMode blendMode;
        if (this.J == null) {
            float renderNodeScale = getRenderNodeScale();
            this.J = new RenderNode("profileBlurNode");
            float[] fArr = {0.0f, bm.O(56.0f) / this.r};
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, this.r / renderNodeScale, new int[]{0, -1}, fArr, tileMode);
            float blurRadius = getBlurRadius();
            RenderNode renderNode = this.J;
            RenderEffect createBlurEffect = RenderEffect.createBlurEffect(blurRadius, blurRadius, tileMode);
            RenderEffect createShaderEffect = RenderEffect.createShaderEffect(linearGradient);
            blendMode = BlendMode.DST_IN;
            renderNode.setRenderEffect(RenderEffect.createBlendModeEffect(createBlurEffect, createShaderEffect, blendMode));
        }
    }

    public final void i(int i, int i2, int i3) {
        synchronized (this.b) {
            z39[] z39VarArr = this.c;
            z39 z39Var = z39VarArr[i];
            z39VarArr[i] = z39VarArr[i2];
            z39VarArr[i2] = z39Var;
            z39[] z39VarArr2 = this.d;
            z39 z39Var2 = z39VarArr2[i];
            z39VarArr2[i] = z39VarArr2[i2];
            z39VarArr2[i2] = z39Var2;
            if (i == 2) {
                if (z39Var2.f) {
                    a(i2, z39Var2.b);
                }
            } else {
                Paint[] paintArr = this.f;
                Paint paint = paintArr[i];
                paintArr[i] = paintArr[i2];
                paintArr[i2] = paint;
            }
            if (i3 != -1) {
                this.f[i3].setShader(null);
                z39 z39Var3 = this.c[i3];
                if (z39Var3 != null && !z39Var3.e && !z39Var3.d) {
                    z39Var3.f = false;
                    z39Var3.b.eraseColor(0);
                }
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        d(canvas, null, this.h.getMeasuredWidth(), this.h.getMeasuredHeight(), false, 0.0f, 1.0f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), this.r + this.n);
    }

    @Override
    public void setAlpha(float f) {
        super.setAlpha(f);
        if (f != 0.0f && this.a) {
            invalidate();
        }
    }

    public void setSize(int i) {
        if (this.n != i) {
            invalidate();
        }
        this.n = i;
        this.r = (int) (bm.M(64.0f) * 1.5f);
    }

    public void setView(n29 n29Var) {
        c();
        this.h = n29Var;
        this.x = n29Var.getCurrentItem();
        this.y = 0;
        n29Var.b(this.M);
    }
}
