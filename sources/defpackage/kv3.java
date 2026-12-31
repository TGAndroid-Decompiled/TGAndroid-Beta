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
public class kv3 extends View {
    public final ore a;
    public final Drawable b;
    public final ImageReceiver c;
    public final Rect d;
    public final RectF e;
    public cn0 f;

    public kv3(Context context, String str) {
        super(context);
        this.d = new Rect();
        this.e = new RectF();
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        imageReceiver.o0(pm.M(22.66f));
        this.a = new ore(str, 14.0f, pm.o());
        Drawable e = c50.e(context, 2131230876);
        this.b = e;
        e.setColorFilter(new PorterDuffColorFilter(-1711276033, PorterDuff.Mode.SRC_IN));
    }

    public final void a(TLRPC.Photo photo, Object obj) {
        TLRPC.PhotoSize y = le4.y(photo.sizes, pm.M(48.0f), false, null, true);
        TLRPC.PhotoSize y2 = le4.y(photo.sizes, pm.M(24.0f), false, y, false);
        this.c.X(tq5.j(y, photo), "24_24", tq5.j(y2, photo), "24_24", null, 0L, null, obj, 0);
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
        int M2 = pm.M(19.0f) + ((int) Math.ceil(this.a.c)) + pm.M(f);
        int M3 = pm.M(24.0f);
        int width = (getWidth() - M2) / 2;
        int height = getHeight() / 2;
        int i = height - (M3 / 2);
        int i2 = M2 + width;
        Rect rect = this.d;
        rect.set(width, i, i2, M3 + i);
        rect.inset(-pm.M(4.0f), -pm.M(4.0f));
        cn0 cn0Var = this.f;
        if (cn0Var != null) {
            cn0Var.setBounds(rect);
            this.f.draw(canvas);
        }
        if (A) {
            float f2 = height;
            float M4 = (pm.M(22.66f) / 2.0f) + f2;
            RectF rectF = this.e;
            rectF.set(pm.M(0.66f) + width, f2 - (pm.M(22.66f) / 2.0f), pm.M(23.32f) + width, M4);
            imageReceiver.i0(rectF);
            imageReceiver.g(canvas);
        }
        this.a.c(width + M, height, 1.0f, -1, canvas);
        Drawable drawable = this.b;
        drawable.setBounds(i2 - pm.M(17.0f), height - pm.M(6.0f), i2 - pm.M(5.0f), pm.M(6.0f) + height);
        drawable.draw(canvas);
    }

    public void setBlurredBackgroundDrawable(cn0 cn0Var) {
        cn0Var.r(pm.M(4.0f));
        cn0Var.s(pm.M(11.0f));
        this.f = cn0Var;
    }

    public void setImage(String str) {
        if (str == null) {
            setImage((Bitmap) null);
        } else {
            Utilities.e.b(new jf3(this, str, (byte) 24));
        }
    }

    public void setImage(Bitmap bitmap) {
        this.c.d0(bitmap);
        invalidate();
    }
}
