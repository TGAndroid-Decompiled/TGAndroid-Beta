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
public class tu3 extends View {
    public final qnb a;
    public final Drawable b;
    public final ImageReceiver c;
    public final Rect d;
    public final RectF e;
    public jm0 f;

    public tu3(Context context, String str) {
        super(context);
        this.d = new Rect();
        this.e = new RectF();
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        imageReceiver.q0(hm.L(22.66f));
        this.a = new qnb(str, 14.0f, hm.o());
        Drawable e = b10.e(context, 2131230873);
        this.b = e;
        e.setColorFilter(new PorterDuffColorFilter(-1711276033, PorterDuff.Mode.SRC_IN));
    }

    public final void a(TLRPC.Photo photo, Object obj) {
        TLRPC.PhotoSize w = ad4.w(photo.sizes, hm.L(48.0f), false, null, true);
        TLRPC.PhotoSize w2 = ad4.w(photo.sizes, hm.L(24.0f), false, w, false);
        this.c.Z(ep5.i(w, photo), "24_24", ep5.i(w2, photo), "24_24", null, 0L, null, obj, 0);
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
        this.c.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.K();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        int L;
        ImageReceiver imageReceiver = this.c;
        boolean B = imageReceiver.B();
        if (B) {
            f = 30.33f;
        } else {
            f = 11.33f;
        }
        int L2 = hm.L(19.0f) + ((int) Math.ceil(this.a.c)) + hm.L(f);
        int L3 = hm.L(24.0f);
        int width = (getWidth() - L2) / 2;
        int height = getHeight() / 2;
        int i = height - (L3 / 2);
        int i2 = L2 + width;
        Rect rect = this.d;
        rect.set(width, i, i2, L3 + i);
        rect.inset(-hm.L(4.0f), -hm.L(4.0f));
        jm0 jm0Var = this.f;
        if (jm0Var != null) {
            jm0Var.setBounds(rect);
            this.f.draw(canvas);
        }
        if (B) {
            float f2 = height;
            float L4 = (hm.L(22.66f) / 2.0f) + f2;
            RectF rectF = this.e;
            rectF.set(hm.L(0.66f) + width, f2 - (hm.L(22.66f) / 2.0f), hm.L(23.32f) + width, L4);
            imageReceiver.k0(rectF);
            imageReceiver.h(canvas, null);
        }
        this.a.c(width + L, height, 1.0f, -1, canvas);
        Drawable drawable = this.b;
        drawable.setBounds(i2 - hm.L(17.0f), height - hm.L(6.0f), i2 - hm.L(5.0f), hm.L(6.0f) + height);
        drawable.draw(canvas);
    }

    public void setBlurredBackgroundDrawable(jm0 jm0Var) {
        jm0Var.r(hm.L(4.0f));
        jm0Var.s(hm.L(11.0f));
        this.f = jm0Var;
    }

    public void setImage(String str) {
        if (str == null) {
            setImage((Bitmap) null);
        } else {
            Utilities.e.c(new ye3(this, str, (byte) 24));
        }
    }

    public void setImage(Bitmap bitmap) {
        this.c.f0(bitmap);
        invalidate();
    }
}
