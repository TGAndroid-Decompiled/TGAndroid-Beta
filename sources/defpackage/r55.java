package defpackage;

import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
public final class r55 {
    public static String f;
    public final Paint a;
    public final Paint b;
    public final RuntimeShader c;
    public final RuntimeShader d;
    public final RenderNode e;

    public r55(RuntimeShader runtimeShader, RuntimeShader runtimeShader2) {
        BlendMode blendMode;
        Paint paint = new Paint();
        this.a = paint;
        Paint paint2 = new Paint();
        this.b = paint2;
        this.e = new RenderNode("giftClub");
        this.c = runtimeShader;
        this.d = runtimeShader2;
        paint.setShader(runtimeShader);
        paint2.setShader(runtimeShader2);
        blendMode = BlendMode.PLUS;
        paint2.setBlendMode(blendMode);
    }

    public static r55 a() {
        try {
            if (f == null) {
                f = an.z2(null, 2131624052);
            }
            id.c();
            RuntimeShader e = id.e(f);
            id.c();
            RuntimeShader e2 = id.e(f);
            e.setFloatUniform("mode", 0.0f);
            e2.setFloatUniform("mode", 1.0f);
            RuntimeShader[] runtimeShaderArr = {e, e2};
            for (int i = 0; i < 2; i++) {
                RuntimeShader runtimeShader = runtimeShaderArr[i];
                runtimeShader.setFloatUniform("music", 0.0f, 0.0f);
                runtimeShader.setFloatUniform("fallback", 1.0f, 1.0f, 1.0f);
                runtimeShader.setFloatUniform("dropCount", 0.0f);
            }
            return new r55(e, e2);
        } catch (Exception e3) {
            mk4.g(e3, true);
            return null;
        }
    }

    public final void b(Canvas canvas, float f2, float f3, float f4) {
        int ceil = (int) Math.ceil(f2 * 0.25f);
        int ceil2 = (int) Math.ceil(f3 * 0.25f);
        if (ceil > 0 && ceil2 > 0) {
            this.e.setPosition(0, 0, ceil, ceil2);
            this.e.setUseCompositingLayer(true, null);
            RecordingCanvas beginRecording = this.e.beginRecording(ceil, ceil2);
            float f5 = 0.25f * f4;
            beginRecording.scale(f5, f5);
            beginRecording.drawRect(0.0f, 0.0f, f2 / f4, f3 / f4, this.a);
            this.e.endRecording();
            canvas.save();
            canvas.scale(4.0f, 4.0f);
            canvas.drawRenderNode(this.e);
            canvas.restore();
        }
    }

    public final void c(float f2, float f3, float f4, float f5, float f6, float f7, int i, float[] fArr, int i2) {
        this.c.setFloatUniform("avatar", f2, f3, f4, f5);
        this.c.setFloatUniform("music", f6, f7);
        this.c.setFloatUniform("fallback", Color.red(i) / 255.0f, Color.green(i) / 255.0f, Color.blue(i) / 255.0f);
        this.c.setFloatUniform("drops", fArr);
        this.c.setFloatUniform("dropCount", i2);
        this.a.setShader(this.c);
    }

    public final void d(float f2, float f3, float f4, float f5, int i, float[] fArr) {
        this.d.setFloatUniform("avatar", f2, f3, f4, 0.0f);
        this.d.setFloatUniform("drops", fArr);
        this.d.setFloatUniform("dropCount", i);
        Shader shader = this.d;
        Paint paint = this.b;
        paint.setShader(shader);
        paint.setAlpha((int) (f5 * 255.0f));
    }
}
