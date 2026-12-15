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
public final class d4b extends View {
    public float E;
    public float F;
    public final Camera G;
    public final jp3 H;
    public final RectF I;
    public y3b a;
    public y3b b;
    public y3b c;
    public float d;
    public float e;
    public float f;
    public boolean h;
    public boolean n;
    public boolean r;
    public x3b s;
    public x3b w;
    public x3b x;
    public float y;

    public d4b(Context context) {
        super(context);
        this.G = new Camera();
        this.H = new jp3((byte) 8);
        this.I = new RectF();
    }

    public final void a(Canvas canvas, x3b x3bVar, float f, float f2, float f3, int[] iArr, int[] iArr2, int[] iArr3) {
        float f4;
        float f5;
        float f6;
        if (x3bVar != null) {
            Matrix matrix = x3bVar.d;
            Paint paint = x3bVar.c;
            float f7 = (f - 0.5f) / 1.5f;
            float l = Utilities.l(1.0f - Math.abs(f7));
            float max = Math.max(0.8f * f2, bm.M(180.0f));
            float i = ds1.i(f7, max, 1.8f, f2 / 2.0f);
            float min = Math.min(bm.M(176.0f), f3) / 2.0f;
            float f8 = i - max;
            float f9 = i + max;
            canvas.saveLayerAlpha(f8, 0.0f, f9, f3, 255, 31);
            matrix.reset();
            matrix.postTranslate(i, min);
            x3bVar.e.setLocalMatrix(matrix);
            paint.setAlpha((int) (l * 255.0f));
            canvas.drawRect(f8, 0.0f, f9, f3, paint);
            canvas.save();
            float M = bm.M(90.0f);
            RectF rectF = this.I;
            rectF.set(f8, 0.0f, f8 + M, f3);
            jp3 jp3Var = this.H;
            jp3Var.q(canvas, rectF, 0, 1.0f);
            rectF.set(f9 - M, 0.0f, f9, f3);
            jp3Var.q(canvas, rectF, 2, 1.0f);
            canvas.restore();
            canvas.restore();
            for (int i2 = 0; i2 < iArr.length; i2++) {
                float width = (getWidth() / (iArr.length - 1)) * i2;
                if (width >= f8 && width <= f9) {
                    f6 = Math.min(Utilities.l((width - f8) / max), Utilities.l(1.0f - ((width - (f9 - max)) / max)));
                } else {
                    f6 = 0.0f;
                }
                iArr[i2] = vxb.s(iArr[i2], vxb.p1(l * f6, x3bVar.g));
            }
            for (int i3 = 0; i3 < iArr2.length; i3++) {
                float width2 = (getWidth() / (iArr2.length - 1)) * i3;
                if (width2 >= f8 && width2 <= f9) {
                    f5 = Math.min(Utilities.l((width2 - f8) / max), Utilities.l(1.0f - ((width2 - (f9 - max)) / max)));
                } else {
                    f5 = 0.0f;
                }
                iArr2[i3] = vxb.s(iArr2[i3], vxb.p1(l * f5, x3bVar.f));
            }
            for (int i4 = 0; i4 < iArr3.length; i4++) {
                float width3 = (getWidth() / (iArr2.length - 1)) * i4;
                if (width3 >= f8 && width3 <= f9) {
                    f4 = Math.min(Utilities.l((width3 - f8) / max), Utilities.l(1.0f - ((width3 - (f9 - max)) / max)));
                } else {
                    f4 = 0.0f;
                }
                iArr3[i4] = vxb.s(iArr3[i4], vxb.p1(l * f4, x3bVar.h));
            }
        }
    }

    public final void b(Canvas canvas, y3b y3bVar, float f, boolean z) {
        if (y3bVar == null) {
            return;
        }
        ImageReceiver imageReceiver = y3bVar.d;
        float f2 = f;
        if (z) {
            f2 = Math.max(0.5f, f2);
        }
        float f3 = imageReceiver.L0;
        float f4 = imageReceiver.M0;
        float f5 = imageReceiver.N0;
        float f6 = imageReceiver.O0;
        float alpha = imageReceiver.getAlpha();
        float f7 = (f2 - 0.5f) / 1.5f;
        float l = Utilities.l(1.0f - Math.abs(f7));
        float width = (getWidth() / 2.0f) - (bm.M(220.0f) * f7);
        float M = bm.M(80.0f);
        float U1 = bm.U1(0.85f, 1.0f, l);
        float M2 = bm.M(160.0f);
        canvas.save();
        float f8 = ((M2 / 2.0f) * f7) + width;
        canvas.translate(f8, M);
        Camera camera = this.G;
        camera.save();
        camera.rotateY(f7 * (-30.0f));
        camera.applyToCanvas(canvas);
        camera.restore();
        canvas.translate(-f8, -M);
        float f9 = M2 * U1;
        float f10 = f9 / 2.0f;
        imageReceiver.i0(width - f10, M - f10, f9, f9);
        imageReceiver.setAlpha(l);
        imageReceiver.h(canvas, null);
        imageReceiver.i0(f3, f4, f5, f6);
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
        this.F = 0.0f;
        this.E = 0.0f;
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
