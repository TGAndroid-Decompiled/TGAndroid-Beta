package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class mt0 extends Drawable implements o00 {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final ImageReceiver d;
    public final ImageReceiver e;
    public final Drawable f;
    public int h;

    public mt0(Context context, TLRPC.User user, TLRPC.User user2) {
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        Paint paint2 = new Paint(1);
        this.c = paint2;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.d = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(null);
        this.e = imageReceiver2;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(an.M(2.0f));
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint2.setColor(-1);
        Drawable mutate = context.getResources().getDrawable(2131231135).mutate();
        this.f = mutate;
        int v0 = ord.v0(null, ord.F5, false);
        this.h = v0;
        mutate.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        je0 je0Var = new je0((krd) null);
        je0Var.q(user);
        imageReceiver.T(user, je0Var, null);
        imageReceiver.p0(an.M(25.0f));
        je0 je0Var2 = new je0((krd) null);
        je0Var2.q(user2);
        imageReceiver2.T(user2, je0Var2, null);
        imageReceiver2.p0(an.M(25.0f));
    }

    @Override
    public final void a(tj9 tj9Var) {
        this.e.o0(tj9Var);
        this.d.o0(tj9Var);
    }

    @Override
    public final void b(ImageReceiver imageReceiver) {
        this.d.J();
        this.e.J();
    }

    @Override
    public final void c(ImageReceiver imageReceiver) {
        this.d.H();
        this.e.H();
    }

    @Override
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int i = ord.F5;
        int v0 = ord.v0(null, i, false);
        Paint paint = this.b;
        paint.setColor(v0);
        float M = an.M(136.0f) / 2.0f;
        ImageReceiver imageReceiver = this.d;
        imageReceiver.h0(bounds.centerX() - M, bounds.centerY() - an.M(25.0f), an.M(50.0f), an.M(50.0f));
        imageReceiver.g(canvas);
        float centerX = (bounds.centerX() - M) + an.M(41.0f);
        float M2 = an.M(16.0f) + bounds.centerY();
        canvas.drawCircle(centerX, M2, an.M(14.0f), paint);
        canvas.drawCircle(centerX, M2, an.M(12.0f), this.c);
        int v02 = ord.v0(null, i, false);
        int i2 = this.h;
        Drawable drawable = this.f;
        if (v02 != i2) {
            this.h = v02;
            drawable.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
        }
        drawable.setBounds((int) (centerX - an.M(9.0f)), (int) (M2 - an.M(9.0f)), (int) (centerX + an.M(9.0f)), (int) (M2 + an.M(9.0f)));
        drawable.draw(canvas);
        int centerX2 = bounds.centerX();
        Paint paint2 = this.a;
        canvas.drawLine(bounds.centerX() - an.M(3.33f), bounds.centerY() - an.M(7.0f), an.M(3.33f) + centerX2, bounds.centerY(), paint2);
        canvas.drawLine(bounds.centerX() - an.M(3.33f), an.M(7.0f) + bounds.centerY(), an.M(3.33f) + bounds.centerX(), bounds.centerY(), paint2);
        ImageReceiver imageReceiver2 = this.e;
        imageReceiver2.h0((bounds.centerX() + M) - an.M(50.0f), bounds.centerY() - an.M(25.0f), an.M(50.0f), an.M(50.0f));
        imageReceiver2.g(canvas);
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final void setAlpha(int i) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
