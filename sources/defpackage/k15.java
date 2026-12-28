package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RecordingCanvas;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import org.telegram.messenger.Utilities;
public final class k15 {
    public static String k;
    public static BitmapShader l;
    public float a;
    public float b;
    public final Paint c;
    public final Paint d;
    public final RuntimeShader e;
    public final RuntimeShader f;
    public final RuntimeShader g;
    public final RuntimeShader[] h;
    public final RenderNode i;
    public final float[] j;

    public k15(RuntimeShader runtimeShader, RuntimeShader runtimeShader2, RuntimeShader runtimeShader3) {
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        this.i = aw1.m();
        this.j = new float[128];
        this.e = runtimeShader;
        this.f = runtimeShader2;
        this.g = runtimeShader3;
        this.h = new RuntimeShader[]{runtimeShader, runtimeShader2, runtimeShader3};
        paint.setShader(runtimeShader);
        paint2.setShader(runtimeShader2);
    }

    public static k15 a(int i) {
        try {
            if (k == null) {
                k = nm.z2(null, 2131624051);
                Bitmap createBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                l = new BitmapShader(createBitmap, tileMode, tileMode);
            }
            ed.c();
            RuntimeShader e = ed.e(k);
            ed.c();
            RuntimeShader e2 = ed.e(k);
            ed.c();
            RuntimeShader e3 = ed.e(k);
            e.setFloatUniform("front", 0.0f);
            e2.setFloatUniform("front", 1.0f);
            e3.setFloatUniform("front", 2.0f);
            e3.setFloatUniform("lensDim", 0.0f);
            RuntimeShader[] runtimeShaderArr = {e, e2, e3};
            for (int i2 = 0; i2 < 3; i2++) {
                RuntimeShader runtimeShader = runtimeShaderArr[i2];
                runtimeShader.setColorUniform("tint", i);
                runtimeShader.setFloatUniform("pullSquash", 0.0f, 0.0f, 0.0f, 0.0f);
                runtimeShader.setFloatUniform("starCount", 0.0f);
                runtimeShader.setFloatUniform("hasIcon", 0.0f);
                runtimeShader.setInputShader("icon", l);
                runtimeShader.setInputShader("content", l);
            }
            return new k15(e, e2, e3);
        } catch (Exception e4) {
            tg4.g(e4, true);
            return null;
        }
    }

    public final void b(Canvas canvas, RenderNode renderNode, float f, float f2, float f3, float f4, float f5) {
        int ceil = ((int) Math.ceil(f3 * 2.739f * f4)) + 2;
        int floor = ((int) Math.floor(f)) - ceil;
        int floor2 = ((int) Math.floor(f2)) - ceil;
        int i = ceil << 1;
        this.i.setPosition(0, 0, i, i);
        RecordingCanvas beginRecording = this.i.beginRecording(i, i);
        beginRecording.translate(-floor, -floor2);
        beginRecording.drawRenderNode(renderNode);
        this.i.endRecording();
        this.g.setFloatUniform("pixel", 1.0f / f4);
        float f6 = floor;
        float f7 = floor2;
        this.g.setFloatUniform("lensCenter", f - f6, f2 - f7);
        this.g.setFloatUniform("lensScale", f4);
        this.g.setFloatUniform("lensDim", f5);
        this.i.setRenderEffect(RenderEffect.createRuntimeShaderEffect(this.g, "content"));
        canvas.save();
        float f8 = (this.a * f4) + 1.0f;
        canvas.clipRect(f - f8, f2 - f8, f + f8, f2 + f8);
        canvas.translate(f6, f7);
        canvas.drawRenderNode(this.i);
        canvas.restore();
    }

    public final void c(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13) {
        int i = (int) (255.0f * f13);
        float f14 = f9;
        float f15 = f10;
        float hypot = (float) Math.hypot(f14, f15);
        this.a = du2.i(hypot, 0.45f, ((Math.min(hypot / f, 0.8f) * 0.9f) + 1.25f) * f, 2.0f);
        this.b = Utilities.i(0.12f * f, 4.5f, 2.0f) * 5.0f;
        RuntimeShader[] runtimeShaderArr = this.h;
        int length = runtimeShaderArr.length;
        int i2 = 0;
        while (i2 < length) {
            RuntimeShader runtimeShader = runtimeShaderArr[i2];
            runtimeShader.setFloatUniform("radius", f);
            runtimeShader.setFloatUniform("pixel", f2);
            runtimeShader.setFloatUniform("motion", f3, f4, f5, f6);
            runtimeShader.setFloatUniform("extra", f7, f8);
            runtimeShader.setFloatUniform("pullSquash", f14, f15, f11, f12);
            i2++;
            f14 = f9;
            f15 = f10;
        }
        this.c.setAlpha(i);
        this.d.setAlpha(i);
        this.i.setAlpha(f13);
    }

    public final void d(Bitmap bitmap) {
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        bitmapShader.setFilterMode(2);
        RuntimeShader[] runtimeShaderArr = {this.e, this.f};
        for (int i = 0; i < 2; i++) {
            RuntimeShader runtimeShader = runtimeShaderArr[i];
            runtimeShader.setInputShader("icon", bitmapShader);
            runtimeShader.setFloatUniform("hasIcon", 1.0f);
        }
    }

    public final void e(int i, float[] fArr) {
        int min = Math.min(i, 16);
        float[] fArr2 = this.j;
        System.arraycopy(fArr, 0, fArr2, 0, min << 3);
        RuntimeShader[] runtimeShaderArr = {this.e, this.f};
        for (int i2 = 0; i2 < 2; i2++) {
            RuntimeShader runtimeShader = runtimeShaderArr[i2];
            runtimeShader.setFloatUniform("stars", fArr2);
            runtimeShader.setFloatUniform("starCount", min);
        }
    }
}
