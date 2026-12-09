package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
public final class tzc extends View {
    public boolean a;
    public final vzc b;

    public tzc(vzc vzcVar, Context context) {
        super(context);
        this.b = vzcVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        boolean z;
        super.onDraw(canvas);
        int save = canvas.save();
        float f4 = 336.0f;
        float f5 = 205.0f;
        canvas.scale(getWidth() / 336.0f, getHeight() / 205.0f);
        vzc vzcVar = this.b;
        qzc qzcVar = vzcVar.b;
        int i = 0;
        if (qzcVar != null) {
            if (!vzcVar.a && this.a) {
                z = true;
            } else {
                z = false;
            }
            qzcVar.g(canvas, z);
        }
        qzc qzcVar2 = vzcVar.b;
        if (qzcVar2 != null && !vzcVar.a) {
            qzcVar2.f(canvas);
        }
        qzc qzcVar3 = vzcVar.b;
        if (qzcVar3 != null) {
            RectF rectF = qzcVar3.g;
            Paint paint = qzcVar3.d;
            double radians = Math.toRadians((qzcVar3.T * 3.6d) - (qzcVar3.S * 3.2d)) - 2.0420352248333655d;
            float cos = (float) Math.cos(radians);
            float sin = (float) Math.sin(radians);
            float abs = ((Math.abs(sin) * 205.0f) + (Math.abs(cos) * 336.0f)) * 0.5f;
            while (true) {
                float f6 = 0.8f;
                if (i >= 3) {
                    break;
                }
                if (i == 0) {
                    f6 = 0.66f;
                } else if (i != 1) {
                    f6 = 0.92f;
                }
                if (i == 0) {
                    f = 0.4f;
                } else if (i == 1) {
                    f = 0.24f;
                } else {
                    f = 0.1f;
                }
                float f7 = f4;
                float f8 = f5;
                int rgb = Color.rgb(Math.round(Color.red(qzcVar3.g0) * f6), Math.round(Color.green(qzcVar3.g0) * f6), Math.round(Color.blue(qzcVar3.g0) * f6));
                int f9 = vo2.f(0.45f, qzcVar3.g0, qzcVar3.h0);
                int f10 = vo2.f(f, qzcVar3.h0, -1);
                float f11 = cos * abs;
                float f12 = sin * abs;
                paint.setShader(new LinearGradient(168.0f - f11, 102.5f - f12, f11 + 168.0f, f12 + 102.5f, new int[]{rgb, rgb, f9, f10, f10}, new float[]{0.0f, 0.32f, 0.53f, 0.76f, 1.0f}, Shader.TileMode.CLAMP));
                if (i == 0) {
                    f2 = 0.3f;
                } else if (i == 1) {
                    f2 = 0.88f;
                } else {
                    f2 = 1.47f;
                }
                if (i == 0) {
                    f3 = 0.6f;
                } else if (i == 1) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.43f;
                }
                paint.setStrokeWidth(f3);
                rectF.set(f2, f2, f7 - f2, f8 - f2);
                float f13 = 25.2f - f2;
                canvas.drawRoundRect(rectF, f13, f13, paint);
                i++;
                f4 = f7;
                f5 = f8;
            }
            float c = qzc.c(((float) Math.sin(Math.toRadians(qzcVar3.T))) * 1.7f);
            float c2 = qzc.c((-((float) Math.sin(Math.toRadians(qzcVar3.T)))) * 1.7f);
            int f14 = vo2.f(0.38f, qzcVar3.h0, -1);
            paint.setShader(new LinearGradient(0.0f, 102.5f, 336.0f, 102.5f, new int[]{qzc.a(c2 * 0.8f, f14), qzc.a(c2 * 0.38f, f14), qzc.a(0.0f, f14), qzc.a(0.0f, f14), qzc.a(0.38f * c, f14), qzc.a(c * 0.8f, f14)}, new float[]{0.0f, 0.15f, 0.34f, 0.66f, 0.85f, 1.0f}, Shader.TileMode.CLAMP));
            paint.setStrokeWidth(1.05f);
            rectF.set(0.95f, 0.95f, 335.05f, 204.05f);
            canvas.drawRoundRect(rectF, 24.25f, 24.25f, paint);
            paint.setShader(null);
        }
        canvas.restoreToCount(save);
    }
}
