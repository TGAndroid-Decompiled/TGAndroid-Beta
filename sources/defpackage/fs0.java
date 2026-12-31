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
public final class fs0 extends Drawable implements vz {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final ImageReceiver d;
    public final ImageReceiver e;
    public final Drawable f;
    public int h;

    public fs0(Context context, s8d s8dVar, s8d s8dVar2) {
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
        paint.setStrokeWidth(pm.M(2.0f));
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint2.setColor(-1);
        Drawable mutate = context.getResources().getDrawable(2131231135).mutate();
        this.f = mutate;
        int v0 = ave.v0(null, ave.F5, false);
        this.h = v0;
        mutate.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        nd0 nd0Var = new nd0((wue) null);
        nd0Var.p(s8dVar);
        imageReceiver.S(s8dVar, nd0Var, null);
        imageReceiver.o0(pm.M(25.0f));
        nd0 nd0Var2 = new nd0((wue) null);
        nd0Var2.p(s8dVar2);
        imageReceiver2.S(s8dVar2, nd0Var2, null);
        imageReceiver2.o0(pm.M(25.0f));
    }

    @Override
    public final void a(d79 d79Var) {
        this.e.n0(d79Var);
        this.d.n0(d79Var);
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
        int i = ave.F5;
        int v0 = ave.v0(null, i, false);
        Paint paint = this.b;
        paint.setColor(v0);
        float M = pm.M(136.0f) / 2.0f;
        ImageReceiver imageReceiver = this.d;
        imageReceiver.g0(bounds.centerX() - M, bounds.centerY() - pm.M(25.0f), pm.M(50.0f), pm.M(50.0f));
        imageReceiver.g(canvas);
        float centerX = (bounds.centerX() - M) + pm.M(41.0f);
        float M2 = pm.M(16.0f) + bounds.centerY();
        canvas.drawCircle(centerX, M2, pm.M(14.0f), paint);
        canvas.drawCircle(centerX, M2, pm.M(12.0f), this.c);
        int v02 = ave.v0(null, i, false);
        int i2 = this.h;
        Drawable drawable = this.f;
        if (v02 != i2) {
            this.h = v02;
            drawable.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
        }
        drawable.setBounds((int) (centerX - pm.M(9.0f)), (int) (M2 - pm.M(9.0f)), (int) (centerX + pm.M(9.0f)), (int) (M2 + pm.M(9.0f)));
        drawable.draw(canvas);
        int centerX2 = bounds.centerX();
        Paint paint2 = this.a;
        canvas.drawLine(bounds.centerX() - pm.M(3.33f), bounds.centerY() - pm.M(7.0f), pm.M(3.33f) + centerX2, bounds.centerY(), paint2);
        canvas.drawLine(bounds.centerX() - pm.M(3.33f), pm.M(7.0f) + bounds.centerY(), pm.M(3.33f) + bounds.centerX(), bounds.centerY(), paint2);
        ImageReceiver imageReceiver2 = this.e;
        imageReceiver2.g0((bounds.centerX() + M) - pm.M(50.0f), bounds.centerY() - pm.M(25.0f), pm.M(50.0f), pm.M(50.0f));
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
