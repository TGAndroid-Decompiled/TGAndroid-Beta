package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.TextureView;
import org.telegram.messenger.ImageReceiver;
public final class fa7 extends yd2 {
    public final gn0 je;
    public final float[] ke;
    private final Path le;
    public final Paint me;
    public final Rect ne;
    public final RectF oe;
    public final ga7 pe;

    public fa7(ga7 ga7Var, Context context, int i, ia7 ia7Var) {
        super(context, i, false, null, ia7Var);
        this.pe = ga7Var;
        this.je = new gn0(ga7Var.d, this, 10, false);
        this.ke = new float[8];
        this.le = new Path();
        Paint paint = new Paint();
        this.me = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.ne = new Rect();
        this.oe = new RectF();
    }

    @Override
    public final Paint Z1(float f, int i) {
        if (i == 1) {
            this.pe.h.x0 = true;
            Paint c = this.je.c(f);
            if (c != null) {
                return c;
            }
        }
        return this.N.b(f, i);
    }

    @Override
    public final boolean k1(Canvas canvas) {
        v10 v10Var;
        float[] fArr;
        ImageReceiver photoImage = getPhotoImage();
        ga7 ga7Var = this.pe;
        i58 i58Var = ga7Var.h;
        if (ga7Var.f && photoImage != null && (((v10Var = ga7Var.e) != null && v10Var.g && v10Var.d && i58Var.z0) || i58Var.w0 || (i58Var.y0 != null && i58Var.O0.j0))) {
            int i = 0;
            while (true) {
                int[] iArr = photoImage.X0;
                int length = iArr.length;
                fArr = this.ke;
                if (i >= length) {
                    break;
                }
                int i2 = i << 1;
                float f = iArr[i];
                fArr[i2] = f;
                fArr[i2 + 1] = f;
                i++;
            }
            RectF rectF = bm.P;
            rectF.set(photoImage.L0, photoImage.M0, photoImage.w(), photoImage.x());
            this.le.rewind();
            this.le.addRoundRect(rectF, fArr, Path.Direction.CW);
            TextureView textureView = i58Var.y0;
            if (textureView != null && i58Var.O0.j0) {
                Bitmap bitmap = textureView.getBitmap();
                if (bitmap != null) {
                    canvas.save();
                    canvas.clipPath(this.le);
                    canvas.translate(-getX(), -getY());
                    float max = Math.max(photoImage.N0 / i58Var.A0, photoImage.O0 / i58Var.B0);
                    canvas.translate(photoImage.r() - ((i58Var.A0 * max) / 2.0f), photoImage.s() - ((i58Var.B0 * max) / 2.0f));
                    canvas.scale((i58Var.A0 / i58Var.y0.getWidth()) * max, (i58Var.B0 / i58Var.y0.getHeight()) * max);
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    Rect rect = this.ne;
                    rect.set(0, 0, width, height);
                    RectF rectF2 = this.oe;
                    rectF2.set(0.0f, 0.0f, i58Var.y0.getWidth(), i58Var.y0.getHeight());
                    canvas.drawBitmap(bitmap, rect, rectF2, (Paint) null);
                    canvas.restore();
                    return true;
                }
                return super.k1(canvas);
            }
            canvas.drawPath(this.le, this.me);
            return true;
        }
        return super.k1(canvas);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        ga7 ga7Var = this.pe;
        v10 v10Var = ga7Var.e;
        if ((v10Var != null && v10Var.g && v10Var.d) || ga7Var.h.w0) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        } else {
            canvas2 = canvas;
            canvas2.save();
        }
        c1(canvas2);
        canvas2.restore();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }
}
