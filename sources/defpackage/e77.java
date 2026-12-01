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
public final class e77 extends yc2 {
    public final im0 Md;
    public final float[] Nd;
    private final Path Od;
    public final Paint Pd;
    public final Rect Qd;
    public final RectF Rd;
    public final f77 Sd;

    public e77(f77 f77Var, Context context, int i, h77 h77Var) {
        super(context, i, false, null, h77Var);
        this.Sd = f77Var;
        this.Md = new im0(f77Var.d, this, 10, false);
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
        y00 y00Var;
        float[] fArr;
        ImageReceiver photoImage = getPhotoImage();
        f77 f77Var = this.Sd;
        z08 z08Var = f77Var.h;
        if (f77Var.f && photoImage != null && (((y00Var = f77Var.e) != null && y00Var.g && y00Var.d && z08Var.z0) || z08Var.w0 || (z08Var.y0 != null && z08Var.O0.y0))) {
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
            TextureView textureView = z08Var.y0;
            if (textureView != null && z08Var.O0.y0) {
                Bitmap bitmap = textureView.getBitmap();
                if (bitmap != null) {
                    canvas.save();
                    canvas.clipPath(this.Od);
                    canvas.translate(-getX(), -getY());
                    float max = Math.max(photoImage.N0 / z08Var.A0, photoImage.O0 / z08Var.B0);
                    canvas.translate(photoImage.r() - ((z08Var.A0 * max) / 2.0f), photoImage.s() - ((z08Var.B0 * max) / 2.0f));
                    canvas.scale((z08Var.A0 / z08Var.y0.getWidth()) * max, (z08Var.B0 / z08Var.y0.getHeight()) * max);
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    Rect rect = this.Qd;
                    rect.set(0, 0, width, height);
                    RectF rectF2 = this.Rd;
                    rectF2.set(0.0f, 0.0f, z08Var.y0.getWidth(), z08Var.y0.getHeight());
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
        f77 f77Var = this.Sd;
        y00 y00Var = f77Var.e;
        if ((y00Var != null && y00Var.g && y00Var.d) || f77Var.h.w0) {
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
