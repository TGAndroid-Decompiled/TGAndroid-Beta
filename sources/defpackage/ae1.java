package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.AnimationUtils;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ae1 extends Drawable {
    public final byte a;
    public final Object b;
    public final Object c;

    public ae1(boolean z) {
        this.a = (byte) 2;
        Paint paint = new Paint();
        this.b = paint;
        Paint paint2 = new Paint();
        this.c = paint2;
        paint2.setStrokeWidth(cn.M(1.0f));
        if (z) {
            paint.setColor(-14865331);
            paint2.setColor(-15854042);
            return;
        }
        paint.setColor(-2172970);
        paint2.setColor(-3752002);
    }

    @Override
    public final void draw(Canvas canvas) {
        float offsetY;
        boolean z;
        Canvas canvas2 = canvas;
        byte b = this.a;
        boolean z2 = false;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                be1 be1Var = (be1) obj2;
                if (be1Var.c > 1) {
                    be1Var.c(canvas2, be1Var.o);
                    return;
                } else {
                    be1Var.c(canvas2, (Paint) obj);
                    return;
                }
            case 1:
                Paint paint = (Paint) obj;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                if (chatActivityEnterView.Y0 != null) {
                    paint.setAlpha(Math.round(chatActivityEnterView.u4 * 102.0f));
                    float width = chatActivityEnterView.getWidth();
                    float y = (chatActivityEnterView.Y0.getY() - chatActivityEnterView.getHeight()) + d7c.c3.getIntrinsicHeight();
                    u02 u02Var = chatActivityEnterView.I0;
                    if (u02Var == null) {
                        offsetY = 0.0f;
                    } else {
                        offsetY = u02Var.getOffsetY();
                    }
                    canvas.drawRect(0.0f, 0.0f, width, y + offsetY, paint);
                    return;
                }
                return;
            case 2:
                Paint paint2 = (Paint) obj2;
                canvas2.drawRect(getBounds(), (Paint) obj);
                int M = cn.M(9.0f);
                int width2 = getBounds().width() / M;
                int height = getBounds().height() / M;
                int i = getBounds().left;
                int i2 = getBounds().top;
                int i3 = 0;
                while (i3 < width2) {
                    int i4 = i3 + 1;
                    float f = (M * i4) + i;
                    canvas2.drawLine(f, i2, f, getBounds().height() + i2, paint2);
                    canvas2 = canvas;
                    i3 = i4;
                }
                int i5 = 0;
                while (i5 < height) {
                    i5++;
                    float f2 = (M * i5) + i2;
                    canvas.drawLine(i, f2, getBounds().width() + i, f2, paint2);
                }
                return;
            case 3:
                t3c t3cVar = (t3c) obj;
                t3cVar.c(getBounds().centerX() - (t3cVar.c / 2.0f), getBounds().centerY(), 1.0f, d7c.u0(d7c.A6, (z6c) obj2), canvas2);
                return;
            case 4:
                ImageReceiver imageReceiver = (ImageReceiver) obj;
                imageReceiver.g(canvas2);
                Drawable drawable = (Drawable) obj2;
                int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
                int intrinsicHeight = (int) (drawable.getIntrinsicHeight() * 0.8f);
                int x = (int) bs1.x(imageReceiver.Q0, intrinsicWidth, 2.0f, imageReceiver.O0);
                int interpolation = (int) ((((imageReceiver.R0 / 2.0f) - intrinsicHeight) + imageReceiver.P0) - ((1.0f - k93.k.getInterpolation(imageReceiver.l1)) * cn.M(16.0f)));
                drawable.setAlpha((int) (imageReceiver.getAlpha() * Math.min(1.0f, imageReceiver.l1 * 5.0f) * 255.0f));
                drawable.setBounds(x, interpolation, intrinsicWidth + x, intrinsicHeight + interpolation);
                drawable.draw(canvas2);
                return;
            default:
                j0d j0dVar = (j0d) obj2;
                h0d h0dVar = j0dVar.W;
                int[] iArr = j0dVar.e0;
                int[] iArr2 = j0dVar.d0;
                if (h0dVar != null) {
                    j0dVar.getLocationInWindow(iArr2);
                    ((View) obj).getLocationInWindow(iArr);
                    canvas2.save();
                    canvas2.translate(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
                    Paint paint3 = j0dVar.i0;
                    RectF rectF = j0dVar.h0;
                    RectF rectF2 = j0dVar.g0;
                    Bitmap bitmap = j0dVar.f0;
                    if (bitmap != null) {
                        float min = Math.min(1.0f, ((float) (AnimationUtils.currentAnimationTimeMillis() - j0dVar.j0)) / 220.0f);
                        if (min >= 1.0f) {
                            j0dVar.f0 = null;
                            bitmap.recycle();
                            z2 = false;
                        } else {
                            float f3 = 1.0f - min;
                            float f4 = 1.0f - (f3 * f3);
                            float f5 = 1.0f - (0.15f * f4);
                            float width3 = (rectF2.width() / 2.0f) * f5;
                            float height2 = (rectF2.height() / 2.0f) * f5;
                            rectF.set(rectF2.centerX() - width3, rectF2.centerY() - height2, rectF2.centerX() + width3, rectF2.centerY() + height2);
                            paint3.setAlpha((int) ((1.0f - f4) * 255.0f));
                            canvas2.drawBitmap(bitmap, (Rect) null, rectF, paint3);
                            z2 = true;
                        }
                    }
                    if (!h0dVar.a(canvas2) && !z2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    canvas2.restore();
                    if (z) {
                        invalidateSelf();
                        return;
                    } else {
                        j0dVar.post(new ulc(j0dVar, (byte) 17));
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final int getAlpha() {
        switch (this.a) {
            case 4:
                return (int) (((ImageReceiver) this.b).getAlpha() * 255.0f);
            default:
                return super.getAlpha();
        }
    }

    @Override
    public final int getIntrinsicHeight() {
        switch (this.a) {
            case 2:
                return 0;
            default:
                return super.getIntrinsicHeight();
        }
    }

    @Override
    public final int getIntrinsicWidth() {
        switch (this.a) {
            case 2:
                return 0;
            default:
                return super.getIntrinsicWidth();
        }
    }

    @Override
    public final int getOpacity() {
        switch (this.a) {
            case 0:
            case 1:
            case 3:
                return -2;
            case 2:
            case 4:
                return 0;
            default:
                return -3;
        }
    }

    @Override
    public final void onBoundsChange(Rect rect) {
        switch (this.a) {
            case 4:
                ((ImageReceiver) this.b).h0(cn.M(2.0f) + rect.left, cn.M(2.0f) + rect.top, k09.C(2.0f, rect.left, rect.right - cn.M(2.0f)), k09.C(2.0f, rect.top, rect.bottom - cn.M(2.0f)));
                return;
            default:
                super.onBoundsChange(rect);
                return;
        }
    }

    @Override
    public final void setAlpha(int i) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
                return;
            case 4:
                ((ImageReceiver) this.b).setAlpha(i / 255.0f);
                return;
            default:
                return;
        }
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        byte b = this.a;
    }

    private final void a(int i) {
    }

    private final void b(int i) {
    }

    private final void c(int i) {
    }

    private final void d(int i) {
    }

    private final void e(int i) {
    }

    private final void f(ColorFilter colorFilter) {
    }

    private final void g(ColorFilter colorFilter) {
    }

    private final void h(ColorFilter colorFilter) {
    }

    private final void i(ColorFilter colorFilter) {
    }

    private final void j(ColorFilter colorFilter) {
    }

    private final void k(ColorFilter colorFilter) {
    }

    public ae1(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public ae1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public ae1(ChatActivityEnterView chatActivityEnterView) {
        this.a = (byte) 1;
        this.c = chatActivityEnterView;
        Paint paint = new Paint();
        this.b = paint;
        paint.setColor(0);
    }
}
