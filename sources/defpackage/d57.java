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
public final class d57 extends ec2 {
    public final xl0 Md;
    public final float[] Nd;
    private final Path Od;
    public final Paint Pd;
    public final Rect Qd;
    public final RectF Rd;
    public final e57 Sd;

    public d57(e57 e57Var, Context context, int i, g57 g57Var) {
        super(context, i, false, null, g57Var);
        this.Sd = e57Var;
        this.Md = new xl0(e57Var.d, this, 10, false);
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
        e57 e57Var = this.Sd;
        ry7 ry7Var = e57Var.h;
        if (e57Var.f && photoImage != null && (((n00Var = e57Var.e) != null && n00Var.g && n00Var.d && ry7Var.z0) || ry7Var.w0 || (ry7Var.y0 != null && ry7Var.O0.s0))) {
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
            RectF rectF = gl.P;
            rectF.set(photoImage.L0, photoImage.M0, photoImage.w(), photoImage.x());
            this.Od.rewind();
            this.Od.addRoundRect(rectF, fArr, Path.Direction.CW);
            TextureView textureView = ry7Var.y0;
            if (textureView != null && ry7Var.O0.s0) {
                Bitmap bitmap = textureView.getBitmap();
                if (bitmap != null) {
                    canvas.save();
                    canvas.clipPath(this.Od);
                    canvas.translate(-getX(), -getY());
                    float max = Math.max(photoImage.N0 / ry7Var.A0, photoImage.O0 / ry7Var.B0);
                    canvas.translate(photoImage.r() - ((ry7Var.A0 * max) / 2.0f), photoImage.s() - ((ry7Var.B0 * max) / 2.0f));
                    canvas.scale((ry7Var.A0 / ry7Var.y0.getWidth()) * max, (ry7Var.B0 / ry7Var.y0.getHeight()) * max);
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    Rect rect = this.Qd;
                    rect.set(0, 0, width, height);
                    RectF rectF2 = this.Rd;
                    rectF2.set(0.0f, 0.0f, ry7Var.y0.getWidth(), ry7Var.y0.getHeight());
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
        e57 e57Var = this.Sd;
        n00 n00Var = e57Var.e;
        if ((n00Var != null && n00Var.g && n00Var.d) || e57Var.h.w0) {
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
