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
public final class ah7 extends wf2 {
    public final to0 Ke;
    public final float[] Le;
    private final Path Me;
    public final Paint Ne;
    public final Rect Oe;
    public final RectF Pe;
    public final bh7 Qe;

    public ah7(bh7 bh7Var, Context context, int i, dh7 dh7Var) {
        super(context, i, false, null, dh7Var);
        this.Qe = bh7Var;
        this.Ke = new to0(bh7Var.d, this, 10, false);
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
        e30 e30Var;
        float[] fArr;
        ImageReceiver photoImage = getPhotoImage();
        bh7 bh7Var = this.Qe;
        kd8 kd8Var = bh7Var.h;
        if (bh7Var.f && photoImage != null && (((e30Var = bh7Var.e) != null && e30Var.g && e30Var.d && kd8Var.C0) || kd8Var.z0 || (kd8Var.B0 != null && kd8Var.R0.m0))) {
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
            RectF rectF = an.P;
            rectF.set(photoImage.O0, photoImage.P0, photoImage.v(), photoImage.w());
            this.Me.rewind();
            this.Me.addRoundRect(rectF, fArr, Path.Direction.CW);
            TextureView textureView = kd8Var.B0;
            if (textureView != null && kd8Var.R0.m0) {
                Bitmap bitmap = textureView.getBitmap();
                if (bitmap != null) {
                    canvas.save();
                    canvas.clipPath(this.Me);
                    canvas.translate(-getX(), -getY());
                    float max = Math.max(photoImage.Q0 / kd8Var.D0, photoImage.R0 / kd8Var.E0);
                    canvas.translate(photoImage.q() - ((kd8Var.D0 * max) / 2.0f), photoImage.r() - ((kd8Var.E0 * max) / 2.0f));
                    canvas.scale((kd8Var.D0 / kd8Var.B0.getWidth()) * max, (kd8Var.E0 / kd8Var.B0.getHeight()) * max);
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    Rect rect = this.Oe;
                    rect.set(0, 0, width, height);
                    RectF rectF2 = this.Pe;
                    rectF2.set(0.0f, 0.0f, kd8Var.B0.getWidth(), kd8Var.B0.getHeight());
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
        bh7 bh7Var = this.Qe;
        e30 e30Var = bh7Var.e;
        if ((e30Var != null && e30Var.g && e30Var.d) || bh7Var.h.z0) {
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
