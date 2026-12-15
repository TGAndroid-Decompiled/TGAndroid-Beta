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
public final class ia7 extends yd2 {
    public final gn0 je;
    public final float[] ke;
    private final Path le;
    public final Paint me;
    public final Rect ne;
    public final RectF oe;
    public final ja7 pe;

    public ia7(ja7 ja7Var, Context context, int i, la7 la7Var) {
        super(context, i, false, null, la7Var);
        this.pe = ja7Var;
        this.je = new gn0(ja7Var.d, this, 10, false);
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
        ja7 ja7Var = this.pe;
        l58 l58Var = ja7Var.h;
        if (ja7Var.f && photoImage != null && (((v10Var = ja7Var.e) != null && v10Var.g && v10Var.d && l58Var.z0) || l58Var.w0 || (l58Var.y0 != null && l58Var.O0.j0))) {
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
            TextureView textureView = l58Var.y0;
            if (textureView != null && l58Var.O0.j0) {
                Bitmap bitmap = textureView.getBitmap();
                if (bitmap != null) {
                    canvas.save();
                    canvas.clipPath(this.le);
                    canvas.translate(-getX(), -getY());
                    float max = Math.max(photoImage.N0 / l58Var.A0, photoImage.O0 / l58Var.B0);
                    canvas.translate(photoImage.r() - ((l58Var.A0 * max) / 2.0f), photoImage.s() - ((l58Var.B0 * max) / 2.0f));
                    canvas.scale((l58Var.A0 / l58Var.y0.getWidth()) * max, (l58Var.B0 / l58Var.y0.getHeight()) * max);
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    Rect rect = this.ne;
                    rect.set(0, 0, width, height);
                    RectF rectF2 = this.oe;
                    rectF2.set(0.0f, 0.0f, l58Var.y0.getWidth(), l58Var.y0.getHeight());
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
        ja7 ja7Var = this.pe;
        v10 v10Var = ja7Var.e;
        if ((v10Var != null && v10Var.g && v10Var.d) || ja7Var.h.w0) {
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
