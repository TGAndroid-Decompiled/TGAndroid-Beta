package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class uh1 extends View {
    public final byte a;
    public final Canvas b;
    public final float c;
    public final float d;
    public final float e;
    public final Paint f;
    public final Bitmap h;
    public final Paint n;
    public final float r;
    public final float s;
    public final e w;

    public uh1(e eVar, Activity activity, Canvas canvas, float f, float f2, float f3, Paint paint, Bitmap bitmap, Paint paint2, float f4, float f5, byte b) {
        super(activity);
        this.a = b;
        this.w = eVar;
        this.b = canvas;
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = paint;
        this.h = bitmap;
        this.n = paint2;
        this.r = f4;
        this.s = f5;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        float f = this.s;
        float f2 = this.r;
        Bitmap bitmap = this.h;
        Paint paint = this.f;
        Canvas canvas2 = this.b;
        e eVar = this.w;
        float f3 = this.c;
        float f4 = this.d;
        float f5 = this.e;
        Paint paint2 = this.n;
        switch (b) {
            case 0:
                super.onDraw(canvas);
                ki1 ki1Var = (ki1) eVar;
                boolean z = ki1Var.K;
                float f6 = ki1Var.o0;
                if (z) {
                    if (f6 > 0.0f) {
                        canvas2.drawCircle(f3, f4, f5 * f6, paint);
                    }
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
                } else {
                    canvas.drawCircle(f3, f4, (1.0f - f6) * f5, paint2);
                }
                canvas.save();
                canvas.translate(f2, f);
                ki1Var.M.draw(canvas);
                canvas.restore();
                return;
            case 1:
                super.onDraw(canvas);
                n88 n88Var = (n88) eVar;
                boolean z2 = n88Var.T;
                float f7 = n88Var.Z;
                if (z2) {
                    if (f7 > 0.0f) {
                        canvas2.drawCircle(f3, f4, f5 * f7, paint);
                    }
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
                } else {
                    canvas.drawCircle(f3, f4, (1.0f - f7) * f5, paint2);
                }
                canvas.save();
                canvas.translate(f2, f);
                n88Var.L.draw(canvas);
                canvas.restore();
                return;
            default:
                super.onDraw(canvas);
                pvb pvbVar = (pvb) eVar;
                boolean b2 = pvbVar.a.b();
                float f8 = pvbVar.k2;
                if (b2) {
                    if (f8 > 0.0f) {
                        canvas2.drawCircle(f3, f4, f5 * f8, paint);
                    }
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
                } else {
                    canvas.drawCircle(f3, f4, (1.0f - f8) * f5, paint2);
                }
                canvas.save();
                canvas.translate(f2, f);
                pvbVar.Q1.draw(canvas);
                canvas.restore();
                return;
        }
    }
}
