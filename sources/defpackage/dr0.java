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
public final class dr0 extends Drawable implements ly {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final ImageReceiver d;
    public final ImageReceiver e;
    public final Drawable f;
    public int h;

    public dr0(Context context, TLRPC.User user, TLRPC.User user2) {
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
        paint.setStrokeWidth(gl.M(2.0f));
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint2.setColor(-1);
        Drawable mutate = context.getResources().getDrawable(2131231134).mutate();
        this.f = mutate;
        int w0 = zsb.w0(null, zsb.L5, false);
        this.h = w0;
        mutate.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
        bc0 bc0Var = new bc0((vsb) null);
        bc0Var.q(user);
        imageReceiver.U(user, bc0Var, null);
        imageReceiver.q0(gl.M(25.0f));
        bc0 bc0Var2 = new bc0((vsb) null);
        bc0Var2.q(user2);
        imageReceiver2.U(user2, bc0Var2, null);
        imageReceiver2.q0(gl.M(25.0f));
    }

    @Override
    public final void a(r69 r69Var) {
        this.e.p0(r69Var);
        this.d.p0(r69Var);
    }

    @Override
    public final void b(ImageReceiver imageReceiver) {
        this.d.K();
        this.e.K();
    }

    @Override
    public final void c(ImageReceiver imageReceiver) {
        this.d.I();
        this.e.I();
    }

    @Override
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int i = zsb.L5;
        int w0 = zsb.w0(null, i, false);
        Paint paint = this.b;
        paint.setColor(w0);
        float M = gl.M(136.0f) / 2.0f;
        ImageReceiver imageReceiver = this.d;
        imageReceiver.i0(bounds.centerX() - M, bounds.centerY() - gl.M(25.0f), gl.M(50.0f), gl.M(50.0f));
        imageReceiver.h(canvas, null);
        float centerX = (bounds.centerX() - M) + gl.M(41.0f);
        float M2 = gl.M(16.0f) + bounds.centerY();
        canvas.drawCircle(centerX, M2, gl.M(14.0f), paint);
        canvas.drawCircle(centerX, M2, gl.M(12.0f), this.c);
        int w02 = zsb.w0(null, i, false);
        int i2 = this.h;
        Drawable drawable = this.f;
        if (w02 != i2) {
            this.h = w02;
            drawable.setColorFilter(new PorterDuffColorFilter(w02, PorterDuff.Mode.SRC_IN));
        }
        drawable.setBounds((int) (centerX - gl.M(9.0f)), (int) (M2 - gl.M(9.0f)), (int) (centerX + gl.M(9.0f)), (int) (M2 + gl.M(9.0f)));
        drawable.draw(canvas);
        int centerX2 = bounds.centerX();
        Paint paint2 = this.a;
        canvas.drawLine(bounds.centerX() - gl.M(3.33f), bounds.centerY() - gl.M(7.0f), gl.M(3.33f) + centerX2, bounds.centerY(), paint2);
        canvas.drawLine(bounds.centerX() - gl.M(3.33f), gl.M(7.0f) + bounds.centerY(), gl.M(3.33f) + bounds.centerX(), bounds.centerY(), paint2);
        ImageReceiver imageReceiver2 = this.e;
        imageReceiver2.i0((bounds.centerX() + M) - gl.M(50.0f), bounds.centerY() - gl.M(25.0f), gl.M(50.0f), gl.M(50.0f));
        imageReceiver2.h(canvas, null);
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
