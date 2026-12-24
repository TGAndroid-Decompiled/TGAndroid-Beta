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
public final class kh7 extends eg2 {
    public final xo0 Ke;
    public final float[] Le;
    private final Path Me;
    public final Paint Ne;
    public final Rect Oe;
    public final RectF Pe;
    public final lh7 Qe;

    public kh7(lh7 lh7Var, Context context, int i, nh7 nh7Var) {
        super(context, i, false, null, nh7Var);
        this.Qe = lh7Var;
        this.Ke = new xo0(lh7Var.d, this, 10, false);
        this.Le = new float[8];
        this.Me = new Path();
        Paint paint = new Paint();
        this.Ne = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.Oe = new Rect();
        this.Pe = new RectF();
    }

    @Override
    public final Paint d2(float f, int i) {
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
    public final boolean m1(Canvas canvas) {
        g30 g30Var;
        float[] fArr;
        ImageReceiver photoImage = getPhotoImage();
        lh7 lh7Var = this.Qe;
        pd8 pd8Var = lh7Var.h;
        if (lh7Var.f && photoImage != null && (((g30Var = lh7Var.e) != null && g30Var.g && g30Var.d && pd8Var.C0) || pd8Var.z0 || (pd8Var.B0 != null && pd8Var.R0.m0))) {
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
            RectF rectF = cn.P;
            rectF.set(photoImage.O0, photoImage.P0, photoImage.v(), photoImage.w());
            this.Me.rewind();
            this.Me.addRoundRect(rectF, fArr, Path.Direction.CW);
            TextureView textureView = pd8Var.B0;
            if (textureView != null && pd8Var.R0.m0) {
                Bitmap bitmap = textureView.getBitmap();
                if (bitmap != null) {
                    canvas.save();
                    canvas.clipPath(this.Me);
                    canvas.translate(-getX(), -getY());
                    float max = Math.max(photoImage.Q0 / pd8Var.D0, photoImage.R0 / pd8Var.E0);
                    canvas.translate(photoImage.q() - ((pd8Var.D0 * max) / 2.0f), photoImage.r() - ((pd8Var.E0 * max) / 2.0f));
                    canvas.scale((pd8Var.D0 / pd8Var.B0.getWidth()) * max, (pd8Var.E0 / pd8Var.B0.getHeight()) * max);
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    Rect rect = this.Oe;
                    rect.set(0, 0, width, height);
                    RectF rectF2 = this.Pe;
                    rectF2.set(0.0f, 0.0f, pd8Var.B0.getWidth(), pd8Var.B0.getHeight());
                    canvas.drawBitmap(bitmap, rect, rectF2, (Paint) null);
                    canvas.restore();
                    return true;
                }
                return super.m1(canvas);
            }
            canvas.drawPath(this.Me, this.Ne);
            return true;
        }
        return super.m1(canvas);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        lh7 lh7Var = this.Qe;
        g30 g30Var = lh7Var.e;
        if ((g30Var != null && g30Var.g && g30Var.d) || lh7Var.h.z0) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        } else {
            canvas2 = canvas;
            canvas2.save();
        }
        e1(canvas2);
        canvas2.restore();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }
}
