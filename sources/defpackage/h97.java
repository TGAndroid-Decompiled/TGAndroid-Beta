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
public final class h97 extends td2 {
    public final gn0 Yd;
    public final float[] Zd;
    private final Path ae;
    public final Paint be;
    public final Rect ce;
    public final RectF de;
    public final i97 ee;

    public h97(i97 i97Var, Context context, int i, k97 k97Var) {
        super(context, i, false, null, k97Var);
        this.ee = i97Var;
        this.Yd = new gn0(i97Var.d, this, 10, false);
        this.Zd = new float[8];
        this.ae = new Path();
        Paint paint = new Paint();
        this.be = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.ce = new Rect();
        this.de = new RectF();
    }

    @Override
    public final Paint e2(String str) {
        if ("paintChatActionBackground".equals(str)) {
            this.ee.h.x0 = true;
            Paint c = this.Yd.c(1.0f);
            if (c != null) {
                return c;
            }
        }
        return super.e2(str);
    }

    @Override
    public final boolean m1(Canvas canvas) {
        v10 v10Var;
        float[] fArr;
        ImageReceiver photoImage = getPhotoImage();
        i97 i97Var = this.ee;
        c48 c48Var = i97Var.h;
        if (i97Var.f && photoImage != null && (((v10Var = i97Var.e) != null && v10Var.g && v10Var.d && c48Var.z0) || c48Var.w0 || (c48Var.y0 != null && c48Var.O0.i0))) {
            int i = 0;
            while (true) {
                int[] iArr = photoImage.X0;
                int length = iArr.length;
                fArr = this.Zd;
                if (i >= length) {
                    break;
                }
                int i2 = i << 1;
                float f = iArr[i];
                fArr[i2] = f;
                fArr[i2 + 1] = f;
                i++;
            }
            RectF rectF = am.P;
            rectF.set(photoImage.L0, photoImage.M0, photoImage.w(), photoImage.x());
            this.ae.rewind();
            this.ae.addRoundRect(rectF, fArr, Path.Direction.CW);
            TextureView textureView = c48Var.y0;
            if (textureView != null && c48Var.O0.i0) {
                Bitmap bitmap = textureView.getBitmap();
                if (bitmap != null) {
                    canvas.save();
                    canvas.clipPath(this.ae);
                    canvas.translate(-getX(), -getY());
                    float max = Math.max(photoImage.N0 / c48Var.A0, photoImage.O0 / c48Var.B0);
                    canvas.translate(photoImage.r() - ((c48Var.A0 * max) / 2.0f), photoImage.s() - ((c48Var.B0 * max) / 2.0f));
                    canvas.scale((c48Var.A0 / c48Var.y0.getWidth()) * max, (c48Var.B0 / c48Var.y0.getHeight()) * max);
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    Rect rect = this.ce;
                    rect.set(0, 0, width, height);
                    RectF rectF2 = this.de;
                    rectF2.set(0.0f, 0.0f, c48Var.y0.getWidth(), c48Var.y0.getHeight());
                    canvas.drawBitmap(bitmap, rect, rectF2, (Paint) null);
                    canvas.restore();
                    return true;
                }
                return super.m1(canvas);
            }
            canvas.drawPath(this.ae, this.be);
            return true;
        }
        return super.m1(canvas);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        i97 i97Var = this.ee;
        v10 v10Var = i97Var.e;
        if ((v10Var != null && v10Var.g && v10Var.d) || i97Var.h.w0) {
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
