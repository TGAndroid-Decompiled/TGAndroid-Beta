package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.RuntimeShader;
import java.util.Arrays;
public final class c55 extends j2f {
    public final RenderNode a = bw1.s();
    public final RuntimeShader b = gc.d();
    public int c = -1;
    public int d = -1;
    public int e;
    public RenderEffect[] f;
    public float[] g;
    public float[] h;
    public final d55 i;

    public c55(d55 d55Var) {
        this.i = d55Var;
    }

    @Override
    public final void a(Rect rect, RectF rectF) {
        int i;
        float f;
        float f2;
        int i2;
        int height;
        y45 y45Var;
        int i3;
        float f3;
        float f4;
        int i4;
        int i5;
        int i6;
        int a;
        int a2;
        int h;
        int h2;
        d55 d55Var = this.i;
        y45 y45Var2 = d55Var.h;
        if (y45Var2 != null && y45Var2.i() && y45Var2.g() > 0) {
            i = 1;
        } else {
            i = 0;
        }
        if (i != 0) {
            int g = y45Var2.g();
            float f5 = i * g;
            f = d55.k(rectF.left, y45Var2.h(), g) - f5;
            f2 = d55.k(rectF.top, y45Var2.a(), g) - f5;
            i2 = g;
        } else {
            f = rectF.left;
            f2 = rectF.top;
            i2 = 1;
        }
        int i7 = i;
        float f6 = f2;
        float f7 = f - rectF.left;
        float f8 = f6 - rectF.top;
        float f9 = i2;
        int ceil = ((int) Math.ceil((rectF.right - f) / f9)) + i7;
        int ceil2 = ((int) Math.ceil((rectF.bottom - f6) / f9)) + i7;
        if (!d55Var.w && this.c == rect.width() && this.d == rect.height() && this.e == i2) {
            y45Var = y45Var2;
            f4 = f6;
            i3 = ceil;
            f3 = f9;
            i4 = ceil2;
        } else {
            int i8 = d55Var.y;
            if (i8 != 1 && i8 != 4) {
                height = rect.width();
            } else {
                height = rect.height();
            }
            float f10 = height;
            RuntimeShader runtimeShader = this.b;
            e55 e55Var = d55Var.E;
            e55Var.getClass();
            y45Var = y45Var2;
            i3 = ceil;
            f3 = f9;
            f4 = f6;
            i4 = ceil2;
            runtimeShader.setInputShader("alphaMask", d55Var.l(e55Var, f10, 0.0f, -1, i2));
            RuntimeShader runtimeShader2 = this.b;
            e55 e55Var2 = d55Var.F;
            e55Var2.getClass();
            runtimeShader2.setInputShader("overlay", d55Var.l(e55Var2, f10, 0.0f, d55Var.I, i2));
            this.b.setFloatUniform("background_color_premultiplied", Color.red(d55Var.I) / 255.0f, Color.green(d55Var.I) / 255.0f, Color.blue(d55Var.I) / 255.0f, 1.0f);
            this.c = rect.width();
            this.d = rect.height();
            this.e = i2;
            int i9 = i2 * i2;
            RenderEffect[] renderEffectArr = this.f;
            if (renderEffectArr != null && renderEffectArr.length == i9) {
                Arrays.fill(renderEffectArr, (Object) null);
            } else {
                this.f = new RenderEffect[i9];
                this.g = new float[i9];
                this.h = new float[i9];
            }
        }
        if (i7 != 0 && (h2 = (h = y45Var.h()) % i2) != 0) {
            if ((((h ^ i2) >> 31) | 1) > 0) {
                i5 = h2;
            } else {
                i5 = h2 + i2;
            }
        } else {
            i5 = 0;
        }
        if (i7 != 0 && (a2 = (a = y45Var.a()) % i2) != 0) {
            if ((((a ^ i2) >> 31) | 1) > 0) {
                i6 = a2;
            } else {
                i6 = a2 + i2;
            }
        } else {
            i6 = 0;
        }
        int i10 = (i6 * i2) + i5;
        float f11 = f7 / f3;
        float f12 = f8 / f3;
        RenderEffect renderEffect = this.f[i10];
        if (renderEffect == null || this.g[i10] != f11 || this.h[i10] != f12) {
            this.b.setFloatUniform("shader_offset", f11, f12);
            renderEffect = RenderEffect.createRuntimeShaderEffect(this.b, "content");
            this.f[i10] = renderEffect;
            this.g[i10] = f11;
            this.h[i10] = f12;
        }
        this.a.setPosition(0, 0, i3, i4);
        this.a.setPivotX(0.0f);
        this.a.setPivotY(0.0f);
        this.a.setScaleX(f3);
        this.a.setScaleY(f3);
        this.a.setTranslationX(f7);
        this.a.setTranslationY(f8);
        RecordingCanvas beginRecording = this.a.beginRecording();
        if (i7 != 0) {
            d55Var.h.e(f, f4, i2, beginRecording, rectF);
        } else {
            beginRecording.save();
            beginRecording.translate(-rectF.left, -rectF.top);
            d55Var.f.f(rectF.left, rectF.top, rectF.right, rectF.bottom, beginRecording);
            beginRecording.restore();
        }
        this.a.endRecording();
        this.a.setRenderEffect(renderEffect);
        d55Var.w = false;
    }

    @Override
    public final void b() {
        this.a.discardDisplayList();
        this.c = -1;
    }

    @Override
    public final void c(Canvas canvas) {
        canvas.drawRenderNode(this.a);
    }

    @Override
    public final boolean d() {
        return this.a.hasDisplayList();
    }

    @Override
    public final void e(float f) {
        this.a.setAlpha(f);
    }
}
