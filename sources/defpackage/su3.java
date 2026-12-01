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
public class su3 extends View {
    public final upb a;
    public final Drawable b;
    public final ImageReceiver c;
    public final Rect d;
    public final RectF e;
    public ul0 f;

    public su3(Context context, String str) {
        super(context);
        this.d = new Rect();
        this.e = new RectF();
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        imageReceiver.q0(gl.M(22.66f));
        this.a = new upb(str, 14.0f, gl.o());
        Drawable e = m00.e(context, 2131230875);
        this.b = e;
        e.setColorFilter(new PorterDuffColorFilter(-1711276033, PorterDuff.Mode.SRC_IN));
    }

    public final void a(TLRPC.Photo photo, Object obj) {
        TLRPC.PhotoSize x = ud4.x(photo.sizes, gl.M(48.0f), false, null, true);
        TLRPC.PhotoSize x2 = ud4.x(photo.sizes, gl.M(24.0f), false, x, false);
        this.c.Z(iq5.i(x, photo), "24_24", iq5.i(x2, photo), "24_24", null, 0L, null, obj, 0);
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
        int M;
        ImageReceiver imageReceiver = this.c;
        boolean B = imageReceiver.B();
        if (B) {
            f = 30.33f;
        } else {
            f = 11.33f;
        }
        int M2 = gl.M(19.0f) + ((int) Math.ceil(this.a.c)) + gl.M(f);
        int M3 = gl.M(24.0f);
        int width = (getWidth() - M2) / 2;
        int height = getHeight() / 2;
        int i = height - (M3 / 2);
        int i2 = M2 + width;
        Rect rect = this.d;
        rect.set(width, i, i2, M3 + i);
        rect.inset(-gl.M(4.0f), -gl.M(4.0f));
        ul0 ul0Var = this.f;
        if (ul0Var != null) {
            ul0Var.setBounds(rect);
            this.f.draw(canvas);
        }
        if (B) {
            float f2 = height;
            float M4 = (gl.M(22.66f) / 2.0f) + f2;
            RectF rectF = this.e;
            rectF.set(gl.M(0.66f) + width, f2 - (gl.M(22.66f) / 2.0f), gl.M(23.32f) + width, M4);
            imageReceiver.k0(rectF);
            imageReceiver.h(canvas, null);
        }
        this.a.c(width + M, height, 1.0f, -1, canvas);
        Drawable drawable = this.b;
        drawable.setBounds(i2 - gl.M(17.0f), height - gl.M(6.0f), i2 - gl.M(5.0f), gl.M(6.0f) + height);
        drawable.draw(canvas);
    }

    public void setBlurredBackgroundDrawable(ul0 ul0Var) {
        ul0Var.r(gl.M(4.0f));
        ul0Var.s(gl.M(11.0f));
        this.f = ul0Var;
    }

    public void setImage(String str) {
        if (str == null) {
            setImage((Bitmap) null);
        } else {
            Utilities.e.c(new bi3(this, str, (byte) 22));
        }
    }

    public void setImage(Bitmap bitmap) {
        this.c.f0(bitmap);
        invalidate();
    }
}
