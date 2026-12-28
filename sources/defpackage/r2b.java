package defpackage;

import android.content.Context;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
public final class r2b extends View {
    public float H;
    public float I;
    public final Camera J;
    public final bl2 K;
    public final RectF L;
    public m2b a;
    public m2b b;
    public m2b c;
    public float d;
    public float e;
    public float f;
    public boolean h;
    public boolean n;
    public boolean r;
    public l2b s;
    public l2b w;
    public l2b x;
    public float y;

    public r2b(Context context) {
        super(context);
        this.J = new Camera();
        this.K = new bl2((byte) 17);
        this.L = new RectF();
    }

    public final void a(Canvas canvas, l2b l2bVar, float f, float f2, float f3, int[] iArr, int[] iArr2, int[] iArr3) {
        float f4;
        float f5;
        float f6;
        if (l2bVar != null) {
            Matrix matrix = l2bVar.d;
            Paint paint = l2bVar.c;
            float f7 = (f - 0.5f) / 1.5f;
            float l = Utilities.l(1.0f - Math.abs(f7));
            float max = Math.max(0.8f * f2, nm.M(180.0f));
            float f8 = mq1.f(f7, max, 1.8f, f2 / 2.0f);
            float min = Math.min(nm.M(176.0f), f3) / 2.0f;
            float f9 = f8 - max;
            float f10 = f8 + max;
            canvas.saveLayerAlpha(f9, 0.0f, f10, f3, 255, 31);
            matrix.reset();
            matrix.postTranslate(f8, min);
            l2bVar.e.setLocalMatrix(matrix);
            paint.setAlpha((int) (l * 255.0f));
            canvas.drawRect(f9, 0.0f, f10, f3, paint);
            canvas.save();
            float M = nm.M(90.0f);
            RectF rectF = this.L;
            rectF.set(f9, 0.0f, f9 + M, f3);
            bl2 bl2Var = this.K;
            bl2Var.l(canvas, rectF, 0, 1.0f);
            rectF.set(f10 - M, 0.0f, f10, f3);
            bl2Var.l(canvas, rectF, 2, 1.0f);
            canvas.restore();
            canvas.restore();
            for (int i = 0; i < iArr.length; i++) {
                float width = (getWidth() / (iArr.length - 1)) * i;
                if (width >= f9 && width <= f10) {
                    f6 = Math.min(Utilities.l((width - f9) / max), Utilities.l(1.0f - ((width - (f10 - max)) / max)));
                } else {
                    f6 = 0.0f;
                }
                iArr[i] = aje.s(iArr[i], aje.q1(l * f6, l2bVar.g));
            }
            for (int i2 = 0; i2 < iArr2.length; i2++) {
                float width2 = (getWidth() / (iArr2.length - 1)) * i2;
                if (width2 >= f9 && width2 <= f10) {
                    f5 = Math.min(Utilities.l((width2 - f9) / max), Utilities.l(1.0f - ((width2 - (f10 - max)) / max)));
                } else {
                    f5 = 0.0f;
                }
                iArr2[i2] = aje.s(iArr2[i2], aje.q1(l * f5, l2bVar.f));
            }
            for (int i3 = 0; i3 < iArr3.length; i3++) {
                float width3 = (getWidth() / (iArr2.length - 1)) * i3;
                if (width3 >= f9 && width3 <= f10) {
                    f4 = Math.min(Utilities.l((width3 - f9) / max), Utilities.l(1.0f - ((width3 - (f10 - max)) / max)));
                } else {
                    f4 = 0.0f;
                }
                iArr3[i3] = aje.s(iArr3[i3], aje.q1(l * f4, l2bVar.h));
            }
        }
    }

    public final void b(Canvas canvas, m2b m2bVar, float f, boolean z) {
        if (m2bVar == null) {
            return;
        }
        ImageReceiver imageReceiver = m2bVar.d;
        float f2 = f;
        if (z) {
            f2 = Math.max(0.5f, f2);
        }
        float f3 = imageReceiver.O0;
        float f4 = imageReceiver.P0;
        float f5 = imageReceiver.Q0;
        float f6 = imageReceiver.R0;
        float alpha = imageReceiver.getAlpha();
        float f7 = (f2 - 0.5f) / 1.5f;
        float l = Utilities.l(1.0f - Math.abs(f7));
        float width = (getWidth() / 2.0f) - (nm.M(220.0f) * f7);
        float M = nm.M(80.0f);
        float V1 = nm.V1(0.85f, 1.0f, l);
        float M2 = nm.M(160.0f);
        canvas.save();
        float f8 = ((M2 / 2.0f) * f7) + width;
        canvas.translate(f8, M);
        Camera camera = this.J;
        camera.save();
        camera.rotateY(f7 * (-30.0f));
        camera.applyToCanvas(canvas);
        camera.restore();
        canvas.translate(-f8, -M);
        float f9 = M2 * V1;
        float f10 = f9 / 2.0f;
        imageReceiver.g0(width - f10, M - f10, f9, f9);
        imageReceiver.setAlpha(l);
        imageReceiver.g(canvas);
        imageReceiver.g0(f3, f4, f5, f6);
        imageReceiver.setAlpha(alpha);
        canvas.restore();
    }

    public final void c() {
        boolean z;
        if (this.a == null && this.b == null && this.c == null && this.s == null && this.w == null && this.x == null) {
            z = false;
        } else {
            z = true;
        }
        this.c = null;
        this.b = null;
        this.a = null;
        this.f = 0.0f;
        this.e = 0.0f;
        this.d = 0.0f;
        this.r = false;
        this.n = false;
        this.h = false;
        this.x = null;
        this.w = null;
        this.s = null;
        this.I = 0.0f;
        this.H = 0.0f;
        this.y = 0.0f;
        if (z) {
            invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        b(canvas, this.a, this.d, this.h);
        b(canvas, this.b, this.e, this.n);
        b(canvas, this.c, this.f, this.r);
    }
}
