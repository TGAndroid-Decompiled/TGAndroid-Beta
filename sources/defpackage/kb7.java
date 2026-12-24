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
public final class kb7 extends yd2 {
    public final float[] Ae;
    private final Path Be;
    public final Paint Ce;
    public final Rect De;
    public final RectF Ee;
    public final lb7 Fe;
    public final en0 ze;

    public kb7(lb7 lb7Var, Context context, int i, nb7 nb7Var) {
        super(context, i, false, null, nb7Var);
        this.Fe = lb7Var;
        this.ze = new en0(lb7Var.d, this, 10, false);
        this.Ae = new float[8];
        this.Be = new Path();
        Paint paint = new Paint();
        this.Ce = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.De = new Rect();
        this.Ee = new RectF();
    }

    @Override
    public final Paint d2(float f, int i) {
        if (i == 1) {
            this.Fe.h.x0 = true;
            Paint c = this.ze.c(f);
            if (c != null) {
                return c;
            }
        }
        return this.N.b(f, i);
    }

    @Override
    public final boolean l1(Canvas canvas) {
        v10 v10Var;
        float[] fArr;
        ImageReceiver photoImage = getPhotoImage();
        lb7 lb7Var = this.Fe;
        c78 c78Var = lb7Var.h;
        if (lb7Var.f && photoImage != null && (((v10Var = lb7Var.e) != null && v10Var.g && v10Var.d && c78Var.z0) || c78Var.w0 || (c78Var.y0 != null && c78Var.O0.j0))) {
            int i = 0;
            while (true) {
                int[] iArr = photoImage.X0;
                int length = iArr.length;
                fArr = this.Ae;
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
            rectF.set(photoImage.L0, photoImage.M0, photoImage.v(), photoImage.w());
            this.Be.rewind();
            this.Be.addRoundRect(rectF, fArr, Path.Direction.CW);
            TextureView textureView = c78Var.y0;
            if (textureView != null && c78Var.O0.j0) {
                Bitmap bitmap = textureView.getBitmap();
                if (bitmap != null) {
                    canvas.save();
                    canvas.clipPath(this.Be);
                    canvas.translate(-getX(), -getY());
                    float max = Math.max(photoImage.N0 / c78Var.A0, photoImage.O0 / c78Var.B0);
                    canvas.translate(photoImage.q() - ((c78Var.A0 * max) / 2.0f), photoImage.r() - ((c78Var.B0 * max) / 2.0f));
                    canvas.scale((c78Var.A0 / c78Var.y0.getWidth()) * max, (c78Var.B0 / c78Var.y0.getHeight()) * max);
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    Rect rect = this.De;
                    rect.set(0, 0, width, height);
                    RectF rectF2 = this.Ee;
                    rectF2.set(0.0f, 0.0f, c78Var.y0.getWidth(), c78Var.y0.getHeight());
                    canvas.drawBitmap(bitmap, rect, rectF2, (Paint) null);
                    canvas.restore();
                    return true;
                }
                return super.l1(canvas);
            }
            canvas.drawPath(this.Be, this.Ce);
            return true;
        }
        return super.l1(canvas);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        lb7 lb7Var = this.Fe;
        v10 v10Var = lb7Var.e;
        if ((v10Var != null && v10Var.g && v10Var.d) || lb7Var.h.w0) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        } else {
            canvas2 = canvas;
            canvas2.save();
        }
        d1(canvas2);
        canvas2.restore();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }
}
