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
public final class h77 extends hc2 {
    public final rn0 Ye;
    public final float[] Ze;
    private final Path af;
    public final Paint bf;
    public final Rect cf;
    public final RectF df;
    public final i77 ef;

    public h77(i77 i77Var, Context context, int i, j77 j77Var) {
        super(context, i, false, null, j77Var);
        this.ef = i77Var;
        this.Ye = new rn0(i77Var.d, this, 10, false);
        this.Ze = new float[8];
        this.af = new Path();
        Paint paint = new Paint();
        this.bf = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.cf = new Rect();
        this.df = new RectF();
    }

    @Override
    public final Paint g2(float f, int i) {
        if (i == 1) {
            this.ef.h.A0 = true;
            Paint c = this.Ye.c(f);
            if (c != null) {
                return c;
            }
        }
        return this.Q.b(f, i);
    }

    @Override
    public final boolean n1(Canvas canvas) {
        k20 k20Var;
        float[] fArr;
        ImageReceiver photoImage = getPhotoImage();
        i77 i77Var = this.ef;
        y28 y28Var = i77Var.h;
        if (i77Var.f && photoImage != null && (((k20Var = i77Var.e) != null && k20Var.g && k20Var.d && y28Var.C0) || y28Var.z0 || (y28Var.B0 != null && y28Var.R0.m0))) {
            int i = 0;
            while (true) {
                int[] iArr = photoImage.a1;
                int length = iArr.length;
                fArr = this.Ze;
                if (i >= length) {
                    break;
                }
                int i2 = i << 1;
                float f = iArr[i];
                fArr[i2] = f;
                fArr[i2 + 1] = f;
                i++;
            }
            RectF rectF = pm.P;
            rectF.set(photoImage.O0, photoImage.P0, photoImage.v(), photoImage.w());
            this.af.rewind();
            this.af.addRoundRect(rectF, fArr, Path.Direction.CW);
            TextureView textureView = y28Var.B0;
            if (textureView != null && y28Var.R0.m0) {
                Bitmap bitmap = textureView.getBitmap();
                if (bitmap != null) {
                    canvas.save();
                    canvas.clipPath(this.af);
                    canvas.translate(-getX(), -getY());
                    float max = Math.max(photoImage.Q0 / y28Var.D0, photoImage.R0 / y28Var.E0);
                    canvas.translate(photoImage.q() - ((y28Var.D0 * max) / 2.0f), photoImage.r() - ((y28Var.E0 * max) / 2.0f));
                    canvas.scale((y28Var.D0 / y28Var.B0.getWidth()) * max, (y28Var.E0 / y28Var.B0.getHeight()) * max);
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    Rect rect = this.cf;
                    rect.set(0, 0, width, height);
                    RectF rectF2 = this.df;
                    rectF2.set(0.0f, 0.0f, y28Var.B0.getWidth(), y28Var.B0.getHeight());
                    canvas.drawBitmap(bitmap, rect, rectF2, (Paint) null);
                    canvas.restore();
                    return true;
                }
                return super.n1(canvas);
            }
            canvas.drawPath(this.af, this.bf);
            return true;
        }
        return super.n1(canvas);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        i77 i77Var = this.ef;
        k20 k20Var = i77Var.e;
        if ((k20Var != null && k20Var.g && k20Var.d) || i77Var.h.z0) {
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
