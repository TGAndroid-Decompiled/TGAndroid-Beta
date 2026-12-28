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
public final class ca7 extends od2 {
    public final xn0 Ke;
    public final float[] Le;
    private final Path Me;
    public final Paint Ne;
    public final Rect Oe;
    public final RectF Pe;
    public final da7 Qe;

    public ca7(da7 da7Var, Context context, int i, fa7 fa7Var) {
        super(context, i, false, null, fa7Var);
        this.Qe = da7Var;
        this.Ke = new xn0(da7Var.d, this, 10, false);
        this.Le = new float[8];
        this.Me = new Path();
        Paint paint = new Paint();
        this.Ne = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.Oe = new Rect();
        this.Pe = new RectF();
    }

    @Override
    public final Paint e2(float f, int i) {
        if (i == 1) {
            this.Qe.h.A0 = true;
            Paint c = this.Ke.c(f);
            if (c != null) {
                return c;
            }
        }
        return this.Q.b(f, i);
    }

    @Override
    public final boolean n1(Canvas canvas) {
        p20 p20Var;
        float[] fArr;
        ImageReceiver photoImage = getPhotoImage();
        da7 da7Var = this.Qe;
        q58 q58Var = da7Var.h;
        if (da7Var.f && photoImage != null && (((p20Var = da7Var.e) != null && p20Var.g && p20Var.d && q58Var.C0) || q58Var.z0 || (q58Var.B0 != null && q58Var.R0.m0))) {
            int i = 0;
            while (true) {
                int[] iArr = photoImage.a1;
                int length = iArr.length;
                fArr = this.Le;
                if (i >= length) {
                    break;
                }
                int i2 = i << 1;
                float f = iArr[i];
                fArr[i2] = f;
                fArr[i2 + 1] = f;
                i++;
            }
            RectF rectF = nm.P;
            rectF.set(photoImage.O0, photoImage.P0, photoImage.v(), photoImage.w());
            this.Me.rewind();
            this.Me.addRoundRect(rectF, fArr, Path.Direction.CW);
            TextureView textureView = q58Var.B0;
            if (textureView != null && q58Var.R0.m0) {
                Bitmap bitmap = textureView.getBitmap();
                if (bitmap != null) {
                    canvas.save();
                    canvas.clipPath(this.Me);
                    canvas.translate(-getX(), -getY());
                    float max = Math.max(photoImage.Q0 / q58Var.D0, photoImage.R0 / q58Var.E0);
                    canvas.translate(photoImage.q() - ((q58Var.D0 * max) / 2.0f), photoImage.r() - ((q58Var.E0 * max) / 2.0f));
                    canvas.scale((q58Var.D0 / q58Var.B0.getWidth()) * max, (q58Var.E0 / q58Var.B0.getHeight()) * max);
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    Rect rect = this.Oe;
                    rect.set(0, 0, width, height);
                    RectF rectF2 = this.Pe;
                    rectF2.set(0.0f, 0.0f, q58Var.B0.getWidth(), q58Var.B0.getHeight());
                    canvas.drawBitmap(bitmap, rect, rectF2, (Paint) null);
                    canvas.restore();
                    return true;
                }
                return super.n1(canvas);
            }
            canvas.drawPath(this.Me, this.Ne);
            return true;
        }
        return super.n1(canvas);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        da7 da7Var = this.Qe;
        p20 p20Var = da7Var.e;
        if ((p20Var != null && p20Var.g && p20Var.d) || da7Var.h.z0) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        } else {
            canvas2 = canvas;
            canvas2.save();
        }
        f1(canvas2);
        canvas2.restore();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }
}
