package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public class a04 extends View {
    public final eod a;
    public final Drawable b;
    public final ImageReceiver c;
    public final Rect d;
    public final RectF e;
    public eo0 f;

    public a04(Context context, String str) {
        super(context);
        this.d = new Rect();
        this.e = new RectF();
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        imageReceiver.p0(an.M(22.66f));
        this.a = new eod(str, 14.0f, an.o());
        Drawable e = w50.e(context, 2131230876);
        this.b = e;
        e.setColorFilter(new PorterDuffColorFilter(-1711276033, PorterDuff.Mode.SRC_IN));
    }

    public final void a(TLRPC.Photo photo, Object obj) {
        TLRPC.PhotoSize y = hk4.y(photo.sizes, an.M(48.0f), false, null, true);
        TLRPC.PhotoSize y2 = hk4.y(photo.sizes, an.M(24.0f), false, y, false);
        this.c.Y(oz5.i(y, photo), "24_24", oz5.i(y2, photo), "24_24", null, 0L, null, obj, 0);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.d.contains((int) motionEvent.getX(), (int) motionEvent.getY()) && motionEvent.getAction() == 0) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.J();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        int M;
        ImageReceiver imageReceiver = this.c;
        boolean A = imageReceiver.A();
        if (A) {
            f = 30.33f;
        } else {
            f = 11.33f;
        }
        int M2 = an.M(19.0f) + ((int) Math.ceil(this.a.c)) + an.M(f);
        int M3 = an.M(24.0f);
        int width = (getWidth() - M2) / 2;
        int height = getHeight() / 2;
        int i = height - (M3 / 2);
        int i2 = M2 + width;
        Rect rect = this.d;
        rect.set(width, i, i2, M3 + i);
        rect.inset(-an.M(4.0f), -an.M(4.0f));
        eo0 eo0Var = this.f;
        if (eo0Var != null) {
            eo0Var.setBounds(rect);
            this.f.draw(canvas);
        }
        if (A) {
            float f2 = height;
            float M4 = (an.M(22.66f) / 2.0f) + f2;
            RectF rectF = this.e;
            rectF.set(an.M(0.66f) + width, f2 - (an.M(22.66f) / 2.0f), an.M(23.32f) + width, M4);
            imageReceiver.j0(rectF);
            imageReceiver.g(canvas);
        }
        this.a.c(width + M, height, 1.0f, -1, canvas);
        Drawable drawable = this.b;
        drawable.setBounds(i2 - an.M(17.0f), height - an.M(6.0f), i2 - an.M(5.0f), an.M(6.0f) + height);
        drawable.draw(canvas);
    }

    public void setBlurredBackgroundDrawable(eo0 eo0Var) {
        eo0Var.r(an.M(4.0f));
        eo0Var.s(an.M(11.0f));
        this.f = eo0Var;
    }

    public void setImage(String str) {
        if (str == null) {
            setImage((Bitmap) null);
        } else {
            Utilities.e.b(new uj3(this, str, (byte) 24));
        }
    }

    public void setImage(Bitmap bitmap) {
        this.c.e0(bitmap);
        invalidate();
    }
}
