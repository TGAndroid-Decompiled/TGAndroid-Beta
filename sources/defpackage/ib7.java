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
public final class ib7 extends pd2 {
    public final xn0 Ye;
    public final float[] Ze;
    private final Path af;
    public final Paint bf;
    public final Rect cf;
    public final RectF df;
    public final jb7 ef;

    public ib7(jb7 jb7Var, Context context, int i, lb7 lb7Var) {
        super(context, i, false, null, lb7Var);
        this.ef = jb7Var;
        this.Ye = new xn0(jb7Var.d, this, 10, false);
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
        p20 p20Var;
        float[] fArr;
        ImageReceiver photoImage = getPhotoImage();
        jb7 jb7Var = this.ef;
        i78 i78Var = jb7Var.h;
        if (jb7Var.f && photoImage != null && (((p20Var = jb7Var.e) != null && p20Var.g && p20Var.d && i78Var.C0) || i78Var.z0 || (i78Var.B0 != null && i78Var.R0.m0))) {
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
            RectF rectF = nm.P;
            rectF.set(photoImage.O0, photoImage.P0, photoImage.v(), photoImage.w());
            this.af.rewind();
            this.af.addRoundRect(rectF, fArr, Path.Direction.CW);
            TextureView textureView = i78Var.B0;
            if (textureView != null && i78Var.R0.m0) {
                Bitmap bitmap = textureView.getBitmap();
                if (bitmap != null) {
                    canvas.save();
                    canvas.clipPath(this.af);
                    canvas.translate(-getX(), -getY());
                    float max = Math.max(photoImage.Q0 / i78Var.D0, photoImage.R0 / i78Var.E0);
                    canvas.translate(photoImage.q() - ((i78Var.D0 * max) / 2.0f), photoImage.r() - ((i78Var.E0 * max) / 2.0f));
                    canvas.scale((i78Var.D0 / i78Var.B0.getWidth()) * max, (i78Var.E0 / i78Var.B0.getHeight()) * max);
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    Rect rect = this.cf;
                    rect.set(0, 0, width, height);
                    RectF rectF2 = this.df;
                    rectF2.set(0.0f, 0.0f, i78Var.B0.getWidth(), i78Var.B0.getHeight());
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
        jb7 jb7Var = this.ef;
        p20 p20Var = jb7Var.e;
        if ((p20Var != null && p20Var.g && p20Var.d) || jb7Var.h.z0) {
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
