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
public final class f67 extends fc2 {
    public final xl0 Md;
    public final float[] Nd;
    private final Path Od;
    public final Paint Pd;
    public final Rect Qd;
    public final RectF Rd;
    public final g67 Sd;

    public f67(g67 g67Var, Context context, int i, i67 i67Var) {
        super(context, i, false, null, i67Var);
        this.Sd = g67Var;
        this.Md = new xl0(g67Var.d, this, 10, false);
        this.Nd = new float[8];
        this.Od = new Path();
        Paint paint = new Paint();
        this.Pd = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.Qd = new Rect();
        this.Rd = new RectF();
    }

    @Override
    public final Paint c2(String str) {
        if ("paintChatActionBackground".equals(str)) {
            this.Sd.h.x0 = true;
            Paint c = this.Md.c(1.0f);
            if (c != null) {
                return c;
            }
        }
        return super.c2(str);
    }

    @Override
    public final boolean l1(Canvas canvas) {
        n00 n00Var;
        float[] fArr;
        ImageReceiver photoImage = getPhotoImage();
        g67 g67Var = this.Sd;
        yz7 yz7Var = g67Var.h;
        if (g67Var.f && photoImage != null && (((n00Var = g67Var.e) != null && n00Var.g && n00Var.d && yz7Var.z0) || yz7Var.w0 || (yz7Var.y0 != null && yz7Var.O0.y0))) {
            int i = 0;
            while (true) {
                int[] iArr = photoImage.X0;
                int length = iArr.length;
                fArr = this.Nd;
                if (i >= length) {
                    break;
                }
                int i2 = i << 1;
                float f = iArr[i];
                fArr[i2] = f;
                fArr[i2 + 1] = f;
                i++;
            }
            RectF rectF = hl.P;
            rectF.set(photoImage.L0, photoImage.M0, photoImage.w(), photoImage.x());
            this.Od.rewind();
            this.Od.addRoundRect(rectF, fArr, Path.Direction.CW);
            TextureView textureView = yz7Var.y0;
            if (textureView != null && yz7Var.O0.y0) {
                Bitmap bitmap = textureView.getBitmap();
                if (bitmap != null) {
                    canvas.save();
                    canvas.clipPath(this.Od);
                    canvas.translate(-getX(), -getY());
                    float max = Math.max(photoImage.N0 / yz7Var.A0, photoImage.O0 / yz7Var.B0);
                    canvas.translate(photoImage.r() - ((yz7Var.A0 * max) / 2.0f), photoImage.s() - ((yz7Var.B0 * max) / 2.0f));
                    canvas.scale((yz7Var.A0 / yz7Var.y0.getWidth()) * max, (yz7Var.B0 / yz7Var.y0.getHeight()) * max);
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    Rect rect = this.Qd;
                    rect.set(0, 0, width, height);
                    RectF rectF2 = this.Rd;
                    rectF2.set(0.0f, 0.0f, yz7Var.y0.getWidth(), yz7Var.y0.getHeight());
                    canvas.drawBitmap(bitmap, rect, rectF2, (Paint) null);
                    canvas.restore();
                    return true;
                }
                return super.l1(canvas);
            }
            canvas.drawPath(this.Od, this.Pd);
            return true;
        }
        return super.l1(canvas);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        g67 g67Var = this.Sd;
        n00 n00Var = g67Var.e;
        if ((n00Var != null && n00Var.g && n00Var.d) || g67Var.h.w0) {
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
